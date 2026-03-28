package practica1sockets.comparativa_web_server;

import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.util.Iterator;
import java.util.Set;

public class SimuladorNginx {
    public static void main(String[] args) throws Exception {
        // 1. Abrimos el Selector (El "Event Loop" de Nginx) 
        Selector selector = Selector.open();

        // 2. Configuramos el socket del servidor como NO bloqueante 
        ServerSocketChannel serverChannel = ServerSocketChannel.open();
        serverChannel.bind(new InetSocketAddress(8082));
        serverChannel.configureBlocking(false); 

        // 3. Registramos el socket en el selector para que nos avise de conexiones 
        serverChannel.register(selector, SelectionKey.OP_ACCEPT);

        System.out.println("Nginx Simulator (Event-Driven) iniciado en puerto 8082...");
        System.out.println("Usando un único hilo para vigilar todos los eventos.");

        while (true) {
            // El selector se bloquea hasta que el SO avisa que hay algo listo (epoll/kqueue) 
            selector.select(); 

            Set<SelectionKey> keys = selector.selectedKeys();
            Iterator<SelectionKey> iter = keys.iterator();

            while (iter.hasNext()) {
                SelectionKey key = iter.next();

                if (key.isAcceptable()) {
                    // Aceptamos conexión sin crear un hilo nuevo (diferencia con Apache) 
                    SocketChannel client = serverChannel.accept();
                    client.configureBlocking(false);
                    client.register(selector, SelectionKey.OP_READ);
                    System.out.println("Nuevo evento: Cliente conectado (sin crear hilos)");
                } 
                
                if (key.isReadable()) {
                    // Leemos datos cuando el SO nos avisa que ya están en el buffer 
                    SocketChannel client = (SocketChannel) key.channel();
                    ByteBuffer buffer = ByteBuffer.allocate(256);
                    client.read(buffer);
                    String mensaje = new String(buffer.array()).trim();
                    System.out.println("Evento de lectura: " + mensaje);
                    
                    // Respondemos y cerramos
                    client.write(ByteBuffer.wrap("HTTP/1.1 200 OK\r\n\r\nNginx Response".getBytes()));
                    client.close();
                }
                iter.remove(); // Limpiamos el evento procesado
            }
        }
    }
}