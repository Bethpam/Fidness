package proyectofinalpcs;

// Clase hija que hereda de clase Ejercicio
public class EjercicioBrazo extends Ejercicio {

    //Constructor
    public EjercicioBrazo(String nombre, String descripcion, String dificultad) {
        super(nombre, descripcion, dificultad);
    }

    // Indicar el tipo de ejercicio
    @Override
    public String obtenerTipo() {
        return "Brazo";
    }
}
