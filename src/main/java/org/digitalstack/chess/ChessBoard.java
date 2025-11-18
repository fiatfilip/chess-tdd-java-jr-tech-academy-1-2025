package org.digitalstack.chess;

import java.util.ArrayList;
import java.util.List;


public class ChessBoard {

    public static int BOARD_WIDTH = 7;
    public static int BOARD_HEIGHT = 7;

    private final Pawn[][] pieces;

    private List<Pawn> pawns = new ArrayList<>();


    public ChessBoard() {
        pieces = new Pawn[BOARD_WIDTH][BOARD_HEIGHT];
    }

    public void add(Pawn pawn, int xCoordinate, int yCoordinate, PieceColor pieceColor) {
        if(!isLegalBoardPosition(xCoordinate, yCoordinate)) {
            pawn.setXCoordinate(-1);
            pawn.setYCoordinate(-1);
            return;
        }


        for(Pawn p : pawns) {
            if(p.getXCoordinate() == xCoordinate && p.getYCoordinate() == yCoordinate) {
                pawn.setXCoordinate(-1);
                pawn.setYCoordinate(-1);
                return;
            }
        }

        if(pawns.size()>=BOARD_WIDTH) {
            pawn.setXCoordinate(-1);
            pawn.setYCoordinate(-1);
            return;
        }

        pawn.setXCoordinate(xCoordinate);
        pawn.setYCoordinate(yCoordinate);

        pawn.setChessBoard(this);

        pawns.add(pawn);
    }

    public boolean isLegalBoardPosition(int xCoordinate, int yCoordinate) {
        return  xCoordinate >=0 && xCoordinate < BOARD_WIDTH &&
                yCoordinate >=0 && yCoordinate < BOARD_HEIGHT;
    }
}
