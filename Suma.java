package Calculadora;
// Clase hija que hereda de Calculadora
public class Suma extends Calculadora {

    // Constructor vacío
    public Suma() {
    }

    // Constructor con parámetros
    public Suma(double numero1, double numero2) {
        super(numero1, numero2); // Llamamos al constructor del padre
    }

    // Método que retorna el resultado
    public double calcular() {
        return numero1 + numero2;
    }
}

