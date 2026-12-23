package demo;

/** Prosta klasa, którą testuje pipeline. */
public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    /** Dzielenie całkowite; rzuca wyjątek przy dzieleniu przez zero. */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Nie można dzielić przez zero");
        }
        return a / b;
    }

    /** Potęgowanie; wykładnik nie może być ujemny. */
    public long power(int base, int exponent) {
        if (exponent < 0) {
            throw new IllegalArgumentException("Wykładnik nie może być ujemny");
        }
        long result = 1;
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        return result;
    }

    /** Podnoszenie do kwadratu, np. 2 -> 4. */
    public long square(int value) {
        return (long) value * value;
    }

    /** Pierwiastek kwadratowy (odwrotność kwadratu), np. 4 -> 2; liczba nie może być ujemna. */
    public double squareRoot(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("Nie można obliczyć pierwiastka z liczby ujemnej");
        }
        return Math.sqrt(value);
    }

    public boolean isEven(int value) {
        return value % 2 == 0;
    }
}
