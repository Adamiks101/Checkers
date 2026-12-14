package org.example.object;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private final List<Field> fields = new ArrayList<>();

    public Board() {
        Field field;
        for (int i = 1; i <= 8; i++) {
            for (int j = 1; j <= 8; j++) {
                fields.add(new Field(i, j));
            }
        }
    }

    //reset planszy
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

    //zwraca obiekt pola na podstawie rzędu i kolumny
    public Field getField(int row, int column) {
        for (Field field : fields) {
            if (field.getRow() == row && field.getColumn() == column) {
                return field;
            }
        }
        return null;
    }

    //wyświetlenie graficzne aktualnego stanu planszy (debug)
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
                    sb.append("B ");
                } else {
                    sb.append("W ");
                }
            }
            sb.append(row).append("\n");
        }
        sb.append("  A B C D E F G H\n");
        return sb.toString();
    }
}
