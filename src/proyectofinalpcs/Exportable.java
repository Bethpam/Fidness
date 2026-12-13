package proyectofinalpcs;

import java.io.IOException; //

//Esta interfaz establece el método que deben implementar las clases que la utilizan
public interface Exportable {
    
    // Método que permite exportar datos, aplicando excepción
    void exportar(String ubicacionArchivo)
            throws IOException, RutinaVaciaException;
}