package com.hs.view;

import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.geometry.Bounds;
import javafx.geometry.Dimension2D;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;	
import javafx.geometry.BoundingBox;
import javafx.scene.Scene;
import java.util.ArrayList;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

import com.hs.app.UserConfig;
import com.hs.model.Ant;
import com.hs.model.Bonus;
import com.hs.model.Hole;
import com.hs.model.Box;
import com.hs.model.Level;
import com.hs.model.Pixel;
import com.hs.utils.ImageLoader;
import com.hs.utils.ImagePainter;
import com.hs.utils.ThemeColors;

/**
 * Classe LevelScene permettant d'afficher un niveau.
 * 
 * @since 0.2
 * 
 * @version 0.3
 */
public final class LevelScene extends HSScene {

    // ==================== ATTRIBUTS ==================== //

    /** Canvas de l'image du niveau */private Canvas imageCanvas;
    /** Taille d'affichage (largeur et hauteur en pixels) de l'image du niveau */private static final int IMG_SIZE = 350;
    /** Zone fixe contenant l'image (évite de reconstruire l'affichage à chaque pixel retiré) */private StackPane imageWrapper;
    /** Instant exact de l'image précédente (en nanosecondes) pour calculer le temps écoulé */private long lastFrameNs;
    /** Valeur mémorisée de la vitesse d'animation pour éviter de relire le fichier config.json en boucle */private int cachedAnimDelay = 5;
    /** Compteur de temps (en secondes) avant de recharger le paramètre de vitesse d'animation */private double animDelayRefreshAcc;
    /** Position et taille mémorisées de l'image une fois bien placée à l'écran */private Bounds lastImgBounds;
    /** Position et taille mémorisées du terrier une fois bien placé à l'écran */private Bounds lastHoleBounds;
    /** Fenêtre actuellement affichée sur laquelle on surveille le placement des éléments */private Scene observedScene;
    /** Action déclenchée automatiquement dès que JavaFX a fini de placer les éléments à l'écran */private final Runnable layoutBoundsUpdater = this::updateCachedBounds;
    /** Canvas du trou */private Canvas holeCanvas;
    /** Calque transparent des fourmis */private Pane antOverlayPane;
    /** Zone de dessin des fourmis */private Canvas antCanvas;
    /** Boucle d'animation 60 FPS */private AnimationTimer antTimer;
    /** Niveau en cours */private Level level;

    /** Section du haut */private StackPane headerSection;
	/** Section des paramètres */private VBox settingsSection;
	/** Section des objets */private VBox objectsSection;
	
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
     * @since 0.2
     */
    public Level getLevel() {
        return this.level;
    }

    /**
     * Setter du Level.
     * 
     * @param level Nouveau Level
     * 
     * @since 0.2
     */
    public void setLevel(Level level) {
        this.level = level;
        this.boxColumns.clear();
        this.boxButtons.clear();
        this.levelSection = null;
        this.imageWrapper = null;
        this.imageCanvas = null;
        this.holeCanvas = null;
        this.lastImgBounds = null;
        this.lastHoleBounds = null;
        this.lastFrameNs = 0L;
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
	 * Méthode de création de la section des objets.
	 * 
	 * @since 0.2
	 */
	private void createObjectsSection() {
		this.objectsSection = new VBox();
		this.objectsSection.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);

		Label coinsLabel = new Label(String.valueOf(UserConfig.getValue(UserConfig.Parameter.COINS_VALUE)));
		coinsLabel.getStyleClass().add("level-coin-label");
		coinsLabel.setGraphic(ImagePainter.drawInCanvas(15.21, 17, ImageLoader.getUrl("/images/coin.png")));
		coinsLabel.setContentDisplay(ContentDisplay.RIGHT);
		
		Button removePixelsButton = new Button();
		removePixelsButton.setOnAction(e -> this.eventBuyBonus(new Bonus(Bonus.BonusType.PIXELS_CLEAR)));
		removePixelsButton.setGraphic(ImagePainter.drawInCanvas(60, 63, ImageLoader.getUrl("/images/bonus_firework_rocket.png")));
		removePixelsButton.getStyleClass().add("bonus-button");
		removePixelsButton.setContentDisplay(ContentDisplay.RIGHT);

		this.objectsSection.getChildren().addAll(coinsLabel, removePixelsButton);
		for (Node node : this.objectsSection.getChildren()) {
			VBox.setMargin(node, new Insets(5));
			BorderPane.setAlignment(node, Pos.CENTER);
		}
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

		this.headerSection.getChildren().addAll(centerContent, this.settingsSection, this.objectsSection);
	}

