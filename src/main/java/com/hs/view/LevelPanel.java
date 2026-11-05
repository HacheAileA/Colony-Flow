package com.hs.view;

import java.util.HashMap;
import java.util.Map;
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
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import com.hs.model.Box;
import com.hs.model.Level;
import com.hs.utils.ThemeColors;

/**
 * Classe LevelPanel permettant d'afficher un niveau.
 * 
 * @since 0.1
 * 
 * @version 0.1
 */
public class LevelPanel extends HSPanel {

    // ==================== ATTRIBUTS ==================== //

    /** Niveau en cours */private Level level;

    /** Panel du haut */private JPanel headerSection;
    /** Panel de l'image */private JPanel levelSection;
    /** Panel des Box */private JPanel boxSection;
    /** Panel des Box visibles*/private JPanel boxVisibleSection;
    /** Panel des Box cachées */private JPanel boxHiddenSection;
    /** Mémorisation des colonnes pour éviter le décalage horizontal */private final Map<Box, Integer> boxColumns = new HashMap<>();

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
        super(view);
        this.level = level;
    }
    
    // ==================== ACCESSEURS =================== //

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
        this.boxColumns.clear();
    }

    // ==================== METHODES ===================== //

    /**
     * Méthode de création de la section du haut.
     * 
     * @since 0.1
     */
    private void createHeaderSection() {
        this.headerSection = new JPanel();
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.NORTH;

        JLabel levelNumberLabel = new JLabel("Niveau " + (String.valueOf(this.level.getLevelNumber())));
        gbc.gridx = 0;
        this.headerSection.add(levelNumberLabel, gbc);

        JButton restartButton = new JButton("Recommencer");
        restartButton.addActionListener(e -> this.eventRestartLevel());
        gbc.gridx = 1;
        this.headerSection.add(restartButton, gbc);

        JButton menuButton = new JButton("Menu");
        menuButton.addActionListener(e -> this.eventMenu());
        gbc.gridx = 2;
        this.headerSection.add(menuButton, gbc);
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
        if (this.boxColumns.isEmpty()) {
            int Index = 0;
            for (Box box : this.level.getBoxHidden()) {
                this.boxColumns.put(box, Index % Level.MAX_BOX_HIDDEN);
                Index++;
            }
        }
        int[] rowCounts = new int[Level.MAX_BOX_HIDDEN];
        for (Box box : this.level.getBoxHidden()) {
            int col = this.boxColumns.get(box);
            int row = rowCounts[col];
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.gridx = col;
            gbc.gridy = row;
            gbc.insets = new Insets(5, 5, 5, 5);

            this.boxHiddenSection.add(this.createBoxButton(box, row==0), gbc);
            rowCounts[col]++;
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

    // =============== METHODES REDEFINIES =============== //

    @Override
    protected void createComponents() {
        this.createHeaderSection();
        this.createLevelSection();
        this.createBoxSection();
    }

    @Override
    protected void setupLayout() {
        this.refresh();
        this.createComponents();

        this.add(this.headerSection, BorderLayout.NORTH);
        this.add(this.levelSection, BorderLayout.CENTER);
        this.add(this.boxSection, BorderLayout.SOUTH);
    }

    @Override
    protected void refresh() {
        this.removeAll();
        this.revalidate();
        this.repaint();
    }

    // ==================== EVENEMENTS =================== //

    /**
     * Evénement quand on clique sur une Box.
     * 
     * @param box Box cliquée
     * 
     * @since 0.1
     */
    private void eventChooseBox(Box box) {
        super.getView().getController().chooseBox(box);

        super.refresh();
    }

    /**
     * Evénement quand on clique sur le bouton pour recommencer le Level.
     * 
     * @since 0.1
     */
    private void eventRestartLevel() {
        if (JOptionPane.showConfirmDialog(this, "Recommencer le niveau ?", "", JOptionPane.YES_NO_OPTION) == 0) {
            this.level = super.getView().getController().restartLevel();
            super.refresh();
        }
    }

    /**
     * Evénement quand on clique sur le bouton pour retourner au menu.
     * 
     * @since 0.1
     */
    private void eventMenu() {
        if (JOptionPane.showConfirmDialog(this, "Retourner au menu ?", "", JOptionPane.YES_NO_OPTION) == 0) {
            super.getView().setPanel(super.getView().getSettingsPanel());
        }
    }
}