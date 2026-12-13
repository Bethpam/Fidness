package proyectofinalpcs;
import java.io.Serializable;

public abstract class Ejercicio implements Serializable {
    //Identificador para la serialización
    private static final long serialVersionUID = 1L;

    //Atributos
    private int idEjercicio;
    private final String nombre;
    private final String descripcion;
    private final String dificultad;

    //Constructor
    public Ejercicio(String nombre, String descripcion, String dificultad) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.dificultad = dificultad;
    }

    //Métodos getters
    public int getIdEjercicio() {
        return idEjercicio;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getDificultad() {
        return dificultad;
    }

    //Guarda el identificador asignado por Derby
    public void setIdEjercicio(int idEjercicio) {
        this.idEjercicio = idEjercicio;
    }

    //Cada clase hija indica su tipo de ejercicio
    public abstract String obtenerTipo();
}