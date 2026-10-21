package com.hs.model;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;

import javax.imageio.ImageIO;

public class Level {
    
    // ==================== ATTRIBUTS ==================== //

    private BufferedImage image;
    private final int levelNumber;
    private final HashMap<String, Integer> colors;

    // ================== CONSTRUCTEUR ================== //

    public Level(int levelNumber) {
        this.levelNumber = levelNumber;
        this.image = this.loadImage("level-" + this.levelNumber + ".png");
        this.colors = new HashMap<>();

        this.createHashMap();
    }

    // ==================== ACCESSEURS =================== //

    public BufferedImage getLevelImage() {
        return this.image;
    }

    public int getLevelNumber() {
        return this.levelNumber;
    }

    public HashMap<String, Integer> getColors() {
        return this.colors;
    }

    // ==================== METHODES ===================== //

    private String getPixelColor(int x, int y) {
        int pixel = this.image.getRGB(x, y);

        int red = (pixel >> 16) & 0xff;
        int green = (pixel >> 8) & 0xff;
        int blue = pixel & 0xff;

        return red + " " + green + " " + blue;
    }

    private void createHashMap() {
        for (int i = 0; i < this.image.getWidth(); i++) {
            for (int j = 0; j < this.image.getHeight(); j++) {
                String color = this.getPixelColor(i, j);

                Integer count = this.colors.get(color);
                if (count == null) {
                    this.colors.put(color, 1);
                } else {
                    this.colors.replace(color, count + 1);
                }
            }
        }
    }

    private BufferedImage loadImage(String name) {
        try {
            URL url = this.getClass().getResource("/levels/" + name);
            if (url != null) {
                return ImageIO.read(url);
            } else {
                throw new IOException("Le chemin n'est pas valide");
            }
        } catch (IOException e) {
            System.err.println("[ERREUR] Impossible de charger le niveau " + name + " : " + e.getMessage());
        }
        return null;
    }
}
