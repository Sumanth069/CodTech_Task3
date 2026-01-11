package client;

import java.io.*;
import java.net.*;

public class ChatClient {

    private static final String SERVER_ADDRESS = "localhost";
    private static final int SERVER_PORT = 5000;

    public static void main(String[] args) {
        try {
            Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT);

            BufferedReader serverInput =
                    new BufferedReader(new InputStreamReader(socket.getInputStream()));
            BufferedReader userInput =
                    new BufferedReader(new InputStreamReader(System.in));

            PrintWriter serverOutput =
                    new PrintWriter(socket.getOutputStream(), true);

            new Thread(() -> {
                try {
                    String message;
                    while ((message = serverInput.readLine()) != null) {
                        System.out.println(message);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }).start();

            String userMessage;
            while ((userMessage = userInput.readLine()) != null) {
                serverOutput.println(userMessage);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

