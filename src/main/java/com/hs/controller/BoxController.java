package com.hs.controller;

import com.hs.model.Box;
import com.hs.model.Level;
import com.hs.model.Pixel;
import com.hs.view.LevelScene;

import javafx.application.Platform;


/**
 * Contrôleur gérant l'animation et la logique de suppressions des pixels d'une Box.
 * 
 * @version 0.2
 */
public class BoxController implements Runnable {

    // ==================== ATTRIBUTS ==================== //

    /** La box géréé par le contrôleur*/
    private Box box;

    /**Le niveau en cours */
    private Level level;

    /** Contrôleur principal du niveau */
    private LevelController controller;

    /** La vue à actualiser */
    private LevelScene scene;

    /** Délai d'attente (en ms) entre la suppression de deux pixels */
    private static int DELAY = 5;

        // ================== CONSTRUCTEURS ================== //

    /**
     * 
     * @param box La box à vider.
     * @param controller Le LevelController qui gère la partie.
     * @param scene La LevelScene à refresh.
     * 
     * @since 0.1
     */
    protected BoxController(Box box, LevelController controller, LevelScene scene) {
        this.box = box;
        this.controller = controller;
        this.level = controller.getLevel();

        this.scene = scene;
    }

        // ==================== METHODES ===================== //
    /**
     * Méthode pour vérifier si une Box a une couleur accessible.
     * 
     * @return Pixel accessible ou Pixel vide
     * 
     * @since 0.1
     */
    private Pixel isBoxReachable() {
        if (this.box == null) {
            return null;
        }

        for (int x = 0; x < this.level.getLevelImage().getWidth(); x++) {
            for (int y = 0; y < this.level.getLevelImage().getHeight(); y++) {
                Pixel pixel = new Pixel(this.level.getLevelImage().getRGB(x, y), x, y);
                if (this.box.getPixel().equals(pixel) && this.isPixelReachable(pixel)) {
                    return pixel;
                }
            }
        }

        return new Pixel();
    }

    /**
     * Méthode pour vérifier si un Pixel est accessible.
     * 
     * @param pixel Pixel
     * 
     * @return Oui ou non
     * 
     * @since 0.1
     */
    private boolean isPixelReachable(Pixel pixel) {
        int width = this.level.getLevelImage().getWidth();
        int height = this.level.getLevelImage().getHeight();

        int x = pixel.getX();
        int y = pixel.getY();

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
     * Entrée du Thread.
     * Cherche des pixels accessibles appartenant à la Box, s'occupe de les effacer 
     * et refresh l'interface graphique jusqu'à ce que la Box soit vide.
     */
    @Override
    public void run() {
        while (this.box.getRest() > 0 && this.scene.getLevel() == this.level) {
            Pixel pixel;

            synchronized (this.level.getLevelImage()) {
                pixel = this.isBoxReachable();

                if (pixel != null && !pixel.isEmpty()) {
                    this.level.getLevelImage().setRGB(pixel.getX(), pixel.getY(), Pixel.EMPTY_BITS);
                    this.box.decrementeRest();
                } else {
                    pixel = null;
                }
            }

            if (pixel == null) {
                if (!this.box.isBlocked()) {
                    this.box.setBlocked(true);
                    Platform.runLater(() -> this.scene.refresh());
                }
                try {
                    Thread.sleep(50);
                } catch (InterruptedException _) {
                    Thread.currentThread().interrupt();
                    return;
                }
                continue;
            }

            if (this.box.isBlocked()) {
                this.box.setBlocked(false);
            }

            Platform.runLater(() -> this.scene.refresh());

            try {
                Thread.sleep(BoxController.DELAY);
            } catch (InterruptedException _) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        if (this.scene.getLevel() == this.level) {
            Platform.runLater(() -> {
                if (this.box.getRest() == 0) {
                    this.controller.removeEmptyBox(this.box);
                }
                this.scene.refresh();
            });
        }
    }
}
