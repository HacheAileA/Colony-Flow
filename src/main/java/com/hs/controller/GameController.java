package com.hs.controller;

import com.hs.model.GameModel;
import com.hs.view.GameView;

public final class GameController {

    public GameModel model;
    public GameView view;

    public GameController(GameModel model, GameView view) {
        this.model = model;
        this.view = view;
    }
    
}
