package proyectofinalpcs;

// Clase hija que hereda de clase Ejercicio
public class EjercicioPierna extends Ejercicio {
    
    // Constructor
    public EjercicioPierna(String nombre, String descripcion, String dificultad) {
        super(nombre, descripcion, dificultad);
    }

    // Indicar el tipo de ejercicio
    @Override
    public String obtenerTipo() {
        return "Pierna";
    }
}