package com.hs.controller;

import com.hs.app.UserConfig;
import com.hs.model.Box;
import com.hs.model.GameModel;
import com.hs.model.Level;
import com.hs.model.Pixel;
import com.hs.view.GameViewJFX;
import com.hs.view.LevelScene;

/**
 * Classe GameController gérant le controller du jeu.
 * 
 * @since 0.1
 * 
 * @version 0.2
 */
public final class GameController {

    // ==================== ATTRIBUTS ==================== //

    /** GameModel principal */private final GameModel model;
    /** GameView principale */private final GameViewJFX view;
    
    /** Controlleur du niveau */private final LevelController levelController;

    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur de GameController.
     * Initialise tous les algorithmes du jeu.
     * 
     * @param model GameModel principal
     * @param view GameView principale
     * 
     * @since 0.2
     */
	public GameController(GameModel model, GameViewJFX view) {
		this(model, view, new LevelController());
	}

	/**
	 * Constructeur de GameController.
	 * 
	 * @param model GameModel principal
	 * @param view GameView principale
	 * @param levelController LevelController du Level
	 * 
	 * @since 0.3
	 */
    protected GameController(GameModel model, GameViewJFX view, LevelController levelController) {
        this.model = model;
        this.view = view;
        this.levelController = levelController;
        this.view.setController(this);
    }

    // ==================== ACCESSEURS =================== //

    /**
     * Getter du GameModel.
     * 
     * @return GameModel principal
     * 
     * @since 0.1
     */
    public GameModel getModel() {
        return this.model;
    }

    /**
     * Getter du LevelController.
     * 
     * @return LevelController 
     * 
     * @since 0.2
     */
    public LevelController getLevelController() {
        return this.levelController;
    }

    // ==================== METHODES ===================== //

    /**
     * Méthode pour organiser les Box au début du Level.
     * 
     * @param level Niveau en cours
     * 
     * @since 0.1
     */
    public void organizeBoxOrder(Level level) {
        this.levelController.setLevel(level);
        this.levelController.organizeBoxOrder();
    }

    /**
	 * Méthode pour utiliser une Box
	 * 
	 * @param box   Box choisie
	 * @param scene LevelScene actuelle
	 * 
	 * @since 0.1
	 */
	public void chooseBox(Box box, LevelScene scene) {
		this.levelController.chooseBox(box, scene);
	}

    /**
     * Méthode pour recommencer un Level.
     * 
     * @return Level recommencé
     * 
     * @since 0.1
     */
	public Level restartLevel() {
		return this.levelController.restartLevel();
	}

	/**
	 * Méthode pour sauvegarder la progression.
	 * 
	 * @return Numéro du nouveau Level
	 * 
	 * @since 0.2
	 */
    public int saveNextLevel() {
        int currentLevel = this.levelController.getLevel().getLevelNumber();
        int nextLevel = currentLevel + 1;

        if (nextLevel > UserConfig.getValue(UserConfig.Parameter.LEVEL_VALUE) && nextLevel <= GameModel.NUMBER_LEVELS) {
            UserConfig.addValue(UserConfig.Parameter.LEVEL_VALUE, nextLevel);
        }
        
        return nextLevel;
    }

    /**
     * Charge le niveau suivant.
     * 
     * @since 0.2
     */
    public void loadNextLevel() {
        int nextLevel = this.saveNextLevel();

        if (nextLevel <= GameModel.NUMBER_LEVELS) {
            this.view.setLevelScene(nextLevel);
            this.view.setScene(this.view.getLevelScene());
        } else {
            this.view.getLevelsScene().refresh();
            this.view.setScene(this.view.getLevelsScene());
        }
    }
    
    /**
     * Vérifie si le joueur a gagné.
     * 
     * @return true si tous les pixels sont recouverts, false sinon
     * @since 0.2
     */
	public boolean isVictory() {
		return this.levelController.isVictory();
	}

    /**
     * Vérifie si le joueur a perdu.
     * 
     * @return true si défaite, false sinon
     * @since 0.2
     */
	public boolean isDefeat() {
		return this.levelController.isDefeat();
	}

	/**
	 * Méthode pour ajouter de l'argent au joueur.
	 * 
	 * @since 0.2
	 */
	public void winCoins() {
		UserConfig.addValue(UserConfig.Parameter.COINS_VALUE, Level.REWARD);
	}
	
	/**
	 * Méthode pour acheter un bonus
	 * 
	 * @param cost Coût en pièces
	 * 
	 * @return true si le bonus a été acheté, false sinon
	 * 
	 * @since 0.2
	 */
	public boolean buyBonus(int cost) {
		int userCoins = UserConfig.getValue(UserConfig.Parameter.COINS_VALUE);

		if (userCoins >= cost) {
			UserConfig.addValue(UserConfig.Parameter.COINS_VALUE, -cost);
			return true;
		}
		return false;
	}

	/**
	 * Méthode pour supprimer tous les Pixels d'une couleur
	 * 
	 * @param pixel Pixel à supprimer
	 * 
	 * @return true si l'opération a été effectué
	 * 
	 * @since 0.2
	 */
	public boolean removePixels(Pixel pixel) {
		return (pixel != null)
				&& (!pixel.isEmpty())
				&& (this.levelController.removePixels(pixel));
	}
}
