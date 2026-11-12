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

    // ================ CLASSES INTERNES ================= //

    /**
     * Classe Parameter pour sauvegarder les configurations utilisateurs.
     * 
     * @since 0.2
     * 
     * @version 0.2
     */
    private static final class Parameter {
        
        /** Nom du paramètre */private final String label;
        /** Valeur du paramètre */private Integer value;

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
        
    /** Parameter pour le niveau */private static Parameter LEVEL_VALUE;
    /** Parameter pour le son */private static Parameter SOUND_VALUE;
    /** Parameter pour les animations */private static Parameter ANIMATIONS_VALUE;

    // ================== CONSTRUCTEURS ================== //

    /**
     * Méthode d'initialisation des Parameters.
     * 
     * @since 0.2
     */
    static {
        UserConfig.LEVEL_VALUE = new Parameter("level", 1);
        UserConfig.SOUND_VALUE = new Parameter("sound", 100);
        UserConfig.ANIMATIONS_VALUE = new Parameter("animations", 5);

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

    // ==================== METHODES ===================== //

    protected static void initConfig() {
        JsonObject json = getConfig();

        if (!json.has(LEVEL_VALUE.label)) {
            json.addProperty(LEVEL_VALUE.label, LEVEL_VALUE.value);
        }
        if (!json.has(SOUND_VALUE.label)) {
            json.addProperty(SOUND_VALUE.label, SOUND_VALUE.value);
        }
        if (!json.has(ANIMATIONS_VALUE.label)) {
            json.addProperty(ANIMATIONS_VALUE.label, ANIMATIONS_VALUE.value);
        }

        setConfig(json);
    }

    // ===== LEVEL ===== //

    /**
     * Getter du niveau du jeu.
     *
     * @return Le niveau du jeu
     *
     * @since 0.1
     */
    public static int getLevelValue() {
        JsonObject json = UserConfig.getConfig();
        Parameter parameter = UserConfig.LEVEL_VALUE;

        return (json.has(parameter.label)) ? json.get(parameter.label).getAsInt() : parameter.value;
    }

    /**
     * Setter du niveau du jeu.
     *
     * @param level Niveau du jeu
     *
     * @since 0.1
     */
    public static void setLevelValue(int level) {
        JsonObject json = UserConfig.getConfig();
        Parameter parameter = UserConfig.LEVEL_VALUE;

        parameter.value = level;
        json.addProperty(parameter.label, parameter.value);
        UserConfig.setConfig(json);
    }

    // ===== SOUND ===== //

    /**
     * Getter du son du jeu.
     *
     * @return Le son du jeu
     *
     * @since 0.2
     */
    public static int getSoundValue() {
        JsonObject json = UserConfig.getConfig();
        Parameter parameter = UserConfig.SOUND_VALUE;

        return (json.has(parameter.label)) ? json.get(parameter.label).getAsInt() : parameter.value;
    }

    /**
     * Setter du son du jeu.
     *
     * @param sound Son du jeu
     *
     * @since 0.2
     */
    public static void setSoundValue(int sound) {
        JsonObject json = UserConfig.getConfig();
        Parameter parameter = UserConfig.SOUND_VALUE;

        parameter.value = sound;
        json.addProperty(parameter.label, parameter.value);
        UserConfig.setConfig(json);
    }

    // ===== ANIMATIONS ===== //

    /**
     * Getter de la durée des animations du jeu.
     *
     * @return La durée des animations du jeu
     *
     * @since 0.2
     */
    public static int getAnimationValue() {
        JsonObject json = UserConfig.getConfig();
        Parameter parameter = UserConfig.ANIMATIONS_VALUE;

        return (json.has(parameter.label)) ? json.get(parameter.label).getAsInt() : parameter.value;
    }

    /**
     * Setter de la durée des animations du jeu.
     *
     * @param animations Durée des animations du jeu
     *
     * @since 0.2
     */
    public static void setAnimationValue(int animations) {
        JsonObject json = UserConfig.getConfig();
        Parameter parameter = UserConfig.ANIMATIONS_VALUE;

        parameter.value = animations;
        json.addProperty(parameter.label, parameter.value);
        UserConfig.setConfig(json);
    }
}
