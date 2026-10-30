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
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import com.hs.model.GameModel;
import com.hs.view.GameView;

public class LevelsPanel extends JPanel {

    private GameView view;

    private static final int MAX_LEVELS_LINE = 4;

    private JLabel titleLabel;
    private JPanel levelsSection;

    public LevelsPanel(GameView view) {
        this.view = view;

        this.createComponents();
        this.setupLayout();
    }

    private void createComponents() {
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

    private JButton createLevelButton(int level) {
        JButton levelButton = new JButton();
        Dimension buttonDimension = new Dimension(170, 210);

        Dimension iconDimension = new Dimension((int) buttonDimension.getWidth() - 20, (int) buttonDimension.getHeight() - 20);
        ImageIcon icon = new ImageIcon(this.view.model.getLevels().get(level).getLevelImage());

        double scale = iconDimension.getWidth() / icon.getIconWidth();
        int scaledWidth = (int) Math.round(icon.getIconWidth() * scale);
        int scaledHeight = (int) Math.round(icon.getIconHeight() * scale);

        Image scaledImage = icon.getImage().getScaledInstance(scaledWidth, scaledHeight, Image.SCALE_SMOOTH);

        levelButton.setIcon(new ImageIcon(scaledImage));
        levelButton.setPreferredSize(buttonDimension);
        levelButton.setMinimumSize(buttonDimension);
        levelButton.setMaximumSize(buttonDimension);

        levelButton.addActionListener(e -> {
                this.view.setLevelPanel(level);
                this.view.getLevelPanel().setupLayout();
                this.view.setPanel(this.view.getLevelPanel());
            }
        );

        return levelButton;
    }

    protected void setupLayout() {
        this.setLayout(new BorderLayout());

        this.add(this.titleLabel, BorderLayout.NORTH);
        this.add(this.levelsSection, BorderLayout.CENTER);
    }

    private void eventPlay() {
        Integer[] levels = { 1, 2, 3, 4, 5, 6, 7 };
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
}