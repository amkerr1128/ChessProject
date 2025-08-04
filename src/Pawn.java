public class Pawn extends Piece {
    private boolean firstMove = true;
    private boolean enPassantEligible = false; // Indicates if the pawn can be captured en passant

    public Pawn(boolean isWhite) {
        super(isWhite);
    }

    public boolean isEnPassantEligible() {
        return enPassantEligible;
    }

    public void setEnPassantEligible(boolean eligible) {
        this.enPassantEligible = eligible;
    }

    @Override
    public String getIconFileName() {
        return (isWhite() ? "white" : "black") + "_pawn.png";
    }

    @Override
    public boolean isValidMove(int startRow, int startCol, int endRow, int endCol, Piece[][] board) {
        if (isFriendlyPieceAt(endRow, endCol, board)) {
            return false;
        }

        int direction = isWhite() ? -1 : 1;

        // Single square forward
        if (startCol == endCol && board[endRow][endCol] == null) {
            if (endRow - startRow == direction) {
                firstMove = false;
                return true;
            }
            // Two squares forward on first move
            if (firstMove && endRow - startRow == 2 * direction && board[startRow + direction][startCol] == null) {
                enPassantEligible = true; // This pawn can now be captured en passant
                firstMove = false;
                return true;
            }
        }

        // Capture diagonally or en passant
        if (Math.abs(startCol - endCol) == 1 && endRow - startRow == direction) {
            if (board[endRow][endCol] != null && board[endRow][endCol].isWhite() != isWhite()) {
                firstMove = false;
                return true;
            }
            // En Passant
            if (board[startRow][endCol] instanceof Pawn) {
                Pawn adjacentPawn = (Pawn) board[startRow][endCol];
                if (adjacentPawn.isWhite() != isWhite() && adjacentPawn.isEnPassantEligible()) {
                    board[startRow][endCol] = null; // Capture the pawn en passant
                    firstMove = false;
                    return true;
                }
            }
        }

        return false;
    }
}
