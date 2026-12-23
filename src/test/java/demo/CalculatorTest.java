package demo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    @DisplayName("Powinien dodać dwie liczby")
    void shouldAddTwoNumbers() {
        // Given
        int a = 2;
        int b = 3;

        // When
        int result = calculator.add(a, b);

        // Then
        assertThat(result).isEqualTo(5);
    }

    @Test
    @DisplayName("Powinien odjąć dwie liczby")
    void shouldSubtractTwoNumbers() {
        // Given
        int a = 2;
        int b = 5;

        // When
        int result = calculator.subtract(a, b);

        // Then
        assertThat(result).isEqualTo(-3);
    }

    @Test
    @DisplayName("Powinien pomnożyć dwie liczby")
    void shouldMultiplyTwoNumbers() {
        // Given
        int a = 2;
        int b = 3;

        // When
        int result = calculator.multiply(a, b);

        // Then
        assertThat(result).isEqualTo(6);
    }

    @ParameterizedTest(name = "{index}: {0} / {1} -> {2}")
    @CsvSource({"10, 2, 5", "7, 2, 3", "-9, 3, -3"})
    @DisplayName("Powinien podzielić liczby całkowite")
    void shouldDivideTwoNumbers(int a, int b, int expected) {
        // When
        int result = calculator.divide(a, b);

        // Then
        assertThat(result).isEqualTo(expected);
    }

    @Test
    @DisplayName("Powinien zgłosić wyjątek przy dzieleniu przez zero")
    void shouldThrowExceptionWhenDividingByZero() {
        // When & Then
        assertThatThrownBy(() -> calculator.divide(1, 0))
                .isInstanceOf(ArithmeticException.class)
                .hasMessage("Nie można dzielić przez zero");
    }

    @ParameterizedTest(name = "{index}: {0}^{1} -> {2}")
    @CsvSource({"2, 10, 1024", "5, 0, 1", "-3, 3, -27", "10, 10, 10000000000"})
    @DisplayName("Powinien podnieść liczbę do potęgi")
    void shouldRaiseNumberToPower(int base, int exponent, long expected) {
        // When
        long result = calculator.power(base, exponent);

        // Then
        assertThat(result).isEqualTo(expected);
    }

    @Test
    @DisplayName("Powinien zgłosić wyjątek dla ujemnego wykładnika")
    void shouldThrowExceptionWhenExponentIsNegative() {
        // When & Then
        assertThatThrownBy(() -> calculator.power(2, -1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Wykładnik nie może być ujemny");
    }

    @ParameterizedTest(name = "{index}: {0}^2 -> {1}")
    @CsvSource({"2, 4", "4, 16", "0, 0", "-3, 9", "100000, 10000000000"})
    @DisplayName("Powinien podnieść liczbę do kwadratu")
    void shouldSquareNumber(int value, long expected) {
        // When
        long result = calculator.square(value);

        // Then
        assertThat(result).isEqualTo(expected);
    }

    @ParameterizedTest(name = "{index}: sqrt({0}) -> {1}")
    @CsvSource({"4, 2.0", "16, 4.0", "0, 0.0", "1, 1.0", "2, 1.4142135623730951"})
    @DisplayName("Powinien obliczyć pierwiastek kwadratowy")
    void shouldCalculateSquareRoot(int value, double expected) {
        // When
        double result = calculator.squareRoot(value);

        // Then
        assertThat(result).isEqualTo(expected);
    }

    @Test
    @DisplayName("Powinien zgłosić wyjątek dla pierwiastka z liczby ujemnej")
    void shouldThrowExceptionWhenSquareRootOfNegativeNumber() {
        // When & Then
        assertThatThrownBy(() -> calculator.squareRoot(-4))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Nie można obliczyć pierwiastka z liczby ujemnej");
    }

    @ParameterizedTest(name = "{index}: {0} -> {1}")
    @CsvSource({"4, true", "0, true", "-2, true", "7, false", "-3, false"})
    @DisplayName("Powinien rozpoznać liczbę parzystą")
    void shouldDetectEvenNumber(int value, boolean expected) {
        // When
        boolean result = calculator.isEven(value);

        // Then
        assertThat(result).isEqualTo(expected);
    }
}
