package org.example.object;

//Obiekt reprezentujący ruch piona
public record Move(int fromRow, int fromColumn, int toRow, int toColumn) {

    @Override
    public String toString() {
        char fromColChar = (char) ('A' + fromColumn - 1);
        char toColChar = (char) ('A' + toColumn - 1);
        return "" + fromColChar + fromRow + '-' + toColChar + toRow;
    }
}
