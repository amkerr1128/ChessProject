public class Bishop extends Piece {
    public Bishop(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public String getIconFileName() {
        return (isWhite() ? "white" : "black") + "_bishop.png";
    }

    @Override
    public boolean isValidMove(int startRow, int startCol, int endRow, int endCol, Piece[][] board) {
        if (isFriendlyPieceAt(endRow, endCol, board)) {
            return false;
        }

        int rowDiff = Math.abs(startRow - endRow);
        int colDiff = Math.abs(startCol - endCol);

        if (rowDiff == colDiff) {
            return MoveValidator.isPathClear(startRow, startCol, endRow, endCol, board);
        }
        return false;
    }
}
