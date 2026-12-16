package org.example.client;
import java.net.Socket;
import java.io.IOException;

import org.example.object.PieceColor;

public class ServerPlayer extends Player {
    /**port, po którym klient ma się połączyć */
    private final int port;

    /**
     * konstruktor gracza serwerowego
     * @param p port, po którym klient ma się połączyć
     */
    public ServerPlayer(final int p) {
        this.port = p;
    }

    protected final Socket connect() throws IOException {
        IO.println("connect here");
        return socket;
    }

    protected final PieceColor assignColor() {
        return PieceColor.BLACK;  //temporary
    }

    protected final void playMyTurn() {
        IO.println("play");
    }

    protected final void waitForOpponentMove() {
        IO.println("wait");
    }
}
