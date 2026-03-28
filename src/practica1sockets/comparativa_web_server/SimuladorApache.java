package practica1sockets.comparativa_web_server;
import java.io.*;
import java.net.*;

public class SimuladorApache {
    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(8081);
        System.out.println("Apache (Multi-Thread) escuchando en el 8081...");
        
        while (true) {
            Socket cliente = server.accept();
            // Apache crea un hilo dedicado que se bloquea esperando I/O
            new Thread(() -> {
                try {
                    System.out.println("Hilo dedicado atendiendo conexión...");
                    PrintWriter out = new PrintWriter(cliente.getOutputStream(), true);
                    out.println("Respuesta desde modelo Apache (Hilo por conexion)");
                    cliente.close();
                } catch (IOException e) { e.printStackTrace(); }
            }).start();
        }
    }
}