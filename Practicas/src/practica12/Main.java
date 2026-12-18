//Información básica de archivo
//Escribe un programa que solicite la ruta de un archivo y muestre:
//- Si es un archivo o directorio
//- Su tamaño en bytes
//- Si tiene permiso de lectura
//- Si tiene permiso de escritura

package practica12;

import java.io.File;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        System.out.print("Ruta del archivo: ");
        File archivo = new File(teclado.nextLine().trim());
        if (!archivo.exists()) {
            System.out.println("La ruta indicada no existe.");
            return;
        }
        System.out.println("Tipo: " + (archivo.isDirectory() ? "Directorio" : "Archivo"));
        System.out.println("Tamaño: " + archivo.length() + " bytes");
        System.out.println("Permiso de lectura: " + (archivo.canRead() ? "Sí" : "No"));
        System.out.println("Permiso de escritura: " + (archivo.canWrite() ? "Sí" : "No"));
    }
}
