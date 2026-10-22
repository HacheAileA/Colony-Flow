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

/**
 * Classe GameView permettant de créer toute la partie graphique.
 * 
 * @since 0.1
 * 
 * @version 0.1
 */
public final class GameView extends JFrame {

    // ==================== LAYOUT CONSTANTS ============= //

    /** Taille horizontale de la fenêtre */private final int X_SCREEN_SIZE = (int) this.getToolkit().getScreenSize().getWidth() / 2;
    /** Taille verticale de la fenêtre */private final int Y_SCREEN_SIZE = (int) this.getToolkit().getScreenSize().getHeight();

    /** Position horizontale de la fenêtre */private final int X_POSITION = 0;
    /** Position verticale de la fenêtre */private final int Y_POSITION = 0;

    // ==================== ATTRIBUTS ==================== //

    /** GameModel principal */public final GameModel model;
    /** GameController principal */public GameController controller;

    /** Nombre de niveaux totaux */private static final int NUMBER_LEVELS = 6;

    /** SettingsPanel */private SettingsPanel settingsPanel;
    /** Liste des LevelPanel */private final ArrayList<LevelPanel> levels = new ArrayList<>(NUMBER_LEVELS);

    // =================== CONSTRUCTEUR ================== //

    /**
     * Constructeur de GameView.
     * Initialise toute la vue du jeu.
     * 
     * @param model GameModel principal
     * 
     * @since 0.1
     */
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

    /**
     * Setter du GameController.
     * 
     * @param controller GameController principal
     * 
     * @since 0.1
     */
    public void setController(GameController controller) {
        this.controller = controller;
    }

    /**
     * Getter du LevelPanel.
     * 
     * @param number Le numéro du niveau
     * 
     * @return Le LevelPanel
     * 
     * @since 0.1
     */
    public LevelPanel getLevelPanel(Integer number) {
        return this.levels.get(number);
    }

    /**
     * Getter du SettingsPanel.
     * 
     * @return Le SettingsPanel
     * 
     * @since 0.1
     */
    public SettingsPanel getSettingsPanel() {
        return this.settingsPanel;
    }

    // ==================== METHODES ===================== //

    /**
     * Méthode de création des Panels.
     * 
     * @since 0.1
     */
    private void createPanels() {

        // === LEVELS === //
        this.levels.add(null);
        for (int i = 1; i <= NUMBER_LEVELS; i++) {
            this.levels.add(new LevelPanel(this, i));
        }

        // === SETTINGS === //
        this.settingsPanel = new SettingsPanel(this);
    }

    /**
     * Méthode de changement du Panel actif.
     * 
     * @param panel Nouveau Panel
     * 
     * @since 0.1
     */
    public void setPanel(JPanel panel) {
        this.setContentPane(panel);
        this.refresh();
    }

    /**
     * Méthode de mise à jour de l'affichage.
     * 
     * @since 0.1
     */
    private void refresh() {
        this.revalidate();
        this.repaint();
    }

    // =============== METHODES REDEFINIES =============== //
}
