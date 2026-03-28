package practica1sockets.comparativa_web_server;
import java.io.*;
import java.net.*;

public class ClienteWeb {
    public static void main(String[] args) {
        // Intenta conectar a Apache (8081) o Nginx (8082)
        try (Socket socket = new Socket("localhost", 8082);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            
            out.println("GET /index.html HTTP/1.1");
            System.out.println("Respuesta del servidor: " + in.readLine());
            
        } catch (IOException e) {
            System.err.println("Error de conexión: " + e.getMessage());
        }
    }
}