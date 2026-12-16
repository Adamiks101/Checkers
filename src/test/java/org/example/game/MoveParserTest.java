package org.example.game;

import org.example.object.Move;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MoveParserTest {
    private final MoveParser parser = new MoveParser();

    @Test
    void  shouldParseValidUpperCaseMove(){
        Move move =parser.parse("A3-B4");
        assertEquals(new Move(3,1,4,2),move);
    }

    @Test
    void shouldParseMoveWithLowerCaseLettersAndWhiteSpaces(){
        Move move =parser.parse(" a1-b2     ");
        assertEquals(new Move(1,1,2,2),move);
    }

    @Test
    void shouldThrowExceptionForInvalidMove(){
        assertThrows(IllegalArgumentException.class, () -> parser.parse(null));
        assertThrows(IllegalArgumentException.class, () -> parser.parse(""));
        assertThrows(IllegalArgumentException.class, () -> parser.parse("A3B4"));
        assertThrows(IllegalArgumentException.class, () -> parser.parse("A9-B4"));
        assertThrows(IllegalArgumentException.class, () -> parser.parse("I1-H2"));
        assertThrows(IllegalArgumentException.class, () -> parser.parse("pomidor"));
    }
}