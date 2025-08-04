public class King extends Piece {
    private boolean firstMove = true;

    public King(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public String getIconFileName() {
        return (isWhite() ? "white" : "black") + "_king.png";
    }

    @Override
    public boolean isValidMove(int startRow, int startCol, int endRow, int endCol, Piece[][] board) {
        if (isFriendlyPieceAt(endRow, endCol, board)) {
            return false;
        }

        int rowDiff = Math.abs(startRow - endRow);
        int colDiff = Math.abs(startCol - endCol);

        // Standard King move
        if (rowDiff <= 1 && colDiff <= 1) {
            firstMove = false;
            return true;
        }

        // Castling
        if (firstMove && rowDiff == 0 && Math.abs(endCol - startCol) == 2) {
            int rookCol = endCol > startCol ? 7 : 0;
            Piece rook = board[startRow][rookCol];
            if (rook instanceof Rook && ((Rook) rook).isFirstMove()) {
                int step = endCol > startCol ? 1 : -1;
                for (int col = startCol + step; col != endCol; col += step) {
                    if (board[startRow][col] != null) {
                        return false; // Path not clear
                    }
                }
                // Move rook as part of castling
                board[startRow][endCol - step] = rook;
                board[startRow][rookCol] = null;
                firstMove = false;
                return true;
            }
        }

        return false;
    }

    public boolean isFirstMove() {
        return firstMove;
    }
}
