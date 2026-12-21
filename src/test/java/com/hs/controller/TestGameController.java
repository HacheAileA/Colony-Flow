package com.hs.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import com.hs.app.UserConfig;
import com.hs.model.Box;
import com.hs.model.GameModel;
import com.hs.model.Level;
import com.hs.model.Pixel;
import com.hs.view.GameViewJFX;
import com.hs.view.LevelScene;
import com.hs.view.LevelsScene;

public class TestGameController {

	private GameModel model;
	private GameViewJFX view;
	private LevelController levelController;
	private GameController controller;

	@BeforeEach
	void setup() {
		model = mock(GameModel.class);
		view = mock(GameViewJFX.class);
		levelController = mock(LevelController.class);
		controller = new GameController(model, view, levelController);
	}

	@Test
	void testInit() {
		GameController controller2 = new GameController(model, view);
		assertNotNull(controller2.getLevelController());
		assertEquals(model, controller2.getModel());
		verify(view).setController(controller2);
	}

	@Test
	void testOrganizeBoxOrder() {
		Level level = mock(Level.class);

		controller.organizeBoxOrder(level);

		verify(levelController).setLevel(level);
		verify(levelController).organizeBoxOrder();
	}

	@Test
	void testChooseBox() {
		Box box = mock(Box.class);
		LevelScene scene = mock(LevelScene.class);

		controller.chooseBox(box, scene);

		verify(levelController).chooseBox(box, scene);
	}

	@Test
	void testRestartLevel() {
		Level level = mock(Level.class);
		when(levelController.restartLevel()).thenReturn(level);

		assertEquals(level, controller.restartLevel());
		verify(levelController).restartLevel();
	}

	@Test
	void testSaveNextLevel() {
		try (MockedStatic<UserConfig> config = mockStatic(UserConfig.class)) {
			Level level = mock(Level.class);
			when(level.getLevelNumber()).thenReturn(1);
			when(levelController.getLevel()).thenReturn(level);
			
			config.when(() -> UserConfig.getValue(UserConfig.Parameter.LEVEL_VALUE)).thenReturn(1);

			int nextLevel = controller.saveNextLevel();

			assertEquals(2, nextLevel);
			config.verify(() -> UserConfig.addValue(UserConfig.Parameter.LEVEL_VALUE, 2));
		}

		try (MockedStatic<UserConfig> config = mockStatic(UserConfig.class)) {
			Level level2 = mock(Level.class);
			when(level2.getLevelNumber()).thenReturn(1);
			when(levelController.getLevel()).thenReturn(level2);
			
			config.when(() -> UserConfig.getValue(UserConfig.Parameter.LEVEL_VALUE)).thenReturn(3);

			int nextLevel = controller.saveNextLevel();

			assertEquals(2, nextLevel);
			config.verify(() -> UserConfig.addValue(any(), anyInt()), never());
		}
		
		try (MockedStatic<UserConfig> config = mockStatic(UserConfig.class)) {
			Level level3 = mock(Level.class);
			when(level3.getLevelNumber()).thenReturn(GameModel.NUMBER_LEVELS);
			when(levelController.getLevel()).thenReturn(level3);
			
			config.when(() -> UserConfig.getValue(UserConfig.Parameter.LEVEL_VALUE)).thenReturn(GameModel.NUMBER_LEVELS);

			int nextLevel = controller.saveNextLevel();

			assertEquals(GameModel.NUMBER_LEVELS + 1, nextLevel);
			config.verify(() -> UserConfig.addValue(any(), anyInt()), never());
		}
	}

	@Test
	void testLoadNextLevel() {
		try (MockedStatic<UserConfig> config = mockStatic(UserConfig.class)) {
			Level level = mock(Level.class);
			when(level.getLevelNumber()).thenReturn(1);
			when(levelController.getLevel()).thenReturn(level);

			LevelScene levelScene = mock(LevelScene.class);
			when(view.getLevelScene()).thenReturn(levelScene);

			config.when(() -> UserConfig.getValue(UserConfig.Parameter.LEVEL_VALUE)).thenReturn(1);

			controller.loadNextLevel();

			verify(view).setLevelScene(2);
			verify(view).setScene(levelScene);
		}

		try (MockedStatic<UserConfig> config = mockStatic(UserConfig.class)) {
			Level level2 = mock(Level.class);
			when(level2.getLevelNumber()).thenReturn(GameModel.NUMBER_LEVELS);
			when(levelController.getLevel()).thenReturn(level2);

			LevelsScene levelsScene = mock(LevelsScene.class);
			when(view.getLevelsScene()).thenReturn(levelsScene);

			config.when(() -> UserConfig.getValue(UserConfig.Parameter.LEVEL_VALUE)).thenReturn(GameModel.NUMBER_LEVELS);

			controller.loadNextLevel();

			verify(levelsScene).refresh();
			verify(view).setScene(levelsScene);
		}
	}

	@Test
	void testIsVictory() {
		when(levelController.isVictory()).thenReturn(true);
		assertTrue(controller.isVictory());

		when(levelController.isVictory()).thenReturn(false);
		assertFalse(controller.isVictory());
	}

	@Test
	void testIsDefeat() {
		when(levelController.isDefeat()).thenReturn(true);
		assertTrue(controller.isDefeat());

		when(levelController.isDefeat()).thenReturn(false);
		assertFalse(controller.isDefeat());
	}

	@Test
	void testWinCoins() {
		try (MockedStatic<UserConfig> config = mockStatic(UserConfig.class)) {
			controller.winCoins();

			config.verify(() -> UserConfig.addValue(UserConfig.Parameter.COINS_VALUE, Level.REWARD));
		}
	}

	@Test
	void testBuyBonus() {
		try (MockedStatic<UserConfig> config = mockStatic(UserConfig.class)) {
			config.when(() -> UserConfig.getValue(UserConfig.Parameter.COINS_VALUE)).thenReturn(100);

			assertTrue(controller.buyBonus(50));
			config.verify(() -> UserConfig.addValue(UserConfig.Parameter.COINS_VALUE, -50));
		}

		try (MockedStatic<UserConfig> config = mockStatic(UserConfig.class)) {
			config.when(() -> UserConfig.getValue(UserConfig.Parameter.COINS_VALUE)).thenReturn(20);

			assertFalse(controller.buyBonus(50));
			config.verify(() -> UserConfig.addValue(any(), anyInt()), never());
		}
	}

	@Test
	void testRemovePixels() {
		assertFalse(controller.removePixels(null));

		Pixel emptyPixel = mock(Pixel.class);
		when(emptyPixel.isEmpty()).thenReturn(true);
		assertFalse(controller.removePixels(emptyPixel));

		Pixel pixel = mock(Pixel.class);
		when(pixel.isEmpty()).thenReturn(false);
		when(levelController.removePixels(pixel)).thenReturn(true);
		assertTrue(controller.removePixels(pixel));
		verify(levelController).removePixels(pixel);
	}
}
