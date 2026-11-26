package com.hs.model;

import java.io.FileNotFoundException;
import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;

import com.hs.error.Try;

/**
 * Classe Sound permettant de représenter un son.
 * 
 * @since O.2
 * 
 * @version 0.2
 */
public class Sound {
    
    // ==================== ATTRIBUTS ==================== //

    /** Piste audio */private final Clip clip;

    // ================== CONSTRUCTEURS ================== //

    /**
     * Constructeur d'un Sound.
     * 
     * @param path Chemin
     * 
     * @since 0.2
     */
	private Sound(Clip clip) {
		this.clip = clip;
	}

    // ==================== ACCESSEURS =================== //

	// ==================== METHODES ===================== //
	
	/**
	 * Méthode pour charger un Sound.
	 * 
	 * @param path Chemin du Sound
	 * 
	 * @return Sound ou erreur
	 * 
	 * @since 0.2
	 */
	public static Try<Sound> load(String path) {
		URL url = Sound.class.getResource("/sounds/" + path);

		return (url == null)
				? Try.failure(new FileNotFoundException("[ERREUR] Impossible de récupérer le fichier du son " + path))
				: Try.of(() -> {
					try (AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(url)) {
						Clip clip = AudioSystem.getClip();
            			clip.open(audioInputStream);
                    	return new Sound(clip);
					}
				});
	}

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
				dB = Math.clamp(dB, volumeControl.getMinimum(), volumeControl.getMaximum());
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
