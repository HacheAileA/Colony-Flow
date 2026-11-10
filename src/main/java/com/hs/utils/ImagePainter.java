package com.hs.utils;

import java.awt.image.BufferedImage;
import java.net.URL;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.WritableImage;

public class ImagePainter {
    
    public static Canvas drawInCanvas(double width, double height, URL url) {
        Canvas canvas = new Canvas(width, height);
        GraphicsContext graphicsContext = canvas.getGraphicsContext2D();
        graphicsContext.setImageSmoothing(false);

        Image image = new Image(url.toExternalForm());
        
        double scale = width / image.getWidth();
        
        double imageWidth = image.getWidth() * scale;
        double imageHeight = image.getHeight() * scale;

        double x = width - imageWidth;
        double y = height - imageHeight;

        graphicsContext.drawImage(image, x, y, width, height);

        return canvas;
    }

    public static Canvas drawInCanvas(double width, double height, BufferedImage bufferedImage) {
        Canvas canvas = new Canvas(width, height);
        GraphicsContext graphicsContext = canvas.getGraphicsContext2D();
        graphicsContext.setImageSmoothing(false);

        int imageWidth = bufferedImage.getWidth();
        int imageHeight = bufferedImage.getHeight();

        WritableImage image = new WritableImage(imageWidth, imageHeight);
        for (int x = 0; x < imageWidth; x++) {
            for (int y = 0; y < imageHeight; y++) {
                image.getPixelWriter().setArgb(x, y, bufferedImage.getRGB(x, y));
            }
        }

        graphicsContext.drawImage(image, 0, 0, width, height);
        return canvas;
    }
}
