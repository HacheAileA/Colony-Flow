package com.hs.view;

import javafx.geometry.Dimension2D;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

import java.util.HashMap;
import java.util.Map;

import com.hs.app.UserConfig;
import com.hs.controller.SoundController;
import com.hs.model.Bonus;
import com.hs.model.Box;
import com.hs.model.Level;
import com.hs.model.Pixel;
import com.hs.utils.ImagePainter;
import com.hs.utils.ThemeColors;

/**
 * Classe LevelScene permettant d'afficher un niveau.
 * 
 * @since 0.1
 * 
 * @version 0.2
 */
public class LevelScene extends HSScene {

    // ==================== ATTRIBUTS ==================== //

    /** Niveau en cours */private Level level;

    /** Section du haut */private VBox headerSection;
    /** Section de l'image */private StackPane levelSection;
    /** Section des Box */private GridPane boxSection;

    /** Mémorisation des colonnes pour éviter le décalage horizontal */private final Map<Box, Integer> boxColumns = new HashMap<>();
    /** Boutons associés à leurs Box */private final Map<Box, Button> boxButtons = new HashMap<>();
    
    /** Taille des boutons des Box */private static final int BOX_DIMENSION = 60;

    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur de LevelScene.
     * 
     * @param view GameViewJFX principale
     * 
     * @since 0.2
     */
    public LevelScene(GameViewJFX view) {
        this(view, null);
    }

