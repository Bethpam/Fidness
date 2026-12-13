package proyectofinalpcs;
import java.sql.*;

public class UsuarioDAO {

    //Método que registra un usuario y devuelve el identificador asignado por Derby
    public int registrarUsuario(Usuario usuario) throws SQLException {
        //Valida que el usuario tenga información completa
        if (usuario == null
                || usuario.getNombre() == null
                || usuario.getCorreo() == null
                || usuario.getContrasena() == null
                || usuario.getNombre().isBlank()
                || usuario.getCorreo().isBlank()
                || usuario.getContrasena().isBlank()) {
            throw new IllegalArgumentException(
                    "Todos los campos son obligatorios");
        }
        //Consulta si el correo ya está registrado
        String consultaCorreo =
                "SELECT ID_USUARIO FROM ELIZABETH.USUARIOS " + "WHERE UPPER(CORREO) = UPPER(?)";
        //Sentencia para insertar el nuevo usuario
        String insertarUsuario =
                "INSERT INTO ELIZABETH.USUARIOS " + "(NOMBRE, CORREO, CONTRASENA) VALUES (?, ?, ?)";
        try (Connection conexion = Conexion.conectar()) {
            //Comprueba que el correo no esté registrado
            try (PreparedStatement consulta = conexion.prepareStatement(consultaCorreo)) {
                consulta.setString(1, usuario.getCorreo().trim());
                try (ResultSet resultado = consulta.executeQuery()) {
                    if (resultado.next()) {
                        throw new IllegalArgumentException(
                                "Este correo ya está registrado");
                    }
                }
            }
            //Inserta el usuario y solicita el identificador generado
            try (PreparedStatement sentencia = conexion.prepareStatement(
                            insertarUsuario,
                            Statement.RETURN_GENERATED_KEYS)) {
                sentencia.setString(1, usuario.getNombre().trim());
                sentencia.setString(2, usuario.getCorreo().trim());
                sentencia.setString(3, usuario.getContrasena());
                sentencia.executeUpdate();
                //Recupera el identificador asignado por Derby
                try (ResultSet claves = sentencia.getGeneratedKeys()) {
                    if (claves.next()) {
                        int id = claves.getInt(1);
                        //Asigna el identificador al objeto Usuario
                        usuario.setIdUsuario(id);
                        return id;
                    }
                }
            }
        }
        throw new SQLException(
                "No se pudo recuperar el identificador del usuario");
    }

    //Método que comprueba las credenciales y devuelve el usuario autenticado
    public Usuario autenticar(String correo, String contrasena)
            throws SQLException, CredencialesInvalidasException {
        //Valida que se hayan ingresado las credenciales
        if (correo == null || contrasena == null || correo.isBlank() || contrasena.isBlank()) {
            throw new IllegalArgumentException(
                    "Debe ingresar el correo y la contraseña");
        }
        //Busca un usuario que coincida con ambas credenciales
        String sql =
                "SELECT ID_USUARIO, NOMBRE, CORREO "
                + "FROM ELIZABETH.USUARIOS "
                + "WHERE UPPER(CORREO) = UPPER(?) "
                + "AND CONTRASENA = ?";
        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, correo.trim());
            sentencia.setString(2, contrasena);
            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    //Recupera los datos del usuario encontrado
                    Usuario usuario = new Usuario(
                            resultado.getString("NOMBRE"),
                            resultado.getString("CORREO"),
                            ""
                    );
                    usuario.setIdUsuario(
                            resultado.getInt("ID_USUARIO"));
                    return usuario;
                }
            }
        }
        //Informa cuando las credenciales no coinciden
        throw new CredencialesInvalidasException(
                "El correo o la contraseña son incorrectos");
    }
}