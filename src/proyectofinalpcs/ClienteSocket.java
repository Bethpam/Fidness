package proyectofinalpcs;
import java.io.*;
import java.net.Socket;
import java.util.ArrayList;

public class ClienteSocket {

    //Atributos
    private static final String HOST = "localhost";
    private static final int PUERTO = 5000;

    //Envía una solicitud y devuelve la respuesta del servidor
    private Object enviarSolicitud(Object solicitud)
            throws IOException, ClassNotFoundException {
        try (Socket socket = new Socket(HOST, PUERTO);
             ObjectInputStream entrada = new ObjectInputStream(socket.getInputStream());
             ObjectOutputStream salida = new ObjectOutputStream(socket.getOutputStream())) {
            salida.writeObject(solicitud);
            salida.flush();
            return entrada.readObject();
        }
    }

    //Solicita al servidor el catálogo de ejercicios
    public ArrayList<Ejercicio> consultarEjercicios()
            throws IOException, ClassNotFoundException {
        Object respuesta = enviarSolicitud("LISTAR_EJERCICIOS");
        if (respuesta instanceof ArrayList<?>) {
            ArrayList<Ejercicio> ejercicios = new ArrayList<>();
            for (Object elemento : (ArrayList<?>) respuesta) {
                if (elemento instanceof Ejercicio) {
                    ejercicios.add((Ejercicio) elemento);
                } else {
                    throw new IOException(
                            "Se recibió un ejercicio no válido");
                }
            }
            return ejercicios;
        }
        if (respuesta instanceof String) {
            throw new IOException((String) respuesta);
        }
        throw new IOException(
                "El servidor devolvió una respuesta desconocida");
    }

    //Método para envíar los datos de un usuario para registrarlo
    public void registrarUsuario(Usuario usuario)
            throws IOException, ClassNotFoundException {
        Solicitud solicitud = new Solicitud(
                Solicitud.REGISTRAR_USUARIO,
                usuario
        );
        Object respuesta = enviarSolicitud(solicitud);
        if (respuesta instanceof String) {
            String mensaje = (String) respuesta;
            if (mensaje.startsWith("OK:")) {
                return;
            }
            if (mensaje.startsWith("VALIDACION:")) {
                throw new IllegalArgumentException(
                        mensaje.substring("VALIDACION:".length()).trim());
            }
            throw new IOException(mensaje);
        }
        throw new IOException(
                "Respuesta inesperada del servidor");
    }

    //Envía las credenciales para iniciar sesión
    public Usuario iniciarSesion(String correo, String contrasena)
            throws IOException, ClassNotFoundException, CredencialesInvalidasException {
        //Crea un objeto temporal con las credenciales
        Usuario usuario = new Usuario("", correo, contrasena);
        Solicitud solicitud = new Solicitud(
                Solicitud.INICIAR_SESION,
                usuario
        );
        Object respuesta = enviarSolicitud(solicitud);
        //Devuelve el usuario si las credenciales son correctas
        if (respuesta instanceof Usuario) {
            return (Usuario) respuesta;
        }
        if (respuesta instanceof String) {
            String mensaje = (String) respuesta;
            if (mensaje.startsWith("CREDENCIALES_INVALIDAS:")) {
                throw new CredencialesInvalidasException(
                        mensaje.substring(
                                "CREDENCIALES_INVALIDAS:".length()
                        ).trim()
                );
            }
            if (mensaje.startsWith("VALIDACION:")) {
                throw new IllegalArgumentException(
                        mensaje.substring("VALIDACION:".length()).trim());
            }
            throw new IOException(mensaje);
        }
        throw new IOException(
                "Respuesta inesperada del servidor");
    }
    
    //Método para crear una rutina en el servidor
    public void crearRutina(int idUsuario, Rutina rutina)
            throws IOException, ClassNotFoundException {
        //Envía la solicitud al servidor
        Object respuesta = enviarSolicitud(
                new Solicitud(
                        Solicitud.CREAR_RUTINA,
                        idUsuario,
                        rutina
                )
        );
        //Comprueba la respuesta del servidor
        if (respuesta instanceof String) {
            String mensaje = (String) respuesta;
            if (mensaje.startsWith("OK:")) {
                return;
            }
            if (mensaje.startsWith("VALIDACION:")) {
                throw new IllegalArgumentException(
                        mensaje.substring("VALIDACION:".length()).trim()
                );
            }
            throw new IOException(mensaje);
        }
        throw new IOException(
                "El servidor devolvió una respuesta desconocida"
        );
    }

    //Método para consultar las rutinas de un usuario
    public ArrayList<Rutina> consultarRutinas(int idUsuario)
            throws IOException, ClassNotFoundException {
        //Envía la solicitud al servidor
        Object respuesta = enviarSolicitud(
                new Solicitud(
                        Solicitud.CONSULTAR_RUTINAS,
                        idUsuario
                )
        );
        //Comprueba si recibió una lista de rutinas
        if (respuesta instanceof ArrayList<?>) {
            ArrayList<Rutina> rutinas = new ArrayList<>();
            for (Object elemento : (ArrayList<?>) respuesta) {
                if (elemento instanceof Rutina) {
                    rutinas.add((Rutina) elemento);
                } else {
                    throw new IOException("El servidor envió una rutina no válida"
                    );
                }
            }
            return rutinas;
        }
        //Comprueba si el servidor devolvió un mensaje de error
        if (respuesta instanceof String) {
            String mensaje = (String) respuesta;
            if (mensaje.startsWith("VALIDACION:")) {
                throw new IllegalArgumentException(mensaje.substring("VALIDACION:".length()).trim()
                );
            }
            throw new IOException(mensaje);
        }
        throw new IOException("El servidor devolvió una respuesta desconocida"
        );
    }

    //Método para eliminar una rutina del usuario
    public boolean eliminarRutina(int idUsuario, int idRutina)
            throws IOException, ClassNotFoundException {
        //Envía la solicitud al servidor
        Object respuesta = enviarSolicitud(
                new Solicitud(
                        Solicitud.ELIMINAR_RUTINA,
                        idUsuario,
                        idRutina
                )
        );
        //Comprueba si la eliminación fue exitosa
        if (respuesta instanceof Boolean) {
            return (Boolean) respuesta;
        }
        //Comprueba si el servidor devolvió un mensaje de error
        if (respuesta instanceof String) {
            String mensaje = (String) respuesta;
            if (mensaje.startsWith("VALIDACION:")) {
                throw new IllegalArgumentException(mensaje.substring("VALIDACION:".length()).trim()
                );
            }
            throw new IOException(mensaje);
        }
        throw new IOException("El servidor devolvió una respuesta desconocida"
        );
    }
}