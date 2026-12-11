package com.hs.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestPixel {

	private Pixel pixel1;
	private Pixel pixel2;
	private Pixel pixel3;

	@BeforeEach
	void setup() {
		pixel1 = new Pixel();
		pixel2 = new Pixel(10);
		pixel3 = new Pixel(100, 20, 18);
	}
	
	@Test
	void testGetBits() {
		assertEquals(-1, pixel1.getBits());
		assertEquals(10, pixel2.getBits());
		assertEquals(100, pixel3.getBits());
	}

	@Test
	void testGetRed() {
		assertTrue(pixel1.getRed() >= 0 && pixel1.getRed() <= 255);
		assertTrue(pixel2.getRed() >= 0 && pixel2.getRed() <= 255);
		assertTrue(pixel3.getRed() >= 0 && pixel3.getRed() <= 255);
	}

	@Test
	void testGetGreen() {
		assertTrue(pixel1.getGreen() >= 0 && pixel1.getGreen() <= 255);
		assertTrue(pixel2.getGreen() >= 0 && pixel2.getGreen() <= 255);
		assertTrue(pixel3.getGreen() >= 0 && pixel3.getGreen() <= 255);
	}

	@Test
	void testGetBlue() {
		assertTrue(pixel1.getBlue() >= 0 && pixel1.getBlue() <= 255);
		assertTrue(pixel2.getBlue() >= 0 && pixel2.getBlue() <= 255);
		assertTrue(pixel3.getBlue() >= 0 && pixel3.getBlue() <= 255);
	}

	@Test
	void testIsEmpty() {
		assertTrue(pixel1.isEmpty());
		assertFalse(pixel2.isEmpty());
		assertFalse(pixel3.isEmpty());

		Pixel pixel4 = new Pixel(0);
		assertTrue(pixel4.isEmpty());
	}

	@Test
	void testSetEmpty() {
		pixel2.setEmpty();
		assertTrue(pixel2.isEmpty());
	}

	@Test
	void testGetX() {
		assertEquals(-1, pixel1.getX());
		assertEquals(-1, pixel2.getX());
		assertEquals(20, pixel3.getX());
	}

	@Test
	void testGetY() {
		assertEquals(-1, pixel1.getY());
		assertEquals(-1, pixel2.getY());
		assertEquals(18, pixel3.getY());
	}

	@Test
	void testEquals() {
		assertEquals(pixel1, pixel1);
		assertNotEquals(pixel1, pixel2);
		assertNotEquals(pixel2, new String("pixel2"));

		Pixel pixel4 = new Pixel(100, -1, 89);
		assertEquals(pixel3, pixel4);
	}

	@Test
	void testhashCode() {
		assertEquals(-1, pixel1.hashCode());
		assertEquals(10, pixel2.hashCode());
		assertEquals(100, pixel3.hashCode());
	}
}
