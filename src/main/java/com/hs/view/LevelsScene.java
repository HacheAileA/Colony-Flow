package com.hs.view;

import javafx.geometry.Dimension2D;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

import com.hs.app.UserConfig;
import com.hs.model.GameModel;
import com.hs.utils.ImageLoader;
import com.hs.utils.ImagePainter;

/**
 * Classe LevelsScene permettant d'afficher les niveaux disponibles.
 * 
 * @since 0.2
 * 
 * @version 0.2
 */
public final class LevelsScene extends HSScene {

    // ==================== ATTRIBUTS ==================== //

    /** Nombre de niveaux par ligne */private static final int MAX_LEVELS_LINE = 4;
    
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
	 * Méthode pour créer la zone de titre.
	 * 
	 * @return Zone de titre
	 * 
	 * @since 0.2
	 */
    private VBox createTitleSection() {
        Label label = new Label("SELECTION DU NIVEAU");
        label.getStyleClass().add("title-label");

        VBox box = new VBox(label);
        for (Node node : box.getChildren()) {
            VBox.setMargin(node, new Insets(0, 0, 60, 0));
        }
        box.setAlignment(Pos.CENTER);

        return box;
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
		Button button = new Button();

		double imgSize = 150;
		double gapSize = 30;

		Dimension2D buttonDimension = new Dimension2D(imgSize + gapSize, imgSize + gapSize);

		String imagePath;
		if (level <= UserConfig.getValue(UserConfig.Parameter.LEVEL_VALUE)) {
			imagePath = "/levels/level-" + level + ".png";
			button.setOnAction(e -> this.eventSelectLevel(level));
			button.getStyleClass().add("level-preview-button");
		} else {
			imagePath = ImageLoader.lockImageURL;
			button.getStyleClass().add("level-lock-button");
		}

		Canvas canvas = ImagePainter.drawInCanvas(imgSize, imgSize, ImageLoader.getUrl(imagePath));

		button.setGraphic(canvas);
		button.setPrefSize(buttonDimension.getWidth(), buttonDimension.getHeight());

		return button;
	}

	/**
	 * Méthode pour créer la zone des Level.
	 * 
	 * @return Zone des Level
	 * 
	 * @since 0.2
	 */
	private ScrollPane createLevelsSection() {
		GridPane pane = new GridPane();

		for (int i = 0; i < GameModel.NUMBER_LEVELS; i++) {
			int gridx = i % LevelsScene.MAX_LEVELS_LINE;
			int gridy = i / LevelsScene.MAX_LEVELS_LINE;

			Button levelButton = this.createLevelButton(i + 1);
			GridPane.setMargin(levelButton, new Insets(5, 5, 5, 5));
			pane.add(levelButton, gridx, gridy);
		}
		pane.setAlignment(Pos.CENTER);
		pane.getStyleClass().add("background-scene");

		return new ScrollPane(pane);
	}

	/**
	 * Méthode pour créer la zone des boutons.
	 * 
	 * @return Zone des boutons
	 * 
	 * @since 0.2
	 */
    private VBox createButtonsSection() {
        Button menuButton = new Button("MENU");
        Dimension2D buttonSize = new Dimension2D(200, 40);
        menuButton.setPrefSize(buttonSize.getWidth(), buttonSize.getHeight());
        menuButton.setOnAction(e -> this.eventHome());
        menuButton.getStyleClass().add("nav-button");

        VBox box = new VBox(menuButton);
        for (Node node : box.getChildren()) {
            VBox.setMargin(node, new Insets(10, 0, 10, 0));
        }
        box.setAlignment(Pos.CENTER);

        return box;
    }

    // =============== METHODES REDEFINIES =============== //

    @Override
    protected void createComponents() {
        VBox titleSection = this.createTitleSection();
        ScrollPane levelsSection = this.createLevelsSection();
        VBox buttonsSection = this.createButtonsSection();

        BorderPane.setMargin(titleSection, new Insets(15, 0, 0, 0));

        super.getParent().setTop(titleSection);
        super.getParent().setCenter(levelsSection);
        super.getParent().setBottom(buttonsSection);
    }
    
    @Override
    protected void setupLayout() {
        this.createComponents();
    }

    @Override
    public void refresh() {
        this.setupLayout();
    }

    // ==================== EVENEMENTS =================== //

    /**
     * Evenement lors du clic sur le bouton Menu.
     * 
     * @since 0.2
     */
    private void eventHome() {
        super.getView().setScene(super.getView().getHomeScene());
    }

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
