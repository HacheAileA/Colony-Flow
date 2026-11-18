package com.hs.view;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;

/**
 * Classe abstraite HSScene permettant de créer des Scenes à partir d'un modèle.
 * 
 * @since 0.1
 * 
 * @version 0.2
 */
public abstract class HSScene extends Scene {

    // ==================== ATTRIBUTS ==================== //

    /** GameViewJFX principale */private final GameViewJFX view;

    /** Indicateur de déja initialisé */private boolean alreadyInit;

    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur de HSScene.
     * 
     * @param view GameViewJFX principale
     * 
     * @since 0.2
     */
    protected HSScene(GameViewJFX view) {
        super(new BorderPane());

        this.view = view;
        this.alreadyInit = false;

        this.getStylesheets().add(this.getClass().getResource("/styles/box.css").toExternalForm());
        this.getStylesheets().add(this.getClass().getResource("/styles/button.css").toExternalForm());
        this.getStylesheets().add(this.getClass().getResource("/styles/label.css").toExternalForm());
        this.getStylesheets().add(this.getClass().getResource("/styles/scene.css").toExternalForm());
        this.getStylesheets().add(this.getClass().getResource("/styles/text.css").toExternalForm());

        this.getParent().getStyleClass().add("background-scene");
    }

    // ==================== ACCESSEURS =================== //

    /**
     * Getter de la GameViewJFX principale.
     * 
     * @return La GameViewJFX principale
     * 
     * @since 0.2
     */
    protected GameViewJFX getView() {
        return this.view;
    }

    /**
     * Getter de l'initialisation de la Scene.
     * 
     * @return L'indication d'initialisation
     * 
     * @since 0.1
     */
    protected boolean hasAlreadyInit() {
        return this.alreadyInit;
    }

    /**
     * Setter de l'initialisation de la Scene.
     * 
     * @since 0.1
     */
    protected void setAlreadyInit() {
        this.alreadyInit = true;
    }

    /**
     * Getter du conteneur parent.
     * 
     * @return Le conteneur parent
     * 
     * @since 0.1
     */
    protected BorderPane getParent() {
        return (BorderPane) this.getRoot();
    }

    // ==================== METHODES ===================== //

    /**
     * Méthode de création des composants.
     * 
     * @since 0.2
     */
    protected abstract void createComponents();

    /**
     * Méthode de création et d'organisation des composants.
     * 
     * @since 0.2
     */
    protected abstract void setupLayout();

    /**
     * Méthode pour rafraîchir l'affichage de la scène des niveaux.
     * 
     * @since 0.2
     */
    public abstract void refresh();
}
