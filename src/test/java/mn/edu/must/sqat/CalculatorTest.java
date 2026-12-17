package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("multiply: эерэг тоонууд")
    void multiplyPositive() {
        assertEquals(6, calc.multiply(2, 3));
    }

    @Test
    @DisplayName("multiply: 0-тэй үржих")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(5, 0));
    }

    @Test
    @DisplayName("multiply: сөрөг тоо")
    void multiplyNegative() {
        assertEquals(-6, calc.multiply(2, -3));
    }

    @Test
    @DisplayName("divide: энгийн тохиолдол")
    void divideBasic() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: таслагдах хуваалт (эерэг)")
    void divideTruncatesPositive() {
        assertEquals(3, calc.divide(7, 2));
    }

    @Test
    @DisplayName("divide: таслагдах хуваалт (сөрөг, тэг рүү)")
    void divideTruncatesNegative() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    @DisplayName("divide: 0-д хуваахад IllegalArgumentException")
    void divideByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> calc.divide(5, 0));
    }

    @Test
    @DisplayName("multiply: Integer.MAX_VALUE * 2 overflow болно")
    void multiplyMaxValueOverflows() {
        assertEquals(-2, calc.multiply(Integer.MAX_VALUE, 2));
    }

    @Test
    @DisplayName("divide: Integer.MIN_VALUE / -1 overflow болно")
    void divideMinValueByMinusOneOverflows() {
        assertEquals(Integer.MIN_VALUE, calc.divide(Integer.MIN_VALUE, -1));
    }

    @Test
    @DisplayName("percentOf: энгийн тохиолдол")
    void percentOfBasic() {
        assertEquals(50.0, calc.percentOf(1, 2), 0.0001);
    }

    @Test
    @DisplayName("percentOf: 0-д хуваахад 0 буцаана")
    void percentOfZeroDenominatorReturnsZero() {
        assertEquals(0.0, calc.percentOf(5, 0), 0.0001);
    }

    @Test
    @DisplayName("percentOf: тоологч сөрөг")
    void percentOfNegativeNumerator() {
        assertEquals(-50.0, calc.percentOf(-1, 2), 0.0001);
    }

    @Test
    @DisplayName("percentOf: хуваагч сөрөг")
    void percentOfNegativeDenominator() {
        assertEquals(-50.0, calc.percentOf(1, -2), 0.0001);
    }
}
