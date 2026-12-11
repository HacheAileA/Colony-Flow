package com.hs.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestHole {

	private Hole hole;

	@BeforeEach
	void setup() {
		hole = new Hole();
	}

	@Test
	void testGetX() {
		assertEquals(0, hole.getX());
	}

	@Test
	void testGetY() {
		assertEquals(0, hole.getY());
	}

	@Test
	void testGetRadiusX() {
		assertEquals(40.0, hole.getRadiusX());
	}

	@Test
	void testGetRadiusY() {
		assertEquals(17.0, hole.getRadiusY());
	}

	@Test
	void testGetCollectedCount() {
		assertEquals(0, hole.getCollectedCount());
	}

	@Test
	void testSetPosition() {
		assertEquals(0, hole.getX());
		assertEquals(0, hole.getY());

		hole.setPosition(10, 20);

		assertEquals(10, hole.getX());
		assertEquals(20, hole.getY());
	}

	@Test
	void testIncrementCollected() {
		assertEquals(0, hole.getCollectedCount());
		hole.incrementCollected();
		assertEquals(1, hole.getCollectedCount());
	}
}
