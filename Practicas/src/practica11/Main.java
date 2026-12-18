/*
Crea una aplicación que almacene como objetos en un fichero clientes.dat los datos básicos de los clientes como son el nombre completo (String), teléfono (String), dirección (String), nif (String) y moroso (boolean). La aplicación debe contar con los siguientes métodos:
- Uno para introducir en el fichero anterior los datos de los clientes que se pedirán por teclado y se irán añadiendo al fichero.
- Uno para visualizar los datos que contiene el fichero.
- Uno que saque el listado de clientes morosos.

Cada vez que se ejecute el programa, el contenido del fichero se cargará en la aplicación.
*/
package practica11;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final String FICHERO = "clientes.dat";

    public static List<Cliente> cargarClientes() {
        List<Cliente> clientes = new ArrayList<>();
        File fichero = new File(FICHERO);
        if (!fichero.exists()) {
            return clientes;
        }
        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(fichero))) {
            while (true) {
                clientes.add((Cliente) entrada.readObject());
            }
        } catch (EOFException e) {
            return clientes;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al leer el fichero: " + e.getMessage());
        }
        return clientes;
    }

    public static void guardarClientes(List<Cliente> clientes) {
        try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(FICHERO))) {
            for (Cliente cliente : clientes) {
                salida.writeObject(cliente);
            }
        } catch (IOException e) {
            System.out.println("Error al escribir en el fichero: " + e.getMessage());
        }
    }

    public static void introducirClientes(List<Cliente> clientes, Scanner teclado) {
        String continuar;
        do {
            System.out.print("Nombre completo: ");
            String nombre = teclado.nextLine();
            System.out.print("Teléfono: ");
            String telefono = teclado.nextLine();
            System.out.print("Dirección: ");
            String direccion = teclado.nextLine();
            System.out.print("NIF: ");
            String nif = teclado.nextLine();
            System.out.print("¿Es moroso? (s/n): ");
            boolean moroso = teclado.nextLine().trim().equalsIgnoreCase("s");
            clientes.add(new Cliente(nombre, telefono, direccion, nif, moroso));
            guardarClientes(clientes);
            System.out.print("¿Añadir otro cliente? (s/n): ");
            continuar = teclado.nextLine().trim();
        } while (continuar.equalsIgnoreCase("s"));
    }

    public static void visualizarClientes(List<Cliente> clientes) {
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes en el fichero.");
            return;
        }
        for (Cliente cliente : clientes) {
            System.out.println(cliente);
        }
    }

    public static void listarMorosos(List<Cliente> clientes) {
        boolean hayMorosos = false;
        for (Cliente cliente : clientes) {
            if (cliente.isMoroso()) {
                System.out.println(cliente);
                hayMorosos = true;
            }
        }
        if (!hayMorosos) {
            System.out.println("No hay clientes morosos.");
        }
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        List<Cliente> clientes = cargarClientes();
        int opcion;
        do {
            System.out.println();
            System.out.println("1. Introducir clientes");
            System.out.println("2. Visualizar clientes");
            System.out.println("3. Listar clientes morosos");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            try {
                opcion = Integer.parseInt(teclado.nextLine().trim());
            } catch (NumberFormatException e) {
                opcion = -1;
            }
            switch (opcion) {
                case 1:
                    introducirClientes(clientes, teclado);
                    break;
                case 2:
                    visualizarClientes(clientes);
                    break;
                case 3:
                    listarMorosos(clientes);
                    break;
                case 0:
                    System.out.println("Hasta pronto.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }
}
