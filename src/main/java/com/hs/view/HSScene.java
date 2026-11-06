package com.hs.view;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public abstract class HSScene extends Scene {

    private final Stage mainStage;

    private boolean alreadyInit;

    protected HSScene(Stage mainStage) {
        super(new BorderPane());

        this.mainStage = mainStage;
        this.alreadyInit = false;
    }

    protected Stage getMainStage() {
        return this.mainStage;
    }

    protected boolean hasAlreadyInit() {
        return this.alreadyInit;
    }

    protected void setAlreadyInit() {
        this.alreadyInit = true;
    }

    protected BorderPane getParent() {
        return (BorderPane) this.getRoot();
    }

    protected abstract void createComponents();

    protected abstract void setupLayout();
}
