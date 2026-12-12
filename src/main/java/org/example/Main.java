package org.example;

import org.example.object.Board;

public class Main {
    static void main() {
        //TODO Wszystko
        Board board = new Board();
        board.setBoard();
        IO.println(board.toString());
    }
}
