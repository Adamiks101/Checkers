package org.example.object;

//Klasa pionów
public class Piece {
    private final PieceColor color;
    //później: typ(zwykły pion, damka)

    //konstruktor
    public Piece(PieceColor color) {
        this.color = color;
    }

    //zwraca kolor piona
    public PieceColor getColor() {
        return color;
    }

    //sprawdza czy podany pion ma inny kolor niż ten
    public boolean isOpponent(Piece piece) {
        return piece!=null && this.color!=piece.getColor();
    }

    //sprawdza, która strona planszy jest przodem dla tego piona
    //(czy nr rzędu ma rosnąć czy maleć)
    public int getForwardDirection() {
        if (this.color == PieceColor.WHITE) {
            return 1;
        }
        return -1;
    }
}
