package proyectofinalpcs;
import java.sql.*;

public class Conexion {
    //Atributos
    private static final String URL = "jdbc:derby://localhost:1527/Fidness";
    private static final String USUARIO = "Elizabeth";
    private static final String CONTRASENA = "12345";

    //Método que establece y devuelve la conexión con Derby
    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(
                URL,
                USUARIO,
                CONTRASENA
        );
    }
}
