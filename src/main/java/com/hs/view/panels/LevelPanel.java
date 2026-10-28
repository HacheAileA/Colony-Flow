package com.hs.view.panels;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.image.BufferedImage;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import com.hs.model.Box;
import com.hs.model.Level;
import com.hs.utils.ThemeColors;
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

    /** Panel du haut */private JPanel headerSection;
    /** Panel de l'image */private JPanel levelSection;
    /** Panel des Box */private JPanel boxSection;
    /** Panel des Box visibles*/private JPanel boxVisibleSection;
    /** Panel des Box cachées */private JPanel boxHiddenSection;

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
     * Méthode de création de la section du haut.
     * 
     * @since 0.1
     */
    private void createHeaderSection() {
        this.headerSection = new JPanel();

        JLabel levelNumberLabel = new JLabel("Niveau " + (String.valueOf(this.level.getLevelNumber())));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.weighty = 1.0;
        gbc.anchor = GridBagConstraints.NORTH;

        this.headerSection.add(levelNumberLabel, gbc);
    }

    /**
     * Méthode de création de la section de l'image.
     * 
     * @since 0.1
     */
    private void createLevelSection() {
        this.levelSection = new JPanel(new GridBagLayout()) {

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
                BufferedImage image = LevelPanel.this.level.getLevelImage();
                if (image != null) {
                    int imgSize = 500;
                    int x = (this.getWidth() - imgSize) / 2;
                    int y = (this.getHeight() - imgSize) / 2;
                    g.drawImage(image, x, y, imgSize, imgSize, this);
                }
            }
        };
    }

    /**
     * Méthode de création de la section des Box.
     * 
     * @since 0.1
     */
    private void createBoxSection() {
        this.boxSection = new JPanel(new BorderLayout(0, 10));

        this.boxVisibleSection = new JPanel(new FlowLayout());
        for (Box box : this.level.getBoxVisibles()) {
            this.boxVisibleSection.add(this.createBoxButton(box, false));
        }

        this.boxHiddenSection = new JPanel(new GridBagLayout());
        int count = 0;
        for (Box box : this.level.getBoxHidden()) {
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.gridx = count % Level.MAX_BOX_HIDDEN;
            gbc.gridy = count / Level.MAX_BOX_HIDDEN;
            gbc.insets = new Insets(5, 5, 5, 5);

            this.boxHiddenSection.add(this.createBoxButton(box, gbc.gridy == 0), gbc);
            count++;
        }

        //System.out.println(this.level);

        this.boxSection.add(this.boxVisibleSection, BorderLayout.NORTH);
        this.boxSection.add(this.boxHiddenSection, BorderLayout.SOUTH);
    }

    /**
     * Méthode de création d'un bouton.
     * 
     * @param box Box à transformer en bouton
     * @param isFirstLine Indicateur de position
     * 
     * @return Bouton créé
     * 
     * @since 0.1
     */
    private JButton createBoxButton(Box box, boolean isFirstLine) {
        JButton boxButton = new JButton(String.valueOf(box.getRest()));
        Dimension boxSize = new Dimension(60, 60);
        boxButton.setPreferredSize(boxSize);
        boxButton.setMinimumSize(boxSize);
        boxButton.setMaximumSize(boxSize);
        boxButton.setHorizontalAlignment(SwingConstants.CENTER);
        boxButton.setVerticalAlignment(SwingConstants.CENTER);

        Color color = new Color(box.getPixel().getBits());
        boxButton.setBackground(color);
        boxButton.setForeground(ThemeColors.isLightColor(color) ? Color.BLACK : Color.WHITE);

        if (!isFirstLine || box.isActive()) {
            boxButton.setEnabled(false);
        } else {
            boxButton.addActionListener(e -> this.eventChooseBox(box));
        }

        return boxButton;
    }

    /**
     * Méthode de création et d'organisation des composants.
     * 
     * @since 0.1
     */
    protected void setupLayout() {
        this.setLayout(new BorderLayout());

        this.createHeaderSection();
        this.createLevelSection();
        this.createBoxSection();

        this.add(this.headerSection, BorderLayout.NORTH);
        this.add(this.levelSection, BorderLayout.CENTER);
        this.add(this.boxSection, BorderLayout.SOUTH);
    }

    /**
     * Méthode pour rafraîchir l'écran.
     * 
     * @since 0.1
     */
    private void refresh() {
        this.removeAll();
        this.setupLayout();
        this.revalidate();
        this.repaint();
    }

    // =============== METHODES REDEFINIES =============== //

    // ==================== EVENEMENTS =================== //

    /**
     * Evénement quand on clique sur une Box.
     * 
     * @param box Box cliquée
     * 
     * @since 0.1
     */
    private void eventChooseBox(Box box) {
        this.view.controller.chooseBox(box);

        this.refresh();
    }
}