\# 🚀 Práctica 1: Sockets y Servidores Web (SPP)



Este proyecto contiene la implementación de diversos servicios de red utilizando Sockets TCP en Java, explorando conceptos de concurrencia, seguridad de hilos y arquitecturas de servidores web.



\## 📁 Contenido del Proyecto



El código está organizado en el paquete `practica1sockets` con las siguientes secciones:



\### 1. Chat Multihilo (`/chat`)

\- Servidor capaz de gestionar múltiples clientes simultáneos.

\- Comunicación bidireccional entre usuarios.



\### 2. Gestión de Tickets (`/tickets`)

\- Comparativa de modelos de servidor: \*\*Iterativo\*\*, \*\*Hilos\*\* y \*\*Thread Pool\*\*.

\- Implementación de seguridad de hilos (Thread-Safety) usando:

&#x20; - `synchronized`: Bloqueo de sección crítica.

&#x20; - `AtomicInteger`: Operaciones atómicas de alto rendimiento.



\### 3. Comparativa Apache vs Nginx (`/comparativa\_web\_server`)

\- \*\*Simulador Apache\*\*: Modelo bloqueante basado en "un hilo por conexión".

\- \*\*Simulador Nginx\*\*: Modelo no bloqueante orientado a eventos usando `Selector` (Java NIO).

\- \*\*Cliente Comparativo\*\*: Herramienta para demostrar cómo Apache bloquea recursos mientras Nginx los mantiene libres.



\### 4. Servidor Web Funcional (`/web\_server`)

\- Servidor capaz de servir archivos HTML reales.

\- Configuración externa mediante el archivo `config.properties`.

\- Implementación de cabeceras de protocolo \*\*HTTP/1.1\*\*.



\## 🛠️ Configuración y Ejecución



1\. \*\*Configuración\*\*: Edita `config.properties` para definir el puerto y el archivo raíz (`index.html`).

2\. \*\*Servidor\*\*: Ejecuta `WebServerApache.java` para levantar el servicio.

3\. \*\*Acceso\*\*: Abre tu navegador en `http://localhost:8081` (o el puerto configurado).



\---

\*\*Autor:\*\* Jordi Armengol  

\*\*Asignatura:\*\* Programación de Servicios y Procesos

