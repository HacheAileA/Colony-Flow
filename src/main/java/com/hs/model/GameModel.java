package com.hs.model;

import java.util.ArrayList;
import java.util.List;
import java.io.File;

/**
 * Classe GameController gérant le modèle du jeu.
 * 
 * @since 0.1
 * 
 * @version 0.1
 */
public final class GameModel {

    // ==================== ATTRIBUTS ==================== //
    
    /** Nombre de niveaux totaux */public static final int NUMBER_LEVELS = countLevels();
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
     * Getter de la liste des Levels.
     * 
     * @return La liste des Levels
     * 
     * @since 0.1
     */
    public List<Level> getLevels() {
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

    /** Nombvre total de niveaux disponibles dans le jeu
     * 
     * @return le nombre de niveaux, ou 1 par défaut.
     * @since 0.2
     */
    private static int countLevels(){
        File levelsFolder = new File("src/main/resources/levels");
        if (levelsFolder.exists()&& levelsFolder.isDirectory()){
            File [] files = levelsFolder.listFiles();
            if(files!=null){
                return files.length;
            }
        }
        return 1;
    }

    // =============== METHODES REDEFINIES =============== //
}
