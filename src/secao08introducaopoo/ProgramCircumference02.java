package secao08introducaopoo;

import secao08introducaopoo.utils.CircumferenceCalculator02;

import java.util.Locale;
import java.util.Scanner;

public class ProgramCircumference02 {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        CircumferenceCalculator02 calc = new CircumferenceCalculator02();

        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        double c = calc.circumference(radius);
        double v = calc.volume(radius);

        System.out.printf("Circunference: %.2f%n", c);
        System.out.printf("Volume: %.2f%n", v);
        System.out.printf("PI: %.2f%n", calc.PI);

        sc.close();
    }
}
