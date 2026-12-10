package com.hs.model;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import java.util.concurrent.CopyOnWriteArrayList;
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
    /** Trou central du niveau */private final Hole hole;
    /** Liste des fourmis actives */private final List<Ant> ants;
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
        this.hole = new Hole();
        this.ants = new CopyOnWriteArrayList<>();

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
    public Map<Pixel, Integer> getPixels() {
        return this.pixels;
    }

    /**
     * Getter de la liste des Box visibles.
     * 
     * @return La liste des Box visibles
     * 
     * @since 0.1
     */
    public List<Box> getBoxVisibles() {
        return this.boxVisible;
    }

    /**
     * Getter de la liste des Box cachées.
     * 
     * @return La liste des Box cachées
     * 
     * @since 0.1
     */
    public List<Box> getBoxHidden() {
        return this.boxHidden;
    }
    
    /**
     * Getter du trou du niveau.
     *
     * @return Le trou du niveau
     *
     * @since 0.1
     */
    public Hole getHole() {
        return this.hole;
    }


    /**
     * Getter de la liste des fourmis actives.
     *
     * @return La liste des fourmis actives
     *
     * @since 0.1
     */
    public List<Ant> getAnts(){
    return this.ants;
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
                if (pixel.isEmpty()) {
                    continue;
                }
                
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
        for (Map.Entry<Pixel, Integer> entry : this.pixels.entrySet()) {
            Integer i = entry.getValue();
            while (i > 0) {
                int n = Math.min(i, Box.MAX_INSECT);
                this.boxHidden.add(new Box(entry.getKey(), n));
                i -= n;
            }
        }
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
