package com.hs.controller;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.awt.image.BufferedImage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.hs.model.Box;
import com.hs.model.Level;
import com.hs.model.Pixel;
import com.hs.view.LevelScene;

public class TestBoxController {

	private BoxController boxController;

	private Box box;
	private Pixel pixel;
	private Level level;
	private LevelController levelController;
	private LevelScene levelScene;

	@BeforeEach
	void setup() {
		box = mock(Box.class);
		pixel = mock(Pixel.class);
		level = mock(Level.class);
		levelController = mock(LevelController.class);
		levelScene = mock(LevelScene.class);

		int bits = 0xFFFF0000;

		when(box.getPixel()).thenReturn(pixel);
		when(pixel.getBits()).thenReturn(bits);
		when(pixel.isEmpty()).thenCallRealMethod();
		when(levelController.getLevel()).thenReturn(level);

		BufferedImage img = new BufferedImage(3, 3, BufferedImage.TYPE_INT_ARGB);
		img.setRGB(0, 0, bits);
		img.setRGB(1, 0, bits);
		img.setRGB(2, 0, Pixel.EMPTY_PIXEL);
		img.setRGB(0, 1, bits);
		img.setRGB(1, 1, bits);
		img.setRGB(2, 1, bits);
		img.setRGB(0, 2, bits);
		img.setRGB(1, 2, bits);
		img.setRGB(2, 2, bits);
		when(level.getLevelImage()).thenReturn(img);

		boxController = new BoxController(box, levelController, levelScene);
	}

	/*
	@Test
	void testIsBoxReachable() {
		Pixel pixel2 = boxController.isBoxReachable();
		assertNotNull(pixel2);
		assertTrue(pixel2.isEmpty());

		BufferedImage img = new BufferedImage(3, 3, BufferedImage.TYPE_INT_ARGB);
		for (int x = 0; x < img.getWidth(); x++) {
			for (int y = 0; y < img.getHeight(); y++) {
				img.setRGB(x, y, Pixel.EMPTY_PIXEL);
			}
		}
		when(level.getLevelImage()).thenReturn(img);

		Pixel pixel3 = boxController.isBoxReachable();
		assertNotNull(pixel3);
		assertTrue(pixel3.isEmpty());
	}
	*/

	@Test
	void testIsPixelReachable() {
		assertTrue(boxController.isPixelReachable(new Pixel(pixel.getBits(), 0, 0)));
		
		assertFalse(boxController.isPixelReachable(new Pixel(pixel.getBits(), 1, 1)));
		
		assertTrue(boxController.isPixelReachable(new Pixel(pixel.getBits(), 2, 0)));
		
	}

	@Test
	void testRun() {
		when(box.getRest()).thenReturn(0);

		boxController.run();

		verify(box, never()).decrementeRest();
		verify(levelScene, never()).setupLayout();
	}
}
