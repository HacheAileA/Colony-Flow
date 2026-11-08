package com.hs.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

import com.hs.model.Box;
import com.hs.model.Level;
import com.hs.model.Pixel;

public final class LevelController {

    // ==================== ATTRIBUTS ==================== //

    /** GameController principal */private GameController controller;
    
    /** Niveau en cours */private Level level;

    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur de LevelController.
     * 
     * @param controller GameController principal
     * 
     * @since 0.1
     */
    public LevelController(GameController controller) {
        this.controller = controller;

        this.level = null;
    }

    // ==================== ACCESSEURS =================== //

    /**
     * Setter du Level.
     * 
     * @param level Level en cours
     * 
     * @since 0.1
     */
    protected void setLevel(Level level) {
        this.level = level;
    }

    // ==================== METHODES ===================== //

    /**
     * Méthode pour mélanger les Box.
     * 
     * @since 0.1
     */
    protected void organizeBoxOrder() {
        ArrayList<Pixel> pixels = new ArrayList<>();

        for (int x = 0; x < this.level.getLevelImage().getWidth(); x++) {
            for (int y = 0; y < this.level.getLevelImage().getHeight(); y++) {
                pixels.add(new Pixel(this.level.getLevelImage().getRGB(x, y), x, y));
            }
        }

        Collections.shuffle(pixels);

        HashMap<Box, Integer> hiddenBoxes = new HashMap<>();
        ArrayList<Box> res = new ArrayList<>();

        for (Pixel pixel : pixels) {
            int color = this.level.getLevelImage().getRGB(pixel.getX(), pixel.getY());

            for (Box box : this.level.getBoxHidden()) {
                int count = hiddenBoxes.getOrDefault(box, 0);

                if (box.getPixel().equals(new Pixel(color)) && count < box.getRest()) {
                    hiddenBoxes.put(box, count + 1);
                    res.add(box);
                    break;
                }
            }
        }

        Collections.reverse(res);
    }

    /**
     * Méthode pour vérifier si une Box a une couleur accessible.
     * 
     * @param box Box à vérifier
     * 
     * @return Oui ou non
     * 
     * @since 0.1
     */
    private boolean isBoxReachable(Box box) {
        if (box == null) {
            return true;
        }

        for (int x = 0; x < this.level.getLevelImage().getWidth(); x++) {
            for (int y = 0; y < this.level.getLevelImage().getHeight(); y++) {
                if (box.getPixel().equals(new Pixel(this.level.getLevelImage().getRGB(x, y))) && this.isPixelReachable(x, y)) {
                    return true;
                }
            }
        }

        return false;
    }

     /**
     * Méthode pour vérifier si un Pixel est accessible.
     * 
     * @param x Coordonnée x
     * @param y Coordonnée y
     * 
     * @return Oui ou non
     * 
     * @since 0.1
     */
    private boolean isPixelReachable(int x, int y) {
        int width = this.level.getLevelImage().getWidth();
        int height = this.level.getLevelImage().getHeight();
        if (x <= 0 || x >= width - 1 || y <= 0 || y >= height - 1) {
            return true;
        }

        int[][] tabs = { { x, y - 1 }, { x, y + 1 }, { x - 1, y }, { x + 1, y } };
        for (int[] tab : tabs) {
            int rgb = this.level.getLevelImage().getRGB(tab[0], tab[1]);
            if (new Pixel(rgb).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Méthode d'action quand le joueur choisit une Box.
     * 
     * @param box Box choisie
     * 
     * @since 0.1
     */
    protected void chooseBox(Box box) {
        if (box != null && !box.isActive() && !this.level.getBoxVisibles().contains(box)
                && this.level.getBoxHidden().contains(box)) {
            if (this.level.getBoxVisibles().size() < Level.MAX_BOX_VISIBLE) {
                this.level.getBoxVisibles().add(box);
                this.level.getBoxHidden().remove(box);

                box.setActive();
                System.out.println("[LOG] Déplacement de la box : " + box);
            } else {
                System.out.println("[LOG] Aucune place disponible pour la box : " + box);
            }
        } else {
            System.out.println("[LOG] Impossible de choisir la box : " + box);
        }
    }
    
    /**
     * Méthode pour recommencer un Level.
     * 
     * @return Level recommencé
     * 
     * @since 0.1
     */
    protected Level restartLevel() {
        this.setLevel(new Level(this.level.getLevelNumber()));
        this.organizeBoxOrder();
        return this.level;
    }
}
