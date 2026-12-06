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
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.layout.ColumnConstraints;

import java.util.HashMap;
import java.util.Map;

import com.hs.model.Box;
import com.hs.model.Level;
import com.hs.model.Pixel;
import com.hs.utils.ImageLoader;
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

    /** Section du haut */private StackPane headerSection;
	/** section des paramètres */private VBox settingsSection;
	
    /** Section de l'image */private StackPane levelSection;
    /** Section des Box */private VBox boxSection;

    /**Hauteur fixe de la section des Box */private double fixedBoxSectionHeight;

    /** Mémorisation des colonnes pour éviter le décalage horizontal */private final Map<Box, Integer> boxColumns = new HashMap<>();
    /** Boutons associés à leurs Box */private final Map<Box, Button> boxButtons = new HashMap<>();
    
	/** Taille des boutons des Box */private static final int BOX_DIMENSION = 60;
	
	/** Indique si les options du menu sont affichées */private boolean showMenu;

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
	 * Méthode de création de la section des paramètres.
	 * 
	 * @since 0.2
	 */
	private void createSettingsSection() {
		this.settingsSection = new VBox();
		this.settingsSection.getStyleClass().add("level-settings-box");
		this.settingsSection.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
		this.showMenu = false;

		double imgSize = 21.29;

		Button menuButton = new Button();
		menuButton.setGraphic(ImagePainter.drawInCanvas(imgSize, imgSize, ImageLoader.getUrl("/images/menu.png")));
		menuButton.setOnAction(e -> this.eventShowMenu(!this.showMenu));

		Button homeButton = new Button();
		homeButton.setGraphic(ImagePainter.drawInCanvas(imgSize, imgSize, ImageLoader.getUrl("/images/home.png")));
		homeButton.setOnAction(e -> this.eventHome());

		Button settingsButton = new Button();
		settingsButton.setGraphic(ImagePainter.drawInCanvas(imgSize, imgSize, ImageLoader.getUrl("/images/settings.png")));
		settingsButton.setOnAction(e -> this.eventOpenSettings());

		this.settingsSection.getChildren().addAll(menuButton, homeButton, settingsButton);
		for (Node node : this.settingsSection.getChildren()) {
			node.getStyleClass().add("settings-icon-button");
			VBox.setMargin(node, new Insets(5));
			BorderPane.setAlignment(node, Pos.CENTER);
		}

		menuButton.getStyleClass().clear();
		menuButton.getStyleClass().add("settings-icon-main-button");
		this.eventShowMenu(this.showMenu);
	}

    /**
     * Méthode de création de la section du haut.
     * 
     * @since 0.2
     */
	private void createHeaderSection() {
		this.headerSection = new StackPane();

		Label levelNumberLabel = new Label("NIVEAU " + (String.valueOf(this.level.getLevelNumber())));
		levelNumberLabel.getStyleClass().add("title-label");

		VBox centerContent = new VBox(levelNumberLabel);
		for (Node node : centerContent.getChildren()) {
			VBox.setMargin(node, new Insets(15, 0,15, 0));
		}
		centerContent.setAlignment(Pos.CENTER);

		this.headerSection.getChildren().addAll(centerContent, this.settingsSection);
	}

    /**
     * Méthode de création de la section de l'image.
     * 
     * @since 0.2
     */
    private void createLevelSection() {
        this.levelSection = new StackPane();

        int imgSize = 350;
        Canvas canvas = ImagePainter.drawInCanvas(imgSize, imgSize, this.level.getLevelImage());
        this.levelSection.getChildren().add(canvas);

        if (super.getView().getController().isVictory()) {
            super.getView().setScene(new ResultScene(super.getView(), ResultScene.GameResult.VICTORY, this));
        } else if (super.getView().getController().isDefeat()) {
            super.getView().setScene(new ResultScene(super.getView(), ResultScene.GameResult.DEFEAT, this));
        }
    }

    /**
     * Méthode de création de la section des Box.
     * 
     * @since 0.2
     */
    private void createBoxSection() {
        this.boxSection = new VBox();
        this.boxButtons.clear();

        int gap = 120;
        Insets insets = new Insets(5, 10, 5, 10);

        GridPane visibleGrid = new GridPane();
        RowConstraints visibleRow = new RowConstraints(gap);
        visibleRow.setMinHeight(gap);
        visibleRow.setMaxHeight(gap);
        visibleGrid.getRowConstraints().add(visibleRow);
        visibleGrid.setAlignment(Pos.CENTER);


        for (int i = 0; i < Level.MAX_BOX_VISIBLE; i++) {
            StackPane boxSlot = new StackPane();
            boxSlot.setMinSize(LevelScene.BOX_DIMENSION, LevelScene.BOX_DIMENSION);
            boxSlot.setMaxSize(LevelScene.BOX_DIMENSION, LevelScene.BOX_DIMENSION);
            boxSlot.setPrefSize(LevelScene.BOX_DIMENSION, LevelScene.BOX_DIMENSION);
            boxSlot.getStyleClass().add("box-slot-scene");
            GridPane.setMargin(boxSlot, insets);
            visibleGrid.add(boxSlot,i, 0);
        }

        int visibleIndex = 0;
        for (Box box : this.level.getBoxVisibles()){
            Button boxButton = this.createBoxButton(box, false);
            this.boxButtons.put(box, boxButton);
            GridPane.setMargin(boxButton, insets);
            visibleGrid.add(boxButton, visibleIndex, 0);
            visibleIndex++;
        }

        GridPane hiddenGrid = new GridPane();
        hiddenGrid.setAlignment(Pos.CENTER);
        for (int c = 0; c < Level.MAX_BOX_HIDDEN; c++){
            hiddenGrid.getColumnConstraints().add(new ColumnConstraints(LevelScene.BOX_DIMENSION + 20));
        }

        if (this.boxColumns.isEmpty()){
            int index = 0;
            for (Box box : this.level.getBoxHidden()){
                this.boxColumns.put(box, index % Level.MAX_BOX_HIDDEN);
                index++;
            }
            int initialRows = (int) Math.ceil((double) this.level.getBoxHidden().size() / Level.MAX_BOX_HIDDEN);
            this.fixedBoxSectionHeight = gap + initialRows * (LevelScene.BOX_DIMENSION + 10) + 15;
        }

        int [] rowCounts = new int [Level.MAX_BOX_HIDDEN];
        for (Box box : this.level.getBoxHidden()){
            int col = this.boxColumns.get(box);
            int row = rowCounts [col];

            Button boxButton= this.createBoxButton(box, row==0);
            this.boxButtons.put(box, boxButton);
            GridPane.setMargin(boxButton, insets);
            hiddenGrid.add(boxButton, col, row);
            rowCounts[col]++;
        }


        this.boxSection.getChildren().addAll(visibleGrid, hiddenGrid);
        this.boxSection.setMinHeight(this.fixedBoxSectionHeight);
        this.boxSection.setPrefHeight(this.fixedBoxSectionHeight);
        this.boxSection.setMaxHeight(this.fixedBoxSectionHeight);
        this.boxSection.setAlignment(Pos.TOP_CENTER);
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
		this.createSettingsSection();
		this.createHeaderSection();
        this.createLevelSection();
        this.createBoxSection();
    }

    @Override
    public void setupLayout() {
        this.createComponents();

		boolean disableMenu = super.getView().getController().isVictory() || super.getView().getController().isDefeat();
		
		StackPane.setAlignment(this.settingsSection, Pos.TOP_LEFT);
		StackPane.setMargin(this.settingsSection, new Insets(22, 0, 0, 15));

        this.headerSection.setAlignment(Pos.CENTER);
		this.headerSection.setDisable(disableMenu);
        super.getParent().setTop(this.headerSection);

        this.levelSection.setAlignment(Pos.TOP_CENTER);
        this.levelSection.setPadding(new Insets(10,0,0,0));
        super.getParent().setCenter(this.levelSection);

        this.boxSection.setAlignment(Pos.TOP_CENTER);
        this.boxSection.setDisable(disableMenu);
        super.getParent().setBottom(this.boxSection);
    }

    @Override
    public void refresh() {
        this.createLevelSection();

        this.levelSection.setAlignment(Pos.TOP_CENTER);
        this.levelSection.setPadding(new Insets(10,0,0,0));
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

	/**
	 * Evénement quand on clique sur le bouton pour afficher le menu.
	 * 
	 * @param visible Afficher ou non
	 * 
	 * @since 0.2
	 */
	private void eventShowMenu(boolean visible) {
		this.showMenu = visible;
		for (Node node : this.settingsSection.getChildren().subList(1, this.settingsSection.getChildren().size())) {
			node.setVisible(visible);
			node.setManaged(visible);
		}
	}

	/**
	 * Evénement quand on clique sur le bouton pour ouvrir les paramètres.
	 * 
	 * @since 0.2
	 */
    private void eventOpenSettings() {
        SettingsScene settingsScene = super.getView().getSettingsScene();

        settingsScene.setPreviousScene(this);
        super.getView().setScene(settingsScene);
    }

    /**
     * Evénement quand on clique sur le bouton pour retourner au menu.
     * 
     * @since 0.2
     */
    private void eventHome() {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setHeaderText("");
        alert.setContentText("Retourner aux niveaux ?");
        alert.showAndWait();
        if (alert.getResult() == ButtonType.OK) {
            super.getView().setScene(super.getView().getLevelsScene());
        }
    }
}
