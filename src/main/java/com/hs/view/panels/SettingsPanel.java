package com.hs.view.panels;

import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import com.hs.view.GameView;

public class SettingsPanel extends JPanel {
    
    private GameView view;

    private JComboBox<Integer> comboBox;

    public SettingsPanel(GameView view) {
        this.view = view;

        this.createComponents();
    }

    private void createComponents() {
        this.comboBox = new JComboBox<>(new Integer[] { 1, 2, 3, 4 });
        this.comboBox.addActionListener(e -> this.eventChooseLevel());

        this.add(this.comboBox);
    }

    private void eventChooseLevel() {
        Integer selected = (Integer) this.comboBox.getSelectedItem();
        if (selected != null) {
            SwingUtilities.invokeLater(() -> this.view.setPanel(this.view.getLevelPanel(selected)));
        }
    }
}
