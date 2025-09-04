package secao15estruturatrycatch;

import secao15estruturatrycatch.model.entities.Account02;

import java.util.Locale;
import java.util.Scanner;

public class ProgramAccountSegundaSolucao {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe os dados da conta");
        System.out.print("Número: ");
        int number = sc.nextInt();
        System.out.print("Titular: ");
        sc.nextLine();
        String holder = sc.nextLine();
        System.out.print("Saldo inicial: ");
        Double balance = sc.nextDouble();
        System.out.print("Limite de saque: ");
        Double withdrawLimit = sc.nextDouble();

        Account02 acc = new Account02(number, holder, balance, withdrawLimit);

        System.out.println();
        System.out.print("Informe uma quantia para sacar: ");
        double amount = sc.nextDouble();

        String error = acc.validateWithdraw(amount);
        if (error != null) {
            System.out.println(error);
        }
        else {
            acc.withdraw(amount);
            System.out.printf("Novo saldo: %.2f%n", acc.getBalance());
        }

        sc.close();
    }
}
