package com.hs.model;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;

import com.hs.utils.ImageLoader;

/**
 * Classe Level permettant de représenter un niveau.
 * 
 * @since 0.1
 * 
 * @version 0.1
 */
public class Level {
    
    // ==================== ATTRIBUTS ==================== //

    /** Image du niveau */private final BufferedImage image;
    /** Numéro du niveau */private final int levelNumber;
    /** Association d'un Pixel à sa présence */private final HashMap<Pixel, Integer> pixels;
    /** Liste des Box visibles */private final ArrayList<Box> boxVisible;
    /** Liste des Box cachées */private final ArrayList<Box> boxHidden;
    /** Nombre maximal de Box visibles */public static final int MAX_BOX_VISIBLE = 5;
    /** Nombre maximal de Box cachées (par ligne) */public static final int MAX_BOX_HIDDEN = 4;

    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur d'un Level.
     * 
     * @param levelNumber Numéro du niveau
     * 
     * @since 0.1
     */
    public Level(int levelNumber) {
        this.levelNumber = levelNumber;
        this.image = ImageLoader.load("levels", "level-" + this.levelNumber + ".png");
        this.pixels = new HashMap<>();
        this.boxVisible = new ArrayList<>();
        this.boxHidden = new ArrayList<>();

        this.createHashMap();
        this.createBox();
    }

    // ==================== ACCESSEURS =================== //

    /**
     * Getter de l'image.
     * 
     * @return L'image
     * 
     * @since 0.1
     */
    public BufferedImage getLevelImage() {
        return this.image;
    }

    /**
     * Getter du numéro du niveau.
     * 
     * @return Le numéro du niveau
     * 
     * @since 0.1
     */
    public int getLevelNumber() {
        return this.levelNumber;
    }

    /**
     * Getter de l'association des Pixels à leur présence.
     * 
     * @return L'association
     * 
     * @since 0.1
     */
    public HashMap<Pixel, Integer> getPixels() {
        return this.pixels;
    }

    /**
     * Getter de la liste des Box visibles.
     * 
     * @return La liste des Box visibles
     * 
     * @since 0.1
     */
    public ArrayList<Box> getBoxVisibles() {
        return this.boxVisible;
    }

    /**
     * Getter de la liste des Box cachées.
     * 
     * @return La liste des Box cachées
     * 
     * @since 0.1
     */
    public ArrayList<Box> getBoxHidden() {
        return this.boxHidden;
    }

    // ==================== METHODES ===================== //

    /**
     * Méthode pour créer l'association Pixel-présence.
     * 
     * @since 0.1
     */
    private void createHashMap() {
        for (int i = 0; i < this.image.getWidth(); i++) {
            for (int j = 0; j < this.image.getHeight(); j++) {
                int rgb = this.image.getRGB(i, j);

                Pixel pixel = new Pixel(rgb);
                Integer count = this.pixels.get(pixel);
                if (count == null) {
                    this.pixels.put(pixel, 1);
                } else {
                    this.pixels.replace(pixel, count + 1);
                }
            }
        }
    }

    /**
     * Méthode pour créer la liste des Box.
     * 
     * @since 0.1
     */
    private void createBox() {
        for (HashMap.Entry<Pixel, Integer> entry : this.pixels.entrySet()) {
            Integer i = entry.getValue();
            while (i > 0) {
                int n = Math.min(i, Box.MAX_INSECT);
                this.boxHidden.add(new Box(entry.getKey(), n));
                i -= n;
            }
        }
    }
/**
     * Vérifie si le joueur a gagné.
     * 
     * @return true si tous les pixels sont recouverts, false sinon
     * @since 0.2
     */
    public boolean isVictory() {
        for (Integer count : this.pixels.values()) {
            if (count > 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Vérifie si le joueur a perdu.
     * 
     * @return true si défaite, false sinon
     * @since 0.2
     */
    public boolean isDefeat() {
        if (isVictory()) {
            return false;
        }
        if (this.boxVisible.isEmpty() && this.boxHidden.isEmpty()) {
            return true;
        }
        return false;
    }
    // =============== METHODES REDEFINIES =============== //

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder().append("Niveau " + this.levelNumber + " : {");
        
        builder.append("Box visibles : [");
        for (Box box : this.boxVisible) {
            builder.append(box.toString()).append(", ");
        }
        builder.append("], ");

        builder.append("Box cachées : [");
        for (Box box : this.boxHidden) {
            builder.append(box.toString()).append(", ");
        }
        builder.append("]}");

        return builder.toString();
    }
}
