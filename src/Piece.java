public abstract class Piece {
    private final boolean isWhite;

    public Piece(boolean isWhite) {
        this.isWhite = isWhite;
    }

    public boolean isWhite() {
        return isWhite;
    }

    public abstract String getIconFileName();

    public abstract boolean isValidMove(int startRow, int startCol, int endRow, int endCol, Piece[][] board);

    protected boolean isFriendlyPieceAt(int row, int col, Piece[][] board) {
        return board[row][col] != null && board[row][col].isWhite() == this.isWhite();
    }
}
