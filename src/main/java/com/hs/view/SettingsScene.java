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

        VBox box = new VBox(titleLabel);
        for (Node node : box.getChildren()) {
            VBox.setMargin(node, new Insets(0, 0, 60, 0));
        }
        box.setAlignment(Pos.CENTER);

        return box;
    }

    /**
     * Méthode pour créer une ligne de paramètre.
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
                : new Slider(0, 50, UserConfig.getValue(UserConfig.Parameter.ANIMATIONS_VALUE));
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
        slider.valueProperty().addListener((isSound)
                ? e -> this.eventSaveSound(slider.getValue())
                : e -> this.eventSaveAnimationsDelay(slider.getValue()));
        slider.getStyleClass().add("settings-options-box");
        slider.setMaxWidth(Double.MAX_VALUE);

        HBox box = new HBox(20, label, slider);
        box.setAlignment(Pos.CENTER);
        HBox.setHgrow(slider, Priority.ALWAYS);

        return box;
    }
    
    private VBox createButtonsSection() {
        Button menuButton = new Button("MENU");
        Dimension2D buttonSize = new Dimension2D(200, 40);
        menuButton.setPrefSize(buttonSize.getWidth(), buttonSize.getHeight());
        menuButton.setOnAction(e -> this.eventHome());
        menuButton.getStyleClass().add("nav-button");

        VBox box = new VBox(menuButton);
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
     * Evenement lors du clic sur le bouton pour paraméter le son.
     * 
     * @since 0.2
     */
    private void eventSaveSound(Double value) {
        UserConfig.setValue(UserConfig.Parameter.SOUND_VALUE, value.intValue());
    }

    /**
     * Evenement lors du clic sur le bouton pour paraméter la durée des animations.
     * 
     * @since 0.2
     */
    private void eventSaveAnimationsDelay(Double value) {
        UserConfig.setValue(UserConfig.Parameter.ANIMATIONS_VALUE, value.intValue());
    }
}
