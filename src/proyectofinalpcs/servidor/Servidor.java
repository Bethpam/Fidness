package proyectofinalpcs.servidor;
import java.io.IOException;
import java.net.*;

public class Servidor {
    //Atributos
    private static final int PUERTO = 5000;
    private ServerSocket servidorSocket;
    private volatile boolean ejecutando = false;

    //Método que inicia el servidor
    public synchronized void iniciar() throws IOException {
        //Evita iniciar el servidor más de una vez
        if (ejecutando) {
            return;
        }
        //Abre el puerto para recibir conexiones
        servidorSocket = new ServerSocket(PUERTO);
        ejecutando = true;
        //Inicia la espera de clientes en otro hilo
        Thread hiloAceptador = new Thread(this::esperarClientes);
        hiloAceptador.start();
        System.out.println(
                "Servidor iniciado en el puerto " + PUERTO
        );
    }

    //Método que espera continuamente las conexiones de los clientes
    private void esperarClientes() {
        while (ejecutando) {
            try {
                //Acepta una nueva conexión
                Socket cliente = servidorSocket.accept();
                System.out.println("Nuevo cliente conectado");
                //Crea un hilo para atender al cliente
                Thread hiloCliente = new Thread(new HiloServidor(cliente));
                hiloCliente.start();
            } catch (SocketException e) {
                //El cierre del servidor interrumpe la espera
                if (ejecutando) {
                    System.out.println(
                            "Error en el servidor: " + e.getMessage()
                    );
                }
            } catch (IOException e) {
                if (ejecutando) {
                    System.out.println(
                            "Error al aceptar conexión: " + e.getMessage()
                    );
                }
            }
        }
    }

    //Método para detener el servidor y cerrar el puerto
    public synchronized void detener() {
        ejecutando = false;
        try {
            if (servidorSocket != null && !servidorSocket.isClosed()) {
                servidorSocket.close();
            }
            servidorSocket = null;
            System.out.println("Servidor detenido");
        } catch (IOException e) {
            System.out.println(
                    "Error al detener el servidor: " + e.getMessage()
            );
        }
    }
}