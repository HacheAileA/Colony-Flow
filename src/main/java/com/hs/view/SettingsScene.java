package com.hs.view;

import javafx.geometry.Dimension2D;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.util.StringConverter;

import com.hs.app.UserConfig;
import com.hs.controller.SoundController;

/**
 * Classe SettingsScene permettant d'afficher les paramètres.
 * 
 * @since 0.2
 * 
 * @version 0.2
 */
public final class SettingsScene extends HSScene {

    // ==================== ATTRIBUTS ==================== //

    /**Scene précédente */protected HSScene previousScene;
    
    // ================== CONSTRUCTEURS ================== //
    
    /**
     * Constructeur de SettingsScene.
     * 
     * @param view GameViewJFX principale
     * 
     * @since 0.2
     */
    public SettingsScene(GameViewJFX view) {
        super(view);
    }

    // ==================== ACCESSEURS =================== //

    /**
     * Setter de la Scene précédente.
     * 
     * @param scene Scene précédente
     * 
     * @since 0.2
     */
    protected void setPreviousScene(HSScene scene) {
        this.previousScene = scene;
    }

    // ==================== METHODES ===================== //

    /**
     * Méthode pour créer la zone de titre.
     * 
     * @return Zone de titre
     * 
     * @since 0.2
     */
    private VBox createTitleSection() {
        Label label = new Label("PARAMETRES");
        label.getStyleClass().add("title-label");

        VBox box = new VBox(label);
        for (Node node : box.getChildren()) {
            VBox.setMargin(node, new Insets(0, 0, 60, 0));
        }
        box.setAlignment(Pos.CENTER);

        return box;
    }

    /**
     * Méthode pour créer une ligne de paramètre.
     * 
     * @param text      Texte à afficher
     * @param isSound   Boolean pour la ligne du son
     * 
     * @return Ligne de paramètre
     * 
     * @since 0.2
     */
    private HBox createOptionBox(String text, boolean isSound) {
        Label label = new Label(text);
        label.getStyleClass().add("settings-option-label");
        label.setAlignment(Pos.CENTER_LEFT);

        Slider slider = (isSound)
                ? new Slider(0, 100, UserConfig.getValue(UserConfig.Parameter.SOUND_VALUE))
                : new Slider(0, 150, UserConfig.getValue(UserConfig.Parameter.ANIMATIONS_VALUE));
        slider.setShowTickLabels(true);
        slider.setLabelFormatter(new StringConverter<Double>() {
            @Override
            public String toString(Double value) {
                return value.intValue() + ((isSound)
                        ? "%"
                        : " ms");
            }

            @Override
            public Double fromString(String value) {
                return Double.valueOf(value.replace((isSound)
                        ? "%"
                        : " ms", ""));
            }
        });
        slider.valueProperty().addListener(e -> this.eventSaveValue(isSound, slider.getValue()));
        slider.getStyleClass().add("settings-options-box");
        slider.setMaxWidth(Double.MAX_VALUE);

        HBox box = new HBox(20, label, slider);
        box.setAlignment(Pos.CENTER);
        HBox.setHgrow(slider, Priority.ALWAYS);

        return box;
    }
    
    /**
     * Méthode pour créer la zone des boutons.
     * 
     * @return Zone des boutons
     * 
     * @since 0.2
     */
	private VBox createButtonsSection() {
		Button creditsButton = new Button("Crédits");
		Dimension2D creditsButtonSize = new Dimension2D(150, 20);
		creditsButton.setPrefSize(creditsButtonSize.getWidth(), creditsButtonSize.getHeight());
		creditsButton.setOnAction(e -> this.eventCredits());
		creditsButton.getStyleClass().add("settings-credits-button");
		
        Button backButton = new Button("RETOUR");
        Dimension2D backButtonSize = new Dimension2D(200, 40);
        backButton.setPrefSize(backButtonSize.getWidth(), backButtonSize.getHeight());
        backButton.setOnAction(e -> this.eventBack());
        backButton.getStyleClass().add("nav-button");

        VBox box = new VBox(creditsButton, backButton);
        for (Node node : box.getChildren()) {
            VBox.setMargin(node, new Insets(10, 0, 10, 0));
        }
        box.setAlignment(Pos.CENTER);

        return box;
    }

    // =============== METHODES REDEFINIES =============== //

    @Override
    protected void createComponents() {
        VBox titleSection = this.createTitleSection();
        HBox soundSection = this.createOptionBox("SON", true);
        HBox animationsSection = this.createOptionBox("ANIMATIONS", false);
        VBox buttonsSection = this.createButtonsSection();

        BorderPane.setMargin(titleSection, new Insets(15, 0, 0, 0));

        VBox localMenu = new VBox(soundSection, animationsSection);
        for (Node node : localMenu.getChildren()) {
            BorderPane.setAlignment(node, Pos.CENTER);
            VBox.setMargin(node, new Insets(10, 0, 10, 0));
        }
        localMenu.getStyleClass().add("settings-menu-box");
        localMenu.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        localMenu.setPadding(new Insets(20, 30, 20, 30));
        localMenu.setAlignment(Pos.CENTER);

        super.getParent().setTop(titleSection);
        super.getParent().setCenter(localMenu);
        super.getParent().setBottom(buttonsSection);
    }

    @Override
    protected void setupLayout() {
        this.createComponents();
        super.setAlreadyInit();
    }

    @Override
    public void refresh() {
        // Empty
    }

    // ==================== EVENEMENTS =================== //

    /**
     * Evenement lors du clic sur le bouton Retour.
     * 
     * @since 0.2
     */
    private void eventBack() {
        super.getView().setScene(this.previousScene);
    }

    /**
     * Evenement lors du changement de valeur d'un paramètre.
     * 
     * @param isSound   Boolean pour le son
     * @param value     Valeur à enregistrer
     * 
     * @since 0.2
     */
	private void eventSaveValue(boolean isSound, Double value) {
		UserConfig.setValue(isSound ? UserConfig.Parameter.SOUND_VALUE : UserConfig.Parameter.ANIMATIONS_VALUE,
				value.intValue());
		if (isSound) {
			SoundController.updateVolume();
		}
	}
	
	/**
     * Evenement lors du clic sur le bouton Crédits.
     * 
     * @since 0.2
     */
	private void eventCredits() {
		super.getView().setScene(super.getView().getCreditsScene());
	}
}
