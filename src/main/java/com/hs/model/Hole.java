package com.hs.model;

/** 
 * Classe représentant le trou central dans lequel les fourmis rapportent les pixels récoltés.
 * 
 * @since 0.2
 * 
 * @version 0.2
 */
public final class Hole {

    // ==================== ATTRIBUTS ==================== //

    /** Position horizontale du centre du trou */private double x;
    /** Position verticale du centre du trou */private double y;
    /** Rayon horizontal de l'ellipse du trou */private final double radiusX;
    /** Rayon vertical de l'ellipse du trou */private final double radiusY;
    /** Nombre total de pixels rapportés dans le trou */private int collectedCount;

    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur d'un Hole initialisant ses dimensions par défaut et son compteur à zéro.
     * 
     * @since 0.2
     */
    public Hole() {
        this.radiusX = 40.0;
        this.radiusY = 17.0;
        this.collectedCount = 0;
    }

    // ==================== ACCESSEURS =================== //

    /**
     * Getter de la position X du centre du trou.
     * 
     * @return Coordonnée X à l'écran
     * 
     * @since 0.2
     */
    public double getX() { 
        return this.x; 
    }

    /**
     * Getter de la position Y du centre du trou.
     * 
     * @return Coordonnée Y à l'écran
     * 
     * @since 0.2
     */
    public double getY() { 
        return this.y; 

    }

    /**
     * Getter du rayon horizontal du trou.
     * 
     * @return Rayon horizontal en pixels
     * 
     * @since 0.2
     */
    public double getRadiusX() { 
        return this.radiusX; 
    }

    /**
     * Getter du rayon vertical du trou.
     * 
     * @return Rayon vertical en pixels
     * 
     * @since 0.2
     */
    public double getRadiusY() { 
        return this.radiusY; 
    }

    /**
     * Getter du nombre de pixels récoltés dans le trou.
     * 
     * @return Nombre de pixels rapportés par les fourmis
     * 
     * @since 0.2
     */
    public int getCollectedCount() { 
        return this.collectedCount; 
    }

    /**
     * Met à jour les coordonnées du centre du trou à l'écran.
     * 
     * @param x Nouvelle coordonnée X à l'écran
     * @param y Nouvelle coordonnée Y à l'écran
     * 
     * @since 0.2
     */
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

	// ==================== METHODES ===================== //
	
    /**
     * Incrémente de 1 le compteur de pixels rapportés dans le trou.
     * 
     * @since 0.2
     */
    public void incrementCollected() {
        this.collectedCount++;
    }
}
