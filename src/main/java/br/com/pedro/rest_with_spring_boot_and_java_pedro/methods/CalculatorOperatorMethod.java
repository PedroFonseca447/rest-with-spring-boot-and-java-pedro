package br.com.pedro.rest_with_spring_boot_and_java_pedro.methods;

public class CalculatorOperatorMethod {

    public static Double raiz(Double num1) {
        return Math.sqrt(num1);
    }

    public static Double soma(Double num1, Double num2) {
        return num1 + num2;
    }

    public static Double subtracao(Double num1, Double num2) {
        return num1 - num2;
    }

    public static Double multiplicacao(Double num1, Double num2) {
        return num1 * num2;
    }

    public static Double divisao(Double num1, Double num2) {
        return num1 / num2;
    }

    public static Double media(Double num1, Double num2) {
        return (num1 + num2) / 2;
    }

    public static Double potencia(Double num1, Double num2) {
        return Math.pow(num1, num2);
    }
}
