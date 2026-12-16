package org.example;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

import org.example.client.ClientPlayer;
import org.example.client.ServerPlayer;

public final class Main {
    private Main() { }
    static void main() {
        String mode = "";
        while (!"SERWER".equals(mode) && !"KLIENT".equals(mode)) {
            mode = IO.readln("Wybierz SERWER albo KLIENT\n");
        }
        if ("SERWER".equals(mode)) {
            ServerPlayer player = new ServerPlayer(12345);
            player.start();
        } else {
            Socket socket = null;

            while (socket == null) {
                System.out.println("Wpisz adres serwera albo 'q', żeby wyjść z programu.\n");
                String host = IO.readln();

                if ("q".equals(host)) {
                    return;
                }

                Socket attempt = new Socket();
                try {
                    attempt.connect(new InetSocketAddress(host, 5000), 5000);
                    socket = attempt;
                } catch (IOException e) {
                    System.out.println("Could not connect to " + host + ": " + e.getMessage());
                    try {
                        attempt.close();
                    } catch (IOException ignored) {

                    }
                }
            }

            ClientPlayer player = new ClientPlayer(socket);
            player.start();
        }
    }
}
