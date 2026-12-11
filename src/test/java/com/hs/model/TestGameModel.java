package com.hs.model;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestGameModel {
    
	private GameModel model;

	@BeforeEach
	void setup() {
		model = new GameModel();
	}

	@Test
	void testGetLevels() {
		assertNotNull(model.getLevels());
		assertTrue(model.getLevels().size() >= 1);
	}

	@Test
	void testCreateLevels() {
		assertNull(model.getLevels().get(0));

		for (int i = 1; i < GameModel.NUMBER_LEVELS; i++) {
			assertNotNull(model.getLevels().get(i));
		}
	}

	@Test
	void testCountLevels() {
		assertTrue(GameModel.NUMBER_LEVELS > 0);
	}
}
