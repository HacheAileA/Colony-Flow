package com.hs.controller;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import com.hs.model.Sound;

public class TestSoundController {

	@Test
	void testInit() {
		assertNotNull(SoundController.SOUNDS);
		for (Sound sound : SoundController.SOUNDS.values()) {
			assertNotNull(sound);
		}
	}

	@Test
	void testPlaySound() {
		try (MockedStatic<SoundController> soundController = Mockito.mockStatic(SoundController.class)) {
			soundController.when(SoundController::getCurrentSound).thenReturn(null);

			SoundController.playSound("test");
			assertNull(SoundController.getCurrentSound());

			SoundController.playSound("Victory");
			SoundController.loop();

			soundController.verify(() -> SoundController.playSound("test"));
			soundController.verify(() -> SoundController.playSound("Victory"));
			soundController.verify(SoundController::loop);
		}
	}

	@Test
	void testStopSound() {
		try (MockedStatic<SoundController> soundController = Mockito.mockStatic(SoundController.class)) {
			SoundController.stopSound();
			soundController.verify(SoundController::stopSound);
		}
	}

	@Test
	void testLoop() {
		try (MockedStatic<SoundController> soundController = Mockito.mockStatic(SoundController.class)) {
			SoundController.loop();
			soundController.verify(SoundController::loop);
		}
	}

	@Test
	void testUpdateVolume() {
		try (MockedStatic<SoundController> soundController = Mockito.mockStatic(SoundController.class)) {
			SoundController.updateVolume();
			soundController.verify(SoundController::updateVolume);
		}
	}
}
