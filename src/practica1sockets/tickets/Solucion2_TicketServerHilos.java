package practica1sockets.tickets;

import java.io.*;
import java.net.*;

public class Solucion2_TicketServerHilos {
    private static int contadorTickets = 1;

    // Método sincronizado para evitar condiciones de carrera 
    private static synchronized int generarTicket() {
        return contadorTickets++;
    }

    public static void main(String[] args) {
        try (ServerSocket server = new ServerSocket(8080)) {
            System.out.println("Servidor de Tickets (Hilos) iniciado...");
            while (true) {
                Socket cliente = server.accept();
                // Solución 2: Creamos un hilo por cliente 
                new Thread(() -> atenderCliente(cliente)).start();
            }
        } catch (IOException e) { e.printStackTrace(); }
    }

    private static void atenderCliente(Socket cliente) {
        try (PrintWriter out = new PrintWriter(cliente.getOutputStream(), true)) {
            Thread.sleep(2000); // Simulamos carga para probar concurrencia
            out.println("Tu ticket es: " + generarTicket());
            cliente.close();
        } catch (Exception e) { e.printStackTrace(); }
    }
}
