package proyectofinalpcs;
import java.io.Serializable;
import java.util.ArrayList;

public class Usuario implements Serializable {
    
    //Atributos
    private static final long serialVersionUID = 1L;
    private int idUsuario;
    private final String nombre;
    private final String correo;
    private final String contrasena;
    private final ArrayList<Rutina> rutinas;

    //Constructor
    public Usuario(String nombre, String correo, String contrasena) {
        this.nombre = nombre;
        this.correo = correo;
        this.contrasena = contrasena;
        this.rutinas = new ArrayList<>();
    }

    //Métodos getters
    public int getIdUsuario() {
        return idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public ArrayList<Rutina> getRutinas() {
        return rutinas;
    }

    //Método que guarda el identificador asignado por la base de datos
    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
    
    //Método para agrega una rutina a la lista del usuario
    public void agregarRutina(Rutina rutina) {
        rutinas.add(rutina);
    }
}