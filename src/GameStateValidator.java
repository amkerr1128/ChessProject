public class GameStateValidator {

    public static boolean isInCheck(boolean isWhite, Piece[][] board) {
        int kingRow = -1, kingCol = -1;

        // Locate the king
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (board[row][col] instanceof King && board[row][col].isWhite() == isWhite) {
                    kingRow = row;
                    kingCol = col;
                    break;
                }
            }
        }

        // Check if any opponent piece can attack the king
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (board[row][col] != null && board[row][col].isWhite() != isWhite) {
                    if (board[row][col].isValidMove(row, col, kingRow, kingCol, board)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public static boolean isCheckmate(boolean isWhite, Piece[][] board) {
        if (!isInCheck(isWhite, board)) {
            return false; // Cannot be checkmate if not in check
        }

        // Try all possible moves to see if any can resolve the check
        for (int startRow = 0; startRow < 8; startRow++) {
            for (int startCol = 0; startCol < 8; startCol++) {
                Piece piece = board[startRow][startCol];
                if (piece != null && piece.isWhite() == isWhite) {
                    for (int endRow = 0; endRow < 8; endRow++) {
                        for (int endCol = 0; endCol < 8; endCol++) {
                            Piece[][] tempBoard = cloneBoard(board);
                            if (piece.isValidMove(startRow, startCol, endRow, endCol, tempBoard)) {
                                tempBoard[endRow][endCol] = piece;
                                tempBoard[startRow][startCol] = null;
                                if (!isInCheck(isWhite, tempBoard)) {
                                    return false; // Found a move to escape check
                                }
                            }
                        }
                    }
                }
            }
        }

        return true; // No valid moves to escape check
    }

    private static Piece[][] cloneBoard(Piece[][] board) {
        Piece[][] clone = new Piece[8][8];
        for (int row = 0; row < 8; row++) {
            System.arraycopy(board[row], 0, clone[row], 0, 8);
        }
        return clone;
    }
}
