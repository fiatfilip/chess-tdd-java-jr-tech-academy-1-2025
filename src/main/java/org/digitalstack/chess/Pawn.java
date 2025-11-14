package org.digitalstack.chess;

import static org.digitalstack.chess.MovementType.MOVE;
import static org.junit.Assert.assertEquals;

public class Pawn {

    private ChessBoard chessBoard;
    private int xCoordinate;
    private int yCoordinate;
    private PieceColor pieceColor;

    public Pawn(PieceColor pieceColor) {
        this.pieceColor = pieceColor;
    }

    public ChessBoard getChesssBoard() {
        return chessBoard;
    }

    public void setChessBoard(ChessBoard chessBoard) {
        this.chessBoard = chessBoard;
    }

    public int getXCoordinate() {
        return xCoordinate;
    }

    public void setXCoordinate(int value) {
        this.xCoordinate = value;
    }

    public int getYCoordinate() {
        return yCoordinate;
    }

    public void setYCoordinate(int value) {
        this.yCoordinate = value;
    }

    public PieceColor getPieceColor() {
        return this.pieceColor;
    }

    private void setPieceColor(PieceColor value) {
        pieceColor = value;
    }

    public void move(MovementType movementType, int newX, int newY) {
        if (movementType.equals(MOVE) && validForForwardMove(newX, newY)) {
            this.chessBoard.add(this, newX, newY, this.pieceColor);
        }
    }

    private boolean validForForwardMove(int xCoordinate, int yCoordinate){
        return  (pieceColor.equals(PieceColor.BLACK) ? yCoordinate == this.yCoordinate - 1 : yCoordinate == this.yCoordinate + 1) && this.xCoordinate == xCoordinate;
    }

    @Override
    public String toString() {
        return currentPositionAsString();
    }

    @Override
    public boolean equals(Object object){
        if (object instanceof Pawn) {
            Pawn otherPawn = (Pawn) object;
            return chessBoard.equals(otherPawn.getChesssBoard())
                    && xCoordinate == otherPawn.getXCoordinate()
                    && yCoordinate == otherPawn.getYCoordinate()
                    && pieceColor.equals(otherPawn.getPieceColor());
        }
        return false;
    }

    protected String currentPositionAsString() {
        return String.format("Current X: %s\nCurrent Y: %s\nPiece Color: %s", xCoordinate, yCoordinate, pieceColor);
    }
}
