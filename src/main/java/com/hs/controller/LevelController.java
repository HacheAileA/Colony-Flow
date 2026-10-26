package com.hs.controller;

import com.hs.model.Level;

public final class LevelController {

    // ==================== ATTRIBUTS ==================== //

    /** GameController principal */private GameController controller;

    // ================== CONSTRUCTEURS ================== //

    public LevelController(GameController controller) {
        this.controller = controller;
    }

    // ==================== METHODES ===================== //

    protected void organizeBoxOrder(Level level) {
        System.out.println(level.getLevelNumber());
    }
}
