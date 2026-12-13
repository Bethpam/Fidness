package proyectofinalpcs.servidor;
import java.io.IOException;

public class MainServidor {
    
    public static void main(String[] args) {
        //Crea el servidor
        Servidor servidor = new Servidor();
        try {
            //Inicia la espera de conexiones
            servidor.iniciar();
        } catch (IOException e) {
            System.out.println(
                    "No se pudo iniciar el servidor: "
                    + e.getMessage()
            );
        }
    }
}