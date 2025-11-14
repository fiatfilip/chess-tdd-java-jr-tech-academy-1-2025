package org.digitalstack.chess;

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
        if (this.chessBoard == null) {
            throw new IllegalStateException("ChessBoard is null");
        }
        if (!this.chessBoard.isLegalBoardPosition(newX, newY)) {
            throw new IllegalArgumentException("Invalid position");
        }
        int direction = (this.pieceColor == PieceColor.WHITE) ? 1 : -1;
        boolean legalKinematics = false;

        if (movementType == MovementType.MOVE) {
            if (newX == this.xCoordinate && newY == this.yCoordinate) {
                legalKinematics = true;
            }
        }else if (movementType == MovementType.CAPTURE) {
            if (Math.abs(newX - this.xCoordinate) == 1 && newY == this.yCoordinate + direction) {
                legalKinematics = true;
            }
        }

        if (legalKinematics) {
            this.setXCoordinate(newX);
            this.setYCoordinate(newY);
        }else {
            throw new IllegalArgumentException("Invalid movement");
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
