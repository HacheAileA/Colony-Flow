package com.hs.app;

import java.util.logging.Logger;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;

/** 
 * Classe gérant la sauvegarde et le chargement de la configuration.
 * 
 * @version 0.2
 */

public class UserConfig {

    // ==================== ATTRIBUTS ==================== //

    /** Fichier de configuration */private static final File CONFIG_FILE = new File("config.json");
    /** Outil pour lire et écrire */private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    /** Logger de la classe */private static final Logger LOGGER = Logger.getLogger(UserConfig.class.getName());

    // ==================== METHODES ===================== //

    /**
     * Constructeur privé pour empêcher l'instanciation de la classe.
     * 
     * @since 0.1
     */
    private UserConfig(){}
    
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
        try (FileReader reader = new FileReader(CONFIG_FILE)) {
            JsonObject json = GSON.fromJson(reader, JsonObject.class);

            if (json != null) {
                return json;
            }

        } catch (IOException e) {
            LOGGER.severe("[ERREUR] Impossible de récupérer le fichier config.json");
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
        try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
            GSON.toJson(json, writer);
        } catch (IOException e) {
            LOGGER.severe("[ERREUR] Impossible d'écrire dans le fichier config.json");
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
        JsonObject json = UserConfig.getConfig();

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
        JsonObject json = UserConfig.getConfig();

        json.addProperty("level", level);
        UserConfig.setConfig(json);
    }
}