    /**
     * Vérifie si la partie est terminée (victoire ou défaite) et change de scène si besoin.
     * 
     * @return true si la partie est terminée, false sinon
     * 
     * @since 0.3
     */
    private boolean checkEndGame() {
		if (this.level.getAnts() != null && !this.level.getAnts().isEmpty()) {
			return false;
		}
        if (super.getView().getController().isVictory()) {
            super.getView().getController().winCoins();
            this.stopAntTimer();
            super.getView().setScene(new ResultScene(super.getView(), ResultScene.GameResult.VICTORY, this));
            return true;
        }
        if (super.getView().getController().isDefeat()) {
            this.stopAntTimer();
            super.getView().setScene(new ResultScene(super.getView(), ResultScene.GameResult.DEFEAT, this));
            return true;
        }
        return false;
    }
    /**
     * Méthode de création de la section de l'image.
     * 
     * @since 0.2
     */
    private void createLevelSection() {
        this.levelSection = new StackPane();

        this.imageWrapper = new StackPane();
        this.imageWrapper.setMinSize(LevelScene.IMG_SIZE, LevelScene.IMG_SIZE);
        this.imageWrapper.setPrefSize(LevelScene.IMG_SIZE, LevelScene.IMG_SIZE);
        this.imageWrapper.setMaxSize(LevelScene.IMG_SIZE, LevelScene.IMG_SIZE);
        this.updateImageCanvas();

        this.holeCanvas = this.createHoleCanvas();

        VBox centerBox = new VBox(8, this.imageWrapper, this.holeCanvas);
        centerBox.setAlignment(Pos.CENTER);
        this.levelSection.getChildren().add(centerBox);
    }


    /**
     * Remplace uniquement le Canvas de l'image à l'intérieur de imageWrapper sans recréer le layout.
     * 
     * @since 0.3
     */
    private void updateImageCanvas() {
        this.imageCanvas = ImagePainter.drawInCanvas(LevelScene.IMG_SIZE, LevelScene.IMG_SIZE, this.level.getLevelImage());
        if (this.imageWrapper != null) {
            this.imageWrapper.getChildren().setAll(this.imageCanvas);
            if (this.lastImgBounds == null
                    && this.imageWrapper.getScene() != null
                    && this.antOverlayPane != null
                    && this.antOverlayPane.getScene() != null) {
                this.updateCachedBounds();
            }
        }
    }


    /**
     * Force une passe de CSS et de layout si la scène est déjà attachée.
     * JavaFx calcule la position et la taille réelle de tous els éléments de l'interface.
     * 
     * @since 0.3
     */
    private void forceLayoutIfAttached() {
        Scene scene = super.getParent().getScene();
        if (scene != null && scene.getRoot() != null) {
            scene.getRoot().applyCss();
            scene.getRoot().layout();
            this.updateCachedBounds();
        }
    }
    /**
     * Méthode de création du Canvas représentant le trou central sous l'image.
     * 
     * @return Le Canvas contenant le rendu graphique du terrier
     * 
     * @since 0.2
     */
    private Canvas createHoleCanvas() {
        Hole hole = this.level.getHole();
        double width = 140;
        double height = 36;

        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        double cx = width / 2.0 - 10;
        double cy = height / 2.0;
        double rx = hole.getRadiusX();
        double ry = hole.getRadiusY();

        gc.setFill(Color.web("#8D6E63"));
        gc.fillOval(cx - rx - 3, cy - ry - 2, (rx + 3) * 2, (ry + 2) * 2);

        gc.setFill(Color.web("#2B1B17"));
        gc.fillOval(cx - rx, cy - ry, rx * 2, ry * 2);

        gc.setFill(Color.web("#C8A98E"));
        gc.fillOval(cx + rx + 4, cy - ry * 0.75, rx * 0.9, ry * 1.5);
        gc.setStroke(Color.web("#8D6E63"));
        gc.setLineWidth(1.2);
        gc.strokeOval(cx + rx + 4, cy - ry * 0.75, rx * 0.9, ry * 1.5);

        return canvas;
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
			if (i >= this.level.getNbBoxVisible()) {
				double imgSize = LevelScene.BOX_DIMENSION / 1.25;
				Button buySlotButton = new Button();
				buySlotButton.setOnAction(e -> this.eventBuyBonus(new Bonus(Bonus.BonusType.BOX_SLOT)));
				buySlotButton.setGraphic(ImagePainter.drawInCanvas(imgSize, imgSize, ImageLoader.getUrl("/images/bonus_lock.png")));
				buySlotButton.getStyleClass().add("bonus-button");
				
				boxSlot.getChildren().add(buySlotButton);
			}
			boxSlot.getStyleClass().add("box-slot-scene");
            GridPane.setMargin(boxSlot, insets);
            visibleGrid.add(boxSlot,i, 0);
        }

