import javax.swing.*;
import java.awt.*;
import java.util.Stack;

public class Board extends JPanel {
    private final JButton[][] squares = new JButton[8][8];
    private final Piece[][] pieces = new Piece[8][8];
    private boolean isWhiteTurn = true;
    private Piece selectedPiece;
    private int selectedRow, selectedCol;

    private final Stack<Move> moveHistory = new Stack<>();
    private final JLabel statusLabel = new JLabel("White's turn");

    public Board() {
        setLayout(new BorderLayout());
        add(createBoardPanel(), BorderLayout.CENTER);
        add(createControlPanel(), BorderLayout.SOUTH);
        setupPieces();
        refreshBoard();
    }

    private JPanel createBoardPanel() {
        JPanel boardPanel = new JPanel(new GridLayout(8, 8));
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                JButton square = new JButton();
                Color lightGray = new Color(240, 240, 240);
                Color darkGray = new Color(60, 60, 60);
                square.setBackground((row + col) % 2 == 0 ? lightGray : darkGray);
                square.setOpaque(true);
                square.setBorderPainted(false);
                int finalRow = row, finalCol = col;
                square.addActionListener(e -> handleSquareClick(finalRow, finalCol));
                squares[row][col] = square;
                boardPanel.add(square);
            }
        }
        return boardPanel;
    }

    private JPanel createControlPanel() {
        JPanel controlPanel = new JPanel(new BorderLayout());
        JButton undoButton = new JButton("Undo Move");
        undoButton.addActionListener(e -> undoMove());
        controlPanel.add(statusLabel, BorderLayout.CENTER);
        controlPanel.add(undoButton, BorderLayout.EAST);
        return controlPanel;
    }

    private void setupPieces() {
        // Setup pawns
        for (int col = 0; col < 8; col++) {
            pieces[1][col] = new Pawn(false);
            pieces[6][col] = new Pawn(true);
        }
        // Setup rooks
        pieces[0][0] = new Rook(false);
        pieces[0][7] = new Rook(false);
        pieces[7][0] = new Rook(true);
        pieces[7][7] = new Rook(true);

        // Setup knights
        pieces[0][1] = new Knight(false);
        pieces[0][6] = new Knight(false);
        pieces[7][1] = new Knight(true);
        pieces[7][6] = new Knight(true);

        // Setup bishops
        pieces[0][2] = new Bishop(false);
        pieces[0][5] = new Bishop(false);
        pieces[7][2] = new Bishop(true);
        pieces[7][5] = new Bishop(true);

        // Setup queens
        pieces[0][3] = new Queen(false);
        pieces[7][3] = new Queen(true);

        // Setup kings
        pieces[0][4] = new King(false);
        pieces[7][4] = new King(true);
    }

    private void refreshBoard() {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                JButton square = squares[row][col];
                Piece piece = pieces[row][col];
                if (piece != null) {
                    square.setIcon(new ImageIcon("resources/" + piece.getIconFileName()));
                } else {
                    square.setIcon(null);
                }
            }
        }
    }

    private void handleSquareClick(int row, int col) {
        if (selectedPiece == null) {
            selectPiece(row, col);
        } else {
            attemptMove(row, col);
        }
    }

    private void selectPiece(int row, int col) {
        Piece piece = pieces[row][col];
        if (piece != null && piece.isWhite() == isWhiteTurn) {
            selectedPiece = piece;
            selectedRow = row;
            selectedCol = col;
        }
    }

    private void attemptMove(int row, int col) {
        if (selectedPiece.isValidMove(selectedRow, selectedCol, row, col, pieces)) {
            Piece[][] tempBoard = cloneBoard(pieces);
            tempBoard[row][col] = selectedPiece;
            tempBoard[selectedRow][selectedCol] = null;

            // Validate king safety
            if (GameStateValidator.isInCheck(isWhiteTurn, tempBoard)) {
                JOptionPane.showMessageDialog(this, "Invalid move: Your king is in check!", "Error", JOptionPane.ERROR_MESSAGE);
                selectedPiece = null;
                return;
            }

            // Perform the move
            moveHistory.push(new Move(selectedRow, selectedCol, row, col, pieces[row][col]));
            pieces[row][col] = selectedPiece;
            pieces[selectedRow][selectedCol] = null;

            // Check for checkmate
            boolean opponentInCheck = GameStateValidator.isInCheck(!isWhiteTurn, pieces);
            if (opponentInCheck && GameStateValidator.isCheckmate(!isWhiteTurn, pieces)) {
                JOptionPane.showMessageDialog(this, "Checkmate! " + (isWhiteTurn ? "White" : "Black") + " wins!", "Game Over", JOptionPane.INFORMATION_MESSAGE);
                disableBoard();
                return;
            }

            // Update turn and refresh board
            isWhiteTurn = !isWhiteTurn;
            statusLabel.setText(isWhiteTurn ? "White's turn" : "Black's turn");
        }
        selectedPiece = null;
        refreshBoard();
    }

    private void undoMove() {
        if (!moveHistory.isEmpty()) {
            Move lastMove = moveHistory.pop();
            pieces[lastMove.startRow][lastMove.startCol] = pieces[lastMove.endRow][lastMove.endCol];
            pieces[lastMove.endRow][lastMove.endCol] = lastMove.capturedPiece;
            isWhiteTurn = !isWhiteTurn;
            statusLabel.setText(isWhiteTurn ? "White's turn" : "Black's turn");
            refreshBoard();
        }
    }

    private Piece[][] cloneBoard(Piece[][] board) {
        Piece[][] clone = new Piece[8][8];
        for (int row = 0; row < 8; row++) {
            System.arraycopy(board[row], 0, clone[row], 0, 8);
        }
        return clone;
    }

    private void disableBoard() {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                squares[row][col].setEnabled(false);
            }
        }
    }
}
