package practica1sockets.tickets;
import java.io.*;
import java.net.*;

public class ClienteTicketB {
    public static void main(String[] args) {
        try (Socket s = new Socket("localhost", 8080);
             BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()))) {
            
            System.out.println("Soy Cliente B. " + in.readLine());
            
        } catch (IOException e) { e.printStackTrace(); }
    }
}