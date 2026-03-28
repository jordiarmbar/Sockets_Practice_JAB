package practica1sockets.web_server;

import java.io.*;
import java.net.*;
import java.nio.file.Files;
import java.util.Properties;

public class WebServerApache {
    public static void main(String[] args) {
        Properties config = new Properties();
        try (FileInputStream fis = new FileInputStream("config.properties")) {
            config.load(fis); // Cargamos el fichero de configuración 
        } catch (IOException e) {
            System.err.println("No se encontró config.properties, usando valores por defecto.");
        }

        int puerto = Integer.parseInt(config.getProperty("port", "8081"));
        String pagina = config.getProperty("webroot", "index.html");

        try (ServerSocket server = new ServerSocket(puerto)) {
            System.out.println("Servidor " + config.getProperty("servername") + " en http://localhost:" + puerto);

            while (true) {
                Socket cliente = server.accept();
                // Modelo Apache: Un hilo por conexión 
                new Thread(() -> manejarPeticion(cliente, pagina)).start();
            }
        } catch (IOException e) { e.printStackTrace(); }
    }

    private static void manejarPeticion(Socket cliente, String nombreArchivo) {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
             OutputStream out = cliente.getOutputStream();
             PrintWriter writer = new PrintWriter(out)) {

            String peticion = in.readLine();
            if (peticion == null) return;
            System.out.println("Petición: " + peticion);

            File file = new File(nombreArchivo);
            if (file.exists()) {
                byte[] contenido = Files.readAllBytes(file.toPath());
                writer.println("HTTP/1.1 200 OK");
                writer.println("Content-Type: text/html; charset=UTF-8");
                writer.println("Content-Length: " + contenido.length);
                writer.println();
                writer.flush();
                out.write(contenido);
            } else {
                writer.println("HTTP/1.1 404 Not Found");
                writer.println();
                writer.flush();
            }
        } catch (IOException e) { e.printStackTrace();
        } finally {
            try { cliente.close(); } catch (IOException e) { } // Cierre ordenado
        }
    }
}
