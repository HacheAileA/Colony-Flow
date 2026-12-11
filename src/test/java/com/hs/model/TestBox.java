package com.hs.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestBox {
	
	private Box box;
	private Pixel pixel;
	private int rest = 10;

	@BeforeEach
	void setup() {
		pixel = mock(Pixel.class);
		box = new Box(pixel, rest);
	}

	@Test
	void testGetPixel() {
		assertEquals(pixel, box.getPixel());
	}

	@Test
	void testGetRest() {
		assertEquals(rest, box.getRest());
	}

	@Test
	void testDecrementeRest() {
		assertEquals(rest, box.getRest());
		box.decrementeRest();
		assertEquals(rest - 1, box.getRest());
	}

	@Test
	void testIsActive() {
		assertFalse(box.isActive());
	}

	@Test
	void testSetActive() {
		box.setActive(true);
		assertTrue(box.isActive());
	}

	@Test
	void testToString() {
		assertNotNull(box.toString());
	}
}
