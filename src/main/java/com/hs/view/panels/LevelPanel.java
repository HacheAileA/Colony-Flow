package com.hs.view.panels;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;

import com.hs.model.Level;
import com.hs.view.GameView;

public class LevelPanel extends JPanel {

    // ==================== ATTRIBUTS ==================== //

    private GameView view;

    private final Level level;

    // ================== CONSTRUCTEUR ================== //

    public LevelPanel(GameView view, int levelNumber) {
        this.view = view;

        this.level = new Level(levelNumber);
    }

    public LevelPanel(GameView view, Level level) {
        this.view = view;
        this.level = level;
    }
    
    // ==================== ACCESSEURS =================== //

    public Level getLevel() {
        return this.level;
    }

    // ==================== METHODES ===================== //

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        BufferedImage image = this.level.getLevelImage();
        if (image != null) {
            g.drawImage(image, 0, 0, image.getWidth(), image.getHeight(), this);
        }
    }
}