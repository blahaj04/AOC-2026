package Day_1;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class MainPart1 {

    public static ArrayList<Integer> listaIds = new ArrayList<>();
    public static ArrayList<Integer[]> listaUnicaConConteo = new ArrayList<>();

    public static void main(String[] args) {

        leerFichero();

        // System.out.println(listaIds);

        guardarTop3IdsMasComunes();
    }

    private static void guardarTop3IdsMasComunes() {
        listaIds.sort((a,b) -> a.compareTo(b));
        System.out.println(listaIds);

        //continuar recorriendo la lista, crear 3 variables que guarden el top 3 y que al terminar el conteo de un id compare entre los 3
    }

    private static void leerFichero() {
        try (Scanner scanner = new Scanner(new java.io.File("AOC-2026\\AoC2026\\assets\\IdList.txt"))) {
            while (scanner.hasNextLine()) {
                String linea = scanner.nextLine();
                listaIds.add(Integer.parseInt(linea));
            }
        } catch (FileNotFoundException e) {
            System.out.println("hermana no hay fichero (tripstesa)");
        }

    }

}
