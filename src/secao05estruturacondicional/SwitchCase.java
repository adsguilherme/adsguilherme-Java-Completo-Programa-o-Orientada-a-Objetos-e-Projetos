package secao05estruturacondicional;

import java.util.Scanner;

public class SwitchCase {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        String dia;

        // Vamos avaliar a expressão x, que é o número digitado.
        // Caso o valor de x seja 1 vou atribuir para a variável dia Domingo.
        switch (x){
            case 1:
                dia = "Domingo";
                break;
            case 2:
                dia = "Segunda";
                break;
            case 3:
                dia = "Terça";
                break;
            case 4:
                dia = "Quarta";
                break;
            case 5:
                dia = "Quinta";
                break;
            case 6:
                dia = "Sexta";
                break;
            case 7:
                dia = "Sábado";
                break;
            default: // Para falha das opções alternativas anteriores usamos default
                dia = "Valor inválido";
                break;
        }
        System.out.println("Dia da semana: " + dia );
    }
}