        int visibleIndex = 0;
        for (Box box : new ArrayList<>(this.level.getBoxVisibles())) {
            Button boxButton = this.createBoxButton(box, false);
            this.boxButtons.put(box, boxButton);
            GridPane.setMargin(boxButton, insets);
            visibleGrid.add(boxButton, visibleIndex, 0);
            visibleIndex++;
        }

        GridPane hiddenGrid = new GridPane();
        hiddenGrid.setAlignment(Pos.CENTER);
        for (int c = 0; c < Level.MAX_BOX_HIDDEN; c++){
            hiddenGrid.getColumnConstraints().add(new ColumnConstraints(LevelScene.BOX_DIMENSION + (double) 20));
        }

        if (this.boxColumns.isEmpty()){
            int index = 0;
            for (Box box : this.level.getBoxHidden()){
                this.boxColumns.put(box, index % Level.MAX_BOX_HIDDEN);
                index++;
            }
            int initialRows = (int) Math.ceil((double) this.level.getBoxHidden().size() / Level.MAX_BOX_HIDDEN);
            this.fixedBoxSectionHeight = gap + initialRows * (LevelScene.BOX_DIMENSION + 10) + (double) 15;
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
		if (!Platform.isFxApplicationThread()) {
			Platform.runLater(() -> this.refreshBox(box));
			return;
		}
		if (box != null && box.getRest() <= 0) {
			this.refreshBoxSection();
			this.refresh();
			return;
		}
		Button button = this.boxButtons.get(box);
		if (button != null) {
			button.setText(String.valueOf(box.getRest()));
			this.refresh();
		}
	}

	/**
	 * Méthode pour rafraîchir la section des Box.
	 * 
	 * @since 0.3
	 */
    public void refreshBoxSection() {
        if (!Platform.isFxApplicationThread()) {
            Platform.runLater(this::refreshBoxSection);
            return;
        }
        this.createBoxSection();
        super.getParent().setBottom(this.boxSection);
        if (this.antOverlayPane != null) {
            this.antOverlayPane.toFront();
        }
        this.forceLayoutIfAttached();
    }
	
	/**
	 * Méthode pour rafraîchir l'affichage des pièces.
	 * 
	 * @since 0.2 
	 */
	private void refreshCoins() {
		Label coinLabel = (Label) this.objectsSection.getChildren().get(0);
		coinLabel.setText(String.valueOf(UserConfig.getValue(UserConfig.Parameter.COINS_VALUE)));
	}

	/**
     * Initialise le calque transparent des fourmis et démarre la boucle d'animation.
     * 
     * @since 0.2
     */
    private void initAntOverlay() {
        if (this.antOverlayPane == null) {
            this.antOverlayPane = new Pane();
            this.antOverlayPane.setManaged(false);
            this.antOverlayPane.setMouseTransparent(true);
            this.antOverlayPane.relocate(0, 0);

            this.antCanvas = new Canvas();
            this.antCanvas.widthProperty().bind(super.getParent().widthProperty());
            this.antCanvas.heightProperty().bind(super.getParent().heightProperty());
            this.antOverlayPane.getChildren().add(this.antCanvas);
        }

        if (!super.getParent().getChildren().contains(this.antOverlayPane)) {
            super.getParent().getChildren().add(this.antOverlayPane);
        }

        if (this.antTimer == null) {
            this.antTimer = new AnimationTimer() {
                @Override
                public void handle(long now) {
                    renderAnts(now);
                }
            };
        }
        this.cachedAnimDelay = Math.max(1, UserConfig.getValue(UserConfig.Parameter.ANIMATIONS_VALUE));
        this.animDelayRefreshAcc = 0.0;
        this.lastFrameNs = 0L;
        this.antTimer.start();
        this.syncPulseListener();
    }

