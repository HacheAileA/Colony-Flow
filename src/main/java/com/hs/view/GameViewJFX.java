package com.hs.view;

import com.hs.controller.GameController;
import com.hs.controller.SoundController;
import com.hs.model.GameModel;
import com.hs.model.Level;

import javafx.application.Application;
import javafx.stage.Screen;
import javafx.stage.Stage;

/**
 * Classe GameViewJFX permettant de créer toute la partie graphique.
 * 
 * @since 0.2
 * 
 * @version 0.2
 */
public final class GameViewJFX extends Application {

    // ==================== ATTRIBUTS ==================== //

    /** GameModel principal */private GameModel model;
    /** GameController principal */private GameController controller;

    /** MainStage */private Stage mainStage;

	/** CreditsScene */private CreditsScene creditsScene;
    /** HomeScene */private HomeScene homeScene;
    /** LevelScene */private LevelScene levelScene;
    /** LevelsScene */private LevelsScene levelsScene;
    /** SettingsScene */private SettingsScene settingsScene;

    // ==================== ACCESSEURS =================== //

    /**
     * Getter du GameModel.
     * 
     * @return GameModel principal
     * 
     * @since 0.1
     */
    public GameModel getModel() {
        return this.model;
    }

    /**
     * Getter du GameController.
     * 
     * @return GameController principal
     * 
     * @since 0.1
     */
    public GameController getController() {
        return this.controller;
    }

    /**
     * Setter du GameController.
     * 
     * @param controller GameController principal
     * 
     * @since 0.1
     */
	public void setController(GameController controller) {
		this.controller = controller;
	}
	
	/**
	 * Getter de la CreditsScene.
	 * 
	 * @return La CreditsScene
	 * 
	 * @since 0.2
	 */
	protected CreditsScene getCreditsScene() {
		return this.creditsScene;
	}

	/**
	 * Getter de la HomeScene.
	 * 
	 * @return La HomeScene
	 * 
	 * @since 0.2
	 */
    protected HomeScene getHomeScene() {
        return this.homeScene;
    }

    /**
     * Getter du LevelScene.
     * 
     * @return Le LevelScene
     * 
     * @since 0.2
     */
    public LevelScene getLevelScene(){
        return this.levelScene;
    }

    /**
     * Setter du LevelScene.
     * 
     * @param number Numéro du niveau
     * 
     * @since 0.2
     */
    public void setLevelScene(Integer number) {
        Level level = new Level(number);
        this.controller.organizeBoxOrder(level);
        this.levelScene.setLevel(level);
    }

    /**
     * Getter du LevelsScene.
     * 
     * @return Le LevelsScene
     * 
     * @since 0.2
     */
    public LevelsScene getLevelsScene() {
        return this.levelsScene;
    }

    /**
     * Getter du SettingsScene.
     * 
     * @return Le SettingsScene
     * 
     * @since 0.2
     */
    protected SettingsScene getSettingsScene() {
        return this.settingsScene;
    }

    // ==================== METHODES ===================== //

    /**
     * Méthode pour lancer l'affichage.
     * 
     * @since 0.2
     */
    public static void launch() {
        Application.launch();
    }

    /**
     * Méthode de création des Scenes.
     * 
     * @since 0.2
     */
	protected void createScenes() {
		this.creditsScene = new CreditsScene(this);
        this.homeScene = new HomeScene(this);
        this.levelScene = new LevelScene(this);
        this.levelsScene = new LevelsScene(this);
        this.settingsScene = new SettingsScene(this);
    }

    /**
     * Méthode de changement de la Scene active.
     * 
     * @param scene Nouvelle Scene
     * 
     * @since 0.2
     */
    public void setScene(HSScene scene) {
        SoundController.stopSound();
        if (!scene.hasAlreadyInit()) {
            scene.setupLayout();
        }
        this.mainStage.setScene(scene);
    }

    // =============== METHODES REDEFINIES =============== //

    /**    (non-Javadoc)
     * Méthode pour démarrer l'affichage graphique.
     * 
     * @param mainStage Stage principal
     * 
     * @see javafx.application.Application#start(javafx.stage.Stage)
     * 
     * @since 0.2
     */
    @Override
    public void start(Stage mainStage) {
        this.model = new GameModel();
        this.controller = new GameController(this.model, this);

        this.mainStage = mainStage;

        this.mainStage.setTitle("Colony Flow");
        this.mainStage.setWidth(800);
        this.mainStage.setHeight(Screen.getPrimary().getVisualBounds().getHeight());

        this.mainStage.setResizable(false);

        this.createScenes();
        this.setScene(this.homeScene);

        this.mainStage.show();
    }
}
