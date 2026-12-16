package org.example.client;
import java.net.Socket;
import java.io.IOException;
import java.net.ServerSocket;

import org.example.object.PieceColor;

public class ServerPlayer extends Player {
    /**port, po którym klient ma się połączyć */
    private final int port;
    /**kolor gracza */
    private final PieceColor color;

    /**
     * konstruktor gracza serwerowego
     * @param p port, po którym klient ma się połączyć
     * @param c kolor gracza, wybrany w {@link org.example.Main}
     */
    public ServerPlayer(final int p, final PieceColor c) {
        this.port = p;
        this.color = c;
    }

    protected final Socket connect() throws IOException {
        try (ServerSocket server = new ServerSocket(port)) {
            IO.println("Waiting for opponent on port " + port + "...");
            return server.accept();
        }
    }

    protected final PieceColor assignColor() throws IOException {
        //wysłanie do gracze klienckiego jego koloru
        send("YOU_ARE " + (color == PieceColor.WHITE ? "BLACK" : "WHITE"));
        return this.color;
    }

    protected final void playMyTurn() {
        while (true) {
            String input = IO.readln("Podaj swój ruch (np. A2-B3): \n").trim();
            try {
                getGame().makeMove(input, getColor());
                send("MOVE " + input);
                return;
            } catch (IllegalArgumentException e) {
                IO.println("Błędny ruch: " + e.getMessage());
            }
        }
    }

    protected final void waitForOpponentMove() throws IOException {
        while (true) {
            String line = receive();
            if (!line.startsWith("MOVE ")) {
                throw new IOException("Nieznana wiadomość: " + line);
            }
            try {
                getGame().makeMove(line.substring(5), getOpponentColor());
                send("OK");
                return;
            } catch (IllegalArgumentException | IllegalStateException e) {
                send("INVALID " + e.getMessage());
            }
        }
    }
}
