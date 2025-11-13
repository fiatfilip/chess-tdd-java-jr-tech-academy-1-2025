package org.digitalstack.chess;

import static java.util.Objects.isNull;

public class ChessBoard {

    public static int BOARD_WIDTH = 7;
    public static int BOARD_HEIGHT = 7;

    private final Pawn[][] pieces;

    public ChessBoard() {
        pieces = new Pawn[BOARD_WIDTH][BOARD_HEIGHT];
    }

    public void add(Pawn pawn, int xCoordinate, int yCoordinate, PieceColor pieceColor) {
        pawn.setChessBoard(this);
        pawn.setXCoordinate(xCoordinate);
        pawn.setYCoordinate(yCoordinate);
        if (isLegalBoardPosition(xCoordinate, yCoordinate) && isValidPiece(pawn, xCoordinate, yCoordinate)) {
            pieces[getBounded(xCoordinate)][getBounded(yCoordinate)] = pawn;
        }
        else {
            pawn.setXCoordinate(-1);
            pawn.setYCoordinate(-1);
        }
    }

    public boolean isLegalBoardPosition(int xCoordinate, int yCoordinate) {
        return isLegalCoordinate(xCoordinate, BOARD_WIDTH) && isLegalCoordinate(yCoordinate, BOARD_HEIGHT);
    }

    private boolean isValidPiece(Pawn pawn, int xCoordinate, int yCoordinate){
        Pawn existing = pieces[getBounded(xCoordinate)][getBounded(yCoordinate)];
        return isNull(existing) || !pawn.equals(existing);
    }

    private int getBounded(int coordinate){
        return coordinate - 1 == -1 ? 0 : coordinate - 1;
    }

    private boolean isLegalCoordinate(int coordinate, int reference) {
        return coordinate >= 0 && coordinate <= reference - 1;
    }
}
