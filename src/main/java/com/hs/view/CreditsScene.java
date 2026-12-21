package com.hs.view;

import java.io.FileNotFoundException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import com.hs.error.Try;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.geometry.Dimension2D;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.ScrollPane.ScrollBarPolicy;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

/**
 * Classe CreditsScene permettant d'afficher les crédits.
 * 
 * @since 0.2
 * 
 * @version 0.2
 */
public final class CreditsScene extends HSScene {

	// ==================== ATTRIBUTS ==================== //

	/** Nom du fichier */private static final String NAME = "credits.txt";
	/** Contenu du fichier */private final String content;

	// ================== CONSTRUCTEURS ================== //

	/**
     * Constructeur de CreditsScene.
     * 
     * @param view GameViewJFX principale
     * 
     * @since 0.2
     */
	public CreditsScene(GameViewJFX view) {
		super(view);

		Try<String> text = CreditsScene.load();
		this.content = (text.isSuccess()) ? text.get() : "";
	}

	// ==================== METHODES ===================== //

	/**
	 * Méthode pour charger le texte du fichier.
	 * 
	 * @return Contenu du fichier
	 * 
	 * @since 0.2
	 */
	private static Try<String> load() {
		final Path file = Path.of(NAME);

		return (file == null)
				? Try.failure(new FileNotFoundException("[ERREUR] Impossible de récupérer le fichier " + NAME))
				: Try.of(() -> Files.readString(file, StandardCharsets.UTF_8));
	}

	/**
     * Méthode pour créer la zone de titre.
     * 
     * @return Zone de titre
     * 
     * @since 0.2
     */
	private VBox createTitleSection() {
		Label label = new Label("CREDITS");
		label.getStyleClass().add("title-label");

		VBox box = new VBox(label);
		box.setAlignment(Pos.CENTER);

		return box;
	}

	/**
     * Méthode pour créer la zone de contenu du texte.
     * 
     * @return Zone de contenu
     * 
     * @since 0.2
     */
	private VBox createContentSection() {
		Label text = new Label(this.content);
		text.getStyleClass().add("credits-text-label");

		ScrollPane scrollPane = new ScrollPane(text);
		scrollPane.setVbarPolicy(ScrollBarPolicy.NEVER);
		Platform.runLater(() -> {
			Timeline scroll = new Timeline(
					new KeyFrame(Duration.ZERO, new KeyValue(scrollPane.vvalueProperty(), 0)),
					new KeyFrame(Duration.seconds(15), new KeyValue(scrollPane.vvalueProperty(), 1))
			);
			scroll.play();
		});

		VBox box = new VBox(scrollPane);
		for (Node node : box.getChildren()) {
			VBox.setMargin(node, new Insets(30));
		}
		box.setAlignment(Pos.CENTER);

		return box;
	}

	/**
     * Méthode pour créer la zone du bouton.
     * 
     * @return Zone du bouton
     * 
     * @since 0.2
     */
	private VBox createButtonSection() {
		Button backButton = new Button("RETOUR");
		Dimension2D backButtonSize = new Dimension2D(200, 40);
		backButton.setPrefSize(backButtonSize.getWidth(), backButtonSize.getHeight());
		backButton.setOnAction(e -> this.eventBack());
		backButton.getStyleClass().add("nav-button");

		VBox box = new VBox(backButton);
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
		VBox contentSection = this.createContentSection();
		VBox buttonSection = this.createButtonSection();

		BorderPane.setMargin(titleSection, new Insets(15, 0, 0, 0));

		super.getParent().setTop(titleSection);
		super.getParent().setCenter(contentSection);
		super.getParent().setBottom(buttonSection);
	}

	@Override
	protected void setupLayout() {
		this.createComponents();
	}

	@Override
	public void refresh() {
		// Empty
	}

	// ==================== EVENEMENTS =================== //

	/**
     * Evenement lors du clic sur le bouton Retour.
     * 
     * @since 0.2
     */
	private void eventBack() {
		super.getView().setScene(super.getView().getSettingsScene());
	}
}