    /**
     * Met en place une surveillance sur la fenêtre active afin de récupérer la position
     * de l'image et du trou uniquement une fois que tout est bien placé à l'écran.
     * 
     * @since 0.3
     */
    private void syncPulseListener() {
        Scene currentScene = (this.antOverlayPane != null) ? this.antOverlayPane.getScene() : null;
        if (currentScene == this.observedScene) {
            return;
        }
        if (this.observedScene != null) {
            this.observedScene.removePostLayoutPulseListener(this.layoutBoundsUpdater);
        }
        this.observedScene = currentScene;
        if (this.observedScene != null) {
            this.observedScene.addPostLayoutPulseListener(this.layoutBoundsUpdater);
        }
    }

    /**
     * Enregistre en mémoire la position et la taille exactes de l'image et du terrier
     * à l'écran pour guider les fourmis sans erreur.
     * 
     * @since 0.3
     */
	private void updateCachedBounds() {
		if (this.antOverlayPane == null || this.imageWrapper == null || this.imageCanvas == null
				|| this.holeCanvas == null) {
			return;
		}
		if (this.antOverlayPane.getScene() == null || this.imageWrapper.getScene() == null
				|| this.holeCanvas.getScene() == null) {
			return;
		}
		if (this.imageWrapper.getWidth() <= 0 || this.imageWrapper.getHeight() <= 0
				|| this.holeCanvas.getWidth() <= 0 || this.holeCanvas.getHeight() <= 0) {
			return;
		}

		Bounds wrapperInScene = this.imageWrapper.localToScene(this.imageWrapper.getBoundsInLocal());
		Bounds wrapperBounds = (wrapperInScene != null) ? this.antOverlayPane.sceneToLocal(wrapperInScene) : null;
		double cw = (this.imageCanvas.getWidth() > 0) ? this.imageCanvas.getWidth() : LevelScene.IMG_SIZE;
		double ch = (this.imageCanvas.getHeight() > 0) ? this.imageCanvas.getHeight() : LevelScene.IMG_SIZE;
		if (wrapperBounds != null && wrapperBounds.getWidth() > 0 && wrapperBounds.getHeight() > 0) {
			double minX = wrapperBounds.getMinX() + (wrapperBounds.getWidth() - cw) / 2.0;
			double minY = wrapperBounds.getMinY() + (wrapperBounds.getHeight() - ch) / 2.0;
			this.lastImgBounds = new BoundingBox(minX, minY, cw, ch);
		}

		Bounds holeInScene = this.holeCanvas.localToScene(this.holeCanvas.getBoundsInLocal());
		Bounds holeBounds = (holeInScene != null) ? this.antOverlayPane.sceneToLocal(holeInScene) : null;
		if (holeBounds != null && holeBounds.getWidth() > 0 && holeBounds.getHeight() > 0) {
			this.lastHoleBounds = holeBounds;
		}
	}
	
    /**
     * Arrête la boucle d'animation des fourmis.
     * 
     * @since 0.2
     */
    private void stopAntTimer() {
        if (this.antTimer != null) {
            this.antTimer.stop();
        }
        this.lastFrameNs = 0L;
        if (this.observedScene != null) {
            this.observedScene.removePostLayoutPulseListener(this.layoutBoundsUpdater);
            this.observedScene = null;
        }
    }

    /**
     * Fait apparaître une fourmi au sommet d'une Box pour aller récolter un pixel cible.
     * 
     * @param box   Box d'où part la fourmi
     * @param pixel Pixel cible à récolter sur l'image
     * 
     * @since 0.2
     */
    public void spawnAnt(Box box, Pixel pixel) {
        if (!Platform.isFxApplicationThread()) {
            Platform.runLater(() -> this.spawnAnt(box, pixel));
            return;
        }
        if (this.level == null || box == null || pixel == null || this.antOverlayPane == null) {
            return;
        }

        Button btn = this.boxButtons.get(box);
        if (btn == null || btn.getScene() == null || this.antOverlayPane.getScene() == null) {
            return;
        }

        if (btn.getWidth() <= 0 || btn.getHeight() <= 0) {
            this.forceLayoutIfAttached();
        }

        Bounds btnInScene = btn.localToScene(btn.getBoundsInLocal());
        if (btnInScene == null) {
            return;
        }
        Bounds btnBounds = this.antOverlayPane.sceneToLocal(btnInScene);
        double startX = (btnBounds.getMinX() + btnBounds.getMaxX()) / 2.0;
        double startY = btnBounds.getMinY() + 6.0;

        Pixel boxPixel = box.getPixel();
        Color antColor = Color.rgb(boxPixel.getRed(), boxPixel.getGreen(), boxPixel.getBlue());
        this.level.getAnts().add(new Ant(startX, startY, pixel.getX(), pixel.getY(), antColor));
    }

