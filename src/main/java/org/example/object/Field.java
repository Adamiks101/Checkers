package org.example.object;

//Klasa pojedynczego pola na planszy
public class Field {
    private final int row;
    private final int column;
    private Piece piece;

    //Konstruktor domyślny
    public Field(int row, int column, Piece piece) {
        this.row = row;
        this.column = column;
        this.piece = piece;
    }
    //Konstruktor pustego na start pola
    public Field(int row, int column) {
        this(row, column, null);
    }

    //Zwraca kolumnę
    public int getColumn() {
        return column;
    }

    //Zwraca rząd
    public int getRow() {
        return row;
    }

    //Zwraca pion, który stoi na tym polu
    public Piece getPiece() {
        return piece;
    }

    //Zwraca true, jeśli na tym polu nie stoi żaden pion
    public boolean isEmpty() {
        return this.piece == null;
    }

    //Ustawia piona na polu
    public void setPiece(Piece piece) {
        this.piece = piece;
    }

    //Zabiera z pola pion i go zwraca
    public Piece takePiece() {
        Piece removed = this.piece;
        this.piece = null;
        return removed;
    }

    //Sprawdza, czy pole jest ciemne
    public boolean isDark() {
        return (row + column) % 2 == 0;
    }
}
