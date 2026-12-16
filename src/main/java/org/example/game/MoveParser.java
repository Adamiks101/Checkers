package org.example.game;

import org.example.object.Move;

import java.util.Locale;

//Tłumacz tekstu użytkownika (np. a1-b2) na obiekt Move
public class MoveParser {
    /** patter that moves have to follow to be valid*/
    private static final String PATTERN = "^[A-Ha-h][1-8]-[A-Ha-h][1-8]$";

    /**
     * Parses a given string into a {@link org.example.object.Move} object
     * @param input string to be parsed into a {@link org.example.object.Move} object
     * @return a valid {@link org.example.object.Move} object
     */
    public Move parse(final String input) {
        if (input == null) {
            throw new IllegalArgumentException("Ruch nie może być pusty");
        }
        String normalized = input.trim().toUpperCase(Locale.ROOT);

        if (!normalized.matches(PATTERN)) {
            throw new IllegalArgumentException("Niepoprawny format ruchu. Poprawny format: A1-B2.");
        }
        int fromColumn = normalized.charAt(0) - 'A' + 1;
        int fromRow = normalized.charAt(1) - '0';
        int toColumn = normalized.charAt(3) - 'A' + 1;
        int toRow = normalized.charAt(4) - '0';

        return new Move(fromRow, fromColumn, toRow, toColumn);
    }
}
