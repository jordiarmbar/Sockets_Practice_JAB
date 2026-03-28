package practica1sockets.chat;

import java.io.*;
import java.net.*;
import java.util.*;

public class ChatServer {
    // Lista para guardar a todos los clientes conectados
    private static Set<PrintWriter> clientes = Collections.synchronizedSet(new HashSet<>());

    public static void main(String[] args) {
        int puerto = 5000;
        try (ServerSocket serverSocket = new ServerSocket(puerto)) {
            System.out.println("Servidor de chat multicliente en puerto " + puerto);

            while (true) {
                Socket socket = serverSocket.accept(); // Acepta nueva conexión 
                new Thread(new ManejadorCliente(socket)).start(); // Crea un hilo por cliente 
            }
        } catch (IOException e) { e.printStackTrace(); }
    }

    private static class ManejadorCliente implements Runnable {
        private Socket socket;
        private PrintWriter out;

        public ManejadorCliente(Socket socket) { this.socket = socket; }

        public void run() {
            try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
                out = new PrintWriter(socket.getOutputStream(), true);
                clientes.add(out); // Añadir a la lista compartida 

                String msg;
                while ((msg = in.readLine()) != null) {
                    if (msg.equalsIgnoreCase("salir")) break; // Cierre ordenado 
                    System.out.println("Mensaje recibido: " + msg);
                    
                    // Reenviar el mensaje a TODOS los clientes conectados 
                    synchronized (clientes) {
                        for (PrintWriter cliente : clientes) {
                            cliente.println(msg);
                        }
                    }
                }
            } catch (IOException e) { e.printStackTrace(); 
            } finally {
                if (out != null) clientes.remove(out); // Limpieza al desconectar 
                try { socket.close(); } catch (IOException e) {}
            }
        }
    }
}