package utils;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.hs.utils.ThemeColors;

import javafx.scene.paint.Color;

public class TestThemeColors {
	
	@Test
	void testIsLightColor() {
		assertFalse(ThemeColors.isLightColor(null));

		Color red = new Color(1, 0, 0, 1);
		assertFalse(ThemeColors.isLightColor(red));

		Color white = new Color(1, 1, 1, 1);
		assertTrue(ThemeColors.isLightColor(white));

		Color black = new Color(0, 0, 0, 1);
		assertFalse(ThemeColors.isLightColor(black));
	}
}
