public class Rook extends Piece {
    private boolean firstMove = true;

    public Rook(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public String getIconFileName() {
        return (isWhite() ? "white" : "black") + "_rook.png";
    }

    @Override
    public boolean isValidMove(int startRow, int startCol, int endRow, int endCol, Piece[][] board) {
        if (isFriendlyPieceAt(endRow, endCol, board)) {
            return false;
        }

        if (startRow == endRow || startCol == endCol) {
            return MoveValidator.isPathClear(startRow, startCol, endRow, endCol, board);
        }
        return false;
    }

    public boolean isFirstMove() {
        return firstMove;
    }

    public void setFirstMove(boolean firstMove) {
        this.firstMove = firstMove;
    }
}
