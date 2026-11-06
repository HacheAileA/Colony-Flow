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
import javafx.stage.Stage;

public class SettingsScene extends HSScene {

    private Label titleLabel;

    private Button playButton;
    private Button settingsButton;
    private Button quitButton;

    public SettingsScene(Stage mainStage) {
        super(mainStage);
    }

    @Override
    protected void createComponents() {
        this.titleLabel = new Label("COLONY FLOW");
        this.titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 40));

        this.playButton = new Button("Jouer");
        this.settingsButton = new Button("Paramètres");
        this.quitButton = new Button("Quitter");

        Dimension2D buttonSize = new Dimension2D(200, 40);
        for (Button button : new Button[] {this.playButton, this.settingsButton, this.quitButton}){
            button.setPrefWidth(buttonSize.getWidth());
            button.setPrefHeight(buttonSize.getHeight());
        }

        this.playButton.setOnAction(e -> this.eventPlay());
        this.settingsButton.setOnAction(e -> this.eventSettings());
        this.quitButton.setOnAction(e -> this.eventQuit());
    }

    @Override
    protected void setupLayout() {
        this.createComponents();

        VBox menu = new VBox(this.titleLabel, this.playButton, this.settingsButton, this.quitButton);
        for (Node node : menu.getChildren()) {
            BorderPane.setAlignment(node, Pos.CENTER);
            VBox.setMargin(node, (node instanceof Label) ? new Insets(0, 0, 60, 0) : new Insets(10, 0, 10, 0));
        }
        menu.setAlignment(Pos.CENTER);

        super.getParent().setCenter(menu);

        super.setAlreadyInit();
    }

    private void eventPlay() {
    }

    private void eventSettings() {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText("En cours de dev !");
        alert.showAndWait();
    }

    private void eventQuit() {
        System.exit(0);
    }
}
