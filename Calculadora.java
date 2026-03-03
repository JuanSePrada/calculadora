package Calculadora;
// Clase padre
public class Calculadora {

    // Atributos protegidos para que las clases hijas puedan acceder
    protected double numero1;
    protected double numero2;

    // Constructor vacío
    public Calculadora() {
    }

    // Constructor con parámetros
    public Calculadora(double numero1, double numero2) {
        this.numero1 = numero1;
        this.numero2 = numero2;
    }

    // Getters y Setters
    public double getNumero1() {
        return numero1;
    }

    public void setNumero1(double numero1) {
        this.numero1 = numero1;
    }

    public double getNumero2() {
        return numero2;
    }

    public void setNumero2(double numero2) {
        this.numero2 = numero2;
    }
}