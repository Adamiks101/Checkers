package org.example.object;

//Klasa pojedynczego pola na planszy
public class Field {
    /**wiersz pola */
    private final int row;
    /**kolumna pola */
    private final int column;
    /**pion znajdujący się na tym polu */
    private Piece piece;

    /**
     * konstruktor dla pola z pionem
     * @param r wiersz pola
     * @param col kolumna pola
     * @param p pion znajdujący się na polu
     */
    public Field(final int r, final int col, final Piece p) {
        this.row = r;
        this.column = col;
        this.piece = p;
    }
    /**
     * konstruktor dla pola bez piona
     * @param r wiersz pola
     * @param col kolumna pola
     */
    public Field(final int r, final int col) {
        this(r, col, null);
    }

    /**
     * getter kolumny
     * @return kolumna pola
     */
    public int getColumn() {
        return column;
    }

    /**
     * getter rzędu
     * @return rząd pola
     */
    public int getRow() {
        return row;
    }

    /**
     * getter piona na tym polu
     * @return obiekt {@link org.example.object.Piece} na tym polu; null jeśli pole jest puste
     */
    public Piece getPiece() {
        return piece;
    }

    /**
     * sprawdza, czy pole jest puste (czy nie stoi na nim żaden pion)
     * @return czy pole jest puste (true lub false)
     */
    public boolean isEmpty() {
        return this.piece == null;
    }

    /**
     * setter piona na tym polu
     * @param p pion, który ma być ustawiony
     */
    public void setPiece(final Piece p) {
        this.piece = p;
    }

    /**
     * usuwa pion z pola
     * @return usunięty pion
     */
    public Piece takePiece() {
        Piece removed = this.piece;
        this.piece = null;
        return removed;
    }

    /**
     * sprawdza, czy pole jest ciemne
     * @return czy pole jest ciemne (true lub false)
     */
    public boolean isDark() {
        return (row + column) % 2 == 0;
    }
}
