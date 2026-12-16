package org.example;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

import org.example.object.PieceColor;
import org.example.client.ClientPlayer;
import org.example.client.ServerPlayer;

public final class Main {
    private Main() { }
    static void main() {
        String mode = "";
        while (!"serwer".equalsIgnoreCase(mode) && !"klient".equalsIgnoreCase(mode)) {
            mode = IO.readln("Wybierz Serwer albo Klient\n");
        }
        if ("serwer".equalsIgnoreCase(mode)) {
            PieceColor color = null;
            while (color == null) {
                String colorSelect = IO.readln("Wybierz kolor: b - biały; c - czarny; q - wyjdź z programu\n");
                if ("q".equals(colorSelect)) {
                    return;
                } else if ("b".equals(colorSelect)) {
                    color = PieceColor.WHITE;
                } else if ("c".equals(colorSelect)) {
                    color = PieceColor.BLACK;
                }
            }
            ServerPlayer player = new ServerPlayer(54321, color);
            player.start();
        } else {
            Socket socket = null;

            while (socket == null) {
                String host = IO.readln("Wpisz adres serwera albo 'q', żeby wyjść z programu.\n");

                if ("q".equals(host)) {
                    return;
                }

                Socket attempt = new Socket();
                try {
                    attempt.connect(new InetSocketAddress(host, 54321), 54321);
                    socket = attempt;
                } catch (IOException e) {
                    IO.println("Nie udało się połączyć do " + host + ": " + e.getMessage());
                    try {
                        attempt.close();
                    } catch (IOException ignored) { }
                }
            }

            ClientPlayer player = new ClientPlayer(socket);
            player.start();
        }
    }
}
