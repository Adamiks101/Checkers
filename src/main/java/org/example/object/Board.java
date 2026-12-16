package org.example.object;

import java.util.ArrayList;
import java.util.List;

public class Board {
    /**Lista pól na planszy */
    private final List<Field> fields = new ArrayList<>();

    /**Konstruktor obiektu planszy */
    public Board() {
        for (int i = 1; i <= 8; i++) {
            for (int j = 1; j <= 8; j++) {
                fields.add(new Field(i, j));
            }
        }
        setBoard();
    }

    /**Reset planszy */
    public void setBoard() {
        for (Field field : fields) {
            field.takePiece();
            if (field.isDark()) {
                if (field.getRow() >= 6) {
                    field.setPiece(new Piece(PieceColor.BLACK));
                } else if (field.getRow() <= 3) {
                    field.setPiece(new Piece(PieceColor.WHITE));
                }
            }
        }
    }

    /**
     * Zwraca pole na danej pozycji
     * @param row wiersz pola
     * @param column kolumna pola
     * @return pole na danej pozycji
     */
    public Field getField(final int row, final int column) {
        for (Field field : fields) {
            if (field.getRow() == row && field.getColumn() == column) {
                return field;
            }
        }
        return null;
    }

    /**
     * Zwraca planszę w formie stringa
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("  A B C D E F G H\n");
        Field field;
        Piece piece;
        for (int row = 8; row >= 1; row--) {
            sb.append(row).append(" ");
            for (int column = 1; column <= 8; column++) {
                field = getField(row, column);
                piece = field.getPiece();
                if (piece == null) {
                    sb.append(field.isDark() ? ". " : "  ");
                } else if (piece.getColor() == PieceColor.BLACK) {
                    sb.append("C ");
                } else {
                    sb.append("B ");
                }
            }
            sb.append(row).append("\n");
        }
        sb.append("  A B C D E F G H\n");
        return sb.toString();
    }
}
