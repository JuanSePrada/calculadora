package Calculadora;
public class Resta extends Calculadora {

    public Resta() {
    }

    public Resta(double numero1, double numero2) {
        super(numero1, numero2);
    }

    public double calcular() {
        return numero1 - numero2;
    }
}
