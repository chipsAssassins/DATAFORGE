
package estructuraPrincipal;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Createcsv {

    private static final Path CARPETA =
            Paths.get("Csv_storage");

    public static Path crearCSV(String nombreArchivo,
                                List<String> encabezados) throws IOException {

        // Validar nombre
        if (nombreArchivo == null || nombreArchivo.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }

        nombreArchivo = nombreArchivo.trim();

        // Evitar que se introduzcan rutas externas
        if (!Paths.get(nombreArchivo).getFileName().toString()
                .equals(nombreArchivo)) {
            throw new IllegalArgumentException("Nombre de archivo no válido.");
        }

        // Agregar extensión si no existe
        if (!nombreArchivo.toLowerCase().endsWith(".csv")) {
            nombreArchivo += ".csv";
        }

        // Validar encabezados
        if (encabezados == null || encabezados.isEmpty()) {
            throw new IllegalArgumentException(
                    "El CSV necesita al menos una columna.");
        }

        for (String encabezado : encabezados) {
            if (encabezado == null || encabezado.isBlank()) {
                throw new IllegalArgumentException(
                        "Los encabezados no pueden estar vacíos.");
            }
        }

        // Crear carpeta si no existe
        Files.createDirectories(CARPETA);

        // Construir ruta del archivo
        Path archivo = CARPETA.resolve(nombreArchivo);

        // Evitar sobrescribir archivos existentes
        if (Files.exists(archivo)) {
            throw new IOException("Ya existe un archivo con ese nombre.");
        }

        // Crear contenido inicial
        List<String[]> contenido = new ArrayList<>();
        contenido.add(encabezados.toArray(new String[0]));

        // Escribir CSV utilizando CsvIO
        CsvIO.escribir(archivo, contenido);

        return archivo;
    }
}
