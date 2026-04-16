package com.example.app;

public class App {
    public static void main(String[] args) {
        int serverPort = 5000;
        String host = "localhost";

        // Run server in separate thread
        Thread serverThread = new Thread(() -> {
            MessageServer server = new MessageServer(serverPort);
            server.start();
        });
        serverThread.setDaemon(true);
        serverThread.start();

        // Small delay to ensure server starts
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Client sends message to server port
        MessageClient client = new MessageClient(host, serverPort);
        String response = client.sendMessage("Hello from client to server port!");
        System.out.println("Server response: " + response);
    }
}