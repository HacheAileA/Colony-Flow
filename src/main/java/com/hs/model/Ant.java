package com.hs.model;

import javafx.scene.paint.Color;

/**
 * Classe représentant une fourmi chargée de récolter un pixel et de le rapporter au trou.
 * 
 * @since 0.2
 * 
 * @version 0.3
 */
public final class Ant {

    // ================ CLASSES INTERNES ================= //

	/**
	 * Enumération State qui définit les 2 étapes du trajet d'une fourmi.
	 * 
	 * @since 0.2
	 * 
	 * @version 0.3
	 */
	public enum State {
		TO_PIXEL,
		TO_HOLE
	}
	
	// ==================== ATTRIBUTS ==================== //

    /** Position horizontale de la fourmi */private double x;
    /**Position verticale de la fourmi */private double y;
    /** Coordonnée X du pixel cible sur la grille */private final int targetPixelX;
    /** Coordonnée Y du pixel cible sur la grille */private final int targetPixelY;
    /**Couleur du pixel transporté par la fourmi */private final Color color;
    /**Angle d'orientation de la fourmi (en radians)*/private double angle;
    /**Animation des pattes */private double walkPhase;
	/** Etat courant de déplacement de la fourmi */private State state;
    
	// ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur d'une fourmi.
     * 
     * @param startX Position initiale X à l'écran
     * @param startY Position initiale Y à l'écran
     * @param targetPixelX Coordonnée X du pixel cible sur l'image
     * @param targetPixelY Coordonnée Y du pixel cible sur l'image
     * @param color Couleur du pixel associé
     * 
     * @since 0.2
     */
    public Ant(double startX, double startY, int targetPixelX, int targetPixelY, Color color) {
        this.x = startX;
        this.y = startY;
        this.targetPixelX = targetPixelX;
        this.targetPixelY = targetPixelY;
        this.color = color;
        this.angle = -Math.PI / 2;
        this.walkPhase = 0;
        this.state = State.TO_PIXEL;
    }

    // ==================== ACCESSEURS =================== //

    /**
     * Getter de la position X de la fourmi.
     * 
     * @return Coordonnée X à l'écran
     * 
     * @since 0.2
     */
    public double getX() { 
        return this.x; 
    }

    /**
     * Getter de la position Y de la fourmi.
     * 
     * @return Coordonnée Y à l'écran
     * 
     * @since 0.2
     */
    public double getY() { 
        return this.y; 
    }

    /**
     * Getter de la coordonnée X du pixel cible.
     * 
     * @return Coordonnée X sur la grille de l'image
     * 
     * @since 0.2
     */
    public int getTargetPixelX() { 
        return this.targetPixelX; 
    }

    /**
     * Getter de la coordonnée Y du pixel cible.
     * 
     * @return Coordonnée Y sur la grille de l'image
     * 
     * @since 0.2
     */
    public int getTargetPixelY() { 
        return this.targetPixelY; 
    }

    /**
     * Getter de la couleur du pixel transporté.
     * 
     * @return Couleur JavaFX du pixel
     * 
     * @since 0.2
     */
    public Color getColor() { 
        return this.color; 
    }

    /**
     * Getter de l'angle d'orientation de la fourmi.
     * 
     * @return Angle en radians
     * 
     * @since 0.2
     */
    public double getAngle() { 
        return this.angle; 
    }

    /**
     * Getter de la phase d'animation des pattes.
     * 
     * @return Valeur de la phase de marche
     * 
     * @since 0.2
     */
    public double getWalkPhase() { 
        return this.walkPhase; 
    }

    /**
     * Indique si la fourmi transporte actuellement un pixel vers le trou.
     * 
     * @return true si la fourmi est en phase de retour, false sinon
     * 
     * @since 0.2
     */
	public boolean isCarryingPixel() {
		return this.state == State.TO_HOLE;
	}
	
	// ==================== METHODES ===================== //

    /**
     * Avance la fourmi en fonction du temps réel écoulé depuis la dernière frame.
     * 
     * @param pixelScreenX  Coordonnée X du pixel cible
     * @param pixelScreenY  Coordonnée Y du pixel cible
     * @param holeX         Coordonnée X du centre du trou
     * @param holeY         Coordonnée Y du centre du trou
     * @param speedPxPerSec Vitesse de déplacement en pixels par seconde
     * @param dt            Temps écoulé depuis la frame précédente (en secondes)
     * 
     * @return true quand la fourmi est entrée dans le trou et peut être supprimée, false sinon
     * 
     * @since 0.3
     */
    public boolean update(double pixelScreenX, double pixelScreenY, double holeX, double holeY, double speedPxPerSec, double dt) {
        double destX = (this.state == State.TO_PIXEL) ? pixelScreenX : holeX;
        double destY = (this.state == State.TO_PIXEL) ? pixelScreenY : holeY;

        double dx = destX - this.x;
        double dy = destY - this.y;
        double dist = Math.hypot(dx, dy);

        if (dist > 0.001) {
            this.angle = Math.atan2(dy, dx);
        }
        this.walkPhase += 27.0 * dt;

        double step = speedPxPerSec * dt;
        if (dist <= step) {
            this.x = destX;
            this.y = destY;
            if (this.state == State.TO_PIXEL) {
                this.state = State.TO_HOLE;
                return false;
            }
            return true;
        }

        this.x += (dx / dist) * step;
        this.y += (dy / dist) * step;
        return false;
    }

    /**
     * Avance la fourmi d'une frame vers sa destination courante.
     * 
     * @param pixelScreenX Coordonnée X du pixel cible
     * @param pixelScreenY Coordonnée Y du pixel cible
     * @param holeX        Coordonnée X du centre du trou
     * @param holeY        Coordonnée Y du centre du trou
     * @param speed        Vitesse de déplacement en pixels par frame
     * 
     * @return true quand la fourmi est entrée dans le trou et peut être supprimée, false sinon
     * 
     * @since 0.2
     * 
     * @version 0.3
     */
    public boolean update(double pixelScreenX, double pixelScreenY, double holeX, double holeY, double speed) {
        return this.update(pixelScreenX, pixelScreenY, holeX, holeY, speed * 60.0, 1.0 / 60.0);
    }
}
