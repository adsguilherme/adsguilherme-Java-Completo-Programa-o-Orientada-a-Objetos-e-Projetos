package secao07outrostopicos;

import java.util.Scanner;

public class Funcoes {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

//        if (a > b && a > c) {
//            System.out.println("Higher = " + a);
//        } else if (b > c) {
//            System.out.println("Higher = " + b);
//        }
//        else {
//            System.out.println("Higher = " + c);
//        }

        int higher = max(a, b, c); // Declarando uma variável e atribuindo a essa variável o resultado da função.
        showResult(higher);

        sc.close();
    }

    // Criamos 1ª função
    public static int max(int x, int y, int z) { // O nome do parâmetro não precisa ser o mesmo com o da variável (linha 24)
        int aux;
        if (x > y && x > z) {
            aux = x;
        }
        else if (y > z) {
            aux = y;
        }
        else {
            aux = z;
        }
        return aux;
    }

    // Criamos 2ª função
    public static void showResult(int value) { // Quando a função ela simplesmente faz uma ação sem retornar um valor para ser reaproveitada no programa eu vou dizer que o tipo que essa função retorna é vazio (void).
        System.out.println("Higher = " + value);
    }
}
