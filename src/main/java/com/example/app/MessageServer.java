package com.example.app;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class MessageServer {
    private final int port;

    public MessageServer(int port) {
        this.port = port;
    }

    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            Socket socket = serverSocket.accept();

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                 PrintWriter writer = new PrintWriter(socket.getOutputStream(), true)) {

                String incoming = reader.readLine();
                String reply = "ACK: " + incoming;
                writer.println(reply);
            }

            socket.close();
        } catch (IOException e) {
            throw new RuntimeException("Server error on port " + port, e);
        }
    }
}