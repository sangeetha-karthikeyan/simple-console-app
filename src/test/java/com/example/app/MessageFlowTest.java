package com.example.app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MessageFlowTest {

    @Test
    void shouldTransmitMessageBetweenPorts() throws InterruptedException {
        int port = 5050;
        String input = "Ping";

        Thread serverThread = new Thread(() -> {
            MessageServer server = new MessageServer(port);
            server.start();
        });
        serverThread.setDaemon(true);
        serverThread.start();

        Thread.sleep(300);

        MessageClient client = new MessageClient("localhost", port);
        String response = client.sendMessage(input);

        assertEquals("ACK: Ping", response);
    }
}