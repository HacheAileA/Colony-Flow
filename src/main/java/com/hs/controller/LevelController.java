package com.hs.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

import com.hs.model.Box;
import com.hs.model.Level;
import com.hs.model.Pixel;
import com.hs.view.LevelScene;

import javafx.application.Platform;

import java.util.logging.Logger;


/**
 * Classe LevelController gérant la logique et le déroulement d'un niveau du jeu.
 * 
 * @since 0.1
 * 
 * @version 0.2
 */
public final class LevelController {

    // ==================== ATTRIBUTS ==================== //
    
    /** Niveau en cours */private Level level;

    /** Logger de la classe */private static final Logger LOGGER = Logger.getLogger(LevelController.class.getName());

    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur de LevelController.
     * 
     * @since 0.1
     */
    public LevelController() {
        this.level = null;
    }

    // ==================== ACCESSEURS =================== //

    /** Retourne le niveau en cours.
     * 
     * @return le level en cours.
     * 
     * @since 0.1
     */
	protected Level getLevel() {
		return this.level;
	}
	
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
                Pixel pixel = new Pixel(this.level.getLevelImage().getRGB(x, y), x, y);
                if (pixel.isEmpty()) {
                    continue;
                }
                pixels.add(pixel);
            }
        }

        Collections.shuffle(pixels);

        HashMap<Box, Integer> hiddenBoxes = new HashMap<>();
		ArrayList<Box> res = new ArrayList<>();

		pixels.forEach(pixel -> {
			int color = this.level.getLevelImage().getRGB(pixel.getX(), pixel.getY());
			this.level.getBoxHidden().stream()
					.filter(box -> box.getPixel().equals(new Pixel(color)) && hiddenBoxes.getOrDefault(box, 0) < box.getRest())
					.findFirst()
					.ifPresent(box -> {
						int count = hiddenBoxes.getOrDefault(box, 0);
						hiddenBoxes.put(box, count + 1);
						res.add(box);
					});
		});

        Collections.reverse(res);
    }

    /**
	 * Méthode d'action quand le joueur choisit une Box.
	 * 
	 * @param box   Box choisie
	 * @param scene LevelScene actuelle
	 * 
	 * @since 0.1
	 */
	protected void chooseBox(Box box, LevelScene scene) {
		if (box != null && !box.isActive() && !this.level.getBoxVisibles().contains(box) && this.level.getBoxHidden().contains(box)) {
			if (this.level.getBoxVisibles().size() < this.level.getNbBoxVisible()) {
				this.level.getBoxVisibles().add(box);
				this.level.getBoxHidden().remove(box);

                if (scene != null){
                    scene.refreshBoxSection();
                }

				LOGGER.info("Déplacement de la box : " + box);
				new Thread(new BoxController(box, this, scene)).start();
				
				Platform.runLater(() -> scene.refreshBox(box));
			} else {
				LOGGER.warning("Aucune place disponible pour la box : " + box);
			}
		} else {
			LOGGER.warning("Impossible de choisir la box : " + box);
		}
	}
    
    /** 
     * Retire une Box vide de la liste des visiblesBox
     * 
     * @param box La box à retirer.
     * 
     * @since 0.2
     */
    protected void removeEmptyBox(Box box) {
        this.level.getBoxVisibles().remove(box);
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

    /**
     * Vérifie si le joueur a gagné.
     * 
     * @return true si tous les pixels sont recouverts, false sinon
     * @since 0.2
     */
    protected boolean isVictory() {
        return this.level.getBoxVisibles().isEmpty() && this.level.getBoxHidden().isEmpty();
    }

    /**
     * Vérifie si le joueur a perdu.
     * 
     * @return true si défaite, false sinon
     * @since 0.2
     */
	protected boolean isDefeat() {
		long nbBoxActive = this.level.getBoxVisibles()
				.stream()
				.filter(box -> !box.isActive())
				.count();

		return (nbBoxActive == 0) && (this.level.getBoxVisibles().size() >= this.level.getNbBoxVisible());
	}

	/**
	 * Méthode pour supprimer tous les Pixels d'une couleur
	 * 
	 * @param pixel Pixel à supprimer
	 * 
	 * @return true si au moins un Pixel a été supprimé
	 * 
	 * @since 0.2
	 */
	protected boolean removePixels(Pixel pixel) {		
		for (int x = 0; x < this.level.getLevelImage().getWidth(); x++) {
			for (int y = 0; y < this.level.getLevelImage().getHeight(); y++) {
				Pixel p = new Pixel(this.level.getLevelImage().getRGB(x, y), x, y);
				if (p.isEmpty() || !p.equals(pixel)) {
					continue;
				}
				this.level.getLevelImage().setRGB(x, y, Pixel.EMPTY_PIXEL);
			}
		}
		
		return 	this.level.getBoxVisibles().removeIf(box -> box.getPixel().equals(pixel)) &&
				this.level.getBoxHidden().removeIf(box -> box.getPixel().equals(pixel));
	}
}
