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
	 * 
	 * @since 0.1
	 */
    private Main() {
    }

    // ==================== METHODES ===================== //

    
    /**
     * Méthode main par défaut.
     * 
     * @since 0.1
     */
    public static void main() {
        UserConfig.initConfig();
        
        GameViewJFX.launch();
    }
}
