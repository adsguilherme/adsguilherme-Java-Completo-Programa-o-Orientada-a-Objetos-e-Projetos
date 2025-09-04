package secao06estruturarepetitiva;

import java.util.Scanner;

public class While {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt(); // Leitura do primeiro valor

        int soma = 0;
        while (x != 0) {
            soma += x; // que é o mesmo que soma = soma + x;
            x = sc.nextInt();
        }

        System.out.println("A soma dos números digitados é: " + soma);

        sc.close();
    }
}
