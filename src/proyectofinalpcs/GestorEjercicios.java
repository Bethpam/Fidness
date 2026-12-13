package proyectofinalpcs;
import java.io.IOException;
import java.util.ArrayList;

public class GestorEjercicios {
    //Atributo
    private final ArrayList<Ejercicio> catalogoEjercicios;

    //Constructor
    public GestorEjercicios() {
        catalogoEjercicios = new ArrayList<>();
    }

    //Método para recuperar los ejercicios almacenados en Derby mediante el servidor
    public void cargarEjerciciosDesdeServidor()
            throws IOException, ClassNotFoundException {
        //Crea el cliente encargado de solicitar el catálogo
        ClienteSocket cliente = new ClienteSocket();
        //Evita conservar registros anteriores
        catalogoEjercicios.clear();
        //Agrega los ejercicios recibidos del servidor
        catalogoEjercicios.addAll(cliente.consultarEjercicios());
    }

    //Método para agregar un ejercicio al catálogo
    public void agregarEjercicio(Ejercicio ejercicio) {
        //Comprueba que el ejercicio no esté vacío
        if (ejercicio == null) {
            throw new IllegalArgumentException(
                    "El ejercicio se encuentra vacío");
        }
        //Comprueba que tenga un nombre válido
        if (ejercicio.getNombre() == null || ejercicio.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe ingresar un nombre para el ejercicio");
        }
        catalogoEjercicios.add(ejercicio);
    }

    //Devuelve una copia de la lista de ejercicios
    public ArrayList<Ejercicio> consultarEjercicios() {
        return new ArrayList<>(catalogoEjercicios);
    }

    //Filtra los ejercicios según el tipo indicado
    public ArrayList<Ejercicio> filtrarPorTipo(String tipo) {
        if (tipo == null || tipo.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe indicar el tipo de ejercicio");
        }
        ArrayList<Ejercicio> ejerciciosFiltrados = new ArrayList<>();
        for (Ejercicio ejercicio : catalogoEjercicios) {
            if (ejercicio.obtenerTipo().equalsIgnoreCase(tipo.trim())) {
                ejerciciosFiltrados.add(ejercicio);
            }
        }
        return ejerciciosFiltrados;
    }

    //Método para buscar un ejercicio por su nombre
    public Ejercicio buscarPorNombre(String nombre)
            throws EjercicioNoEncontradoException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe ingresar el nombre del ejercicio");
        }
        for (Ejercicio ejercicio : catalogoEjercicios) {
            if (ejercicio.getNombre().equalsIgnoreCase(nombre.trim())) {
                return ejercicio;
            }
        }
        throw new EjercicioNoEncontradoException(
                "No se encontró el ejercicio: " + nombre);
    }
}