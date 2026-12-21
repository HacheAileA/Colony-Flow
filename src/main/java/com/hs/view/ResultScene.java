package com.hs.view;

import com.hs.controller.SoundController;
import com.hs.model.Level;
import com.hs.utils.ImageLoader;
import com.hs.utils.ImagePainter;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/**
 * Classe ResultScene permettant d'afficher le résultat d'un Level.
 * 
 * @since 0.2
 * 
 * @version 0.2
 */
public final class ResultScene extends HSScene {

	// ================ CLASSES INTERNES ================= //

	/**
	 * Enum GameResult pour connaître le résultat d'un Level.
	 * 
	 * @since 0.2
	 */
	enum GameResult {
		VICTORY,
		DEFEAT
	}

	// ==================== ATTRIBUTS ==================== //

    /** Résultat du Level */private final GameResult result;
    /** LevelScene du Level */private final LevelScene scene;
    
    // ================== CONSTRUCTEURS ================== //
    
    /**
     * Constructeur de ResultScene.
     * 
     * @param view      GameViewJFX principale
     * @param result    Résultat du Level
     * @param scene     Scene du Level
     * 
     * @since 0.2
     */
    protected ResultScene(GameViewJFX view, GameResult result, LevelScene scene) {
        super(view);
        this.result = result;
        this.scene = scene;
    }

    // ==================== METHODES ===================== //

    /**
     * Méthode de création de la section du haut.
     * 
     * @return Section du haut
     * 
     * @since 0.2
     */
	private VBox createTitleSection() {
		Label levelNumberLabel = new Label("NIVEAU " + (String.valueOf(this.scene.getLevel().getLevelNumber())));
		levelNumberLabel.getStyleClass().add("result-level-label");

		Label resultTypeLabel = new Label(this.result == GameResult.VICTORY ? "TERMINÉ" : "PERDU !");
		resultTypeLabel.getStyleClass().add("result-type-label");

		VBox group = new VBox(levelNumberLabel, resultTypeLabel);
		group.setAlignment(Pos.CENTER);
		group.getStyleClass().add("result-overlay-box");
		group.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);

		return group;
	}
	
	/**
     * Méthode de création de la section de la récompense.
     * 
     * @return Section de la récompense
     * 
     * @since 0.2
     */
	private VBox createRewardSection() {
		if (this.result == GameResult.DEFEAT) {
			return new VBox();
		}
		Label rewardTitleLabel = new Label("RECOMPENSE");
		rewardTitleLabel.getStyleClass().add("result-reward-title-label");

		Label rewardValueLabel = new Label(String.valueOf(Level.REWARD));
		rewardValueLabel.getStyleClass().add("result-reward-value-label");
		rewardValueLabel.setGraphic(ImagePainter.drawInCanvas(39.74, 29, ImageLoader.getUrl("/images/coins.png")));
		rewardValueLabel.setContentDisplay(ContentDisplay.LEFT);

		VBox group = new VBox(rewardTitleLabel, rewardValueLabel);
		group.setAlignment(Pos.CENTER);
		group.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);

		return group;
	}

    /**
     * Méthode de création de la section des Buttons.
     * 
     * @return Section des Buttons
     * 
     * @since 0.2
     */
    private VBox createButtonSection() {
        Button resultButton = new Button(this.result == GameResult.VICTORY ? "CONTINUER" : "RECOMMENCER");

        resultButton.setOnAction(this.result == GameResult.VICTORY
                ? e -> this.eventLoadNextLevel()
                : e -> this.eventRestartLevel());
        resultButton.getStyleClass().add("nav-button");

        VBox group = new VBox(resultButton);
        group.setAlignment(Pos.CENTER);

        return group;
    }
    
    // =============== METHODES REDEFINIES =============== //

    @Override
    protected void createComponents() {
		VBox titleSection = this.createTitleSection();
		VBox rewardSection = this.createRewardSection();
        VBox buttonSection = this.createButtonSection();

        StackPane menu = new StackPane(titleSection, rewardSection, buttonSection);
        menu.setAlignment(Pos.CENTER);
        menu.getStyleClass().add("result-scene");
        menu.setMinSize(0, 0);
        menu.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        menu.prefWidthProperty().bind(super.getParent().widthProperty().multiply(0.40));
        menu.prefHeightProperty().bind(super.getParent().heightProperty().multiply(0.40));

		StackPane.setAlignment(titleSection, Pos.TOP_CENTER);
		titleSection.prefWidthProperty().bind(menu.widthProperty().multiply(0.75));
		titleSection.translateYProperty().bind(titleSection.heightProperty().multiply(-0.5));
		
		StackPane.setAlignment(rewardSection, Pos.CENTER);

        StackPane.setAlignment(buttonSection, Pos.BOTTOM_CENTER);
        buttonSection.translateYProperty().bind(menu.heightProperty().multiply(0.290));

        super.getParent().setCenter(menu);
    }

    @Override
    protected void setupLayout() {
		this.createComponents();
		
		SoundController.playSound(this.result == GameResult.VICTORY ? "Victory" : "Defeat");
		if (this.result == GameResult.VICTORY) {
			super.getView().getController().saveNextLevel();
		}
    }

    @Override
    public void refresh() {
        // Empty
    }

    // ==================== EVENEMENTS =================== //

    /**
     * Evénement quand on clique sur le bouton pour recommencer le Level.
     * 
     * @since 0.2
     */
	private void eventRestartLevel() {
		this.scene.setLevel(super.getView().getController().restartLevel());
		super.getView().setScene(this.scene);
	}

	/**
	 * Evénement pour charger le prochain Level.
	 * 
	 * @since 0.2
	 */
    private void eventLoadNextLevel() {
        super.getView().getController().loadNextLevel();
    }
}
