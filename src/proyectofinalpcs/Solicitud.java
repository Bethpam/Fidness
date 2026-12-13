package proyectofinalpcs;
import java.io.Serializable;

public class Solicitud implements Serializable {

    //Atributos
    private static final long serialVersionUID = 1L;
    public static final String REGISTRAR_USUARIO = "REGISTRAR_USUARIO";
    public static final String INICIAR_SESION = "INICIAR_SESION";
    public static final String CREAR_RUTINA = "CREAR_RUTINA";
    public static final String CONSULTAR_RUTINAS = "CONSULTAR_RUTINAS";
    public static final String ELIMINAR_RUTINA = "ELIMINAR_RUTINA";
    private final String tipo;
    private final Usuario usuario;
    private final Rutina rutina;
    private final int idUsuario;
    private final int idRutina;

    //Constructor para solicitudes de usuarios
    public Solicitud(String tipo, Usuario usuario) {
        this(tipo, usuario, null, 0, 0);
    }

    //Constructor para crear una rutina
    public Solicitud(String tipo, int idUsuario, Rutina rutina) {
        this(tipo, null, rutina, idUsuario, 0);
    }

    //Constructor para consultar las rutinas de un usuario
    public Solicitud(String tipo, int idUsuario) {
        this(tipo, null, null, idUsuario, 0);
    }

    //Constructor para eliminar una rutina
    public Solicitud(String tipo, int idUsuario, int idRutina) {
        this(tipo, null, null, idUsuario, idRutina);
    }

    //Constructor que inicializa todos los atributos
    private Solicitud(String tipo, Usuario usuario, Rutina rutina,
                      int idUsuario, int idRutina) {
        this.tipo = tipo;
        this.usuario = usuario;
        this.rutina = rutina;
        this.idUsuario = idUsuario;
        this.idRutina = idRutina;
    }

    //Métodos getters
    public String getTipo() {
        return tipo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Rutina getRutina() {
        return rutina;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public int getIdRutina() {
        return idRutina;
    }
}