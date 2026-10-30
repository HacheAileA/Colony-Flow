package com.hs.controller;

import com.hs.model.Box;
import com.hs.model.GameModel;
import com.hs.model.Level;
import com.hs.view.GameView;

/**
 * Classe GameController gérant le controller du jeu.
 * 
 * @since 0.1
 * 
 * @version 0.1
 */
public final class GameController {

    // ==================== ATTRIBUTS ==================== //

    /** GameModel principal */public final GameModel model;
    /** GameView principale */public final GameView view;
    
    /** Controlleur du niveau */private LevelController levelController;

    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur de GameController.
     * Initialise tous les algorithmes du jeu.
     * 
     * @param model GameModel principal
     * @param view GameView principale
     * 
     * @since 0.1
     */
    public GameController(GameModel model, GameView view) {
        this.model = model;
        this.view = view;

        this.levelController = new LevelController(this);
    }

    // ==================== ACCESSEURS =================== //

    public LevelController getLevelController() {
        return this.levelController;
    }

    // ==================== METHODES ===================== //

    /**
     * Méthode temporaire pour organiser les Box
     * (non fonctionnel)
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
     * @param box Box choisie
     * 
     * @since 0.1
     */
    public void chooseBox(Box box) {
        this.levelController.chooseBox(box);
    }

    // =============== METHODES REDEFINIES =============== //
}
