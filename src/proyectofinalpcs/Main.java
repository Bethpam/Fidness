package proyectofinalpcs;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        //Crea los gestores del sistema
        GestorUsuarios gestorUsuarios = new GestorUsuarios();
        GestorEjercicios gestorEjercicios = new GestorEjercicios();
        try {
            //Recupera los ejercicios desde el servidor
            gestorEjercicios.cargarEjerciciosDesdeServidor();
            System.out.println(
                    "Catálogo cargado correctamente desde Derby"
            );
        } catch (IOException | ClassNotFoundException e) {
            //Evita abrir la aplicación si no se pudo cargar el catálogo
            System.out.println(
                    "No se pudo cargar el catálogo: " + e.getMessage()
            );
            return;
        }
        // Abre la ventana de inicio de sesión
        java.awt.EventQueue.invokeLater(() -> {
            new VentanaInicioSesion(
                    gestorUsuarios,
                    gestorEjercicios
            ).setVisible(true);

        });
    }
}