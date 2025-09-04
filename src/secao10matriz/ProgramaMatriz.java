package secao10matriz;

import java.util.Scanner;

public class ProgramaMatriz {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] mat = new int[n][n]; // Instanciando a matriz na memória

        for (int i = 0; i < n; i++) { // Linhas
            for (int j = 0; j < n; j++) { // Colunas
                mat[i][j] = sc.nextInt();
            }
        }

        System.out.println("Main diagonal: ");
            for (int i = 0; i < n; i++) {
                System.out.print(mat[i][i] + " "); // Apenas com o for das linhas (i) resolve
            }
        System.out.println();

        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] < 0) {
                    count++;
                }
            }
        }
        System.out.println("Negative numbers: " + count);

        sc.close();
    }
}
