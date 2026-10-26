package com.hs.model;

/**
 * Classe Pixel permettant de représenter un pixel avec une couleur et un indicateur de cible.
 * 
 * @since 0.1
 * 
 * @version 0.1
 */
public class Pixel {
    
    // ==================== ATTRIBUTS ==================== //

    /** Couleur avec 8-bits de précision */private final int bits;
    /** Pixel ciblé par un insecte */private boolean isTarget;
    
    /** Pixel vide */public static final int EMPTY_BITS = 0;

    // ================== CONSTRUCTEURS ================== //

    public Pixel() {
        this(0);
    }

    /**
     * Constructeur d'un Pixel.
     * 
     * @param bits Représentation d'une couleur
     * 
     * @since 0.1
     */
    public Pixel(int bits) {
        this.bits = bits;
        this.isTarget = false;
    }

    // ==================== ACCESSEURS =================== //

    /**
     * Getter de la couleur.
     * 
     * @return La couleur
     * 
     * @since 0.1
     */
    public int getBits() {
        return this.bits;
    }

    /**
     * Getter de "est ciblé par un insecte".
     * 
     * @return L'indicateur de cible
     * 
     * @since 0.1
     */
    public boolean hasTargeted() {
        return this.isTarget;
    }

    // ==================== METHODES ===================== //

    public boolean isEmptyPixel() {
        return this.bits == 0;
    }

    // =============== METHODES REDEFINIES =============== //

    /**    (non-Javadoc)
     * Méthode de comparaison de 2 Pixels.
     * 
     * @see java.lang.Object#equals(java.lang.Object)
     * 
     * @since 0.1
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Pixel)) {
            return false;
        }

        Pixel pixel = (Pixel) o;
        return this.bits == pixel.bits;
    }

    /**    (non-Javadoc)
     * Méthode de hash du Pixel.
     * 
     * @see java.lang.Object#hashCode()
     * 
     * @since 0.1
     */
    @Override
    public int hashCode() {
        return Integer.hashCode(this.bits);
    }
}
