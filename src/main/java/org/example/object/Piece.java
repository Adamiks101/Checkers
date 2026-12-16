package org.example.object;

//Klasa pionów
public class Piece {
    /**kolor piona */
    private final PieceColor color;
    //później: typ(zwykły pion, damka)

    /**
     * konstruktor obiektu piona
     * @param c kolor piona
     */
    public Piece(final PieceColor c) {
        this.color = c;
    }

    /**
     * getter koloru piona
     * @return kolor piona
     */
    public PieceColor getColor() {
        return color;
    }

    /**
     * sprawdza, czy dany pion należy do przeciwnika
     * @param piece sprawdzany pion
     * @return czy pion należy do przeciwnika (true lub false)
     */
    public boolean isOpponent(final Piece piece) {
        return piece != null && this.color != piece.getColor();
    }

    /**
     * sprawdza, która strona planszy jest przodem dla tego piona (czy nr rzędu ma rosnąć czy maleć)
     * @return kierunek, w którym pion ma się poruszać
     */
    public int getForwardDirection() {
        if (this.color == PieceColor.WHITE) {
            return 1;
        }
        return -1;
    }
}
