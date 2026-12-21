package com.hs.model;

/**
 * Classe Bonus permettant de représenter les différents Bonus du jeu.
 * 
 * @since 0.2
 * 
 * @version 0.2
 */
public final class Bonus {

	// ================ CLASSES INTERNES ================= //
	
	/**
	 * Enumération BonusType qui définit les différents bonus du jeu.
	 * 
	 * @since 0.2
	 * 
	 * @version 0.2
	 */
	public enum BonusType {
		BOX_SLOT("Débloque un emplacement de Box en plus", 40),
		PIXELS_CLEAR("Supprime tout les Pixels d'une couleur choisie", 100);

		/** Nom du Bonus */private final String description;
		/** Coût en pièces */private final Integer cost;

		/**
		 * Constructeur d'un BonusType.
		 * 
		 * @param description Description
		 * @param cost Coût
		 * 
		 * @since 0.2
		 */
		private BonusType(String description, Integer cost) {
			this.description = description;
			this.cost = cost;
		}
	}
	
	// ==================== ATTRIBUTS ==================== //
	
	/** Type du Bonus */private final BonusType type;
	
	// ================== CONSTRUCTEURS ================== //

	/**
	 * Constructeur d'un Bonus.
	 * 
	 * @param type Type du Bonus
	 * 
	 * @since 0.2
	 */
	public Bonus(BonusType type) {
		this.type = type;
	}

	// ==================== ACCESSEURS =================== //

	/**
	 * Getter dy type.
	 * 
	 * @return Type
	 * 
	 * @since 0.2
	 */
	public BonusType getType() {
		return this.type;
	}

	/**
	 * Getter de la description.
	 * 
	 * @return Texte
	 * 
	 * @since 0.2
	 */
	public String getDescription() {
		return this.type.description;
	}

	/**
	 * Getter du coût.
	 * 
	 * @return Coût
	 * 
	 * @since 0.2
	 */
	public Integer getCost() {
		return this.type.cost;
	}
}
