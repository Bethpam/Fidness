
package proyectofinalpcs;

import java.io.IOException;

// Comprueba el registro y el inicio de sesión mediante sockets
public class PruebaUsuariosSocket {

    public static void main(String[] args) {

        ClienteSocket cliente = new ClienteSocket();

        // Crea un usuario de prueba
        Usuario usuario = new Usuario(
                "Elizabeth",
                "prueba.fidness@gmail.com",
                "12345"
        );

        try {

            // Intenta registrar al usuario
            try {

                cliente.registrarUsuario(usuario);

                System.out.println(
                        "Usuario registrado correctamente");

            } catch (IllegalArgumentException e) {

                // Permite continuar si el correo ya estaba registrado
                System.out.println(
                        "Aviso: " + e.getMessage());
            }

            // Intenta iniciar sesión con las credenciales
            Usuario autenticado = cliente.iniciarSesion(
                    "prueba.fidness@gmail.com",
                    "12345"
            );

            System.out.println(
                    "Inicio de sesión correcto");

            System.out.println(
                    "Nombre: " + autenticado.getNombre());

            System.out.println(
                    "Correo: " + autenticado.getCorreo());

            System.out.println(
                    "ID: " + autenticado.getIdUsuario());

        } catch (IOException | ClassNotFoundException
                | CredencialesInvalidasException e) {

            System.out.println(
                    "Error durante la prueba: " + e.getMessage());
        }
    }
}
