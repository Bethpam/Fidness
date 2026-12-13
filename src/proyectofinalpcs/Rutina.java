package proyectofinalpcs;
import java.io.*;
import java.util.ArrayList;
import java.time.LocalDate;

public class Rutina implements Serializable, Exportable {
    //Identificador para la serialización
    private static final long serialVersionUID = 1L;
    
    // Atributos
    private int idRutina;
    private final String nombre;
    private final LocalDate fechaCreacion;
    private final ArrayList<Ejercicio> ejercicios;

    //Constructor para crear una rutina nueva
    public Rutina(String nombre) {
        this(0, nombre, LocalDate.now());
    }

    //Constructor para recuperar una rutina desde Derby
    public Rutina(int idRutina, String nombre, LocalDate fechaCreacion) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe indicar un nombre para la rutina"
            );
        }
        if (fechaCreacion == null) {
            throw new IllegalArgumentException(
                    "La fecha de creación no puede estar vacía"
            );
        }
        this.idRutina = idRutina;
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
        this.ejercicios = new ArrayList<>();
    }

    //Métodos getters
    public int getIdRutina() {
        return idRutina;
    }

    public String getNombre() {
        return nombre;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public ArrayList<Ejercicio> getEjercicios() {
        return new ArrayList<>(ejercicios);
    }

    //Guarda el identificador asignado por Derby
    public void setIdRutina(int idRutina) {
        this.idRutina = idRutina;
    }

    //Método para agregar un ejercicio a la rutina
    public void agregarEjercicio(Ejercicio ejercicio) {
        if (ejercicio == null) {
            throw new IllegalArgumentException(
                    "No se puede agregar un ejercicio vacío"
            );
        }
        ejercicios.add(ejercicio);
    }

    //Método para eliminar un ejercicio de la rutina
    public boolean eliminarEjercicio(String nombreEjercicio) {
        for (int i = 0; i < ejercicios.size(); i++) {
            if (ejercicios.get(i).getNombre().equalsIgnoreCase(nombreEjercicio)) {
                ejercicios.remove(i);
                return true;
            }
        }
        return false;
    }

    //Método para exportar la información de la rutina
    @Override
    public void exportar(String ubicacionArchivo)
            throws IOException, RutinaVaciaException {
        //Comprueba que la rutina tenga ejercicios
        if (ejercicios.isEmpty()) {
            throw new RutinaVaciaException(
                    "No se puede exportar una rutina vacía"
            );
        }
        //Crea el archivo y escribe la información
        try (PrintWriter salida = new PrintWriter(new FileWriter(ubicacionArchivo))) {
            salida.println("RUTINA: " + nombre);
            salida.println("Fecha de creación: " + fechaCreacion);
            salida.println("--------------------------------");
            //Recorre los ejercicios y escribe sus datos
            for (Ejercicio ejercicio : ejercicios) {
                salida.println("Nombre: " + ejercicio.getNombre());
                salida.println("Tipo: " + ejercicio.obtenerTipo());
                salida.println("Descripción: " + ejercicio.getDescripcion());
                salida.println("Dificultad: " + ejercicio.getDificultad());
                salida.println("--------------------------------");
            }
        }
    }
}