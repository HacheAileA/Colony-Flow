package com.hs.view;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import com.hs.controller.GameController;
import com.hs.model.GameModel;

public final class GameView extends JFrame {

    // ==================== ATTRIBUTS ==================== //

    public GameModel model;
    public GameController controller;

    private final int X_SCREEN_SIZE = (int) this.getToolkit().getScreenSize().getWidth();
    private final int Y_SCREEN_SIZE = (int) this.getToolkit().getScreenSize().getHeight();

    private final int X_POSITION = 0;
    private final int Y_POSITION = 0;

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

            this.setDefaultDisplay();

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

    // ==================== METHODES ===================== //

    private void setDefaultDisplay() {
        this.pack();
        this.setSize(X_SCREEN_SIZE, Y_SCREEN_SIZE);
        this.setResizable(false);
        this.setLocation(X_POSITION, Y_POSITION);
    }

    private void refresh() {
        this.revalidate();
        this.repaint();
    }

    public void setPanel(JPanel panel) {
        this.setContentPane(panel);
        this.refresh();
    }
}
