package com.hs.utils;

import javafx.scene.paint.Color;

/**
 * Classe ThemeColors permettant de récupérer le thème de couleur.
 * 
 * @since 0.1
 * 
 * @version 0.2
 */
public abstract class ThemeColors {

	// ================== CONSTRUCTEURS ================== //

	/**
	 * Constructeur privé pour résoudre le warning de Javadoc.
	 * 
	 * @since 0.2
	 */
	private ThemeColors() {
	}

	// ==================== ACCESSEURS =================== //

	// ==================== METHODES ===================== //
    
    /**
     * Méthode de récupération du thème de couleur.
     * 
     * @param color Couleur d'entrée
     * 
     * @return La couleur noire ou blanche
     * 
     * @since 0.2
     */
    public static boolean isLightColor(Color color) {
        if (color == null) {
            return false;
        }
        double luminance = (color.getRed() * 0.2126) + (color.getGreen() * 0.7152) + (color.getBlue() * 0.0722);

        return luminance >= 0.5;
    }
}
