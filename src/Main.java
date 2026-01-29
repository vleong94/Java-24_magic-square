import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduce el tamaño de la matriz (n): ");
        int n = scanner.nextInt();

        int[][] matriz;
        long intentos = 0;
        boolean encontrado = false;

        do {
            intentos++;
            matriz = generarMatriz(n);

            if (esCuadradoMagico(matriz, n)) {
                encontrado = true;
            }

        } while (!encontrado);

        imprimirResultados(matriz, n, intentos);
    }

    public static int[][] generarMatriz(int n) {
        int[][] matriz = new int[n][n];
        ArrayList<Integer> numeros = new ArrayList<>();

        for (int i = 1; i <= n * n; i++) {
            numeros.add(i);
        }

        Collections.shuffle(numeros);

        int contador = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = numeros.get(contador);
                contador++;
            }
        }
        return matriz;
    }

    public static boolean esCuadradoMagico(int[][] matriz, int n) {

        int sumaObjetivo = 0;
        for (int j = 0; j < n; j++) {
            sumaObjetivo += matriz[0][j];
        }

        for (int i = 1; i < n; i++) {
            int sumaFila = 0;
            for (int j = 0; j < n; j++) {
                sumaFila += matriz[i][j];
            }
            if (sumaFila != sumaObjetivo) {
                return false;
            }
        }

        for (int j = 0; j < n; j++) {
            int sumaColumna = 0;
            for (int i = 0; i < n; i++) {
                sumaColumna += matriz[i][j];
            }
            if (sumaColumna != sumaObjetivo) {
                return false;
            }
        }

        int sumaDiagonal1 = 0;
        for (int i = 0; i < n; i++) {
            sumaDiagonal1 += matriz[i][i];
        }
        if (sumaDiagonal1 != sumaObjetivo) {
            return false;
        }

        int sumaDiagonal2 = 0;
        for (int i = 0; i < n; i++) {
            sumaDiagonal2 += matriz[i][n - 1 - i];
        }
        if (sumaDiagonal2 != sumaObjetivo) {
            return false;
        }

        return true;
    }

    public static void imprimirResultados(int[][] matriz, int n, long intentos) {
        System.out.println("\n=== CUADRADO MÁGICO ENCONTRADO ===");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        int constanteMagica = 0;
        for (int j = 0; j < n; j++) {
            constanteMagica += matriz[0][j];
        }

        System.out.println("Constante mágica: " + constanteMagica);
        System.out.println("Intentos realizados: " + intentos);
    }
}