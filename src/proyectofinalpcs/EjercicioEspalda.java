package proyectofinalpcs;

// Clase hija que hereda de clase Ejercicio
public class EjercicioEspalda extends Ejercicio {

    // Constructor
    public EjercicioEspalda(String nombre, String descripcion, String dificultad) {
        super(nombre, descripcion, dificultad);
    }

    // Indicar el tipo de ejercicio
    @Override
    public String obtenerTipo() {
        return "Espalda";
    }
}