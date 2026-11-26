package com.hs.controller;

import java.util.HashMap;

import com.hs.app.UserConfig;
import com.hs.model.Sound;

/**
 * Classe SoundController permettant de gérer le son.
 * 
 * @since 0.2
 * 
 * @version 0.2
 */
public final class SoundController {

    // ==================== ATTRIBUTS ==================== //
    
    /** Sons utilisables */private static final HashMap<String, Sound> SOUNDS = new HashMap<>();
    /** Son actuel */private static Sound currentSound;

    // ================== CONSTRUCTEURS ================== //

    /**
     * Méthode d'initialisation des Sounds.
     * 
     * @since 0.2
     */
    static {
        SoundController.SOUNDS.put("Defeat", SoundController.load("defeat"));
        SoundController.SOUNDS.put("Victory", SoundController.load("victory"));
    }

    /**
     * Constructeur privé pour empêcher l'instanciation de la classe.
     * 
     * @since 0.2
     */
    private SoundController() {
    }

    // ==================== ACCESSEURS =================== //

    // ==================== METHODES ===================== //

    /**
     * Méthode pour jouer un Sound.
     * 
     * @param name Nom
     * 
     * @since 0.2
     */
    public static void playSound(String name) {
        SoundController.stopSound();

        SoundController.currentSound = SoundController.SOUNDS.get(name);
        if (SoundController.currentSound != null) {
            Integer volume = UserConfig.getValue(UserConfig.Parameter.SOUND_VALUE);
            SoundController.currentSound.setVolume(volume);

            if (volume != 0) {
                SoundController.currentSound.play();
            }
        }
    }

    /**
     * Méthode pour arrêter le Sound courant.
     * 
     * @since 0.2
     */
    public static void stopSound() {
        if (SoundController.currentSound != null) {
            SoundController.currentSound.stop();
        }
    }

    /**
     * Méthode pour charger un Sound.
     * 
     * @param name Nom
     * 
     * @return Sound
     * 
     * @since 0.2
     */
    private static Sound load(String name) {
        return new Sound(name + ".wav");
    }

    /**
    * Met à jour le volume du son en cours de lecture selon UserConfig.
    */
    public static void updateVolume() {
    if (SoundController.currentSound != null) {
        Integer volume = UserConfig.getValue(UserConfig.Parameter.SOUND_VALUE);
        SoundController.currentSound.setVolume(volume);
    }
}
}
