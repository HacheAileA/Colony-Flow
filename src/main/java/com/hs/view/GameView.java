package com.hs.view;

import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import com.hs.controller.GameController;
import com.hs.model.GameModel;
import com.hs.view.panels.LevelPanel;
import com.hs.view.panels.SettingsPanel;

public final class GameView extends JFrame {

    // ==================== LAYOUT CONSTANTS ============= //

    private final int X_SCREEN_SIZE = (int) this.getToolkit().getScreenSize().getWidth();
    private final int Y_SCREEN_SIZE = (int) this.getToolkit().getScreenSize().getHeight();

    private final int X_POSITION = 0;
    private final int Y_POSITION = 0;

    // ==================== ATTRIBUTS ==================== //

    public final GameModel model;
    public GameController controller;

    private SettingsPanel settingsPanel;
    private final ArrayList<LevelPanel> levels = new ArrayList<>(10);

    // ================== CONSTRUCTEUR ================== //

    public GameView(GameModel model) {
        this.model = model;

        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("[ERREUR] Problème lors de la création de la GameView");
        }

        SwingUtilities.invokeLater(() -> {
            this.setTitle("Colony Flow");
            this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            this.pack();
            this.setSize(X_SCREEN_SIZE, Y_SCREEN_SIZE);
            this.setResizable(false);
            this.setLocation(X_POSITION, Y_POSITION);

            this.createPanels();
            this.setPanel(this.settingsPanel);

            this.setFocusable(true);
            this.setVisible(true);
            this.setAlwaysOnTop(true);
            this.toFront();
            this.requestFocus();
        });
    }

    // ==================== ACCESSEURS =================== //

    public void setController(GameController controller) {
        this.controller = controller;
    }

    public void setPanel(JPanel panel) {
        this.setContentPane(panel);
        this.refresh();
    }

    private void createPanels() {
        this.settingsPanel = new SettingsPanel(this);

        this.levels.add(null);
        for (int i = 1; i <= 4; i++) {
            this.levels.add(new LevelPanel(this, i));
        }
    }

    public SettingsPanel getSettingsPanel() {
        return this.settingsPanel;
    }

    public LevelPanel getLevelPanel(Integer x) {
        return this.levels.get(x);
    }

    // ==================== METHODES ===================== //

    private void refresh() {
        this.revalidate();
        this.repaint();
    }
}
