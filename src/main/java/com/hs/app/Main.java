package com.hs.app;
import com.hs.view.GameViewJFX;

/**
 * Classe Main pour lancer le jeu.
 * 
 * @since 0.1
 * 
 * @version 0.2
 */
public final class Main {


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
        UserConfig.initConfig();
        
        GameViewJFX.launch();
    }
}