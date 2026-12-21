package com.hs.model;

/**
 * Classe Pixel permettant de représenter un pixel avec une couleur, un indicateur de cible et des coordonnées.
 * 
 * @since 0.1
 * 
 * @version 1.0
 */
public final class Pixel {

	// ================ CLASSES INTERNES ================= //

	/**
	 * Classe Coordonnees pour représenter une position dans l'image.
	 * 
	 * @since 0.2
	 * 
	 * @version 0.2
	 */
    private class Coordonnees {
        
        /** Coordonnée X */private final int x;
		/** Coordonnée Y */private final int y;

		/**
		 * Constructeur de Coordonnees
		 * 
		 * @param x Coordonnée X
		 * @param y Coordonnée Y
		 * 
		 * @since 0.2
		 */
        private Coordonnees(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
    
    // ==================== ATTRIBUTS ==================== //

    /** Couleur avec 8-bits de précision */private int bits;
    /** Coordonnées dans l'image du niveau */private final Coordonnees coordonnees;
    
    /** Pixel vide */public static final int EMPTY_PIXEL = -1;
    /** Pixel sans couleur */public static final int EMPTY_BITS = 0;

    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur d'un Pixel vide.
     * 
     * @since 0.1
     */
    public Pixel() {
        this(EMPTY_PIXEL);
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
		this.coordonnees = null;
	}

	/**
	 * Constructeur d'un Pixel.
	 * 
	 * @param bits Représentation d'une couleur
	 * @param x Coordonnée X
	 * @param y Coordonnée Y
	 * 
	 * @since 0.2
	 */
    public Pixel(int bits, int x, int y) {
        this.bits = bits;
        this.coordonnees = new Coordonnees(x, y);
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
     * Getter du rouge.
     * 
     * @return Le rouge
     * 
     * @since 0.2
     */
    public int getRed() {
        return (this.bits >> 16) & 0xFF;
    }

    /**
     * Getter du vert.
     * 
     * @return Le vert
     * 
     * @since 0.2
     */
    public int getGreen() {
        return (this.bits >> 8) & 0xFF;
    }

    /**
     * Getter du bleu.
     * 
     * @return Le bleu
     * 
     * @since 0.2
     */
    public int getBlue() {
        return this.bits & 0xFF;
    }

    /**
     * Getter de "est vide".
     * 
     * @return L'indicateur de validité
     * 
     * @since 0.1
     */
    public boolean isEmpty() {
        return this.bits == EMPTY_PIXEL || this.bits == EMPTY_BITS;
    }

    /**
     * Setter de "est vide".
     * 
     * @since 0.1
     */
    public void setEmpty() {
        this.bits = EMPTY_PIXEL;
    }

    /**
     * Getter de la Coordonnee X.
     * 
     * @return Coordonnee x
     * 
     * @since 0.2
     */
    public int getX() {
        return (this.coordonnees != null) ? this.coordonnees.x : -1;
    }

    /**
     * Getter de la Coordonnee Y.
     * 
     * @return Coordonnee y
     * 
     * @since 0.2
     */
    public int getY() {
        return (this.coordonnees != null) ? this.coordonnees.y : -1;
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
	
	/**	(non-Javadoc)
	 * Représentation textuelle d'un Pixel.
	 * 
	 * @see java.lang.Object#toString()
	 * 
	 * @since 1.0
	 */
	@Override
	public String toString() {
		return "(bits :" + this.getBits() + ", x: " + this.getX() + ", y: " + this.getY() + ")";
	}
}
