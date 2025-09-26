package dev.evandro.estudoTdd;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import dev.evandro.estudoTdd.model.Dollar;

class DollarTest {

	@Test
	public void testMultiplication() {
		Dollar five = new Dollar(5);
		//Dollar product = five.times(2);
		assertEquals(new Dollar(10), five.times(2));
		//assertEquals(10, product.amount);
		//product = five.times(3);
		assertEquals(new Dollar(15), five.times(3));
		//assertEquals(15, product.amount);
	}
	
	@Test
	@DisplayName("Testando igualdade")
	public void testEquality() {
		assertTrue(new Dollar(5).equals(new Dollar(5)));
		assertFalse(new Dollar(5).equals(new Dollar(6)));
	}

}
