public class Programa2_Ordenacion2D {

    public static void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            for (int val : fila) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    public static void ordenarFilaBurbuja(int[][] matriz, int fila) {
        int n = matriz[fila].length;
        boolean huboIntercambio;
        for (int i = 0; i < n - 1; i++) {
            huboIntercambio = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (matriz[fila][j] > matriz[fila][j + 1]) {
                    int temp = matriz[fila][j];
                    matriz[fila][j] = matriz[fila][j + 1];
                    matriz[fila][j + 1] = temp;
                    huboIntercambio = true;
                }
            }
            if (!huboIntercambio) break;
        }
    }

    public static void main(String[] args) {
        int[][] matriz = {
            {8, 3, 5},
            {9, 7, 1},
            {4, 6, 2}
        };

        System.out.println("Matriz original:");
        imprimirMatriz(matriz);

        int filaAOrdenar = 1; // 0=primera fila, 1=segunda fila
        ordenarFilaBurbuja(matriz, filaAOrdenar);

        System.out.println("\nMatriz con fila " + filaAOrdenar + " ordenada:");
        imprimirMatriz(matriz);
    }
}