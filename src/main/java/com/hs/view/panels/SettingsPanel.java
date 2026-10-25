package com.hs.view.panels;



import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import com.hs.view.GameView;

/**
 * Classe SettingsPanel permettant d'afficher le menu.
 * 
 * @since 0.1
 * 
 * @version 0.1
 */
public class SettingsPanel extends JPanel {
    
    // ==================== ATTRIBUTS ==================== //

    /** GameView principale */private GameView view;

    /** Choix du niveau */private JComboBox<Integer> comboBox;

    /** Titre du jeu */private JLabel titleLabel;

    /** Bouton Jouer */private JButton playButton;
    /** Bouton Paramètres */private JButton settingsButton;
    /** Bouton Quitter */private JButton quitButton;


    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur de SettingsPanel.
     * 
     * @param view GameView principale
     * 
     * @since 0.1
     */
    public SettingsPanel(GameView view) {
        this.view = view;

        this.createComboBoxSection();
        this.createComponents();
        this.setupLayout();
    }

    // ==================== ACCESSEURS =================== //

    /**
     * Getter de la GameView.
     * 
     * @return La GameView principale
     * 
     * @since 0.1
     */
    public GameView getView() {
        return this.view;
    }

    // ==================== METHODES ===================== //
    /**
     * Méthode de création des composants du menu.
     * 
     * @since 0.1
     */
    private void createComponents() {
        this.titleLabel = new JLabel("COLONY FLOW", JLabel.CENTER);
        this.titleLabel.setFont(new Font("Arial", Font.BOLD, 40));

        this.playButton = new JButton("Jouer");
        this.settingsButton = new JButton("Paramètres");
        this.quitButton = new JButton("Quitter");

        Dimension buttonSize = new Dimension(200, 40);
        this.playButton.setPreferredSize(buttonSize);
        this.settingsButton.setPreferredSize(buttonSize);
        this.quitButton.setPreferredSize(buttonSize);

        this.playButton.addActionListener(e -> this.eventPlay());
        this.settingsButton.addActionListener(e -> this.eventSettings());
        this.quitButton.addActionListener(e -> this.eventQuit());
    }
   
    /**
     * Méthode de création de la section du choix des niveaux.
     * 
     * @since 0.1
     */
    private void createComboBoxSection() {
        this.comboBox = new JComboBox<>(new Integer[] { 1, 2, 3, 4, 5, 6 });
        this.comboBox.addActionListener(e -> this.eventChooseLevel());
    }

    /**
     * Méthode d'organisation des composants.
     * 
     * @since 0.1
     */
    private void setupLayout() {
        this.setLayout(new GridBagLayout());
        this.setPreferredSize(new Dimension(800, 800));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 60, 0);
        this.add(this.titleLabel, gbc);

        gbc.insets = new Insets(10, 0, 10, 0);
        
        gbc.gridy = 1;
        this.add(this.playButton, gbc);

        gbc.gridy = 2;
        this.add(this.settingsButton, gbc);

        gbc.gridy = 3;
        this.add(this.quitButton, gbc);
    }


    // =============== METHODES REDEFINIES =============== //

    // ==================== EVENEMENTS =================== //

    /**
     * Evenement lors du choix du niveau.
     * 
     * @since 0.1
     */
    private void eventChooseLevel() {
        Integer selected = (Integer) this.comboBox.getSelectedItem();
        if (selected != null) {
            SwingUtilities.invokeLater(() -> {
                this.view.setLevelPanel(selected);
                this.view.getLevelPanel().setupLayout();
                this.view.setPanel(this.view.getLevelPanel());
            });
        }
    }

     /**
     * Evenement lors du clic sur le bouton Jouer (Choix du niveau).
     * 
     * @since 0.1
     */
    private void eventPlay() {
        Integer[] levels = { 1, 2, 3, 4, 5, 6 };
        Integer selected = (Integer) JOptionPane.showInputDialog(
            this,
            "Choisissez un niveau :",
            "Sélection du niveau",
            JOptionPane.QUESTION_MESSAGE,
            null,
            levels,
            levels[0]
        );

        if (selected != null) {
            SwingUtilities.invokeLater(() -> {
                this.view.setLevelPanel(selected);
                this.view.getLevelPanel().setupLayout();
                this.view.setPanel(this.view.getLevelPanel());
            });
        }
    }

    /**
     * Evenement lors du clic sur le bouton Paramètres.
     * 
     * @since 0.1
     */
    private void eventSettings() {
        JOptionPane.showMessageDialog(this, "En cours de dev !");
    }

    
    /**
     * Evenement lors du clic sur le bouton Quitter.
     * 
     * @since 0.1
     */
    private void eventQuit() {
        System.exit(0);
    }

}
