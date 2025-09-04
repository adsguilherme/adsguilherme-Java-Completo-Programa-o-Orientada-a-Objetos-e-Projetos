package secao08introducaopoo.utils;

public class CircumferenceCalculator03 {

    public static final double PI = 3.14159; // final é para representar de fato que temos uma constante

    public static double circumference(double radius) {
        return 2.0 * PI * radius;
    }

    public static double volume(double radius) {
        return 4.0 * PI * radius * radius * radius / 3.0;
    }
}
