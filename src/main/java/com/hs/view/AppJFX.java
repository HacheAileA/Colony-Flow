package com.hs.view;

import javafx.application.Application;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class AppJFX extends Application {

    private Stage mainStage;

    private SettingsScene settingsScene;

    public static void launch() {
        Application.launch();
    }

    @Override
    public void start(Stage stage) {
        this.mainStage = stage;

        this.mainStage.setTitle("Colony Flow");

        this.mainStage.setWidth(800);
        this.mainStage.setHeight(Screen.getPrimary().getVisualBounds().getHeight());

        this.mainStage.setResizable(false);
        this.mainStage.setAlwaysOnTop(true);

        this.createScenes();
        this.setScene(this.settingsScene);
        this.mainStage.show();
    }

    private void createScenes() {
        this.settingsScene = new SettingsScene(this.mainStage);
    }

    private void setScene(HSScene scene) {
        if (!scene.hasAlreadyInit()) {
            scene.setupLayout();
        }
        this.mainStage.setScene(scene);
    }
}
