package com.hs.view.panels;

import java.awt.GridBagLayout;

import javax.swing.JPanel;

import com.hs.view.GameView;

public abstract class HSPanel extends JPanel {

    private GameView view;

    public HSPanel(GameView view) {
        this.view = view;

        this.setLayout(new GridBagLayout());
    }

    /**
     * Getter de la GameView.
     * 
     * @return La GameView principale
     * 
     * @since 0.1
     */
    protected GameView getView() {
        return this.view;
    }

    /**
     * Méthode de création des composants.
     * 
     * @since 0.1
     */
    protected abstract void createComponents();

    /**
     * Méthode de création et d'organisation des composants.
     * 
     * @since 0.1
     */
    public abstract void setupLayout();

    public void refresh() {
        this.removeAll();
        this.setupLayout();
        this.revalidate();
        this.repaint();
    }
}
