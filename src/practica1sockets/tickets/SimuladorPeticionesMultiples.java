package practica1sockets.tickets;

import java.io.*;
import java.net.*;
import java.util.concurrent.*;

public class SimuladorPeticionesMultiples {
    public static void main(String[] args) {
        int numPeticiones = 50; // Lanzamos 50 clientes a la vez
        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (int i = 0; i < numPeticiones; i++) {
            executor.execute(() -> {
                try (Socket socket = new Socket("localhost", 8080);
                     BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
                    
                    String ticket = in.readLine();
                    System.out.println("Cliente recibio: " + ticket);
                    
                } catch (IOException e) {
                    System.err.println("Error de conexión: " + e.getMessage());
                }
            });
        }
        executor.shutdown();
    }
}
