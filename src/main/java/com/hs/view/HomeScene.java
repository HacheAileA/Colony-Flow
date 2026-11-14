package com.hs.view;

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
 * @since 0.1
 * 
 * @version 0.2
 */
public class HomeScene extends HSScene {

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

    // ==================== ACCESSEURS =================== //

    // ==================== METHODES ===================== //

    private StackPane createTitleText(String text, boolean onTop) {        
        Text shadow = new Text(text);
        shadow.getStyleClass().add(onTop ? "home-top-shadow-text" : "home-bottom-shadow-text");

        Text title = new Text(text);
        title.getStyleClass().add(onTop ? "home-top-text" : "home-bottom-text");

        return new StackPane(shadow, title);
    }

    private VBox createTitleSection() {
        StackPane titleLabelTop = this.createTitleText("C O L O N Y", true);
        StackPane titleLabelBottom = this.createTitleText("F L O W", false);

        VBox titleGroup = new VBox(titleLabelTop, titleLabelBottom);
        titleGroup.getStyleClass().add("home-title-text");
        titleGroup.setAlignment(Pos.CENTER);
        titleGroup.setSpacing(10);

        return titleGroup;
    }

    private VBox createButtonsSection() {
        Button playButton = new Button("JOUER");
        Button settingsButton = new Button("PARAMETRES");
        Button quitButton = new Button("QUITTER");

        Dimension2D buttonSize = new Dimension2D(200, 50);
        playButton.setPrefSize(buttonSize.getWidth(), buttonSize.getHeight());
        settingsButton.setPrefSize(buttonSize.getWidth(), buttonSize.getHeight());
        quitButton.setPrefSize(buttonSize.getWidth(), buttonSize.getHeight());

        playButton.setOnAction(e -> this.eventPlay());
        settingsButton.setOnAction(e -> this.eventSettings());
        quitButton.setOnAction(e -> this.eventQuit());

        VBox buttonsGroup = new VBox(playButton, settingsButton, quitButton);
        for (Node node : buttonsGroup.getChildren()) {
            node.getStyleClass().add("nav-button");
            VBox.setMargin(node, new Insets(10, 0, 10, 0));
        }
        buttonsGroup.setAlignment(Pos.CENTER);

        return buttonsGroup;
    }

    // =============== METHODES REDEFINIES =============== //

    @Override
    protected void createComponents() {
        VBox titleSection = this.createTitleSection();
        VBox buttonsSection = this.createButtonsSection();

        VBox localMenu = new VBox(titleSection, buttonsSection);
        for (Node node : localMenu.getChildren()) {
            BorderPane.setAlignment(node, Pos.CENTER);
        }

        localMenu.setAlignment(Pos.CENTER);
        super.getParent().setCenter(localMenu);
    }

    @Override
    protected void setupLayout() {
        this.createComponents();
        super.setAlreadyInit();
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
        super.getView().setScene(super.getView().getSettingsScene());
    }

    /**
     * Evenement lors du clic sur le bouton Quitter.
     * 
     * @since 0.1
     */
    private void eventQuit() {
        System.exit(0);
    }
}
