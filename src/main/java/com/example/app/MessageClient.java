package com.example.app;

import java.io.*;
import java.net.Socket;

public class MessageClient {
    private final String host;
    private final int port;

    public MessageClient(String host, int port) {
        this.host = host;
        this.port = port;
    }

    public String sendMessage(String message) {
        try (Socket socket = new Socket(host, port);
             BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter writer = new PrintWriter(socket.getOutputStream(), true)) {

            writer.println(message);
            return reader.readLine();
        } catch (IOException e) {
            throw new RuntimeException("Client failed to connect to " + host + ":" + port, e);
        }
    }
}