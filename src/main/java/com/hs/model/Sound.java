package com.hs.model;

import java.net.URL;
import java.util.logging.Logger;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;

/**
 * Classe Sound permettant de représenter un son.
 * 
 * @since O.2
 * 
 * @version 0.2
 */
public class Sound {
    
    // ==================== ATTRIBUTS ==================== //

    /** URL du Sound */private URL soundURL;
    /** Piste audio */private Clip clip;

    /** Logger de la classe */private static final Logger LOGGER = Logger.getLogger(Sound.class.getName());

    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur d'un Sound.
     * 
     * @param path Chemin
     * 
     * @since 0.2
     */
    public Sound(String path) {
        try {
            this.soundURL = Sound.class.getResource("/sounds/" + path);

            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(this.soundURL);
            this.clip = AudioSystem.getClip();
            this.clip.open(audioInputStream);
        } catch (Exception _) {
            LOGGER.severe("[ERREUR] Impossible de récupérer le fichier du son " + path);
        }
    }

    // ==================== ACCESSEURS =================== //

    // ==================== METHODES ===================== //

    /**
     * Méthode pour définir le volume du Sound.
     * 
     * @param volume Vomume
     * 
     * @since 0.2
     */
    public void setVolume(Integer volume) {
    if (this.clip != null && this.clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
        FloatControl volumeControl = (FloatControl) this.clip.getControl(FloatControl.Type.MASTER_GAIN);

        if (volume <= 0) {
            volumeControl.setValue(volumeControl.getMinimum());
        } else {
            float gain = volume / 100.0f;
            float dB = (float) (20.0 * Math.log10(gain));
            dB = Math.max(volumeControl.getMinimum(), Math.min(volumeControl.getMaximum(), dB));
            volumeControl.setValue(dB);
        }
    }
}

    /**
     * Méthode pour jouer le Sound.
     * 
     * @since 0.2
     */
    public void play() {
        if (this.clip != null) {
            if (this.clip.isRunning()) {
                this.clip.stop();
            }
            this.clip.setFramePosition(0);
            this.clip.start();
        }
    }

    /**
     * Méthode pour arrêter le Sound.
     * 
     * @since 0.2
     */
    public void stop() {
        if (this.clip != null) {
            this.clip.stop();
        }
    }
}
