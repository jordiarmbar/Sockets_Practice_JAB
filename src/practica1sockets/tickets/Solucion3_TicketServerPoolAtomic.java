package practica1sockets.tickets;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.io.*;
import java.net.*;

public class Solucion3_TicketServerPoolAtomic {
    
    // OPCIÓN A: Usando AtomicInteger (Eficiencia a nivel de hardware) 
    private static AtomicInteger contadorAtomico = new AtomicInteger(1);
    
    // OPCIÓN B: Usando un entero normal (Requiere synchronized) 
    private static int contadorNormal = 1;

    public static void main(String[] args) throws IOException {
        int puerto = 8080;
        ServerSocket server = new ServerSocket(puerto);
        
        // Pool de 10 hilos: Controla el "backpressure" para no saturar el sistema 
        ExecutorService pool = Executors.newFixedThreadPool(10);

        System.out.println("Servidor de Tickets (Pool + Seguridad de Hilos) iniciado en puerto " + puerto + "...");
        
        while (true) {
            Socket cliente = server.accept();
            
            pool.execute(() -> {
                try (PrintWriter out = new PrintWriter(cliente.getOutputStream(), true)) {
                    
                    
                    
                    // 1. Demostración con SYNCHRONIZED 
                    // Usamos el objeto de la clase como "lock" para que solo un hilo entre aquí
                    int ticketSync;
                    synchronized(Solucion3_TicketServerPoolAtomic.class) {
                        ticketSync = contadorNormal++; 
                    }
                    
                    // 2. Demostración con ATOMIC (Alternativa moderna) 
                    // El método getAndIncrement() es atómico por sí mismo
                    int ticketAtomic = contadorAtomico.getAndIncrement();

                    // Enviamos la respuesta (puedes comentar una o mostrar ambas)
                    out.println("Ticket (via Synchronized): " + ticketSync);
                    out.println("Ticket (via Atomic): " + ticketAtomic);
                    
                    // Cierre ordenado de la conexión 
                    cliente.close();
                    
                } catch (IOException e) {
                    System.err.println("Error atendiendo al cliente: " + e.getMessage());
                }
            });
        }
    }
}