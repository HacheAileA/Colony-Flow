package com.hs.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.awt.image.BufferedImage;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.hs.model.Box;
import com.hs.model.Level;
import com.hs.model.Pixel;
import com.hs.view.LevelScene;

public class TestLevelController {

	private LevelController levelController;
	private Level level;

	@BeforeEach
	void setup() {
		levelController = new LevelController();
		level = mock(Level.class);
		levelController.setLevel(level);
	}

	@Test
	void testSetLevel() {
		Level level2 = mock(Level.class);
		levelController.setLevel(level2);
		assertEquals(level2, levelController.getLevel());

		levelController.setLevel(level);
		assertEquals(level, levelController.getLevel());
	}

	@Test
	void testOrganizeBoxOrder() {
		int bits = 0xFFFF0000;

		BufferedImage img = new BufferedImage(2, 2, BufferedImage.TYPE_INT_ARGB);
		img.setRGB(0, 0, bits);
		img.setRGB(0, 1, Pixel.EMPTY_PIXEL);
		img.setRGB(1, 0, bits);
		img.setRGB(1, 1, Pixel.EMPTY_PIXEL);

		Box box = mock(Box.class);
		when(box.getPixel()).thenReturn(new Pixel(bits));
		when(box.getRest()).thenReturn(2);

		ArrayList<Box> hidden = new ArrayList<>();
		hidden.add(box);

		when(level.getLevelImage()).thenReturn(img);
		when(level.getBoxHidden()).thenReturn(hidden);

		levelController.organizeBoxOrder();

		assertEquals(1, hidden.size());
		assertEquals(bits, hidden.get(0).getPixel().hashCode());
	}

	@Test
	void testChooseBox() {
		LevelScene scene = mock(LevelScene.class);
		
		Box box = mock(Box.class);
		ArrayList<Box> visibles = new ArrayList<>();
		ArrayList<Box> hidden = new ArrayList<>();

		int bits = 0xFFFF0000;
		BufferedImage img = new BufferedImage(2, 2, BufferedImage.TYPE_INT_ARGB);
		img.setRGB(0, 0, bits);
		img.setRGB(0, 1, Pixel.EMPTY_PIXEL);
		img.setRGB(1, 0, bits);
		img.setRGB(1, 1, Pixel.EMPTY_PIXEL);
			
		when(level.getBoxVisibles()).thenReturn(visibles);
		when(level.getBoxHidden()).thenReturn(hidden);
		when(level.getNbBoxVisible()).thenReturn(1);
		when(box.isActive()).thenReturn(false);

		when(level.getLevelImage()).thenReturn(img);

		hidden.add(box);

		try {
			levelController.chooseBox(box, scene);

			assertTrue(visibles.contains(box));
			assertFalse(hidden.contains(box));
		} finally {
			visibles.remove(box);
			hidden.add(box);
		}

		try {
			visibles.add(mock(Box.class));
			levelController.chooseBox(box, scene);

			assertFalse(visibles.contains(box));
			assertTrue(hidden.contains(box));
		} finally {
			// Empty
		}

	}

	@Test
	void testRemoveEmptyBox() {
		Box box = mock(Box.class);
		ArrayList<Box> visibles = new ArrayList<>();
		visibles.add(box);
		when(level.getBoxVisibles()).thenReturn(visibles);

		levelController.removeEmptyBox(box);

		assertTrue(visibles.isEmpty());
	}

	@Test
	void testRestartLevel() {
		when(level.getLevelNumber()).thenReturn(1);

		Level restarted = levelController.restartLevel();

		assertNotNull(restarted);
		assertEquals(1, restarted.getLevelNumber());
		assertEquals(restarted, levelController.getLevel());
	}

	@Test
	void testIsVictory() {
		ArrayList<Box> visibles = new ArrayList<>();
		ArrayList<Box> hidden = new ArrayList<>();
		when(level.getBoxVisibles()).thenReturn(visibles);
		when(level.getBoxHidden()).thenReturn(hidden);

		assertTrue(levelController.isVictory());

		visibles.add(mock(Box.class));
		assertFalse(levelController.isVictory());

		visibles.clear();
		hidden.add(mock(Box.class));
		assertFalse(levelController.isVictory());
	}

	@Test
	void testIsDefeat() {
		ArrayList<Box> visibles = new ArrayList<>();
		ArrayList<Box> hidden = new ArrayList<>();
		when(level.getBoxVisibles()).thenReturn(visibles);
		when(level.getBoxHidden()).thenReturn(hidden);
		when(level.getNbBoxVisible()).thenReturn(2);

		assertFalse(levelController.isDefeat());

		Box activeBox1 = mock(Box.class);
		when(activeBox1.isActive()).thenReturn(true);
		visibles.add(activeBox1);
		hidden.add(mock(Box.class));
		assertFalse(levelController.isDefeat());

		Box activeBox2 = mock(Box.class);
		when(activeBox2.isActive()).thenReturn(true);
		visibles.add(activeBox2);
		assertTrue(levelController.isDefeat());

		when(activeBox2.isActive()).thenReturn(false);
		assertFalse(levelController.isDefeat());
	}

	@Test
	void testRemovePixels() {
		int bits1 = 0xFFFF0000;
		int bits2 = 0xFF00FF00;
		Pixel pixel = new Pixel(bits1);

		BufferedImage img = new BufferedImage(2, 2, BufferedImage.TYPE_INT_ARGB);
		img.setRGB(0, 0, bits1);
		img.setRGB(0, 1, Pixel.EMPTY_PIXEL);
		img.setRGB(1, 0, bits2);
		img.setRGB(1, 1, Pixel.EMPTY_PIXEL);
		when(level.getLevelImage()).thenReturn(img);
		
		Box visibleBox = mock(Box.class);
		Box hiddenBox = mock(Box.class);
		ArrayList<Box> visibles = new ArrayList<>();
		ArrayList<Box> hidden = new ArrayList<>();
		
		when(level.getBoxVisibles()).thenReturn(visibles);
		when(level.getBoxHidden()).thenReturn(hidden);
		when(visibleBox.getPixel()).thenReturn(pixel);
		when(hiddenBox.getPixel()).thenReturn(pixel);

		visibles.add(visibleBox);
		hidden.add(hiddenBox);

		assertTrue(levelController.removePixels(pixel));
		assertEquals(Pixel.EMPTY_PIXEL, img.getRGB(0, 0));
		assertEquals(bits2, img.getRGB(1, 0));
		assertTrue(visibles.isEmpty());
		assertTrue(hidden.isEmpty());
	}
}
