package practica1sockets.tickets;

import java.io.*;
import java.net.*;

public class Solucion1_TicketServerIterativo {
    public static void main(String[] args) {
        int puerto = 8080;
        int contadorTickets = 1;
        try (ServerSocket server = new ServerSocket(puerto)) { // socket, bind, listen 
            System.out.println("Servidor iniciado en puerto " + puerto);
            while (true) {
                try (Socket cliente = server.accept()) { // accept: espera conexión 
                    System.out.println("Cliente conectado. Generando ticket...");
                    // Simulamos que el servidor "lee" algo antes de responder
                    cliente.getInputStream().read(); 
                    
                    PrintWriter out = new PrintWriter(cliente.getOutputStream(), true);
                    out.println("Tu ticket es: " + contadorTickets++); // envia respuesta 
                } // Cierre automático del socket del cliente 
            }
        } catch (IOException e) { e.printStackTrace(); }
    }
}
