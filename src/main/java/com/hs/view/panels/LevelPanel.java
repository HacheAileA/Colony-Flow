package com.hs.view.panels;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.GridBagLayout;
import java.awt.image.BufferedImage;

import javax.swing.JLabel;
import javax.swing.JPanel;

import com.hs.model.Box;
import com.hs.model.Level;
import com.hs.view.GameView;

/**
 * Classe LevelPanel permettant d'afficher un niveau.
 * 
 * @since 0.1
 * 
 * @version 0.1
 */
public class LevelPanel extends JPanel {

    // ==================== ATTRIBUTS ==================== //

    /** GameView principale */private GameView view;

    /** Niveau en cours */private final Level level;

    /** Panel de l'image */private JPanel levelSection;
    /** Panel du trou */private JPanel holeSection;
    /** Panel des Box */private JPanel boxSection;

    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur de LevelPanel.
     * 
     * @param view GameView principale
     * @param levelNumber Numéro du niveau
     * 
     * @since 0.1
     */
    public LevelPanel(GameView view, int levelNumber) {
        this.view = view;

        this.level = new Level(levelNumber);
        
        //System.out.println(this.level.getPixels());
        //System.out.println(this.level.getBox());

        this.createLevelSection();
        this.createHoleSection();
        this.createBoxSection();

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

    /**
     * Getter du Level.
     * 
     * @return Le Level
     * 
     * @since 0.1
     */
    public Level getLevel() {
        return this.level;
    }

    // ==================== METHODES ===================== //

    /**
     * Méthode de création de la section de l'image.
     * 
     * @since 0.1
     */
    private void createLevelSection() {
        this.levelSection = new JPanel();
        this.levelSection.setLayout(new GridBagLayout());

        JLabel levelNumberLabel = new JLabel("Niveau " + (String.valueOf(this.level.getLevelNumber())));

        this.levelSection.add(levelNumberLabel);
    }

    /**
     * Méthode de création de la section du trou.
     * 
     * @since 0.1
     */
    private void createHoleSection() {
        this.holeSection = new JPanel();
    }

    /**
     * Méthode de création de la section des Box.
     * 
     * @since 0.1
     */
    private void createBoxSection() {
        this.boxSection = new JPanel();
        this.boxSection.setLayout(new FlowLayout());

        for (Box box : this.level.getBox()) {
            JPanel boxPanel = new JPanel();
            boxPanel.setBackground(new Color(box.getPixel().getBits()));
            boxPanel.add(new JLabel(String.valueOf(box.getRest())));
            this.boxSection.add(boxPanel);
        }
    }

    /**
     * Méthode d'organisation des composants.
     * 
     * @since 0.1
     */
    private void setupLayout() {
        this.setLayout(new BorderLayout());

        this.add(this.levelSection, BorderLayout.NORTH);
        this.add(this.holeSection, BorderLayout.CENTER);
        this.add(this.boxSection, BorderLayout.SOUTH);
    }

    // =============== METHODES REDEFINIES =============== //

    /**    (non-Javadoc)
     * Méthode d'affichage de l'image.
     * 
     * @see javax.swing.JComponent#paintComponent(java.awt.Graphics)
     * 
     * @since 0.1
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        BufferedImage image = this.level.getLevelImage();
        if (image != null) {
            g.drawImage(image, 300, 300, 500, 500, this);
        }
    }
}