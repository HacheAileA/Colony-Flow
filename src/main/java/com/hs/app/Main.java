package com.hs.app;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.hs.controller.GameController;
import com.hs.model.GameModel;
import com.hs.view.AppJFX;
import com.hs.view.GameView;

/**
 * Classe Main pour lancer le jeu.
 * 
 * @since 0.1
 * 
 * @version 0.1
 */
public final class Main {

    // ==================== ATTRIBUTS ==================== //

    /** Fichier de configuration */private static final File CONFIG_FILE = new File("config.json");
    /** Outil pour lire et écrire */private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur privé pour résoudre le warning de Javadoc.
     */
    private Main() {
    }

    // ==================== METHODES ===================== //

    /**
     * Getter du fichier de configuration.
     *
     * @return Le fichier de configuration
     *
     * @since 0.1
     */
    private static JsonObject getConfig() {
        if (!CONFIG_FILE.exists()) {
            return new JsonObject();
        }
        try (FileReader reader = new FileReader(Main.CONFIG_FILE)) {
            JsonObject json = GSON.fromJson(reader, JsonObject.class);

            if (json != null) {
                return json;
            }

        } catch (IOException e) {
            System.err.println("[ERREUR] Impossible de récupérer le fichier config.json");
        }

        return new JsonObject();
    }

    /**
     * Setter du fichier de configuration.
     *
     * @param json Fichier de configuration
     *
     * @since 0.1
     */
    private static void setConfig(JsonObject json) {
        try (FileWriter writer = new FileWriter(Main.CONFIG_FILE)) {
            GSON.toJson(json, writer);
        } catch (IOException e) {
            System.err.println("[ERREUR] Impossible d'écrire dans le fichier config.json");
        }
    }

    /**
     * Getter du niveau du jeu.
     *
     * @return Le niveau du jeu
     *
     * @since 0.1
     */
    public static int getLevel() {
        JsonObject json = Main.getConfig();

        return (json.has("level")) ? json.get("level").getAsInt() : 0;
    }

    /**
     * Setter du niveau du jeu.
     *
     * @param level Niveau du jeu
     *
     * @since 0.1
     */
    public static void setLevel(int level) {
        JsonObject json = Main.getConfig();

        json.addProperty("level", level);
        Main.setConfig(json);
    }
    
    /**
     * Méthode main par défaut.
     * 
     * @param args Arguments du programme.
     * 
     * @since 0.1
     */
    public static void main(String[] args) {
        /*
        GameModel model = new GameModel();
        GameView view = new GameView(model);
        GameController controller = new GameController(model, view);
        */

        AppJFX.launch();
    }
}