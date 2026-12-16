package org.example.object;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {
    private Board board;

    @BeforeEach
    void setUp(){
        board = new Board();
    }

    @Test
    void shouldInitializeWithTwelveWhiteAndTwelveBlackPieces(){
        int whiteCount=0;
        int blackCount=0;
        for (int row =1;row<=8;row++){
            for (int col = 1; col <=8; col++){
                Piece piece = board.getField(row,col).getPiece();
                if (piece!=null){
                    if (piece.getColor()==PieceColor.BLACK){
                        blackCount++;
                    } else {
                        whiteCount++;
                    }
                }
            }
        }
        assertEquals(12,whiteCount,"Powinno być 12 białych pionów");
        assertEquals(12,blackCount,"Powinno być 12 czarnych pionów");
    }

    @Test
    void shouldPlacePiecesOnlyOnDarkFieldsAndNoneInMiddleRows(){
        for (int row =1;row<=8;row++) {
            for (int col = 1; col <= 8; col++) {
                Field field=board.getField(row,col);
                if(!field.isDark()){
                    assertTrue(field.isEmpty(), "Jasne  pole ("+row+","+col+") musi być puste");
                }
                if(row==4||row==5){
                    assertTrue(field.isEmpty(),"Środkowy rząd "+row+" powinien być pusty");
                }
            }
        }
    }

    @Test
    void shouldResetBoardToInitialState(){
        board.getField(3, 1).takePiece();
        board.getField(4, 2).setPiece(new Piece(PieceColor.WHITE));

        board.setBoard();

        assertFalse(board.getField(3, 1).isEmpty());
        assertTrue(board.getField(4, 2).isEmpty());
    }
}