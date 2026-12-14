package org.example.game;

import org.example.object.*;

//Klasa odpowiadająca za sprawdzanie poprawności ruchu.
public class MoveValidator {
    public boolean isValidMove(Board board, Move move, PieceColor currentTurn) {
        //Czy podane wartości istnieją
        if (board == null || move == null || currentTurn == null) {
            return false;
        }

        Field fromField = board.getField(move.fromRow(), move.fromColumn());
        Field toField = board.getField(move.toRow(), move.toColumn());
        //Czy podane w ruchu pola istnieją
        if (fromField == null || toField == null) {
            return false;
        }
        //Czy w ruchu występują tylko ciemne pola i czy pole docelowe jest puste
        if (!fromField.isDark() || !toField.isDark() || !toField.isEmpty()) {
            return false;
        }
        Piece movingPiece = fromField.getPiece();
        //Czy na polu startowym stoi pion i czy jest on koloru gracza, który ma obecnie turę
        if (movingPiece == null || movingPiece.getColor() != currentTurn) {
            return false;
        }
        int rowDiff = move.toRow() - move.fromRow();
        int colDiff = move.toColumn() - move.fromColumn();

        //Zwykły ruch o 1 pole na ukos
        //Sprawdza, czy różnica rzędów jest zgodna z kolorem piona i czy różnica kolumn to 1
        if (rowDiff == movingPiece.getForwardDirection() && Math.abs(colDiff) == 1) {
            return true;
        }
        //Bicie pojedyncze
        if (Math.abs(rowDiff) == 2 && Math.abs(colDiff) == 2) {
            int midRow = (move.fromRow() + move.toRow()) / 2;
            int midCol = (move.fromColumn() + move.toColumn()) / 2;

            Field midField = board.getField(midRow, midCol);
            Piece midPiece = midField.getPiece();

            return movingPiece.isOpponent(midPiece);
        }
        return false;
    }

    //Sprawdza, czy podany ruch jest ruchem zbijającym
    public boolean isCaptureMove(Move move) {
        return Math.abs(move.toRow() - move.fromRow()) == 2 && Math.abs(move.toColumn() - move.fromColumn()) == 2;
    }
}
