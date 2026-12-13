package proyectofinalpcs;
import java.io.IOException;

public class GestorUsuarios {
    //Permite comunicarse con el servidor
    private final ClienteSocket cliente;

    //Constructor
    public GestorUsuarios() {
        cliente = new ClienteSocket();
    }

    //Método para registrar un usuario
    public void registrarUsuario(Usuario usuario)
            throws IOException, ClassNotFoundException {
        //Comprueba que el usuario no esté vacío
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario se encuentra vacío");
        }
        //Comprueba que los campos sean válidos
        if (usuario.getNombre() == null || usuario.getNombre().isBlank()
                || usuario.getCorreo() == null || usuario.getCorreo().isBlank()
                || usuario.getContrasena() == null || usuario.getContrasena().isBlank()) {
            throw new IllegalArgumentException("Todos los campos son obligatorios");
        }
        //Envía el usuario al servidor para registrarlo en la base de datos
        cliente.registrarUsuario(usuario);
    }
    
    //Método para comprobar las credenciales del usuario
    public Usuario autenticar(String correo, String contrasena)
            throws CredencialesInvalidasException, IOException, ClassNotFoundException {
        //Comprueba que se hayan ingresado las credenciales
        if (correo == null || contrasena == null || correo.isBlank() || contrasena.isBlank()) {
            throw new IllegalArgumentException("Debe ingresar el correo y la contraseña");
        }
        //Envía las credenciales al servidor y devuelve el usuario autenticado
        return cliente.iniciarSesion(correo, contrasena);
    }
}