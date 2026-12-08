package travis_ci_tutorial_java;

import java.util.*;

import static org.junit.Assert.*;
import org.junit.*;

public class SimpleCalculatorTest {
	@Test
	public void testAdd() {
		SimpleCalculator calc = new SimpleCalculator();
		assertEquals(calc.add(1, 1), 2);
	}

	@Test
	public void testMinus() {
		SimpleCalculator calc = new SimpleCalculator();
		assertEquals(calc.minus(5, 3), 2);
	}

	@Test
	public void testMultiply() {
		SimpleCalculator calc = new SimpleCalculator();
		assertEquals(calc.multiply(6, 2), 12);
	}

	@Test
	public void testDivide() {
		SimpleCalculator calc = new SimpleCalculator();
		assertEquals(calc.divide(16, 2), 8);
	}

	@Test
	public void testDivideByZero() {
		SimpleCalculator calc = new SimpleCalculator();
		assertThrows(ArithmeticException.class, () -> calc.divide(3, 0));
	}

	@Test
	public void testMinusEqualsNegative(){
		SimpleCalculator calc = new SimpleCalculator();
		assertEquals(calc.minus(5,10), -5);
	}

	@Test
	public void testMultiplyNegatives(){
		SimpleCalculator calc = new SimpleCalculator();
		assertEquals(calc.multiply(-6,-3), 18);
	}










}
