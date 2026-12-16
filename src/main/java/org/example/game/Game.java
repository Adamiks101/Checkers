package org.example.game;

import org.example.object.Board;
import org.example.object.PieceColor;
import org.example.object.Move;
import org.example.object.Field;

//Obiekt gry
public class Game {
    /**plansza gry */
    private final Board board;
    /**parser ze stringa do rzeczywistego ruchu */
    private final MoveParser mp;
    /**validator sprawdza, czy dany ruch jest poprawny */
    private final MoveValidator mv;
    /**kolor gracze, który wykonuje aktualnie ruch */
    private PieceColor currentTurn;

    /** konstruktor obiektu Game*/
    public Game() {
        this.board = new Board();
        this.mp = new MoveParser();
        this.mv = new MoveValidator();
        this.currentTurn = PieceColor.WHITE;
    }

    /**
     * Metoda przyjmuje ruch w formie string, sprawdza, czy aktualnie trwa tura gracza i tłumaczy go na obiekt Move.
     * Do usunięcia po wprowadzeniu GUI
     * @param rawMove ruch w formie string
     * @param playerColor kolor gracza wykonującego ruch
     */
    public void makeMove(final String rawMove, final PieceColor playerColor) {
        if (playerColor != currentTurn) {
            throw new IllegalStateException("Teraz jest tura gracza" + currentTurn);
        }
        Move move = mp.parse(rawMove);
        makeMove(move, playerColor);
    }

    /**
     * Metoda przyjmuje gotowy już obiekt Move, sprawdza, czy aktualnie trwa tura gracza i sprawdza poprawność tego ruchu
     * @param move gotowy ruch w formie obiektu {@link org.example.object.Move}
     * @param playerColor kolor gracza wykonującego ruch
     */
    public void makeMove(final Move move, final PieceColor playerColor) {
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
    private void executeMove(final Move move) {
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

    /**
     * getter planszy
     * @return plansza
     */
    public Board getBoard() {
        return board;
    }

    /**getter zwracający kolor gracza, którego runda aktualnie trwa
     * @return zwraca color WHITE albo BLACK
    */
    public PieceColor getCurrentTurn() {
        return currentTurn;
    }
}
