package com.hs.utils;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;

import javafx.application.Platform;

public class TestImagePainter {

	private double imgSize = 24;
	private String path = "/images/coin.png";

	/*
	@BeforeAll
	void setup() {
		try {
			Platform.startup(() -> {
			});
		} catch (UnsatisfiedLinkError _) {
			assumeTrue(false, "");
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
	*/
}
