package com.hs.view;

import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import com.hs.controller.GameController;
import com.hs.model.GameModel;
import com.hs.model.Level;
import com.hs.view.panels.HSPanel;
import com.hs.view.panels.LevelPanel;
import com.hs.view.panels.LevelsPanel;
import com.hs.view.panels.SettingsPanel;

/**
 * Classe GameView permettant de créer toute la partie graphique.
 * 
 * @since 0.1
 * 
 * @version 0.1
 */
public final class GameView extends JFrame {

    // ==================== ATTRIBUTS ==================== //

    /** GameModel principal */private final GameModel model;
    /** GameController principal */private GameController controller;

    /** SettingsPanel */private SettingsPanel settingsPanel;
    /** LevelsPanel */private LevelsPanel levelsPanel;
    /** LevelPanel */private LevelPanel levelPanel;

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
            this.setPreferredSize(new Dimension(800, 1000));

            this.createPanels();
            this.setPanel(this.settingsPanel);

            this.pack();
            this.setResizable(false);
            this.setLocationRelativeTo(null);

            this.setFocusable(true);
            this.setVisible(true);
            this.setAlwaysOnTop(true);
            this.toFront();
            this.requestFocus();
        });
    }

    // ==================== ACCESSEURS =================== //

    /**
     * Getter du GameModel.
     * 
     * @return GameModel principal
     * 
     * @since 0.1
     */
    public GameModel getModel() {
        return this.model;
    }

    /**
     * Getter du GameController.
     * 
     * @return GameController principal
     * 
     * @since 0.1
     */
    public GameController getController() {
        return this.controller;
    }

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
     * @return Le LevelPanel
     * 
     * @since 0.1
     */
    public LevelPanel getLevelPanel() {
        return this.levelPanel;
    }

    /**
     * Setter du LevelPanel.
     * 
     * @param number Numéro du niveau
     * 
     * @since 0.1
     */
    public void setLevelPanel(Integer number) {
        Level level = new Level(number);
        this.controller.organizeBoxOrder(level);
        this.levelPanel.setLevel(level);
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

    /**
     * Getter du LevelsPanel.
     * 
     * @return Le LevelsPanel
     * 
     * @since 0.1
     */
    public LevelsPanel getLevelsPanel() {
        return this.levelsPanel;
    }

    // ==================== METHODES ===================== //

    /**
     * Méthode pour charger l'image.
     * 
     * @param folder Nom du dossier
     * @param name Nom du fichier
     * 
     * @return L'image
     * 
     * @since 0.1
     */
    public static BufferedImage loadImage(String folder, String name) {
        try {
            URL url = GameView.class.getResource("/" + folder + "/" + name);
            if (url != null) {
                return ImageIO.read(url);
            } else {
                throw new IOException("[ERREUR] Le chemin n'est pas valide");
            }
        } catch (IOException e) {
            System.err.println("[ERREUR] Impossible de charger le niveau " + name + " : " + e.getMessage());
        }
        return null;    
    }

    /**
     * Méthode de création des Panels.
     * 
     * @since 0.1
     */
    private void createPanels() {
        this.levelPanel = new LevelPanel(this);
        this.settingsPanel = new SettingsPanel(this);
        this.levelsPanel = new LevelsPanel(this);
    }

    /**
     * Méthode de changement du Panel actif.
     * 
     * @param panel Nouveau Panel
     * 
     * @since 0.1
     */
    public void setPanel(HSPanel panel) {
        SwingUtilities.invokeLater(() -> {
            if (!panel.hasAlreadyInit()) {
                panel.setupLayout();
            }
            this.setContentPane(panel);
            this.pack();
            this.setLocationRelativeTo(null);
            this.refresh();
        });
    }

    /**
     * Méthode de mise à jour de l'affichage.
     * 
     * @since 0.1
     */
    public void refresh() {
        this.revalidate();
        this.repaint();
    }

    // =============== METHODES REDEFINIES =============== //
}
