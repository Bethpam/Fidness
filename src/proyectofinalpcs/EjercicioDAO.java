package proyectofinalpcs;
import java.sql.*;
import java.util.ArrayList;

public class EjercicioDAO {
    //Método para recuperar todos los ejercicios almacenados
    public ArrayList<Ejercicio> consultarEjercicios()
            throws SQLException {
        ArrayList<Ejercicio> ejercicios = new ArrayList<>();
        //Consulta SQL para obtener los datos del catálogo
        String sql = "SELECT ID_EJERCICIO, NOMBRE, DESCRIPCION, "
                   + "DIFICULTAD, TIPO "
                   + "FROM ELIZABETH.EJERCICIOS "
                   + "ORDER BY ID_EJERCICIO";
        //Abre la conexión y ejecuta la consulta
        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {
            //Recorre los registros obtenidos de Derby
            while (resultado.next()) {
                //Recupera los datos de cada ejercicio
                int idEjercicio = resultado.getInt("ID_EJERCICIO");
                String nombre = resultado.getString("NOMBRE");
                String descripcion = resultado.getString("DESCRIPCION");
                String dificultad = resultado.getString("DIFICULTAD");
                String tipo = resultado.getString("TIPO");
                //Crea el objeto según el tipo de ejercicio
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
                                "Tipo de ejercicio desconocido: " + tipo);
                }
                //Asigna el identificador de Derby al objeto
                ejercicio.setIdEjercicio(idEjercicio);
                //Agrega el ejercicio a la lista
                ejercicios.add(ejercicio);
            }
        }
        //Devuelve los ejercicios recuperados
        return ejercicios;
    }
}