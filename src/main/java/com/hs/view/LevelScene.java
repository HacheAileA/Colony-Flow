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
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

import java.util.HashMap;
import java.util.Map;

import com.hs.controller.LevelController;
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

    /** Section du haut */private HBox headerSection;
   /** Section de l'image */private StackPane levelSection;
    /** Section des Box */private GridPane boxSection;
    /** Controleur du niveau */private LevelController levelController;

    Canvas canvas;
    /** Mémorisation des colonnes pour éviter le décalage horizontal */private final Map<Box, Integer> boxColumns = new HashMap<>();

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

    /**
     * Setter du LevelController.
     * 
     * @param levelController
     * 
     * @since 0.2
     */
    public void setLevelController(LevelController levelController) {
        this.levelController = levelController;
    }
    
    // ==================== METHODES ===================== //

    /**
     * Méthode de création de la section du haut.
     * 
     * @since 0.2
     */
    private void createHeaderSection() {
        Label levelNumberLabel = new Label("Niveau" + (String.valueOf(this.level.getLevelNumber())));

        Button restartButton = new Button("Recommencer");
        restartButton.setOnAction(e -> this.eventRestartLevel());

        Button menuButton = new Button("Menu");
        menuButton.setOnAction(e -> this.eventMenu());

        this.headerSection = new HBox(levelNumberLabel, restartButton, menuButton);
        for (Node node : this.headerSection.getChildren()) {
            BorderPane.setAlignment(node, Pos.CENTER);
            HBox.setMargin(node, new Insets(10, 0, 10, 0));
        }
    }

    /**
     * Méthode de création de la section de l'image.
     * 
     * @since 0.2
     */
    private void createLevelSection() {
        this.levelSection = new StackPane();

        int imgSize = 500;
        this.canvas = ImagePainter.drawInCanvas(imgSize, imgSize, this.level.getLevelImage());
        this.levelSection.getChildren().add(this.canvas);

        LevelController levelController = super.getView().getController().getLevelController();

        if (levelController.isVictory()) {
            this.levelSection.getChildren().add(this.getVictoryOverlay());
        } else if (levelController.isDefeat()) {
            this.levelSection.getChildren().add(this.getDefeatOverlay());
        }
    }

    /**
     * Méthode de création de la section des Box.
     * 
     * @since 0.2
     */
    private void createBoxSection() {
        this.boxSection = new GridPane();
        Insets insets = new Insets(5, 10, 5, 10);

        int visibleIndex = 0;
        for (Box box : this.level.getBoxVisibles()){
            Button boxButton = this.createBoxButton(box, false);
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
        Dimension2D boxSize = new Dimension2D(60, 60);
        boxButton.setPrefSize(boxSize.getWidth(), boxSize.getHeight());
        boxButton.setMinSize(boxSize.getWidth(), boxSize.getHeight());
        boxButton.setMaxSize(boxSize.getWidth(), boxSize.getHeight());
        boxButton.setAlignment(Pos.CENTER);

        Pixel rbg = box.getPixel();
        Color color = Color.rgb(rbg.getRed(), rbg.getGreen(), rbg.getBlue());
        boxButton.setBackground(new Background(new BackgroundFill(color, CornerRadii.EMPTY, Insets.EMPTY)));
        boxButton.setTextFill(ThemeColors.isLightColor(color) ? Color.BLACK : Color.WHITE);

        if (!isFirstLine || box.isActive()) {
            boxButton.setDisable(true);
        } else {
            boxButton.setOnAction(e -> this.eventChooseBox(box));
        }

        return boxButton;
    }

    public void refresh() {
        this.setupLayout();
    }

    /**
     * Construit l'overlay de victoire.
     * 
     * @return Conteneur de l'overlay de défaite
     * 
     * @since 0.2
     */
    private VBox getVictoryOverlay() {
        VBox overlay = new VBox(20);
        overlay.setAlignment(Pos.CENTER);
        overlay.setStyle("-fx-background-color: rgba(0, 0, 0, 0.75);");

        Label title = new Label("NIVEAU TERMINÉ !");
        title.setStyle("-fx-font-size: 40px; -fx-text-fill: white; -fx-font-weight: bold;");

        Button nextBtn = new Button("Niveau Suivant");
        nextBtn.setStyle("-fx-font-size: 18px; -fx-padding: 10 20; -fx-cursor: hand;");
        nextBtn.setOnAction(e -> super.getView().getController().loadNextLevel());

        Button menuBtn = new Button("Retour au menu");
        menuBtn.setStyle("-fx-font-size: 18px; -fx-padding: 10 20; -fx-cursor: hand;");
        menuBtn.setOnAction(e -> super.getView().setScene(super.getView().getLevelsScene()));

        overlay.getChildren().addAll(title, nextBtn, menuBtn);
        return overlay;
    }

    /**
     * Construit l'overlay de défaite.
     * 
     * @return Conteneur de l'overlay de défaite
     * 
     * @since 0.2
     */
    private VBox getDefeatOverlay() {
        VBox overlay = new VBox(20);
        overlay.setAlignment(Pos.CENTER);
        overlay.setStyle("-fx-background-color: rgba(80, 0, 0, 0.75);");

        Label title = new Label("DÉFAITE...");
        title.setStyle("-fx-font-size: 40px; -fx-text-fill: white; -fx-font-weight: bold;");

        Button restartBtn = new Button("Recommencer");
        restartBtn.setStyle("-fx-font-size: 18px; -fx-padding: 10 20; -fx-cursor: hand;");
        restartBtn.setOnAction(e -> {
    this.setLevel(super.getView().getController().restartLevel());
    this.setupLayout();});

        Button menuBtn = new Button("Retour au menu");
        menuBtn.setStyle("-fx-font-size: 18px; -fx-padding: 10 20; -fx-cursor: hand;");
        menuBtn.setOnAction(e -> super.getView().setScene(super.getView().getLevelsScene()));

        overlay.getChildren().addAll(title, restartBtn, menuBtn);
        return overlay;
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
        this.createComponents();

        this.headerSection.setAlignment(Pos.CENTER);
        super.getParent().setTop(this.headerSection);

        this.levelSection.setAlignment(Pos.CENTER);
        this.levelSection.setPadding(new Insets(50, 0, 50, 0));
        super.getParent().setCenter(this.levelSection);

        this.boxSection.setAlignment(Pos.CENTER);
        LevelController levelController = super.getView().getController().getLevelController();
        this.boxSection.setDisable(levelController.isVictory() || levelController.isDefeat());
        super.getParent().setBottom(this.boxSection);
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
    private void eventMenu() {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setHeaderText("");
        alert.setContentText("Retourner au menu ?");
        alert.showAndWait();
        if (alert.getResult() == ButtonType.OK) {
            super.getView().setScene(super.getView().getSettingsScene());
        }
    }
}