    /**
     * Met à jour la position, calcule le déplacement de chaque fourmi et dessine l'ensemble des fourmis actives à chaque frame.
     * 
     * @param now Horloge interne JavaFx (en NS)
     *  
     * @since 0.2
     */
    private void renderAnts(long now) {
        if (this.antCanvas == null || this.level == null || this.imageWrapper == null || this.holeCanvas == null) {
            return;
        }
        if (this.antOverlayPane.getScene() == null || this.imageWrapper.getScene() == null || this.holeCanvas.getScene() == null) {
            return;
        }

        boolean sceneChanged = (this.observedScene != this.antOverlayPane.getScene());
        this.syncPulseListener();
        if (sceneChanged || this.lastImgBounds == null || this.lastHoleBounds == null) {
            this.forceLayoutIfAttached();
        }
        if (this.lastImgBounds == null || this.lastHoleBounds == null) {
            return;
        }

        if (this.lastFrameNs == 0L) {
            this.lastFrameNs = now;
            return;
        }
        double dt = Math.min((now - this.lastFrameNs) / 1_000_000_000.0, 0.05);
        this.lastFrameNs = now;
        if (dt <= 0.0) {
            return;
        }

        if (this.antCanvas.getWidth() <= 0 || this.antCanvas.getHeight() <= 0) {
            return;
        }
        GraphicsContext gc = this.antCanvas.getGraphicsContext2D();
        gc.clearRect(0, 0, this.antCanvas.getWidth(), this.antCanvas.getHeight());

        Bounds imgBounds = this.lastImgBounds;
        Bounds holeBounds = this.lastHoleBounds;

        Hole hole = this.level.getHole();
        double holeX = holeBounds.getMinX() + (holeBounds.getWidth() / 2.0) - (hole.getRadiusX() * 0.4);
        double holeY = (holeBounds.getMinY() + holeBounds.getMaxY()) / 2.0;
        hole.setPosition(holeX, holeY);

        int imgW = this.level.getLevelImage().getWidth();
        int imgH = this.level.getLevelImage().getHeight();
        if (imgW <= 0 || imgH <= 0) {
            return;
        }
        double cellW = imgBounds.getWidth() / imgW;
        double cellH = imgBounds.getHeight() / imgH;

        this.animDelayRefreshAcc += dt;
        if (this.animDelayRefreshAcc >= 0.3) {
            this.animDelayRefreshAcc = 0.0;
            this.cachedAnimDelay = Math.max(1, UserConfig.getValue(UserConfig.Parameter.ANIMATIONS_VALUE));
        }
        double speedPxPerSec = Math.clamp(90.0 / this.cachedAnimDelay, 6.0, 25.0) * 60.0;

        List<Ant> toRemove = new ArrayList<>();
        for (Ant ant : this.level.getAnts()) {
            double targetX = imgBounds.getMinX() + (ant.getTargetPixelX() + 0.5) * cellW;
            double targetY = imgBounds.getMinY() + (ant.getTargetPixelY() + 0.5) * cellH;

            boolean enteredHole = ant.update(targetX, targetY, holeX, holeY, speedPxPerSec, dt);
            if (enteredHole) {
                hole.incrementCollected();
                toRemove.add(ant);
                continue;
            }

            if (!ant.isCarryingPixel()) {
                double px = imgBounds.getMinX() + ant.getTargetPixelX() * cellW;
                double py = imgBounds.getMinY() + ant.getTargetPixelY() * cellH;
                gc.setFill(ant.getColor());
                gc.fillRect(px, py, cellW + 0.5, cellH + 0.5);
            }
        }

        if (!toRemove.isEmpty()) {
            this.level.getAnts().removeAll(toRemove);
        }

        for (Ant ant : this.level.getAnts()) {
            gc.save();
            gc.translate(ant.getX(), ant.getY());
            gc.rotate(Math.toDegrees(ant.getAngle()));

            gc.setStroke(Color.web("#3E2723"));
            gc.setLineWidth(1.2);
            double legOffset = Math.sin(ant.getWalkPhase()) * 2.0;
            for (int i = -1; i <= 1; i++) {
                double lx = i * 3.0;
                double swing = (i % 2 == 0) ? legOffset : -legOffset;
                gc.strokeLine(lx, 0, lx + swing, -6);
                gc.strokeLine(lx, 0, lx - swing, 6);
            }

            gc.setFill(Color.web("#3E2723"));
            gc.fillOval(-7, -3.2, 6.5, 6.4);
            gc.fillOval(-1.5, -2.2, 4.5, 4.4);
            gc.fillOval(2.5, -2.5, 4.2, 5.0);

            if (ant.isCarryingPixel()) {
                gc.setFill(ant.getColor());
                gc.fillRect(-6, -3.5, 6, 6);
                gc.setStroke(Color.WHITE);
                gc.setLineWidth(0.7);
                gc.strokeRect(-6, -3.5, 6, 6);
            }

            gc.restore();
        }
		
		if (this.level.getAnts().isEmpty()) {
			this.checkEndGame();
		}
    }

