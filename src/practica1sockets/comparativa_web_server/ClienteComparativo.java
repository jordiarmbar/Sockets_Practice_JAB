package practica1sockets.comparativa_web_server;
import java.net.*;

public class ClienteComparativo {
    public static void main(String[] args) {
        try {
            System.out.println("Conectando al servidor y manteniendo la conexión abierta...");
            Socket socket = new Socket("localhost", 8082);
            
            // NO cerramos el socket ni enviamos nada inmediatamente
            // Esto obliga a Apache a mantener un hilo ocupado
            Thread.sleep(10000); 
            
            System.out.println("Cerrando tras 10 segundos de inactividad.");
            socket.close();
        } catch (Exception e) { e.printStackTrace(); }
    }
}