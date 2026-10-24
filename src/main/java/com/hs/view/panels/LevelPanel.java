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

    /** Niveau en cours */private Level level;

    /** Panel de l'image */private JPanel levelSection;
    /** Panel des Box */private JPanel boxSection;

    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur de LevelPanel.
     * 
     * @param view GameView principale
     * 
     * @since 0.1
     */
    public LevelPanel(GameView view) {
        this(view, null);
    }

    /**
     * Constructeur de LevelPanel.
     * 
     * @param view GameView principale
     * @param level Niveau
     * 
     * @since 0.1
     */
    public LevelPanel(GameView view, Level level) {
        this.view = view;
        this.level = level;

        //System.out.println(this.level.getPixels());
        //System.out.println(this.level.getBox());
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

    /**
     * Setter du Level.
     * 
     * @param level Nouveau Level
     * 
     * @since 0.1
     */
    public void setLevel(Level level) {
        this.level = level;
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
     * Méthode de création et d'organisation des composants.
     * 
     * @since 0.1
     */
    protected void setupLayout() {
        this.setLayout(new BorderLayout());

        this.setPreferredSize(new java.awt.Dimension(800, 800));
        this.createLevelSection();
        this.createBoxSection();

        this.add(this.levelSection, BorderLayout.NORTH);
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
            int imgSize = 500;
            int x = (this.getWidth() - imgSize) / 2;
            int y = (this.getHeight() - imgSize) / 2;
            g.drawImage(image, x, y, imgSize, imgSize, this);
        }
    }
}