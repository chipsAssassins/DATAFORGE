import java.io.FileWriter;
import java.io.IOException;

public class examples {


public class CrearCSV {
    public static void main(String[] args) {
        String rutaArchivo = "usuarios.csv";

        try (FileWriter writer = new FileWriter(rutaArchivo)) {
            writer.append("Nombre,Correo,Edad\n");
            writer.append("Ana,ana@ejemplo.com,28\n");
            writer.append("Luis,luis@ejemplo.com,34\n");
            System.out.println("CSV creado correctamente.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
}
