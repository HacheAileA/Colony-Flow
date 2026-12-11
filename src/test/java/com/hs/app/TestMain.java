package com.hs.app;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Test;

public class TestMain {
    
	@Test
	void testMain() {
		assertDoesNotThrow(Main::main);
	}
}
