package com.hs.controller;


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

    protected void organizeBoxOrder() {
    }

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

    protected void chooseBox(Box box) {
        if (box != null && !box.isVisible() && this.level.getBoxHidden().contains(box)) {
            if (this.level.getBoxVisibles().size() < Level.MAX_BOX_VISIBLE) {
                this.level.getBoxVisibles().add(box);
                this.level.getBoxHidden().remove(box);

                box.setVisible();
                System.out.println("[LOG] Déplacement de la box : " + box);
            } else {
                System.out.println("[LOG] Aucune place disponible pour la box : " + box);
            }
        } else {
            System.out.println("[LOG] Impossible de choisir la box : " + box);
        }
    }
}
