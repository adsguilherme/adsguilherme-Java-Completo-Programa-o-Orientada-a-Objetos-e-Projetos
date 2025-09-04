package secao08introducaopoo;

import secao08introducaopoo.utils.CircumferenceCalculator03;

import java.util.Locale;
import java.util.Scanner;

public class ProgramCircumference03 {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        double c = CircumferenceCalculator03.circumference(radius);
        double v = CircumferenceCalculator03.volume(radius);

        System.out.printf("Circunference: %.2f%n", c);
        System.out.printf("Volume: %.2f%n", v);
        System.out.printf("PI: %.2f%n", CircumferenceCalculator03.PI);

        sc.close();
    }
}