    /**
     * Constructeur de LevelScene.
     * 
     * @param view  GameViewJFX principale
     * @param level Niveau
     * 
     * @since 0.2
     */
    public LevelScene(GameViewJFX view, Level level) {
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
     * @since 0.2
     */
    private void createHeaderSection() {
        Label levelNumberLabel = new Label("NIVEAU " + (String.valueOf(this.level.getLevelNumber())));
        levelNumberLabel.getStyleClass().add("title-label");

        Button settingsButton = new Button("Paramètres");
        settingsButton.setOnAction(e -> this.eventOpenSettings());

        Button restartButton = new Button("Recommencer");
        restartButton.setOnAction(e -> this.eventRestartLevel());

        Button levelsButton = new Button("Niveaux");
        levelsButton.setOnAction(e -> this.eventLevels());

		Button buySlotButton = new Button("+1");
		buySlotButton.setOnAction(e -> this.eventBuyBonus(new Bonus(Bonus.BonusType.BOX_SLOT)));

        HBox buttonSection = new HBox(20, settingsButton, restartButton, levelsButton, buySlotButton);
        for (Node node : buttonSection.getChildren()) {
            node.getStyleClass().add("nav-button");
        }
        buttonSection.setAlignment(Pos.CENTER);

        this.headerSection = new VBox(levelNumberLabel, buttonSection);
        for (Node node : this.headerSection.getChildren()) {
            BorderPane.setAlignment(node, Pos.CENTER);
            VBox.setMargin(node, new Insets(10, 0, 10, 0));
        }
        this.headerSection.setAlignment(Pos.CENTER);
    }

    /**
     * Méthode de création de la section de l'image.
     * 
     * @since 0.2
     */
    private void createLevelSection() {
        this.levelSection = new StackPane();

        int imgSize = 500;
        Canvas canvas = ImagePainter.drawInCanvas(imgSize, imgSize, this.level.getLevelImage());
        this.levelSection.getChildren().add(canvas);

        if (super.getView().getController().isVictory()) {
            this.levelSection.getChildren().add(this.getResultOverlay(true));
            SoundController.playSound("Victory");
            super.getView().getController().saveNextLevel();
        } else if (super.getView().getController().isDefeat()) {
            this.levelSection.getChildren().add(this.getResultOverlay(false));
            SoundController.playSound("Defeat");
        }
    }

    /**
     * Méthode de création de la section des Box.
     * 
     * @since 0.2
     */
    private void createBoxSection() {
        this.boxSection = new GridPane();
        this.boxButtons.clear();

        int gap = 120;
        RowConstraints visibleRow = new RowConstraints(gap);
        visibleRow.setMinHeight(gap);
        visibleRow.setMaxHeight(gap);
        this.boxSection.getRowConstraints().add(visibleRow);

        Insets insets = new Insets(5, 10, 5, 10);

        for (int i = 0; i < Level.MAX_BOX_VISIBLE; i++) {
            StackPane boxSlot = new StackPane();
            boxSlot.setMinSize(LevelScene.BOX_DIMENSION, LevelScene.BOX_DIMENSION);
            boxSlot.setMaxSize(LevelScene.BOX_DIMENSION, LevelScene.BOX_DIMENSION);
            boxSlot.setPrefSize(LevelScene.BOX_DIMENSION, LevelScene.BOX_DIMENSION);
			if (i < this.level.getNbBoxVisible()) {
				boxSlot.getStyleClass().add("box-slot-scene");
			} else {
				boxSlot.getStyleClass().add("box-slot-scene-lock");
			}
            GridPane.setMargin(boxSlot, insets);
            this.boxSection.add(boxSlot, i, 0);
        }

        int visibleIndex = 0;
        for (Box box : this.level.getBoxVisibles()){
            Button boxButton = this.createBoxButton(box, false);
            this.boxButtons.put(box, boxButton);
            GridPane.setMargin(boxButton, insets);
            this.boxSection.add(boxButton, visibleIndex, 0);
            visibleIndex++;
        }

        if (this.boxColumns.isEmpty()){
            int index = 0;
            for (Box box : this.level.getBoxHidden()){
                this.boxColumns.put(box, index % Level.MAX_BOX_HIDDEN);
                index++;
            }
        }

        int [] rowCounts = new int [Level.MAX_BOX_HIDDEN];
        for (Box box : this.level.getBoxHidden()){
            int col = this.boxColumns.get(box);
            int row = rowCounts [col] + 1;

            Button boxButton= this.createBoxButton(box, row==1);
            this.boxButtons.put(box, boxButton);
            GridPane.setMargin(boxButton, insets);
            this.boxSection.add(boxButton, col, row);
            rowCounts[col]++;
        }

        this.boxSection.setAlignment(Pos.CENTER);
    }

    /**
     * Méthode de création d'un bouton.
     * 
     * @param box         Box à transformer en bouton
     * @param isFirstLine Indicateur de position
     * 
     * @return Bouton créé
     * 
     * @since 0.2
     */
    private Button createBoxButton(Box box, boolean isFirstLine) {
        Button boxButton = new Button(String.valueOf(box.getRest()));
        Dimension2D boxSize = new Dimension2D(LevelScene.BOX_DIMENSION, LevelScene.BOX_DIMENSION);
        boxButton.setPrefSize(boxSize.getWidth(), boxSize.getHeight());
        boxButton.setMinSize(boxSize.getWidth(), boxSize.getHeight());
        boxButton.setMaxSize(boxSize.getWidth(), boxSize.getHeight());
        boxButton.setAlignment(Pos.CENTER);

        Pixel rbg = box.getPixel();
        Color color = Color.rgb(rbg.getRed(), rbg.getGreen(), rbg.getBlue());
        boxButton.setBackground(new Background(new BackgroundFill(color, new CornerRadii(10), Insets.EMPTY)));
        boxButton.setTextFill(ThemeColors.isLightColor(color) ? Color.BLACK : Color.WHITE);

        if (!isFirstLine || box.isActive()) {
            boxButton.setDisable(true);
        } else {
            boxButton.setOnAction(e -> this.eventChooseBox(box));
        }
        boxButton.getStyleClass().add("level-box-button");

        return boxButton;
    }

    /**
     * Construit l'overlay de résultat du niveau.
     * 
     * @param isVictory Indicateur de victoire
     * 
     * @return Conteneur de l'overlay
     * 
     * @since 0.2
     */
    private VBox getResultOverlay(boolean isVictory) {
        VBox overlay = new VBox(20);
        overlay.setAlignment(Pos.CENTER);
        if (isVictory) {
            overlay.getStyleClass().add("overlay-victory-box");
        } else {
            overlay.getStyleClass().add("overlay-defeat-box");
        }

        Label title = new Label(isVictory ? "NIVEAU TERMINÉ !" : "DÉFAITE...");
        title.getStyleClass().add("title-label");

        Button resultBtn = new Button(isVictory ? "Niveau Suivant" : "Recommencer");
        resultBtn.setOnAction(isVictory
                ? e -> this.eventLoadNextLevel()
                : e -> {
                    this.setLevel(super.getView().getController().restartLevel());
                    this.setupLayout();
                });

        Button menuBtn = new Button("Retour aux niveaux");
        menuBtn.setOnAction(e -> this.eventLevels());

        overlay.getChildren().addAll(title, resultBtn, menuBtn);
        for (Node node : overlay.getChildren()) {
            if (node instanceof Button) {
                node.getStyleClass().add("nav-button");
            }
        }
        return overlay;
    }

    /**
     * Méthode pour rafraîchir l'affichage d'une Box.
     * 
     * @param box Box à mettre à jour
     * 
     * @since 0.2
     */
    public void refreshBox(Box box) {
        Button button = this.boxButtons.get(box);
        if (button != null) {
            button.setText(String.valueOf(box.getRest()));
            this.refresh();
        }
    }

    // =============== METHODES REDEFINIES =============== //

    @Override
    protected void createComponents() {
        this.createHeaderSection();
        this.createLevelSection();
        this.createBoxSection();
    }

    @Override
    public void setupLayout() {
        this.createComponents();

        boolean disableMenu = super.getView().getController().isVictory() || super.getView().getController().isDefeat();

        this.headerSection.setAlignment(Pos.CENTER);
        this.headerSection.setDisable(disableMenu);
        super.getParent().setTop(this.headerSection);

        this.levelSection.setAlignment(Pos.CENTER);
        super.getParent().setCenter(this.levelSection);

        this.boxSection.setAlignment(Pos.CENTER);
        this.boxSection.setDisable(disableMenu);
        super.getParent().setBottom(this.boxSection);
    }

    @Override
    public void refresh() {
        this.createLevelSection();

        this.levelSection.setAlignment(Pos.CENTER);
        super.getParent().setCenter(this.levelSection);
    }

    // ==================== EVENEMENTS =================== //

    /**
     * Evénement quand on clique sur une Box.
     * 
     * @param box Box cliquée
     * 
     * @since 0.2
     */
    private void eventChooseBox(Box box) {
        super.getView().getController().chooseBox(box, this);
        this.setupLayout();
    }

    private void eventOpenSettings() {
        SettingsScene settingsScene = super.getView().getSettingsScene();

        settingsScene.setPreviousScene(this);
        super.getView().setScene(settingsScene);
    }

    /**
     * Evénement quand on clique sur le bouton pour recommencer le Level.
     * 
     * @since 0.2
     */
    private void eventRestartLevel() {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setHeaderText("");
        alert.setContentText("Recommencer le niveau ?");
        alert.showAndWait();
        if (alert.getResult() == ButtonType.OK) {
            this.setLevel(super.getView().getController().restartLevel());
            this.setupLayout();
        }
    }

    /**
     * Evénement quand on clique sur le bouton pour retourner au menu.
     * 
     * @since 0.2
     */
	private void eventLevels() {
		Alert alert = new Alert(AlertType.CONFIRMATION);
		alert.setHeaderText("");
		alert.setContentText("Retourner aux niveaux ?");
		alert.showAndWait();
		if (alert.getResult() == ButtonType.OK) {
			super.getView().setScene(super.getView().getLevelsScene());
		}
	}
	
	/**
	 * Evénement quand on clique sur le bouton pour acheter un bonus.
	 * 
	 * @param bonus Bonus
	 * 
	 * @since 0.2
	 */
	private void eventBuyBonus(Bonus bonus) {
		Alert alert = new Alert(AlertType.CONFIRMATION);
		alert.setHeaderText(bonus.getDescription());
		alert.setContentText("Ce boost coûte " + bonus.getCost() + " pièces. Vous en avez " + UserConfig.getValue(UserConfig.Parameter.COINS_VALUE) + ". Acheter ?");
		alert.showAndWait();
		if (this.level.getNbBoxVisible() < Level.MAX_BOX_VISIBLE && alert.getResult() == ButtonType.OK && super.getView().getController().buyBonus(bonus.getCost())) {
			this.level.upgradeNbBoxVisible();
			this.createBoxSection();
			super.getParent().setBottom(this.boxSection);
		}
    }

    private void eventLoadNextLevel() {
        super.getView().getController().loadNextLevel();
    }
}
