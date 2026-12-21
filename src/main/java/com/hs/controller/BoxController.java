package com.hs.controller;

import javafx.application.Platform;

import java.util.Arrays;
import java.util.Stack;

import com.hs.app.UserConfig;
import com.hs.model.Box;
import com.hs.model.Level;
import com.hs.model.Pixel;
import com.hs.view.LevelScene;

/**
 * Contrôleur gérant l'animation et la logique de suppressions des pixels d'une Box.
 * 
 * @since 0.2
 * 
 * @version 0.3
 */
public final class BoxController implements Runnable {

    // ==================== ATTRIBUTS ==================== //

    /** La box géréé par le contrôleur*/private final Box box;
    /**Le niveau en cours */private final Level level;
    /** Contrôleur principal du niveau */private final LevelController controller;
    /** La vue à actualiser */private final LevelScene scene;
	
	/** Longueur de l'image */private final int width;
	/** Largeur de l'image */private final int height;

	/** Pile des Pixels */private final Stack<Pixel> stack;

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

		this.width = this.level.getLevelImage().getWidth();
		this.height = this.level.getLevelImage().getHeight();

		this.stack = new Stack<>();
	}
	
	// ==================== ACCESSEURS =================== //
	
	/**
	 * Getter du Level
	 * 
	 * @return Level
	 * 
	 * @since 0.3
	 */
	protected Level getLevel() {
		return this.level;
	}

	// ==================== METHODES ===================== //

    /**
	 * Méthode pour vérifier si un Pixel est accessible.
	 * 
	 * @param pixel Pixel
	 * 
	 * @return Pixel accessible ou non
	 * 
	 * @since 0.1
	 */
	protected boolean isPixelReachable(Pixel pixel) {
		int x = pixel.getX();
		int y = pixel.getY();

		if (x <= 0 || x >= this.width - 1 || y <= 0 || y >= this.height - 1) {
			return true;
		}

		int[][] tabs = { { x, y - 1 }, { x, y + 1 }, { x - 1, y }, { x + 1, y } };
		return Arrays.stream(tabs).anyMatch(tab -> {
			int rgb = this.level.getLevelImage().getRGB(tab[0], tab[1]);
			return new Pixel(rgb).isEmpty();
		});
	}

	/**
	 * Méthode pour ajouter à la pile les voisins du pixel.
	 * 
	 * @param pixel Pixel actuel
	 * 
	 * @since 0.3
	 */
	private void searchPixels(Pixel pixel) {
		int[][] tabs = { { 0, -1 }, { 0, 1 }, { -1, 0 }, { 1, 0 } };

		for (int[] tab : tabs) {
			int voisinX = pixel.getX() + tab[0];
			int voisinY = pixel.getY() + tab[1];
			if (voisinX < 0 || voisinX >= this.width || voisinY < 0 || voisinY >= this.height) {
				continue;
			}

			Pixel voisin = new Pixel(this.level.getLevelImage().getRGB(voisinX, voisinY), voisinX, voisinY);
			if (pixel.equals(voisin)) {
				this.stack.push(voisin);
			}
		}
	}

	/**
	 * Méthode pour effectuer un parcours en profondeur pour choisir les pixels.
	 * 
	 * @return Pixel actuel
	 * 
	 * @since 0.3
	 */
	private Pixel parcoursDFS() {
		while (!this.stack.isEmpty()) {
			Pixel popped = this.stack.pop();
			Pixel pixel = new Pixel(this.level.getLevelImage().getRGB(popped.getX(), popped.getY()), popped.getX(), popped.getY());
			if (this.box.getPixel().equals(pixel) && this.isPixelReachable(pixel)) {
				this.searchPixels(pixel);
				return pixel;
			}
		}

		for (int x = 0; x < this.width; x++) {
			for (int y = 0; y < this.height; y++) {
				Pixel pixel = new Pixel(this.level.getLevelImage().getRGB(x, y), x, y);
				if (this.box.getPixel().equals(pixel) && this.isPixelReachable(pixel)) {
					this.searchPixels(pixel);
					return pixel;
				}
			}
		}

		return new Pixel();
	}
	
	// =============== METHODES REDEFINIES =============== //

    /** 
	 * Entrée du Thread.
	 * Cherche des pixels accessibles appartenant à la Box, s'occupe de les effacer 
	 * et refresh l'interface graphique jusqu'à ce que la Box soit vide.
	 * 
	 * @since 0.2
	 */
    @Override
    public void run() {
        while (this.box.getRest() > 0) {
            Pixel pixel;

            synchronized (this.level.getLevelImage()) {
                pixel = this.parcoursDFS();

                if (pixel != null && !pixel.isEmpty()) {
                    this.level.getLevelImage().setRGB(pixel.getX(), pixel.getY(), Pixel.EMPTY_PIXEL);
                    this.box.decrementeRest();
                } else {
                    pixel = null;
                }
            }

            if (pixel == null) {
                if (!this.box.isActive()) {
                    this.box.setActive(true);
                }
                try {
                    Thread.sleep(UserConfig.getValue(UserConfig.Parameter.ANIMATIONS_VALUE));
                } catch (InterruptedException _) {
                    Thread.currentThread().interrupt();
                    return;
                }
                continue;
            }

            if (this.box.isActive()) {
                this.box.setActive(false);
            }

            final Pixel targetPixel = pixel;
            Platform.runLater(() -> {
                this.scene.spawnAnt(this.box, targetPixel);
                this.scene.refreshBox(this.box);
            });

            try {
                Thread.sleep(UserConfig.getValue(UserConfig.Parameter.ANIMATIONS_VALUE));
            } catch (InterruptedException _) {
                return;
            }
        }

        if (this.scene.getLevel() == this.level) {
            Platform.runLater(() -> {
                if (this.box.getRest() == 0) {
                    this.controller.removeEmptyBox(this.box);
                }
                this.scene.setupLayout();
            });
        }
    }
}
