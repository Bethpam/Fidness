package proyectofinalpcs;

// Excepción que se utiliza cuando un ejercicio no existe
public class EjercicioNoEncontradoException extends Exception {

    // Identificador que controla la compatibilidad de la clase al recuperar objetos serializados
    private static final long serialVersionUID = 1L;

    // Constructor
    // Recibe el mensaje de la excepción
    public EjercicioNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}