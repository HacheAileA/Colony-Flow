package com.hs.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javafx.scene.paint.Color;

public class TestAnt {

	private Color color;
	private Ant ant;

	@BeforeEach
	void setup() {
		color = new Color(1, 0, 0, 1);
		ant = new Ant(0, 0, 10, 50, color);
	}

	@Test
	void testGetX() {
		assertEquals(0, ant.getX());
	}

	@Test
	void testGetY() {
		assertEquals(0, ant.getY());
	}

	@Test
	void testGetTargetPixelX() {
		assertEquals(10, ant.getTargetPixelX());
	}

	@Test
	void testGetTargetPixelY() {
		assertEquals(50, ant.getTargetPixelY());
	}

	@Test
	void testGetColor() {
		assertNotNull(ant.getColor());
		assertEquals(color, ant.getColor());
	}

	@Test
	void testGetAngle() {
		assertEquals(-Math.PI / 2, ant.getAngle());
	}

	@Test
	void testGetWalkPhase() {
		assertEquals(0, ant.getWalkPhase());
	}

	@Test
	void testIsCarryingPixel() {
		assertFalse(ant.isCarryingPixel());
	}

	@Test
	void testUpdate() {
		boolean toHole;

		toHole = ant.update(10, 50, 100, 100, 200);
		assertFalse(toHole);
		assertEquals(10.0, ant.getX(), 0.001);
		assertEquals(50.0, ant.getY(), 0.001);
		assertEquals(Math.atan2(50, 10), ant.getAngle(), 0.001);
		assertEquals(0.45, ant.getWalkPhase(), 0.001);

		toHole = ant.update(10, 50, 100, 100, 200);
		assertTrue(toHole);
		assertEquals(100.0, ant.getX(), 0.001);
		assertEquals(100.0, ant.getY(), 0.001);
		assertEquals(Math.atan2(50, 90), ant.getAngle(), 0.001);
		assertEquals(0.90, ant.getWalkPhase(), 0.001);
	}
}
