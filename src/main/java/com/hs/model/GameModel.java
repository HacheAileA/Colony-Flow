package com.hs.model;

import java.util.ArrayList;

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
    
    /** Nombre de niveaux totaux */public static final int NUMBER_LEVELS = 6;
    /** Liste des Levels */private final ArrayList<Level> levels;

    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur de GameModel.
     * Initialise toutes les données du jeu.
     * 
     * @since 0.1
     */
    public GameModel() {
        this.levels = new ArrayList<>(NUMBER_LEVELS);

        this.createLevels();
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

    /**
     * Getter de la liste des Levels.
     * 
     * @return La liste des Levels
     * 
     * @since 0.1
     */
    public ArrayList<Level> getLevels() {
        return this.levels;
    }

    // ==================== METHODES ===================== //

    /**
     * Méthode pour créer les niveaux.
     * 
     * @since 0.1
     */
    private void createLevels() {
        this.levels.add(null);
        for (int i = 1; i <= NUMBER_LEVELS; i++) {
            this.levels.add(new Level(i));
        }
    }

    // =============== METHODES REDEFINIES =============== //
}
