package org.example.client;
import org.example.game.Game;
import org.example.object.PieceColor;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;


public abstract class Player {
    /**połączenie z serwerem */
    private Socket socket;
    /**obiekt gry */
    private final Game game = new Game();
    /**kolor gracza */
    private PieceColor myColor;
    /**otrzymywanie informacji od drugiego gracza*/
    private BufferedReader in;
    /**wysyłanie informacji drugiemu graczowi */
    private PrintWriter out;

    protected abstract Socket connect() throws IOException;
    protected abstract PieceColor assignColor() throws IOException;
    protected abstract void playMyTurn() throws IOException;
    protected abstract void waitForOpponentMove() throws IOException;

    /**przygotowanie i rozpoczęcie gry */
    public final void start() {
        try {
            socket = connect();
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);
            myColor = assignColor();
            gameLoop();
        } catch (IOException e) {
            System.out.println("Bląd połączenia: " + e.getMessage());
        } finally {
            close();
        }
    }

    private void gameLoop() throws IOException {
        while (true) {
            IO.print(game.getBoard().toString());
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
        } catch (IOException ignored) { }
    }

    /**
     * wysyła wiadomość do drugiego gracza
     * @param message wiadomośc do wysłania
     */
    protected void send(final String message) {
        out.println(message);
    }

    /**
     * otrzymuje wiadomość od drugiego gracza
     * @return string z wiadomością
     * @throws IOException błąd, jeśli przeciwnik się rozłączył
     */
    protected String receive() throws IOException {
        String line = in.readLine();
        if (line == null) {
            throw new IOException("Przeciwnik się rozłączył");
        }
        return line;
    }
    /**
     * getter koloru gracza
     * @return kolor gracza
     */
    protected PieceColor getColor() {
        return this.myColor;
    }
    /**
     * getter koloru przeciwnika
     * @return kolor przeciwnika
     */
    protected PieceColor getOpponentColor() {
        if (this.myColor == PieceColor.BLACK) {
            return PieceColor.WHITE;
        } else {
            return PieceColor.BLACK;
        }
    }

    /**
     * getter gry
     * @return gra
     */
    protected Game getGame() {
        return this.game;
    }
}
