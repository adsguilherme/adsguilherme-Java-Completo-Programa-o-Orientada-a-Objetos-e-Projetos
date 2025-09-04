package secao00introducao;

import java.util.Scanner;

public class Main2 {

    public static void main(String[] args) {

        // @Entrada de Dados
        Scanner sc = new Scanner(System.in);

        String g;
        g = sc.next();
        System.out.println("Você digitou: " + g);
        sc.close();

        Scanner sc2 = new Scanner(System.in);

        int k;
        k = sc2.nextInt();
        System.out.println("Você digitou o valor: " + k);
        sc2.close();

        // Variável do tipo double ficaria:  d = sc.nextDouble();
        // Variável do tipo char ficaria: c = sc.next().charAt(0);

        // Lendo vários dados na mesma linha

        Scanner sc3 = new Scanner(System.in);

        String s1;
        int i1;
        double d1;

        s1 = sc3.next();
        i1 = sc3.nextInt();
        d1 = sc3.nextDouble();

        System.out.println("Dados digitados: ");
        System.out.println(s1);
        System.out.println(i1);
        System.out.println(d1);
        sc3.close();

    }
}
