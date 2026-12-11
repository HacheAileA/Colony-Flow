package utils;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;

import javafx.application.Platform;

import com.hs.utils.ImagePainter;

public class TestImagePainter {

	private double imgSize = 24;
	private String path = "/images/coin.png";

	@BeforeAll
	static void setUp() {
		try {
			Platform.startup(() -> {
			});
		} finally {
			// Commentaire
		}
	}

	@Test
	void testDrawInCanvasURL() {
		assertNotNull(ImagePainter.drawInCanvas(imgSize, imgSize, TestImagePainter.class.getResource(path)));
	}

	@Test
	void testDrawInCanvasImage() {
		BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
		assertNotNull(ImagePainter.drawInCanvas(imgSize, imgSize, image));
	}
}
