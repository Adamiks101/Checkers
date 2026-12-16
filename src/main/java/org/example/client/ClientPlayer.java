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

    protected final void playMyTurn() {
        IO.println("play");
    }

    protected final void waitForOpponentMove() {
        IO.println("wait");
    }
}
