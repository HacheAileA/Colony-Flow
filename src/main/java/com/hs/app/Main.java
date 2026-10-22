package com.hs.app;

import com.hs.controller.GameController;
import com.hs.model.GameModel;
import com.hs.view.GameView;

/**
 * Classe Main pour lancer le jeu.
 * 
 * @since 0.1
 * 
 * @version 0.1
 */
public final class Main {

    // ==================== ATTRIBUTS ==================== //

    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur privé pour résoudre le warning de Javadoc.
     */
    private Main() {
    }

    // ==================== METHODES ===================== //
    
    /**
     * Méthode main par défaut.
     * 
     * @param args Arguments du programme.
     * 
     * @since 0.1
     */
    public static void main(String[] args) {
        GameModel model = new GameModel();
        GameView view = new GameView(model);
        GameController controller = new GameController(model, view);

        model.setView(view);
        view.setController(controller);
    }
}