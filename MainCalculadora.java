package Calculadora;
public class MainCalculadora {

    public static void main(String[] args) {

        // Usando constructor con parámetros
        Suma suma = new Suma(10, 5);
        System.out.println("Suma: " + suma.calcular());

        // Usando constructor vacío + setters
        Resta resta = new Resta();
        resta.setNumero1(20);
        resta.setNumero2(8);
        System.out.println("Resta: " + resta.calcular());
    }
}
