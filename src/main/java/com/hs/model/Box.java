package com.hs.model;

/**
 * Classe Box permettant de représenter les boîtes contenant les insectes.
 * 
 * @since 0.1
 * 
 * @version 0.1
 */
public class Box {

    // ==================== ATTRIBUTS ==================== //

    /** Valeur indiquant le nombre maximal d'insecte par boîte */public static final int MAX_INSECT = 200;
    
    /** Pixel correspondant */private final Pixel pixel;
    /** Nombre d'insecte restant */private int rest;
    /** Indication d'activité */private boolean isActive;
    /** Indication de boite bloquée ou non*/ private boolean blocked = false;

    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur d'une Box.
     * 
     * @param pixel Pixel associé
     * @param rest Nombre d'insecte restant
     * 
     * @since 0.1
     */
    public Box(Pixel pixel, int rest) {
        this.pixel = pixel;
        this.rest = rest;
        this.isActive = false;
    }

    // ==================== ACCESSEURS =================== //

    /**
     * Getter de l'état de blocage.
     * 
     * @return true si la boite est bloquée, false sinon.
     * 
     * @since 0.2
     */
    public boolean isBlocked() {
        return this.blocked;
    }

    /**
     * Setter de l'état de blocage.
     * 
     * @param blocked
     * 
     * @since 0.2
     */
    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }

    /**
     * Getter du pixel.
     * 
     * @return Le pixel
     * 
     * @since 0.1
     */
    public Pixel getPixel() {
        return this.pixel;
    }

    /**
     * Getter du nombre d'insecte restant.
     * 
     * @return Le nombre restant
     * 
     * @since 0.1
     */
    public int getRest() {
        return this.rest;
    }

    /**
     * Setter du nombre d'insecte restant.
     * 
     * @since 0.1
     */
    public void decrementeRest() {
        this.rest = Math.max(0, this.rest - 1);
    }

    /**
     * Getter de l'indication d'activité.
     * 
     * @return L'indication d'activité
     * 
     * @since 0.1
     */
    public boolean isActive() {
        return this.isActive;
    }

    /**
     * Setter de l'indication d'activité.
     * 
     * @since 0.1
     */
    public void setActive() {
        this.isActive = true;
    }

    // ==================== METHODES ===================== //

    // =============== METHODES REDEFINIES =============== //

    /**    (non-Javadoc)
     * Représentation textuelle d'une Box.
     * 
     * @see java.lang.Object#toString()
     * 
     * @since 0.1
     */
    @Override
    public String toString() {
        return "{" + this.pixel.toString() + " : " + this.rest + ", active : " + this.isActive + "}";
    }
}
