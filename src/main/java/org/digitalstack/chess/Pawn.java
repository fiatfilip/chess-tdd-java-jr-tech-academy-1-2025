package org.digitalstack.chess;

import static org.digitalstack.chess.MovementType.CAPTURE;
import static org.digitalstack.chess.MovementType.MOVE;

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
        int currentYCoordinate = getYCoordinate();
        int currentXCoordinate = getXCoordinate();
        int direction = newY - currentYCoordinate;
        int expectedDirection = getPieceColor().equals(PieceColor.BLACK) ? -1 : 1;

        if (movementType.equals(MOVE)) {
            if ((newX == currentXCoordinate) && (direction == expectedDirection)) {
                setYCoordinate(newY);
            } else {
                System.out.println("Invalid move!");
            }
        } else if (movementType.equals(CAPTURE)) {
            if ((Math.abs(newX - currentXCoordinate) == 1) && (direction == expectedDirection)) {
                setYCoordinate(newY);
                setXCoordinate(newX);
            } else {
                System.out.println("Invalid capture!");
            }
        }
    }

    @Override
    public String toString() {
        return currentPositionAsString();
    }

    protected String currentPositionAsString() {
        return String.format("Current X: %s\nCurrent Y: %s\nPiece Color: %s", xCoordinate, yCoordinate, pieceColor);
    }
}
