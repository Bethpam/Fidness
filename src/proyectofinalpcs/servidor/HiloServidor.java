package proyectofinalpcs.servidor;
import proyectofinalpcs.Ejercicio;
import proyectofinalpcs.EjercicioDAO;
import proyectofinalpcs.Usuario;
import proyectofinalpcs.UsuarioDAO;
import proyectofinalpcs.Solicitud;
import proyectofinalpcs.CredencialesInvalidasException;
import proyectofinalpcs.Rutina;
import proyectofinalpcs.RutinaDAO;
import java.io.*;
import java.net.Socket;
import java.sql.SQLException;
import java.util.ArrayList;

public class HiloServidor implements Runnable {

    //Atributo
    private final Socket cliente;

    //Constructor
    public HiloServidor(Socket cliente) {
        this.cliente = cliente;
    }

    //Método que atiende las solicitudes del cliente en un hilo independiente
    @Override
    public void run() {
        //Abre los flujos de comunicación
        try (Socket conexion = cliente;
             ObjectOutputStream salida = new ObjectOutputStream(conexion.getOutputStream())) {
            //Prepara el flujo de salida antes de recibir información
            salida.flush();
            try (ObjectInputStream entrada = new ObjectInputStream(conexion.getInputStream())) {
                //Recibe la solicitud del cliente
                Object solicitud = entrada.readObject();
                //Atiende la consulta del catálogo
                if ("LISTAR_EJERCICIOS".equals(solicitud)) {
                    consultarEjercicios(salida);
                }
                //Atiende las solicitudes del cliente
                else if (solicitud instanceof Solicitud) {
                    Solicitud peticion = (Solicitud) solicitud;
                    switch (peticion.getTipo()) {
                        case Solicitud.REGISTRAR_USUARIO:
                            registrarUsuario(peticion.getUsuario(), salida);
                            break;
                        case Solicitud.INICIAR_SESION:
                            iniciarSesion(peticion.getUsuario(), salida);
                            break;
                        case Solicitud.CREAR_RUTINA:
                            crearRutina(peticion, salida);
                            break;
                        case Solicitud.CONSULTAR_RUTINAS:
                            consultarRutinas(peticion.getIdUsuario(), salida);
                            break;
                        case Solicitud.ELIMINAR_RUTINA:
                            eliminarRutina(
                                    peticion.getIdUsuario(),
                                    peticion.getIdRutina(),
                                    salida
                            );
                            break;
                        default:
                            salida.writeObject("ERROR: Solicitud no reconocida");
                    }
                } else {
                    //Responde cuando recibe una solicitud no válida
                    salida.writeObject("ERROR: Formato de solicitud incorrecto");
                }
                //Envía la respuesta al cliente
                salida.flush();
            }
        } catch (IOException | ClassNotFoundException e) {
            //Registra los problemas de comunicación
            System.out.println("Error al atender al cliente: " + e.getMessage()
            );
        }
    }

    //Método para consultar los ejercicios almacenados en Derby
    private void consultarEjercicios(ObjectOutputStream salida)
            throws IOException {
        try {
            EjercicioDAO dao = new EjercicioDAO();
            ArrayList<Ejercicio> ejercicios = dao.consultarEjercicios();
            salida.writeObject(ejercicios);
            System.out.println("Catálogo enviado correctamente");
        } catch (SQLException e) {
            salida.writeObject("ERROR: No se pudo consultar el catálogo: "+ e.getMessage()
            );
        }
    }

    //Método para registrar un usuario en la base de datos
    private void registrarUsuario(Usuario usuario, ObjectOutputStream salida)
            throws IOException {
        try {
            UsuarioDAO dao = new UsuarioDAO();
            int id = dao.registrarUsuario(usuario);
            salida.writeObject("OK: Usuario registrado correctamente. ID: " + id
            );
            System.out.println("Usuario registrado: " + usuario.getCorreo()
            );
        } catch (IllegalArgumentException e) {
            salida.writeObject("VALIDACION: " + e.getMessage());
        } catch (SQLException e) {
            salida.writeObject(
                    "ERROR: No se pudo registrar el usuario: "
                    + e.getMessage()
            );
        }
    }

    //Método que comprueba las credenciales de un usuario
    private void iniciarSesion(Usuario usuario, ObjectOutputStream salida)
            throws IOException {
        try {
            UsuarioDAO dao = new UsuarioDAO();
            Usuario usuarioAutenticado = dao.autenticar(
                    usuario.getCorreo(),
                    usuario.getContrasena()
            );
            //Devuelve el usuario encontrado
            salida.writeObject(usuarioAutenticado);
            System.out.println("Inicio de sesión: " + usuarioAutenticado.getCorreo()
            );
        } catch (CredencialesInvalidasException e) {
            salida.writeObject("CREDENCIALES_INVALIDAS: " + e.getMessage()
            );
        } catch (IllegalArgumentException e) {
            salida.writeObject("VALIDACION: " + e.getMessage());
        } catch (SQLException e) {
            salida.writeObject("ERROR: No se pudo iniciar sesión: "+ e.getMessage()
            );
        }
    }

    //Método para guardar una rutina en la base de datos
    private void crearRutina(Solicitud peticion, ObjectOutputStream salida)
            throws IOException {
        try {
            RutinaDAO dao = new RutinaDAO();
            dao.crearRutina(
                    peticion.getIdUsuario(),
                    peticion.getRutina()
            );
            salida.writeObject("OK: Rutina guardada correctamente. ID: "
                    + peticion.getRutina().getIdRutina()
            );
            System.out.println("Rutina guardada: "+ peticion.getRutina().getNombre()
            );
        } catch (IllegalArgumentException e) {
            salida.writeObject("VALIDACION: " + e.getMessage());
        } catch (SQLException e) {
            salida.writeObject("ERROR: No se pudo guardar la rutina: "+ e.getMessage()
            );
        }
    }

    //Método para consultar las rutinas de un usuario
    private void consultarRutinas(int idUsuario, ObjectOutputStream salida)
            throws IOException {
        try {
            RutinaDAO dao = new RutinaDAO();
            ArrayList<Rutina> rutinas = dao.consultarRutinas(idUsuario);
            salida.writeObject(rutinas);
            System.out.println("Rutinas enviadas para el usuario: " + idUsuario
            );
        } catch (IllegalArgumentException e) {
            salida.writeObject("VALIDACION: " + e.getMessage());
        } catch (SQLException e) {
            salida.writeObject("ERROR: No se pudieron consultar las rutinas: "+ e.getMessage()
            );
        }
    }

    //Método para eliminar una rutina de un usuario
    private void eliminarRutina(
            int idUsuario,
            int idRutina,
            ObjectOutputStream salida
    ) throws IOException {
        try {
            RutinaDAO dao = new RutinaDAO();
            boolean eliminada = dao.eliminarRutina(idUsuario, idRutina);
            salida.writeObject(eliminada);
            if (eliminada) {
                System.out.println("Rutina eliminada. ID: " + idRutina
                );
            } else {
                System.out.println("No se encontró la rutina para eliminar. ID: "+ idRutina
                );
            }
        } catch (IllegalArgumentException e) {
            salida.writeObject("VALIDACION: " + e.getMessage());
        } catch (SQLException e) {
            salida.writeObject("ERROR: No se pudo eliminar la rutina: "+ e.getMessage()
            );
        }
    }
}