public class Programa1_Busqueda2D {
    // Método para buscar un valor en la matriz
    public static int[] buscarValor(int[][] matriz, int objetivo) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == objetivo) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[][] matriz = {
            {8, 3, 5},
            {1, 7, 9},
            {4, 6, 2}
        };

        int objetivo = 6;
        int[] pos = buscarValor(matriz, objetivo);

        if (pos[0] != -1) {
            System.out.println("Valor " + objetivo + " encontrado en [fila=" + pos[0] + ", columna=" + pos[1] + "]");
        } else {
            System.out.println("Valor " + objetivo + " no se encuentra en la matriz.");
        }
    }
}