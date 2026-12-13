package proyectofinalpcs;
import java.io.IOException;
import java.util.ArrayList;

public class GestorRutinas {
    private final ClienteSocket cliente;
    public GestorRutinas() {
        this.cliente = new ClienteSocket();
    }

    //Método para crear una rutina en el servidor
    public void crearRutina(int idUsuario, Rutina rutina)
            throws IOException, ClassNotFoundException {
        cliente.crearRutina(idUsuario, rutina);
    }

    //Método para consultar las rutinas de un usuario
    public ArrayList<Rutina> consultarRutinas(int idUsuario)
            throws IOException, ClassNotFoundException {
        return cliente.consultarRutinas(idUsuario);
    }

    //Método para eliminar una rutina
    public boolean eliminarRutina(int idUsuario, int idRutina)
            throws IOException, ClassNotFoundException {
        return cliente.eliminarRutina(idUsuario, idRutina);
    }
}