    // =============== METHODES REDEFINIES =============== //

    @Override
    protected void createComponents() {
		this.createSettingsSection();
		this.createObjectsSection();
		this.createHeaderSection();
        this.createLevelSection();
        this.createBoxSection();
    }

    @Override
    public void setupLayout() {
        if (this.checkEndGame()) {
            return;
        }

        this.createComponents();

        StackPane.setAlignment(this.settingsSection, Pos.TOP_LEFT);
        StackPane.setMargin(this.settingsSection, new Insets(22, 0, 0, 15));

        StackPane.setAlignment(this.objectsSection, Pos.TOP_RIGHT);
        StackPane.setMargin(this.objectsSection, new Insets(22, 15, 0, 0));

        this.headerSection.setAlignment(Pos.CENTER);
        super.getParent().setTop(this.headerSection);

        this.levelSection.setAlignment(Pos.TOP_CENTER);
        this.levelSection.setPadding(new Insets(10,0,0,0));
        super.getParent().setCenter(this.levelSection);

        this.boxSection.setAlignment(Pos.TOP_CENTER);
        super.getParent().setBottom(this.boxSection);

        this.initAntOverlay();
        this.antOverlayPane.toFront();
        this.forceLayoutIfAttached();
    }

    @Override
    public void refresh() {
        if (this.checkEndGame()) {
            return;
        }

        if (this.levelSection == null || this.imageWrapper == null || this.holeCanvas == null) {
            this.createLevelSection();
            this.levelSection.setAlignment(Pos.TOP_CENTER);
            this.levelSection.setPadding(new Insets(10, 0, 0, 0));
            super.getParent().setCenter(this.levelSection);
        } else {
            this.updateImageCanvas();
        }

        if (this.antOverlayPane != null) {
            this.antOverlayPane.toFront();
        }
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
			this.stopAntTimer();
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
		alert.setContentText("Ce bonus coûte " + bonus.getCost() + " pièces. Vous en avez "
				+ UserConfig.getValue(UserConfig.Parameter.COINS_VALUE) + ". Acheter ?");
		alert.showAndWait();

		if (alert.getResult() == ButtonType.OK && super.getView().getController().buyBonus(bonus.getCost())) {
			switch (bonus.getType()) {
				case BOX_SLOT:
					if (this.level.getNbBoxVisible() < Level.MAX_BOX_VISIBLE) {
						this.level.upgradeNbBoxVisible();

						this.createBoxSection();
						super.getParent().setBottom(this.boxSection);
                        if (this.antOverlayPane != null) {
                        this.antOverlayPane.toFront();
                        }
                        this.forceLayoutIfAttached();
					}

					break;

				case PIXELS_CLEAR:
					List<Integer> boxChoices = IntStream.range(0, this.level.getBoxVisibles().size())
							.map(index -> index + 1)
							.boxed()
							.toList();

					ComboBox<Integer> comboBox = new ComboBox<>(FXCollections.observableArrayList(boxChoices));
					comboBox.setPromptText("Sélectionner une boîte");
					Alert newAlert = new Alert(AlertType.INFORMATION);
					newAlert.setHeaderText("Choisir la boîte");
					newAlert.getDialogPane().setContent(comboBox);
					newAlert.showAndWait();

					Integer index = comboBox.getValue();
					if (index == null || index < 1) {
						break;
					}

					Pixel pixel = new Pixel(this.level.getBoxVisibles().get(index - 1).getPixel().getBits());

					if (super.getView().getController().removePixels(pixel)) {
						this.refresh();

						this.createBoxSection();
						super.getParent().setBottom(this.boxSection);
                        if (this.antOverlayPane != null) {
                        this.antOverlayPane.toFront();
                        }
                        this.forceLayoutIfAttached();
					}

					break;
			}

			this.refreshCoins();
		}
	}
}
