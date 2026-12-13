package proyectofinalpcs;

// Excepción que se utiliza cuando una rutina no contiene ejercicios
public class RutinaVaciaException extends Exception {

    // Identificador que controla la compatibilidad de la clase al recuperar objetos serializados
    private static final long serialVersionUID = 1L;

    // Constructor que recibe el mensaje de la excepción
    public RutinaVaciaException(String mensaje) {
        super(mensaje);
    }
}