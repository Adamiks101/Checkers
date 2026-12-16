package org.example.client;
import java.io.IOException;
import java.net.Socket;

import org.example.object.PieceColor;

public class ClientPlayer extends Player {
    /**socket */
    private final Socket socket;

    /**
     * constructor of the client player
     * @param s socket gotten in {@link org.example.Main}
     */
    public ClientPlayer(final Socket s) {
        this.socket = s;
    }

    protected final Socket connect() throws IOException {
        IO.println("connect here");
        return this.socket;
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
