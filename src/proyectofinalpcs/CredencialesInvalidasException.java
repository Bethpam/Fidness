package proyectofinalpcs;

// Excepción que se utiliza cuando las credenciales no son correctas
public class CredencialesInvalidasException extends Exception {

    private static final long serialVersionUID = 1L;

    // Constructor 
    // Recibe el mensaje de la excepción
    public CredencialesInvalidasException(String mensaje) {
        super(mensaje);
    }
}