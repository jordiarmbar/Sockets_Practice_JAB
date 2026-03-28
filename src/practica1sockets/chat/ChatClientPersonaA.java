package practica1sockets.chat;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ChatClientPersonaA {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 5000)) {
            System.out.println("Conectado como Persona A. Escribe 'salir' para finalizar.");

            // Hilo para LEER mensajes del servidor constantemente 
            new Thread(() -> {
                try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
                    String msgServidor;
                    while ((msgServidor = in.readLine()) != null) {
                        System.out.println("\n" + msgServidor);
                        System.out.print("Tu: "); // Mantener el prompt visual
                    }
                } catch (IOException e) { System.out.println("Conexión cerrada."); }
            }).start();

            // Hilo principal para ESCRIBIR mensajes 
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            Scanner sc = new Scanner(System.in);
            String msg;
            do {
                System.out.print("Tu: ");
                msg = sc.nextLine();
                out.println("Persona A dice: " + msg); // Identificador 
            } while (!msg.equalsIgnoreCase("salir"));

        } catch (IOException e) { e.printStackTrace(); }
    }
}