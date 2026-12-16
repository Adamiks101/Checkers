package org.example.client;
import java.io.IOException;
import java.net.Socket;

import org.example.object.PieceColor;

public class ClientPlayer extends Player {
    /**socket do połączenia */
    private final Socket connectedSocket;

    /**
     * konstruktor gracza klienckiego
     * @param s socket uzyskany w {@link org.example.Main}
     */
    public ClientPlayer(final Socket s) {
        this.connectedSocket = s;
    }

    /**
     * połączenie
     * @see org.example.client.Player#connect()
     * @return socket połączenia
     */
    protected Socket connect() {
        return connectedSocket;
    }

    protected final PieceColor assignColor() throws IOException {
        String line = receive();
        if (!line.startsWith("YOU_ARE ")) {
            throw new IOException("Nieznana wiadomość: " + line);
        }
        return PieceColor.valueOf(line.substring(8));
    }

    protected final void playMyTurn() throws IOException {
        while (true) {
            String input = IO.readln("Podaj swój ruch (np. A2-B3): \n").trim();
            send("MOVE " + input);
            String reply = receive();
            if ("OK".equals(reply)) {
                getGame().makeMove(input, getColor());
                return;
            }
            IO.println("Błędny ruch: " + reply);
        }
    }
    /**
     * czeka na ruch przeciwnika
     */
    protected void waitForOpponentMove() throws IOException {
        String line = receive();
        if (!line.startsWith("MOVE ")) {
            throw new IOException("Nieznana wiadomość: " + line);
        }
        getGame().makeMove(line.substring(5), getOpponentColor());
    }
}
