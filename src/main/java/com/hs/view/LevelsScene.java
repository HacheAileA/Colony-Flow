package com.hs.view;

import javafx.geometry.Dimension2D;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import com.hs.app.UserConfig;
import com.hs.model.GameModel;
import com.hs.utils.ImageLoader;
import com.hs.utils.ImagePainter;

/**
 * Classe LevelsScene permettant d'afficher les niveaux disponibles.
 * 
 * @since 0.1
 * 
 * @version 0.2
 */
public class LevelsScene extends HSScene {

    // ==================== ATTRIBUTS ==================== //

    /** Nombre de niveaux par ligne */private static final int MAX_LEVELS_LINE = 4;

    /** Titre du menu */private Label titleLabel;
    /** Grille des Levels */private GridPane levelsSection;
    
    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur de LevelsScene.
     * 
     * @param view GameViewJFX principale
     * 
     * @since 0.2
     */
    public LevelsScene(GameViewJFX view) {
        super(view);
    }

    // ==================== ACCESSEURS =================== //

    // ==================== METHODES ===================== //

    /**
     * Méthode pour rafraîchir l'affichage de la scène des niveaux.
     * 
     * @since 0.2
     */
    public void refresh() {
        this.setupLayout();
    }

    /**
     * Méthode pour créer le bouton de preview des niveaux.
     * 
     * @param level Niveau
     * 
     * @return Bouton
     * 
     * @since 0.2
     */
    private Button createLevelButton(int level) {
        Button levelButton = new Button();

        double imgSize = 150;
        double gapSize = 30;

        Dimension2D buttonDimension = new Dimension2D(imgSize + gapSize, imgSize + gapSize);

        String imagePath;
        if (level <= UserConfig.getLevel()) {
            imagePath = "/levels/level-" + level + ".png";
            levelButton.setOnAction(e -> this.eventSelectLevel(level));
        } else {
            imagePath = ImageLoader.lockImageURL;
        }

        Canvas canvas = ImagePainter.drawInCanvas(imgSize, imgSize, ImageLoader.getUrl(imagePath));

        levelButton.setGraphic(canvas);
        levelButton.setPrefSize(buttonDimension.getWidth(), buttonDimension.getHeight());

        return levelButton;
    }

    // =============== METHODES REDEFINIES =============== //

    @Override
    protected void createComponents() {
        this.titleLabel = new Label("Sélection du niveau");
        this.titleLabel.setMaxWidth(Double.MAX_VALUE);
        this.titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 40));

        this.levelsSection = new GridPane();
        for (int i = 0; i < GameModel.NUMBER_LEVELS; i++) {
            int gridx = i % LevelsScene.MAX_LEVELS_LINE;
            int gridy = i / LevelsScene.MAX_LEVELS_LINE;
            
            Button levelButton = this.createLevelButton(i + 1);
            GridPane.setMargin(levelButton, new Insets(5, 5, 5, 5));
            this.levelsSection.add(levelButton, gridx, gridy);
        }
    }
    
    @Override
    protected void setupLayout() {
        this.createComponents();

        this.titleLabel.setAlignment(Pos.CENTER);
        super.getParent().setTop(this.titleLabel);

        this.levelsSection.setAlignment(Pos.CENTER);
        super.getParent().setCenter(this.levelsSection);

        super.setAlreadyInit();
    }

    // ==================== EVENEMENTS =================== //

    /**
     * Evenement lors de la sélection du niveau.
     * 
     * @param level Niveau choisi
     * 
     * @since 0.2
     */
    private void eventSelectLevel(int level) {
        super.getView().setLevelScene(level);
        super.getView().setScene(super.getView().getLevelScene());
    }
}
