package com.hs.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestBonus {
	
	private Bonus bonus;

	@BeforeEach
	void setup() {
		bonus = new Bonus(Bonus.BonusType.BOX_SLOT);
	}

	@Test
	void testGetType() {
		assertNotNull(bonus.getType());
		assertEquals(Bonus.BonusType.BOX_SLOT, bonus.getType());
	}

	@Test
	void testGetDescription() {
		assertNotNull(bonus.getType());
		assertNotNull(bonus.getDescription());
		assertEquals("Débloque un emplacement de Box en plus", bonus.getDescription());
	}

	@Test
	void testGetCost() {
		assertNotNull(bonus.getType());
		assertEquals(40, bonus.getCost());
	}
}
