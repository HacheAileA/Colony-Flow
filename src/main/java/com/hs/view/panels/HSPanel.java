package com.hs.view.panels;

import java.awt.BorderLayout;

import javax.swing.JPanel;

import com.hs.view.GameView;

/**
 * Classe abstraite HSPanel permettant de créer des JPanel à partir d'un modèle.
 * 
 * @since 0.1
 * 
 * @version 0.1
 */
public abstract class HSPanel extends JPanel {

    // ==================== ATTRIBUTS ==================== //

    /** GameView principale */private GameView view;

    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur de HSPanel.
     * 
     * @param view GameView principale
     * 
     * @since 0.1
     */
    public HSPanel(GameView view) {
        this.view = view;

        this.setLayout(new BorderLayout());
    }

    // ==================== ACCESSEURS =================== //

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

    // ==================== METHODES ===================== //
    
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

    /**
     * Méthode de mise à jour de l'affichage.
     * 
     * @since 0.1
     */
    protected void refresh() {
        this.removeAll();
        this.setupLayout();
        this.revalidate();
        this.repaint();
    }
}
