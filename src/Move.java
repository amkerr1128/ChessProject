public class Move {
    int startRow, startCol, endRow, endCol;
    Piece capturedPiece;

    public Move(int startRow, int startCol, int endRow, int endCol, Piece capturedPiece) {
        this.startRow = startRow;
        this.startCol = startCol;
        this.endRow = endRow;
        this.endCol = endCol;
        this.capturedPiece = capturedPiece;
    }
}
