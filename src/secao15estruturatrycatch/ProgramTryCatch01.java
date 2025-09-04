package secao15estruturatrycatch;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ProgramTryCatch01 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int position = 0;
        try {
            String[] vect = sc.nextLine().split(" ");
            position = sc.nextInt();
            System.out.println(vect[position]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Número " + position + " é uma posição inválida.");
        }
        catch (InputMismatchException e) {
            System.out.println("Informe um número.");
        }

        System.out.println("Capturou a exceção e seguiu com a execução do programa, lendo esse texto aqui.");
        sc.close();
    }
}
