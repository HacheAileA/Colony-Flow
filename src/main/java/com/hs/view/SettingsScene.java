package com.hs.view;

import javafx.geometry.Dimension2D;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Classe SettingsScene permettant d'afficher le menu.
 * 
 * @since 0.1
 * 
 * @version 0.2
 */
public class SettingsScene extends HSScene {

    // ==================== ATTRIBUTS ==================== //
        
    /** Menu des boutons */private VBox menu;

    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur de SettingsScene.
     * 
     * @param view GameViewJFX principale
     * 
     * @since 0.1
     */
    public SettingsScene(GameViewJFX view) {
        super(view);
    }

    // ==================== ACCESSEURS =================== //

    // ==================== METHODES ===================== //

    // =============== METHODES REDEFINIES =============== //

    @Override
    protected void createComponents() {
        Label titleLabel = new Label("COLONY FLOW");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 40));

        Button playButton = new Button("Jouer");
        Button settingsButton = new Button("Paramètres");
        Button quitButton = new Button("Quitter");

        Dimension2D buttonSize = new Dimension2D(200, 40);
        playButton.setPrefSize(buttonSize.getWidth(), buttonSize.getHeight());
        settingsButton.setPrefSize(buttonSize.getWidth(), buttonSize.getHeight());
        quitButton.setPrefSize(buttonSize.getWidth(), buttonSize.getHeight());

        playButton.setOnAction(e -> this.eventPlay());
        settingsButton.setOnAction(e -> this.eventSettings());
        quitButton.setOnAction(e -> this.eventQuit());

        VBox localMenu = new VBox(titleLabel, playButton, settingsButton, quitButton);
        for (Node node : this.menu.getChildren()) {
            BorderPane.setAlignment(node, Pos.CENTER);
            VBox.setMargin(node, (node instanceof Label) ? new Insets(0, 0, 60, 0) : new Insets(10, 0, 10, 0));
        }

        localMenu.setAlignment(Pos.CENTER);
        super.getParent().setCenter(localMenu);
    }

    @Override
    protected void setupLayout() {
        this.createComponents();

        this.menu.setAlignment(Pos.CENTER);
        super.getParent().setCenter(menu);

        super.setAlreadyInit();
    }

    // ==================== EVENEMENTS =================== //

     /**
     * Evenement lors du clic sur le bouton Jouer (Choix du niveau).
     * 
     * @since 0.1
     */
     private void eventPlay() {
        super.getView().setScene(super.getView().getLevelsScene());
    }

    /**
     * Evenement lors du clic sur le bouton Paramètres.
     * 
     * @since 0.1
     */
    private void eventSettings() {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setHeaderText("");
        alert.setContentText("En cours de dev !");
        alert.showAndWait();
    }

    /**
     * Evenement lors du clic sur le bouton Quitter.
     * 
     * @since 0.1
     */
    private void eventQuit() {
        System.exit(0);
    }
}
