package org.example.game;

import org.example.object.Board;
import org.example.object.PieceColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    private Game game;

    @BeforeEach
    void setUp(){
        game=new Game();
    }
    @Test
    void shouldAllowValidMoveAndSwitchTurnToBlack() {
        assertEquals(PieceColor.WHITE, game.getCurrentTurn());

        game.makeMove("A3-B4", PieceColor.WHITE);

        Board board = game.getBoard();
        assertTrue(board.getField(3, 1).isEmpty());
        assertEquals(PieceColor.WHITE, board.getField(4, 2).getPiece().getColor());
        assertEquals(PieceColor.BLACK, game.getCurrentTurn());
    }

    @Test
    void shouldRejectMoveWhenNotPlayersTurn() {
        assertThrows(IllegalStateException.class, () ->
                game.makeMove("B6-A5", PieceColor.BLACK)
        );
    }

    @Test
    void shouldRejectMovingBackwardsWithoutCaptureOrOntoOccupiedField() {
        //ruch na zajęte pole
        assertThrows(IllegalArgumentException.class, () ->
                game.makeMove("A1-B2", PieceColor.WHITE)
        );

        game.makeMove("A3-B4", PieceColor.WHITE);
        game.makeMove("H6-G5", PieceColor.BLACK);
        //ruch do tyłu
        assertThrows(IllegalArgumentException.class, () ->
                game.makeMove("B4-A3", PieceColor.WHITE)
        );
    }

    @Test
    void shouldCaptureOpponentPieceForwardAndRemoveItFromBoard() {
        game.makeMove("C3-D4", PieceColor.WHITE);
        game.makeMove("B6-A5", PieceColor.BLACK);
        game.makeMove("D4-E5", PieceColor.WHITE);

        game.makeMove("F6-D4", PieceColor.BLACK);

        Board board = game.getBoard();
        assertTrue(board.getField(6, 6).isEmpty(), "Pole startowe F6 powinno być puste");
        assertTrue(board.getField(5, 5).isEmpty(), "Zbity biały pion na E5 powinien zniknąć");
        assertEquals(PieceColor.BLACK, board.getField(4, 4).getPiece().getColor(), "Czarny pion powinien wylądować na D4");
    }
}