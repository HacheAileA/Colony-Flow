package com.hs.utils;

import java.awt.image.BufferedImage;
import java.net.URL;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.WritableImage;


/**
 * Classe gérant la conversion et le dessin d'images sur un Canvas JavaFX. 
 * 
 * @version 0.1
 */
public class ImagePainter {

        // ================== CONSTRUCTEURS ================== //

        /** 
         * Constructeur privé (classe utilitaire).
         * 
         * @since 0.2
         */
        private ImagePainter(){}

        // ==================== METHODES ===================== //

    /**
     * Crée un Canvas JavaFX et y dessine une image chargée depuis une URL.
     * 
     * @param width  Largeur souhaitée.
     * @param height Hauteur souhaitée.
     * @param url    URL pointant vers le fichier image source.
     * 
     * @return Le Canvas JavaFX contenant l'image dessinée.
     * 
     * @since 0.1
     */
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


    /**
     * Convertit et dessine un BufferedImage dans un Canvas.
     * 
     * @param width         Largeur souhaitée.
     * @param height        Hauteur souhaitée.
     * @param bufferedImage Image AWT à convertir et dessiner.
     * 
     * @return Le Canvas JavaFX contenant l'image dessinée.
     * 
     * @since 0.1
     */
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
