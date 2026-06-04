/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba2p2;

/**
 *
 * @author User
 */
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Prueba2P2 {

    private static final String ARCHIVO = "tareas.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            mostrarMenu();
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    agregarTarea(sc);
                    break;
                case 2:
                    mostrarTareas();
                    break;
                case 3:
                    completarTarea(sc);
                    break;
                case 4:
                    System.out.println("Saliendo del gestor de tareas...");
                    break;
                default:
                    System.out.println("Opción no válida. Elige 1, 2, 3 o 4.");
                    break;
            }
        } while (opcion != 4);

        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("GESTOR DE TAREAS");
        System.out.println("====================");
        System.out.println("1. Agregar tarea");
        System.out.println("2. Mostrar tareas");
        System.out.println("3. Completar tarea");
        System.out.println("4. Salir");
        System.out.print("Selecciona una opción: ");
        System.out.flush();
    }

    private static void agregarTarea(Scanner sc) {
        System.out.print("Ingresa la nueva tarea: ");
        System.out.flush();
        String tarea = sc.nextLine();

        try {
            File archivo = new File(ARCHIVO);
            FileWriter fw = new FileWriter(archivo, true);
            String linea = "[ ] " + tarea + "\n";
            for (int i = 0; i < linea.length(); i++) {
                fw.write(linea.charAt(i));
            }
            fw.close();
            System.out.println("✓ Tarea agregada: " + tarea);
        } catch (IOException e) {
            System.out.println("Error al guardar la tarea.");
        }
    }

    private static void mostrarTareas() {
        System.out.println("LISTA DE TAREAS");
        System.out.println("====================");

        try {
            String contenido = leerArchivo();
            if (contenido.isEmpty()) {
                System.out.println("No hay tareas registradas.");
                return;
            }

            String[] lineas = contenido.split("\n");
            int numero = 1;
            boolean hayTareas = false;
            for (String linea : lineas) {
                if (!linea.trim().isEmpty()) {
                    System.out.println(numero + ". " + linea.trim());
                    numero++;
                    hayTareas = true;
                }
            }
            if (!hayTareas) {
                System.out.println("No hay tareas registradas.");
            }
        } catch (IOException e) {
            System.out.println("Error al leer las tareas.");
        }
    }

    private static void completarTarea(Scanner sc) {
        System.out.print("Número de tarea a completar: ");
        System.out.flush();
        int num = sc.nextInt();
        sc.nextLine();

        try {
            String contenido = leerArchivo();
            if (contenido.isEmpty()) {
                System.out.println("No hay tareas para completar.");
                return;
            }

            String[] lineas = contenido.split("\n");
            int indice = num - 1;

            if (indice < 0 || indice >= lineas.length || lineas[indice].trim().isEmpty()) {
                System.out.println("Número de tarea no válido.");
                return;
            }

            String linea = lineas[indice].trim();
            String descripcion;

            if (linea.startsWith("[ ] ")) {
                descripcion = linea.substring(4);
                lineas[indice] = "[✓] " + descripcion;
            } else if (linea.startsWith("[✓] ")) {
                descripcion = linea.substring(4);
            } else {
                return;
            }

            StringBuilder nuevo = new StringBuilder();
            for (int i = 0; i < lineas.length; i++) {
                if (i > 0) {
                    nuevo.append("\n");
                }
                nuevo.append(lineas[i]);
            }
            escribirArchivo(nuevo.toString());

            System.out.println("✓ Tarea #" + num + " completada: " + descripcion);
        } catch (IOException e) {
            System.out.println("Error al completar la tarea.");
        }
    }

    private static String leerArchivo() throws IOException {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) {
            return "";
        }

        FileReader fr = new FileReader(archivo);
        StringBuilder sb = new StringBuilder();
        int c;
        while ((c = fr.read()) != -1) {
            sb.append((char) c);
        }
        fr.close();
        return sb.toString();
    }

    private static void escribirArchivo(String contenido) throws IOException {
        File archivo = new File(ARCHIVO);
        FileWriter fw = new FileWriter(archivo);
        for (int i = 0; i < contenido.length(); i++) {
            fw.write(contenido.charAt(i));
        }
        fw.close();
    }
}
