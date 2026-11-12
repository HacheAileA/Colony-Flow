package com.hs.view;

import javafx.geometry.Dimension2D;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import com.hs.app.UserConfig;
import com.hs.model.GameModel;

/**
 * Classe SettingsScene permettant d'afficher les paramètres.
 * 
 * @since 0.2
 * 
 * @version 0.2
 */
public class SettingsScene extends HSScene {

    // ==================== ATTRIBUTS ==================== //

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

    // ==================== METHODES ===================== //

    private VBox createTitleSection() {
        Label titleLabel = new Label("PARAMETRES");
        titleLabel.getStyleClass().add("settings-title-label");

        Button menuButton = new Button("Menu");
        Dimension2D buttonSize = new Dimension2D(200, 40);
        menuButton.setPrefSize(buttonSize.getWidth(), buttonSize.getHeight());
        menuButton.setOnAction(e -> this.eventHome());
        menuButton.getStyleClass().add("nav-button");

        VBox titleGroup = new VBox(titleLabel, menuButton);
        for (Node node : titleGroup.getChildren()) {
            VBox.setMargin(node, (node instanceof Label) ? new Insets(0, 0, 60, 0) : new Insets(10, 0, 10, 0));
        }
        titleGroup.setAlignment(Pos.CENTER);

        return titleGroup;
    }
    /**
     * Méthode pour créer la ligne concernant la modification du niveau atteint.
     * 
     * @return Ligne de paramètre
     * 
     * @since 0.2
     */
    private HBox createLevelSection() {
        Label levelLabel = new Label("Dernier niveau");
        TextField levelField = new TextField("");
        Button okButton = new Button("OK");

        levelField.setPromptText("Entrez un niveau");
        okButton.setOnAction(e -> this.eventSaveLevel(levelField.getText()));

        HBox levelGroup = new HBox(20, levelLabel, levelField, okButton);
        levelGroup.setAlignment(Pos.CENTER);

        return levelGroup;
    }

    /**
     * Méthode pour créer la ligne concernant la modification du son.
     * 
     * @return Ligne de paramètre
     * 
     * @since 0.2
     */
    private HBox createSoundSection() {
        ToggleGroup soundOptionGroup = new ToggleGroup();

        Label soundLabel = new Label("Activer le son");
        RadioButton soundYesButton = new RadioButton("Oui");
        RadioButton soundNoButton = new RadioButton("Non");

        soundYesButton.setOnAction(e -> this.eventSaveSound(true));
        soundNoButton.setOnAction(e -> this.eventSaveSound(false));

        soundYesButton.setSelected(true);

        soundYesButton.setToggleGroup(soundOptionGroup);
        soundNoButton.setToggleGroup(soundOptionGroup);

        HBox soundGroup = new HBox(20, soundLabel, soundYesButton, soundNoButton);
        soundGroup.setAlignment(Pos.CENTER);

        return soundGroup;
    }
    
    /**
     * Méthode pour créer la ligne concernant la modification de la durée des animations.
     * 
     * @return Ligne de paramètre
     * 
     * @since 0.2
     */
    private HBox createAnimationsSection() {
        ToggleGroup animationsOptionGroup = new ToggleGroup();

        Label animationsLabel = new Label("Durée des animations");
        RadioButton animationsSlowButton = new RadioButton("50ms");
        RadioButton animationsMediumButton = new RadioButton("10ms");
        RadioButton animationsSpeedButton = new RadioButton("5ms");
        RadioButton animationsUltraSpeedutton = new RadioButton("0ms");

        animationsSlowButton.setOnAction(e -> this.eventSaveAnimationsDelay(50));
        animationsMediumButton.setOnAction(e -> this.eventSaveAnimationsDelay(10));
        animationsSpeedButton.setOnAction(e -> this.eventSaveAnimationsDelay(5));
        animationsUltraSpeedutton.setOnAction(e -> this.eventSaveAnimationsDelay(0));

        animationsSpeedButton.setSelected(true);

        animationsSlowButton.setToggleGroup(animationsOptionGroup);
        animationsMediumButton.setToggleGroup(animationsOptionGroup);
        animationsSpeedButton.setToggleGroup(animationsOptionGroup);
        animationsUltraSpeedutton.setToggleGroup(animationsOptionGroup);

        HBox animationsGroup = new HBox(20, animationsLabel, animationsSlowButton, animationsMediumButton, animationsSpeedButton, animationsUltraSpeedutton);
        animationsGroup.setAlignment(Pos.CENTER);

        return animationsGroup;
    }

    // =============== METHODES REDEFINIES =============== //

    @Override
    protected void createComponents() {
        VBox titleSection = this.createTitleSection();
        HBox levelSection = this.createLevelSection();
        HBox soundSection = this.createSoundSection();
        HBox animationsSection = this.createAnimationsSection();

        VBox localMenu = new VBox(titleSection, levelSection, soundSection, animationsSection);
        for (Node node : localMenu.getChildren()) {
            BorderPane.setAlignment(node, Pos.CENTER);
            VBox.setMargin(node, new Insets(10, 0, 10, 0));
        }

        localMenu.setAlignment(Pos.CENTER);
        super.getParent().setCenter(localMenu);
    }

    @Override
    protected void setupLayout() {
        this.createComponents();
        super.setAlreadyInit();
    }

    // ==================== EVENEMENTS =================== //

    /**
     * Evenement lors du clic sur le bouton Menu.
     * 
     * @since 0.2
     */
    private void eventHome() {
        super.getView().setScene(super.getView().getHomeScene());
    }

    /**
     * Evenement lors du clic de mise à jour du niveau atteint.
     * 
     * @since 0.2
     */
    private void eventSaveLevel(String level) {
        try {
            Integer value = Integer.parseInt(level);
            UserConfig.setValue(UserConfig.Parameter.LEVEL_VALUE, Math.clamp(value, 1, GameModel.NUMBER_LEVELS));
        } catch (NumberFormatException e) {
            Alert alert = new Alert(AlertType.WARNING);
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }

    /**
     * Evenement lors du clic sur le bouton pour paraméter le son.
     * 
     * @since 0.2
     */
    private void eventSaveSound(boolean state) {
        UserConfig.setValue(UserConfig.Parameter.SOUND_VALUE, state ? 1 : 0);
    }

    /**
     * Evenement lors du clic sur le bouton pour paraméter la durée des animations.
     * 
     * @since 0.2
     */
    private void eventSaveAnimationsDelay(int delay) {
        UserConfig.setValue(UserConfig.Parameter.ANIMATIONS_VALUE, delay);
    }
}
