package org.example.game;

import org.example.object.*;

//Obiekt gry
public class Game {
    private final Board board;
    private final MoveParser mp;
    private final MoveValidator mv;
    private PieceColor currentTurn;

    public Game() {
        this.board = new Board();
        this.mp = new MoveParser();
        this.mv = new MoveValidator();
        this.currentTurn = PieceColor.WHITE;
    }

    //Metoda przyjmuje ruch w formie string, sprawdza, czy aktualnie trwa tura gracza i tłumaczy go na obiekt Move.
    //Do usunięcia, gdy będzie już środowisko graficzne
    public void makeMove(String rawMove, PieceColor playerColor) {
        if (playerColor != currentTurn) {
            throw new IllegalStateException("Teraz jest tura gracza" + currentTurn);
        }
        Move move = mp.parse(rawMove);
        makeMove(move, playerColor);
    }

    //Metoda przyjmuje gotowy już obiekt Move, sprawdza, czy aktualnie trwa tura gracza i sprawdza poprawność tego ruchu
    public void makeMove(Move move, PieceColor playerColor) {
        if (playerColor != currentTurn) {
            throw new IllegalStateException("Teraz jest tura gracza" + currentTurn);
        }
        if (!mv.isValidMove(board, move, currentTurn)) {
            throw new IllegalArgumentException("Nielegalny ruch");
        }
        executeMove(move);
        switchTurn();
    }

    //Prywatna metoda wykonująca sprawdzony już ruch
    private void executeMove(Move move) {
        Field fromField = board.getField(move.fromRow(), move.fromColumn());
        Field toField = board.getField(move.toRow(), move.toColumn());

        //usunięcie zbitego piona
        if (mv.isCaptureMove(move)) {
            int midRow = (move.fromRow() + move.toRow()) / 2;
            int midCol = (move.fromColumn() + move.toColumn()) / 2;
            board.getField(midRow, midCol).takePiece();
        }

        toField.setPiece(fromField.takePiece());
    }

    //Metoda zmiany tur
    private void switchTurn() {
        if (this.currentTurn == PieceColor.BLACK) {
            currentTurn = PieceColor.WHITE;
        } else {
            currentTurn = PieceColor.BLACK;
        }
    }

    //Zwraca planszę
    public Board getBoard() {
        return board;
    }

    //Zwraca kto ma aktualnie turę
    public PieceColor getCurrentTurn() {
        return currentTurn;
    }
}
