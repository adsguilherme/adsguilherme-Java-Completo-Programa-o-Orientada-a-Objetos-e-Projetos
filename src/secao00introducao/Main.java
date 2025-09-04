package secao00introducao;

import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("Hello World !");
        System.out.println("123");

        int y = 32;
        System.out.println(y);

        double x = 10.35784;
        System.out.println(x);
        System.out.printf("%.2f%n", x); // formatando casas decimais, apresentando duas casa após a vírgula.

        Locale.setDefault(Locale.US);
        System.out.printf("%.2f%n", x); // Locale faz com que o separador decimal seja por um ponto.

        System.out.println("Resultado = " + x + " metros");
        System.out.printf("Resultado = %.2f metros%n", x); // Depois do sinal de = a formatação com a marcação %.2f equivale ao valor de x, por isso a saída será: Resultado = 10.36 metros

        String nome = "Maria";
        int idade = 31;
        double renda = 4000.0;
        System.out.printf("%s tem %d anos e ganha R$ %.2f reais%n", nome, idade, renda);

        /*
        MARCADORES DE VARIÁVEIS

        %f = ponto flutuante
        %d = inteiro
        %s = texto
        %n = quebra de linha

         */

        // @Processamento de dados em Java e Casting
        int c, d;

        c = 5;
        d = 2 * c;

        System.out.println(c);
        System.out.println(d);

        // Cálculo da área
        double b, B, h, area;

        b = 6.0;
        B = 8.0;
        h = 5.0;

        area = (b + B) / 2.0 * h;

        System.out.println(area);

        /*
         Boa pratica:

         Sempre indique o tipo do número, se a expressão for de ponto flutuante (não inteira).
         Para double use: .0
         Para float use: f
        */

        // Casting
        int i, j;
        double resultado;

        i = 5;
        j = 2;

        resultado = (double) i / j; // Se não fizer o casting (conversão explicita dos valores) o resultado seria 2.0, assim truncando os valores.
        System.out.println(resultado);

        // Casting
        double w;
        int z;

        w = 5.0;
        z = (int) w; // Se não fizer o casting, aqui no momento da compilação irá retornar: java: incompatible types: possible lossy conversion from double to int
        System.out.println(z);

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


