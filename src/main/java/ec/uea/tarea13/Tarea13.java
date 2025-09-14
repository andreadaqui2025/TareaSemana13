package ec.uea.tarea13;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Este programa gestiona un catálogo de revistas y permite buscar títulos
 * usando un algoritmo de búsqueda. Todo se ejecuta desde consola.
 */
public class Tarea13 {

    // Usamos un ArrayList porque es flexible para manejar listas dinámicas
    private static ArrayList<String> catalogo = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Cargamos algunas revistas de ejemplo en el catálogo
        inicializarCatalogo();

        int opcion;
        do {
            // Menú sencillo para el usuario
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1. Ver lista completa");
            System.out.println("2. Buscar tipo de revista");
            System.out.println("3. Salir");
            System.out.print("Elija una opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiamos el buffer

            switch (opcion) {
                case 1:
                    mostrarCatalogo();
                    break;
                case 2:
                    System.out.print("Ingresa el título de la revista a buscar: ");
                    String titulo = scanner.nextLine();
                    boolean encontrado = buscarRevistaIterativo(titulo); // usamos la versión iterativa
                    if (encontrado) {
                        System.out.println("Encontrado ✅");
                    } else {
                        System.out.println("No encontrado ❌");
                    }
                    break;
                case 3:
                    System.out.println("Gracias por usar el programa. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida, intenta de nuevo.");
            }

        } while (opcion != 3);

        scanner.close();
    }

    // Método para cargar títulos de ejemplo en el catálogo
    private static void inicializarCatalogo() {
        catalogo.add("National Geographic");
        catalogo.add("Ciencia");
        catalogo.add("Naturaleza");
        catalogo.add("Tiempo");
        catalogo.add("Pasatiempo");
        catalogo.add("Deportes");
        catalogo.add("Ecnomia");
        catalogo.add("Innovacion ");
        catalogo.add("Tecnologia ");
        catalogo.add("Avances Cientificos ");
    }

    // Mostrar el catálogo en consola
    private static void mostrarCatalogo() {
        System.out.println("\n--- CATÁLOGO DE REVISTAS ---");
        for (int i = 0; i < catalogo.size(); i++) {
            System.out.println((i + 1) + ". " + catalogo.get(i));
        }
    }

    // Búsqueda iterativa (recorremos la lista de inicio a fin)
    private static boolean buscarRevistaIterativo(String titulo) {
        for (String revista : catalogo) {
            if (revista.equalsIgnoreCase(titulo)) {
                return true; // si encontramos coincidencia, devolvemos true
            }
        }
        return false; // si terminamos el bucle sin coincidencias, devolvemos false
    }

    // Búsqueda recursiva (opcional, no usada en el menú pero aquí está lista)
    private static boolean buscarRevistaRecursivo(String titulo, int indice) {
        if (indice >= catalogo.size()) {
            return false; // caso base: llegamos al final sin encontrar
        }
        if (catalogo.get(indice).equalsIgnoreCase(titulo)) {
            return true; // caso base: encontramos coincidencia
        }
        return buscarRevistaRecursivo(titulo, indice + 1); // llamada recursiva
    }
}