package com.hs.view.panels;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import com.hs.app.Main;
import com.hs.model.GameModel;
import com.hs.view.GameView;

public class LevelsPanel extends HSPanel {

    // ==================== ATTRIBUTS ==================== //

    /** Nombre de niveaux par ligne */private static final int MAX_LEVELS_LINE = 4;

    /** Titre du menu */private JLabel titleLabel;
    /** Panel des niveaux */private JPanel levelsSection;

    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur de LevelsPanel.
     * 
     * @param view GameView principale
     * 
     * @since 0.1
     */
    public LevelsPanel(GameView view) {
        super(view);
    }

    // ==================== ACCESSEURS =================== //

    // ==================== METHODES ===================== //

    /**
     * Méthode pour créer le bouton de preview des niveaux.
     * 
     * @param level Niveau
     * 
     * @return Bouton
     * 
     * @since 0.1
     */
    private JButton createLevelButton(int level) {
        JButton levelButton = new JButton();
        Dimension buttonDimension = new Dimension(170, 210);

        Dimension iconDimension = new Dimension((int) buttonDimension.getWidth() - 20, (int) buttonDimension.getHeight() - 20);
        ImageIcon icon;

        if (level <= Main.getLevel()) {
            icon = new ImageIcon(super.getView().getModel().getLevels().get(level).getLevelImage());
            levelButton.addActionListener(e -> this.eventSelectLevel(level));
        } else {
            icon = new ImageIcon(GameView.loadImage("images", "lock.png"));
        }

        double scale = iconDimension.getWidth() / icon.getIconWidth();
        int scaledWidth = (int) Math.round(icon.getIconWidth() * scale);
        int scaledHeight = (int) Math.round(icon.getIconHeight() * scale);

        Image scaledImage = icon.getImage().getScaledInstance(scaledWidth, scaledHeight, Image.SCALE_SMOOTH);

        levelButton.setIcon(new ImageIcon(scaledImage));
        levelButton.setPreferredSize(buttonDimension);
        levelButton.setMinimumSize(buttonDimension);
        levelButton.setMaximumSize(buttonDimension);

        return levelButton;
    }

    // =============== METHODES REDEFINIES =============== //

    @Override
    protected void createComponents() {
        this.titleLabel = new JLabel("Sélection du niveau", JLabel.CENTER);
        this.titleLabel.setFont(new Font("Arial", Font.BOLD, 40));

        this.levelsSection = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        for (int i = 0; i < GameModel.NUMBER_LEVELS; i++) {
            gbc.gridx = i % LevelsPanel.MAX_LEVELS_LINE;
            gbc.gridy = i / LevelsPanel.MAX_LEVELS_LINE;
            gbc.insets = new Insets(5, 5, 5, 5);

            this.levelsSection.add(this.createLevelButton(i + 1), gbc);
        }
    }
    
    @Override
    public void setupLayout() {
        this.createComponents();

        this.add(this.titleLabel, BorderLayout.NORTH);
        this.add(this.levelsSection, BorderLayout.CENTER);

        super.setAlreadyInit();
    }

    // ==================== EVENEMENTS =================== //

    /**
     * Evenement lors de la sélection du niveau.
     * 
     * @param level Niveau choisi
     * 
     * @since 0.1
     */
    private void eventSelectLevel(int level) {
        super.getView().setLevelPanel(level);
        super.getView().setPanel(super.getView().getLevelPanel());
    }
}