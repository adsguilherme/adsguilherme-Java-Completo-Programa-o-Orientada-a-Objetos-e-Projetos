package secao00introducao;

public class Duvidas {
    static int soma(int a, int b) {
        int s =  a + b;
        return s; // Se não passar o return a IDE vai acusar erro.
    }

    public static void main(String[] args) {
        int sm = soma(5, 2);
        System.out.println("A soma é: " + sm);
    }
}
