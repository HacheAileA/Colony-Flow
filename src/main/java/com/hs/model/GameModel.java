package com.hs.model;

import com.hs.view.GameView;

/**
 * Classe GameController gérant le modèle du jeu.
 * 
 * @since 0.1
 * 
 * @version 0.1
 */
public final class GameModel {

    // ==================== ATTRIBUTS ==================== //

    /** GameView principale */public GameView view;

    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur de GameModel.
     * Initialise toutes les données du jeu.
     * 
     * @since 0.1
     */
    public GameModel() {
    }

    // ==================== ACCESSEURS =================== //
    
    /**
     * Setter de la GameView.
     * 
     * @param view GameView principale
     * 
     * @since 0.1
     */
    public void setView(GameView view) {
        this.view = view;
    }

    // ==================== METHODES ===================== //

    // =============== METHODES REDEFINIES =============== //
}
