package com.maven.project;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Test;

public class CalculationTest {
	@Test
	public void testCalc() {
		Calculation calc = new Calculation();
		int actualResult = calc.divide(10, 5);
		int expectedResult = 2;
		
		assertEquals(expectedResult, actualResult);
	}
}