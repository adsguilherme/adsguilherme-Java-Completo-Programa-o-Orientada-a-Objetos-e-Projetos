package secao10comportamentoarrayslistas;

import secao10comportamentoarrayslistas.entities.RentDesafioPensionato;

import java.util.Locale;
import java.util.Scanner;

public class ProgramDesafioPensionato {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        RentDesafioPensionato[] vect = new RentDesafioPensionato[10];

        System.out.println("Quantos quartos serão alugados?");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++ ) {
            System.out.println();
            System.out.println("Rent #" + i + ":");
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("Room: ");
            int roomNumber = sc.nextInt();
            sc.nextLine();

            RentDesafioPensionato rent = new RentDesafioPensionato(name, email);
            vect[roomNumber] = rent;
        }

        System.out.println();
        System.out.println("Quartos oculpados");

        for (int i = 0; i < 10; i++) {
            if (vect[i] != null) {
                System.out.println(i + ": " + vect[i]);
            }
        }

        sc.close();

    }
}
