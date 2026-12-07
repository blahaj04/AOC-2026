package Day_1;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class MainPart1 {

    public static ArrayList<Integer> listaIds = new ArrayList<>();
    public static ArrayList<Integer[]> listaTop3 = new ArrayList<>();

    public static void main(String[] args) {

        leerFichero();

        // System.out.println(listaIds);

        guardarTop3IdsMasComunes();
    }

    private static void guardarTop3IdsMasComunes() {
        Integer idAux = 0;
        Integer[] idConContador1 = { 0, 0 };
        Integer[] idConContador2 = { 0, 0 };
        Integer[] idConContador3 = { 0, 0 };
        int contador = 1;

        listaIds.sort((a, b) -> a.compareTo(b));
        System.out.println(listaIds);

        // continuar recorriendo la lista, crear 3 variables que guarden el top 3 y que
        // al terminar el conteo de un id compare entre los 3

        for (Integer id : listaIds) {
            if (id != idAux) {
                if (idConContador1[0] != id && contador > idConContador1[1]) {
                    idConContador1[0] = idAux;
                    idConContador1[1] = contador;
                } else if (idConContador2[0] != id && contador > idConContador2[1]) {
                    idConContador2[0] = idAux;
                    idConContador2[1] = contador;
                } else if (idConContador3[0] != id && contador > idConContador3[1]) {
                    idConContador3[0] = idAux;
                    idConContador3[1] = contador;
                }
                idAux = id;
                contador = 1;
            } else {
                contador++;
            }

        }
        System.out.println(idConContador1.toString() + " " + idConContador2.toString() + " " + idConContador3.toString());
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
