package org.example.game;

import org.example.object.Board;
import org.example.object.Field;
import org.example.object.Move;
import org.example.object.PieceColor;
import org.example.object.Piece;

//Klasa odpowiadająca za sprawdzanie poprawności ruchu.
public class MoveValidator {
    /**
     * Sprawdza, czy dany ruch jest poprawny
     * @param board aktualna plansza
     * @param move ruch, który będzie sprawdzany
     * @param currentTurn kolor gracza, którego tura aktualnie trwa
     * @return poprawność ruchu (true albo false)
     */
    public boolean isValidMove(final Board board, final Move move, final PieceColor currentTurn) {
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

    /**
     * Sprawdza, czy dany ruch jest ruchem zbijającym
     * @param move ruch, który jest sprawdzany
     * @return czy ruch jest zbijający (true lub false)
     */
    public boolean isCaptureMove(final Move move) {
        return Math.abs(move.toRow() - move.fromRow()) == 2 && Math.abs(move.toColumn() - move.fromColumn()) == 2;
    }
}
