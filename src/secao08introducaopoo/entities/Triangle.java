package secao08introducaopoo.entities;

public class Triangle {

    // Por meio do public esses atributos podem ser acessados por outros arquivos. No caso, vamos fazer o uso dentro de Program.java.
    public double a; // atributo
    public double b;
    public double c;

    public double area() { // método
        double p = (a + b + c) / 2.0;
        return Math.sqrt(p * (p - a) * (p - b) * ( p - c));
    }
}
