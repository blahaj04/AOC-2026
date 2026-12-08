package Day_1;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Clase principal para resolver la Parte 1 del Día 1 de AOC 2026.
 * El objetivo es identificar los 3 IDs más comunes en un archivo y multiplicar
 * sus valores.
 */
public class MainPart2 {

    // Lista global para almacenar todos los IDs leídos del archivo
    public static ArrayList<Integer> listaIds = new ArrayList<>();

    // Lista global para almacenar el Top 3 de IDs más comunes como pares [ID,
    // Frecuencia]
    public static ArrayList<int[]> listaTop3 = new ArrayList<>();

    public static void main(String[] args) {
        // 1. Leer los datos del archivo de entrada
        leerFichero();

        // 2. Procesar los datos para encontrar los 3 IDs con más apariciones
        guardarTop3IdsMasComunes();

        // 3. Calcular y mostrar el resultado final (producto de los IDs del Top 3)
        multiplicarTop3();
    }

    /**
     * Calcula el producto de los IDs almacenados en listaTop3.
     */
    private static void multiplicarTop3() {
        long resultado = 1;

        for (int[] id : listaTop3) {
            // Multiplica el ID (índice 0 del array) al acumulador
            resultado = resultado * id[0];
        }
        // Imprime el resultado final en consola
        System.out.println(resultado);
    }

    /**
     * Utiliza un HashMap para contar las frecuencias de cada ID y extrae los 3 más
     * comunes.
     */
    private static void guardarTop3IdsMasComunes() {
        // El mapa guarda la relación: <ID del número, Cantidad de apariciones>
        Map<Integer, Integer> frecuencias = new HashMap<>();

        // Llenamos el mapa recorriendo toda la lista de IDs
        for (Integer id : listaIds) {
            // Si el ID ya existe, suma 1 a su contador; si no, empieza en 0 y suma 1
            frecuencias.put(id, frecuencias.getOrDefault(id, 0) + 1);
        }

        // Convertimos las entradas del mapa en una lista para poder ordenarlas
        List<Map.Entry<Integer, Integer>> listaOrdenada = new ArrayList<>(frecuencias.entrySet());

        // Ordenamos la lista de forma ascendente basándonos en el valor (la
        // frecuencia)
        listaOrdenada.sort((a, b) -> a.getValue().compareTo(b.getValue()));

        // Tomamos los primeros 3 elementos (o menos si hay menos de 3 IDs únicos)
        for (int i = 0; i < Math.min(3, listaOrdenada.size()); i++) {
            Map.Entry<Integer, Integer> entrada = listaOrdenada.get(i);
            System.out.println(entrada.toString());
            // Guardamos el resultado en el formato [ID, Frecuencia]
            listaTop3.add(new int[] { entrada.getKey(), entrada.getValue() });
        }
    }

    /**
     * Lee el archivo de texto y carga cada línea como un entero en la listaIds.
     */
    private static void leerFichero() {
        // Usamos try-with-resources para asegurar que el Scanner se cierre
        // correctamente
        try (Scanner scanner = new Scanner(new java.io.File("AoC2026\\assets\\IdList.txt"))) {
            while (scanner.hasNextLine()) {
                String linea = scanner.nextLine();
                // Convertimos la línea de texto a un entero y la añadimos a la lista
                listaIds.add(Integer.parseInt(linea));
            }
        } catch (FileNotFoundException e) {
            // Mensaje de error en caso de que el archivo no exista en la ruta especificada
            System.out.println("hermana no hay fichero (tripstesa)");
        }
    }
}
