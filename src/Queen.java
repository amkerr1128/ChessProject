public class Queen extends Piece {
    public Queen(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public String getIconFileName() {
        return (isWhite() ? "white" : "black") + "_queen.png";
    }

    @Override
    public boolean isValidMove(int startRow, int startCol, int endRow, int endCol, Piece[][] board) {
        if (isFriendlyPieceAt(endRow, endCol, board)) {
            return false;
        }

        int rowDiff = Math.abs(startRow - endRow);
        int colDiff = Math.abs(startCol - endCol);

        // Queen moves like both a rook and a bishop
        if (rowDiff == colDiff || startRow == endRow || startCol == endCol) {
            return MoveValidator.isPathClear(startRow, startCol, endRow, endCol, board);
        }
        return false;
    }
}
