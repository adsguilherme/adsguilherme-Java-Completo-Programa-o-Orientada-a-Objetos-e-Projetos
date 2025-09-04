package secao10comportamentoarrayslistas;

import secao10comportamentoarrayslistas.entities.ProductArraysP2;

import java.util.Locale;
import java.util.Scanner;

public class ProgramArraysP2 {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ProductArraysP2[] vect = new ProductArraysP2[n];

        for (int i=0; i<vect.length; i++) { // for (int i=0; i<n; i++)
            sc.nextLine();
            String name = sc.nextLine();
            double price = sc.nextDouble();
            vect[i] = new ProductArraysP2(name, price);
        }

        double sum = 0.0;
        for (ProductArraysP2 productArraysP2 : vect) {
            sum += productArraysP2.getPrice();
        }

//        double sum = 0.0;
//        for (int i=0; i<vect.length; i++) {
//            sum += vect[i].getPrice();
//        }

        double avg = sum / vect.length; //  double avg = sum / n;

        System.out.printf("Average price: %.2f%n" , avg);

        sc.close();
    }
}
