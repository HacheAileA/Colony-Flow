package com.hs.view;

import com.hs.controller.SoundController;

import javafx.geometry.Dimension2D;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

/**
 * Classe HomeScene permettant d'afficher le menu.
 * 
 * @since 0.2
 * 
 * @version 0.2
 */
public final class HomeScene extends HSScene {

    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur de HomeScene.
     * 
     * @param view GameViewJFX principale
     * 
     * @since 0.2
     */
    public HomeScene(GameViewJFX view) {
        super(view);
    }

	// ==================== METHODES ===================== //

	/**
	 * Méthode pour créer la zone de texte du titre.
	 * 
	 * @param text Texte
	 * @param onTop Texte en haut
	 * 
	 * @return Zone de texte
	 * 
	 * @since 0.2
	 */
	private StackPane createTitleText(String text, boolean onTop) {
		Text shadow = new Text(text);
		shadow.getStyleClass().add(onTop ? "home-top-shadow-text" : "home-bottom-shadow-text");

		Text title = new Text(text);
		title.getStyleClass().add(onTop ? "home-top-text" : "home-bottom-text");

		return new StackPane(shadow, title);
	}

	/**
	 * Méthode pour créer la zone de titre.
	 * 
	 * @return Zone de titre
	 * 
	 * @since 0.2
	 */
	private VBox createTitleSection() {
		StackPane titleLabelTop = this.createTitleText("C O L O N Y", true);
		StackPane titleLabelBottom = this.createTitleText("F L O W", false);

		VBox titleGroup = new VBox(titleLabelTop, titleLabelBottom);
		titleGroup.getStyleClass().add("home-title-text");
		titleGroup.setAlignment(Pos.CENTER);
		titleGroup.setSpacing(10);

		return titleGroup;
	}

	/**
	 * Méthode pour créer la zone des boutons.
	 * 
	 * @return Zone des boutons
	 * 
	 * @since 0.2
	 */
    private VBox createButtonsSection() {
        Button playButton = new Button("JOUER");
        Button settingsButton = new Button("PARAMETRES");
        Button quitButton = new Button("QUITTER");

        Dimension2D buttonSize = new Dimension2D(200, 50);

        playButton.setOnAction(e -> this.eventPlay());
        settingsButton.setOnAction(e -> this.eventSettings());
        quitButton.setOnAction(e -> this.eventQuit());

        VBox group = new VBox(playButton, settingsButton, quitButton);
        for (Node node : group.getChildren()) {
            ((Button) node).setPrefSize(buttonSize.getWidth(), buttonSize.getHeight());
            node.getStyleClass().add("nav-button");
            VBox.setMargin(node, new Insets(10, 0, 10, 0));
        }
        group.setAlignment(Pos.CENTER);

        return group;
    }

    // =============== METHODES REDEFINIES =============== //

    @Override
    protected void createComponents() {
        VBox titleSection = this.createTitleSection();
        VBox buttonsSection = this.createButtonsSection();

        VBox menu = new VBox(titleSection, buttonsSection);
        for (Node node : menu.getChildren()) {
            BorderPane.setAlignment(node, Pos.CENTER);
        }

        menu.setAlignment(Pos.CENTER);
        super.getParent().setCenter(menu);
    }

    @Override
    protected void setupLayout() {
        this.createComponents();
		super.setAlreadyInit();
		
		SoundController.playSound("Game");
    }

    @Override
    public void refresh() {
        // Empty
    }

    // ==================== EVENEMENTS =================== //

    /**
     * Evenement lors du clic sur le bouton Jouer (Choix du niveau).
     * 
     * @since 0.2
     */
    private void eventPlay() {
        super.getView().setScene(super.getView().getLevelsScene());
    }

    /**
     * Evenement lors du clic sur le bouton Paramètres.
     * 
     * @since 0.2
     */
    private void eventSettings() {
        SettingsScene settingsScene = super.getView().getSettingsScene();

        settingsScene.setPreviousScene(this);
        super.getView().setScene(settingsScene);
    }

    /**
     * Evenement lors du clic sur le bouton Quitter.
     * 
     * @since 0.2
     */
    private void eventQuit() {
        System.exit(0);
    }
}
