package com.hs.app;

import java.util.Arrays;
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
 * @since 0.1
 * 
 * @version 0.2
 */
public final class UserConfig {

    // ================ CLASSES INTERNES ================= //

    /**
     * Classe Parameter pour sauvegarder les configurations utilisateurs.
     * 
     * @since 0.2
     * 
     * @version 0.2
     */
    public enum Parameter {
        LEVEL_VALUE("level", 1),
        SOUND_VALUE("sound", 100),
		ANIMATIONS_VALUE("animations", 5),
		COINS_VALUE("coins", 0);

        /** Nom du paramètre */private final String label;
        /** Valeur du paramètre */private final Integer value;

        /**
         * Constructeur d'un Parameter.
         * 
         * @param label Nom
         * @param value Valeur
         * 
         * @since 0.2
         */
        private Parameter(String label, Integer value) {
            this.label = label;
            this.value = value;
        }
    }

    // ==================== ATTRIBUTS ==================== //

    /** Fichier de configuration */private static File CONFIG_FILE = new File("config.json");
    /** Outil pour lire et écrire */private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    /** Logger de la classe */private static final Logger LOGGER = Logger.getLogger(UserConfig.class.getName());

    // ================== CONSTRUCTEURS ================== //

    /**
     * Méthode d'initialisation des Parameters.
     * 
     * @since 0.2
     */
    static {
        UserConfig.initConfig();
    }

    /**
     * Constructeur privé pour empêcher l'instanciation de la classe.
     * 
     * @since 0.1
     */
    private UserConfig() {
    }
    
    // ==================== ACCESSEURS =================== //
    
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

        } catch (IOException _) {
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
		} catch (IOException _) {
			LOGGER.severe("[ERREUR] Impossible d'écrire dans le fichier config.json");
		}
	}
	
	/**
     * Getter d'un Parameter.
     * 
     * @param parameter Parameter à récupérer
     *
     * @return Valeur du Parameter
     *
     * @since 0.2
     */
    public static int getValue(Parameter parameter) {
        JsonObject json = UserConfig.getConfig();

        return (json.has(parameter.label)) ? json.get(parameter.label).getAsInt() : parameter.value;
    }

    /**
     * Setter du Parameter du jeu.
     *
     * @param parameter Parameter du jeu
     * @param value Nouvelle valeur
     *
     * @since 0.2
     */
	public static void setValue(Parameter parameter, Integer value) {
		JsonObject json = UserConfig.getConfig();

		json.addProperty(parameter.label, value);
		UserConfig.setConfig(json);
	}

    // ==================== METHODES ===================== //

    /**
     * Méthode pour initialiser le fichier de configuration.
     * 
     * @since 0.2
     */
    protected static void initConfig() {
        JsonObject json = getConfig();

		Arrays.stream(Parameter.values())
				.filter(parameter -> !json.has(parameter.label))
				.forEach(parameter -> json.addProperty(parameter.label, parameter.value));

        setConfig(json);
    }

	/**
	 * Méthode pour ajouter une valeur à un Parameter
	 * 
	 * @param parameter Parameter
	 * @param value		Valeur
	 * 
	 * @since 0.2
	 */
	public static void addValue(Parameter parameter, Integer value) {
		UserConfig.setValue(parameter, UserConfig.getValue(parameter) + value);
	}
}
