package Day_1;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class MainPart1 {

    public static ArrayList<Integer> listaIds = new ArrayList<>();
    public static ArrayList<int[]> listaTop3 = new ArrayList<>();

    public static void main(String[] args) {

        leerFichero();

        // System.out.println(listaIds);

        guardarTop3IdsMasComunes();

        multiplicarTop3();
    }

    private static void multiplicarTop3() {
        long resultado = 1;

        for (int[] id : listaTop3) {
            resultado = resultado * id[0];
        }
        System.out.println(resultado);
    }

    private static void guardarTop3IdsMasComunes() {
        int idAux = 0;
        int[] idConContador1 = { 0, 0 };
        int[] idConContador2 = { 0, 0 };
        int[] idConContador3 = { 0, 0 };
        int contador = 1;

        listaIds.sort((a, b) -> a.compareTo(b));
        System.out.println(listaIds);

        

        for (Integer id : listaIds) {
            if (id != idAux) {
                // No me convence el triple elseif, investigar para que sea en vez de check en los 3 tops solo sea en el top 1 y desencadene hacia el 2 y el 3
                System.out.println(idAux + " contador: " + contador);
                if (idConContador1[0] != id && contador >= idConContador1[1]) {
                    idConContador1[0] = idAux;
                    idConContador1[1] = contador;
                    System.out.println("top1 actual " + idConContador1[0] + ", " +
                            idConContador1[1]);
                } else if (idConContador2[0] != id && contador >= idConContador2[1]) {
                    idConContador2[0] = idAux;
                    idConContador2[1] = contador;
                    System.out.println("top2 actual " + idConContador2[0] + ", " +
                            idConContador2[1]);
                } else if (idConContador3[0] != id && contador >= idConContador3[1]) {
                    idConContador3[0] = idAux;
                    idConContador3[1] = contador;
                    System.out.println("top3 actual " + idConContador3[0] + ", " +
                            idConContador3[1]);
                }

                idAux = id;
                contador = 1;
            } else {
                contador++;
            }

        }
        System.out.println("top1 " + idConContador1[0] + ", " + idConContador1[1]
                + " top2 " + idConContador2[0] + ", " + idConContador2[1]
                + " top3 " + idConContador3[0] + ", " + idConContador3[1]);

        listaTop3.add(idConContador1);
        listaTop3.add(idConContador2);
        listaTop3.add(idConContador3);
    }

    private static void leerFichero() {
        try (Scanner scanner = new Scanner(new java.io.File("AoC2026\\assets\\IdList.txt"))) {
            while (scanner.hasNextLine()) {
                String linea = scanner.nextLine();
                listaIds.add(Integer.parseInt(linea));
            }
        } catch (FileNotFoundException e) {
            System.out.println("hermana no hay fichero (tripstesa)");
        }

    }

}
