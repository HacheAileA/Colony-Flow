package com.hs.app;

import com.hs.controller.GameController;
import com.hs.model.GameModel;
import com.hs.view.GameView;

public final class Main {

    public static void main(String[] args) {
        GameModel model = new GameModel();
        GameView view = new GameView(model);
        GameController controller = new GameController(model, view);

        model.setView(view);
        view.setController(controller);
    }
}