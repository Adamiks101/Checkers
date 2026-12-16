package org.example.client;
import org.example.game.Game;
import org.example.object.PieceColor;
import org.example.object.Board;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;


public abstract class Player {
    /**connection to server */
    private Socket socket;
    /**the game object */
    private final Game game = new Game();
    /**the player's color */
    private PieceColor myColor;
    /**receiving data from the other player */
    private BufferedReader in;
    /**sending data to the other player */
    private PrintWriter out;
    /**the game's board */
    private Board board = new Board();

    protected abstract Socket connect() throws IOException;
    protected abstract PieceColor assignColor();
    protected abstract void playMyTurn();
    protected abstract void waitForOpponentMove() throws IOException;

    /**sets up the game */
    public final void start() {
        try {
            connect();
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);
            myColor = assignColor();
            gameLoop();
        } catch (IOException e) {
            System.out.println("Connection error: " + e.getMessage());
        } finally {
            close();
        }
    }

    private void gameLoop() throws IOException {
        while (true) {
            IO.print(board.toString());
            if (game.getCurrentTurn() == myColor) {
                playMyTurn();
            } else {
                waitForOpponentMove();
            }
        }
    }

    protected final void close() {
        try {
            if (socket != null) {
                socket.close();
            }
        } catch (IOException ignored) {

        }
    }
}
