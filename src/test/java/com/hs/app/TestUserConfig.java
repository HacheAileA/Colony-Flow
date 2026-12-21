package com.hs.app;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.hs.app.UserConfig.Parameter;

public class TestUserConfig {

	private int[] vals;

	@BeforeEach
	void save() {
		int length = UserConfig.Parameter.values().length;
		vals = new int[length];

		for (int i = 0; i < length; i++) {
			Parameter param = UserConfig.Parameter.values()[i];
			vals[i] = UserConfig.getValue(param);
		}
	}

	@AfterEach
	void reset() {
		for (int i = 0; i < vals.length; i++) {
			Parameter param = UserConfig.Parameter.values()[i];
			UserConfig.setValue(param, vals[i]);
		}
	}
	
	@Test
	void testGetValue() {
		Parameter parameter = UserConfig.Parameter.SOUND_VALUE;
		assertDoesNotThrow(() -> UserConfig.getValue(parameter));
		assertEquals(UserConfig.Parameter.SOUND_VALUE, parameter);
	}

	@Test
	void testSetValue() {
		int value = 10;
		assertDoesNotThrow(() -> UserConfig.setValue(UserConfig.Parameter.SOUND_VALUE, value));
		assertEquals(value, UserConfig.getValue(UserConfig.Parameter.SOUND_VALUE));
	}

	@Test
	void testInitConfig() {
		UserConfig.initConfig();
		for (Parameter param : Parameter.values()) {
			assertDoesNotThrow(() -> UserConfig.getValue(param));
		}
	}

	@Test
	void testAddValue() {
		int value = UserConfig.getValue(UserConfig.Parameter.SOUND_VALUE);
		int add = 10;

		assertDoesNotThrow(() -> UserConfig.addValue(UserConfig.Parameter.SOUND_VALUE, add));
		assertEquals(value + add, UserConfig.getValue(UserConfig.Parameter.SOUND_VALUE));
	}
}
