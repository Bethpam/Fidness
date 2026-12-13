package proyectofinalpcs;
import java.sql.*;
import java.util.ArrayList;
import java.time.LocalDate;

public class RutinaDAO {
    
    //Método para crear una rutina y guardar sus ejercicios
    public void crearRutina(int idUsuario, Rutina rutina)
            throws SQLException {
        //Comprueba que el usuario y la rutina sean válidos
        if (idUsuario <= 0) {
            throw new IllegalArgumentException("El identificador del usuario no es válido");
        }
        if (rutina == null) {
            throw new IllegalArgumentException("La rutina se encuentra vacía");
        }
        //Comprueba que los ejercicios tengan identificadores válidos
        for (Ejercicio ejercicio : rutina.getEjercicios()) {
            if (ejercicio == null || ejercicio.getIdEjercicio() <= 0) {
                throw new IllegalArgumentException("La rutina contiene un ejercicio no válido");
            }
        }
        //Consulta para insertar la rutina
        String sqlRutina ="INSERT INTO ELIZABETH.RUTINAS "
                + "(ID_USUARIO, NOMBRE, FECHA_CREACION) "
                + "VALUES (?, ?, ?)";
        //Consulta para relacionar los ejercicios con la rutina
        String sqlEjercicio ="INSERT INTO ELIZABETH.RUTINA_EJERCICIO "
                + "(ID_RUTINA, ID_EJERCICIO, ORDEN) "
                + "VALUES (?, ?, ?)";
        //Abre la conexión y comienza la transacción
        try (Connection conexion = Conexion.conectar()) {
            conexion.setAutoCommit(false);
            try {
                int idRutina;
                // Inserta la rutina y recupera su identificador
                try (PreparedStatement sentencia = conexion.prepareStatement(
                            sqlRutina, Statement.RETURN_GENERATED_KEYS)) {
                    sentencia.setInt(1, idUsuario);
                    sentencia.setString(2, rutina.getNombre());
                    sentencia.setDate(3, Date.valueOf(rutina.getFechaCreacion())
                    );
                    sentencia.executeUpdate();
                    try (ResultSet claves = sentencia.getGeneratedKeys()) {
                        if (!claves.next()) {
                            throw new SQLException(
                                    "No se pudo obtener el ID de la rutina");
                        }
                        idRutina = claves.getInt(1);
                    }
                }
                //Inserta los ejercicios relacionados con la rutina
                try (PreparedStatement sentenciaEjercicio = conexion.prepareStatement(sqlEjercicio)) {
                    int orden = 1;
                    for (Ejercicio ejercicio : rutina.getEjercicios()) {
                        sentenciaEjercicio.setInt(1, idRutina);
                        sentenciaEjercicio.setInt(2, ejercicio.getIdEjercicio());
                        sentenciaEjercicio.setInt(3, orden);
                        sentenciaEjercicio.executeUpdate();
                        orden++;
                    }
                }
                //Confirma todos los cambios
                conexion.commit();
                //Asigna el identificador generado al objeto
                rutina.setIdRutina(idRutina);
            } catch (SQLException | RuntimeException e) {
                //Deshace los cambios si ocurre algún error
                conexion.rollback();
                throw e;
            }
        }
    }

    //Método para consultar las rutinas de un usuario
    public ArrayList<Rutina> consultarRutinas(int idUsuario)
            throws SQLException {
        if (idUsuario <= 0) {
            throw new IllegalArgumentException("El identificador del usuario no es válido");
        }
        ArrayList<Rutina> rutinas = new ArrayList<>();
        //Consulta las rutinas y sus ejercicios
        String sql ="SELECT r.ID_RUTINA, r.NOMBRE AS NOMBRE_RUTINA, "
                + "r.FECHA_CREACION, "
                + "e.ID_EJERCICIO, e.NOMBRE AS NOMBRE_EJERCICIO, "
                + "e.DESCRIPCION, e.DIFICULTAD, e.TIPO "
                + "FROM ELIZABETH.RUTINAS r "
                + "LEFT JOIN ELIZABETH.RUTINA_EJERCICIO re "
                + "ON r.ID_RUTINA = re.ID_RUTINA "
                + "LEFT JOIN ELIZABETH.EJERCICIOS e "
                + "ON re.ID_EJERCICIO = e.ID_EJERCICIO "
                + "WHERE r.ID_USUARIO = ? "
                + "ORDER BY r.ID_RUTINA, re.ORDEN";
        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idUsuario);
            try (ResultSet resultado = sentencia.executeQuery()) {
                Rutina rutinaActual = null;
                int idRutinaActual = -1;
                //Recorre las rutinas recuperadas
                while (resultado.next()) {
                    int idRutina = resultado.getInt("ID_RUTINA");
                    //Crea cada rutina una sola vez
                    if (rutinaActual == null || idRutina != idRutinaActual) {
                        String nombre = resultado.getString("NOMBRE_RUTINA");
                        LocalDate fecha = resultado.getDate("FECHA_CREACION").toLocalDate();
                        rutinaActual = new Rutina(idRutina, nombre, fecha);
                        rutinas.add(rutinaActual);
                        idRutinaActual = idRutina;
                    }
                    //Comprueba si la rutina tiene ejercicios
                    int idEjercicio = resultado.getInt("ID_EJERCICIO");
                    if (!resultado.wasNull()) {
                        String nombre = resultado.getString("NOMBRE_EJERCICIO");
                        String descripcion = resultado.getString("DESCRIPCION");
                        String dificultad = resultado.getString("DIFICULTAD");
                        String tipo = resultado.getString("TIPO");
                        //Crea el ejercicio según su tipo
                        Ejercicio ejercicio;
                        switch (tipo) {
                            case "Brazo":
                                ejercicio = new EjercicioBrazo(
                                        nombre, descripcion, dificultad);
                                break;
                            case "Espalda":
                                ejercicio = new EjercicioEspalda(
                                        nombre, descripcion, dificultad);
                                break;
                            case "Pierna":
                                ejercicio = new EjercicioPierna(
                                        nombre, descripcion, dificultad);
                                break;
                            default:
                                throw new SQLException(
                                        "Tipo de ejercicio desconocido: "
                                        + tipo);
                        }
                        //Recupera el identificador del ejercicio
                        ejercicio.setIdEjercicio(idEjercicio);
                        //Agrega el ejercicio a su rutina
                        rutinaActual.agregarEjercicio(ejercicio);
                    }
                }
            }
        }
        return rutinas;
    }

    //Método para eliminar una rutina de un usuario
    public boolean eliminarRutina(int idUsuario, int idRutina)
            throws SQLException {
        if (idUsuario <= 0 || idRutina <= 0) {
            throw new IllegalArgumentException("Los identificadores no son válidos");
        }
        //Solo elimina la rutina si pertenece al usuario indicado
        String sql ="DELETE FROM ELIZABETH.RUTINAS "
                + "WHERE ID_RUTINA = ? AND ID_USUARIO = ?";
        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idRutina);
            sentencia.setInt(2, idUsuario);
            int filasEliminadas = sentencia.executeUpdate();
            // Devuelve true si encontró y eliminó la rutina
            return filasEliminadas > 0;
        }
    }
}