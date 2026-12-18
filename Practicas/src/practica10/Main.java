//Escribe un método que reciba por parámetro dos rutas correspondientes a un archivo de origen y
// a otro de destino y que copie el archivo de origen al de destino.
// La ruta de destino puede corresponder a un archivo o a un directorio.
// En el primer caso, el archivo se creará en el directorio especificado manteniendo su nombre.
// En el segundo, se tomará como nombre del archivo copia el que especifique su ruta.
// Además, el método recibirá un tercer parámetro que actuará de bandera,
//  para el caso en que el archivo especificado como destino exista previamente.
//  Si la bandera es cierta, el archivo existente se sobreescribirá con la copia.
//  En caso contrario, la operación de copia terminará.
//  El método generará una excepción si la bandera de reemplazo vale false y el archivo de destino existe.

package practica10;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        System.out.print("Ruta del archivo de origen: ");
        String origen = teclado.nextLine();
        System.out.print("Ruta de destino (archivo o directorio): ");
        String destino = teclado.nextLine();
        System.out.print("¿Reemplazar si el destino existe? (s/n): ");
        boolean reemplazar = teclado.nextLine().trim().equalsIgnoreCase("s");
        try {
            copiarArchivo(origen, destino, reemplazar);
            System.out.println("Archivo copiado correctamente.");
        } catch (FileAlreadyExistsException e) {
            System.out.println("El archivo de destino ya existe: " + e.getMessage());
        } catch (NoSuchFileException e) {
            System.out.println("El archivo de origen no existe: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error al copiar: " + e.getMessage());
        }
    }

    public static void copiarArchivo(String origen, String destino, boolean reemplazar) throws IOException {

        Path rutaOrigen = Paths.get(origen);
        Path rutaDestino = Paths.get(destino);
        if (!Files.isRegularFile(rutaOrigen)) {
            throw new NoSuchFileException(origen);
        }
        if (Files.isDirectory(rutaDestino)) {
            rutaDestino = rutaDestino.resolve(rutaOrigen.getFileName());
        }
        if (Files.exists(rutaDestino) && !reemplazar) {
            throw new FileAlreadyExistsException(rutaDestino.toString());
        }
        Files.copy(rutaOrigen, rutaDestino, StandardCopyOption.REPLACE_EXISTING);
    }

}
