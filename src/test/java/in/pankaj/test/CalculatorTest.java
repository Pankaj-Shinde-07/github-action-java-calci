package in.pankaj.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import in.pankaj.calculator.Calculator;

public class CalculatorTest {

	Calculator calc = new Calculator();

	@Test
	void addsTwoNumbers() {
		assertEquals(15, calc.add(10, 5));
	}

	@Test
	void dividesNumbers() {
		assertEquals(2.0, calc.divide(10, 5));
	}

	@Test
	void divideByZeroThrows() {
		assertThrows(ArithmeticException.class, () -> calc.divide(10, 0));
	}
}
