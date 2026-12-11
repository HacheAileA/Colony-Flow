package com.hs.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestLevel {
	
	private Level level;

	@BeforeEach
	void setup() {
		level = new Level(10);
	}

	@Test
	void testGetLevelImage() {
		assertNotNull(level.getLevelImage());
		assertTrue(level.getLevelImage().getWidth() > 0);
		assertTrue(level.getLevelImage().getHeight() > 0);

		assertThrows(NullPointerException.class, () -> new Level(0));
	}

	@Test
	void testLevelNumber() {
		assertEquals(10, level.getLevelNumber());
	}

	@Test
	void testGetPixels() {
		assertNotNull(level.getPixels());
		assertTrue(level.getPixels().size() > 0);
	}

	@Test
	void testGetBoxVisibles() {
		assertNotNull(level.getBoxVisibles());
		assertEquals(0, level.getBoxVisibles().size());
	}

	@Test
	void testGetBoxHidden() {
		assertNotNull(level.getBoxHidden());
		assertTrue(level.getBoxHidden().size() > 0);
	}

	@Test
	void testGetNbBoxVisibles() {
		assertTrue(level.getNbBoxVisible() >= Level.MIN_BOX_VISIBLE);
		assertTrue(level.getNbBoxVisible() <= Level.MAX_BOX_VISIBLE);
	}

	@Test
	void testGetHole() {
		assertNotNull(level.getHole());
	}

	@Test
	void testGetAnts() {
		assertNotNull(level.getAnts());
		assertEquals(0, level.getAnts().size());
	}

	@Test
	void testCreateHashMap() {
		assertNotNull(level.getPixels());
		assertTrue(level.getPixels().size() > 0);
		for (Map.Entry<Pixel, Integer> pixel : level.getPixels().entrySet()) {
			assertNotNull(pixel);
		}
	}

	@Test
	void testCreateBox() {
		assertNotNull(level.getPixels());
		assertNotNull(level.getBoxHidden());
		for (Box box : level.getBoxHidden()) {
			assertNotNull(box);
			assertTrue(box.getRest() > 0);
			assertNotNull(box.getPixel());
		}
	}

	@Test
	void testUpgradeNbBoxVisible() {
		assertEquals(Level.MIN_BOX_VISIBLE, level.getNbBoxVisible());

		for (int i = 0; i < 10000; i++) {
			level.upgradeNbBoxVisible();
			assertTrue(level.getNbBoxVisible() >= Level.MIN_BOX_VISIBLE);
			assertTrue(level.getNbBoxVisible() <= Level.MAX_BOX_VISIBLE);
		}
	}
	
	@Test
	void testToString() {
		assertNotNull(level.toString());
	}
}
