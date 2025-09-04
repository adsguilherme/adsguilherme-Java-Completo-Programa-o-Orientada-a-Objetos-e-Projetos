package secao15estruturatrycatch;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ProgramTryCatch02 {

    public static void main(String[] args) {

        // method2();
        method1();
        System.out.println("Capturou a exceção e seguiu com a execução do programa, lendo esse texto aqui.");
    }

    public static void method1() {
        System.out.println("*** METHOD1 START ***");
        method2();
        System.out.println("*** METHOD1 END ***");
    }

    public static void method2() {

        System.out.println("*** METHOD2 START ***");

        Scanner sc = new Scanner(System.in);

        int position = 0;
        try {
            String[] vect = sc.nextLine().split(" ");
            position = sc.nextInt();
            System.out.println(vect[position]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Número " + position + " é uma posição inválida.");
            e.printStackTrace();
        }
        catch (InputMismatchException e) {
            System.out.println("Informe um número.");
            e.printStackTrace();
        }
        sc.close();
        System.out.println("*** METHOD2 END ***");
    }
}
