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

	// ================ CLASSES INTERNES ================= //

	public enum SoundAttributes {
		DEFEAT("Defeat", "defeat.wav"),
		GAME("Game", "game.wav"),
		VICTORY("Victory", "victory.wav");

		/** Nom du Sound */private final String name;
		/** Fichier du Sound */private final String file;

		/**
		 * Constructeur d'un SoundAttributes.
		 * 
		 * @param name Nom
		 * @param file Fichier
		 * 
		 * @since 0.2
		 */
		private SoundAttributes(String name, String file) {
			this.name = name;
			this.file = file;
		}

		public String getName() {
			return this.name;
		}
	}
    
    // ==================== ATTRIBUTS ==================== //

    /** Piste audio */private final Clip clip;
	/** Attributs du Sound */private final SoundAttributes attributes;

    // ================== CONSTRUCTEURS ================== //

    /**
	 * Constructeur d'un Sound.
	 * 
	 * @param clip Clip
	 * @param attributes Attributs
	 * 
	 * @since 0.2
	 */
	private Sound(Clip clip, SoundAttributes attributes) {
		this.clip = clip;
		this.attributes = attributes;
	}

	// ==================== ACCESSEURS =================== //

	// ==================== METHODES ===================== //
	
	/**
	 * Méthode pour charger un Sound.
	 * 
	 * @param attributes Attributs du Sound
	 * 
	 * @return Sound ou erreur
	 * 
	 * @since 0.2
	 */
	public static Try<Sound> load(SoundAttributes attributes) {
		URL url = Sound.class.getResource("/sounds/" + attributes.file);

		return (url == null)
				? Try.failure(new FileNotFoundException("[ERREUR] Impossible de récupérer le fichier du son " + attributes.file))
				: Try.of(() -> {
					try (AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(url)) {
						Clip clip = AudioSystem.getClip();
            			clip.open(audioInputStream);
                    	return new Sound(clip, attributes);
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
	 * Méthode pour jouer le Sound en boucle.
	 * 
	 * @since 0.2
	 */
    public void loop() {
        if (this.clip != null) {
            if (this.clip.isRunning()) {
                this.clip.stop();
            }
            this.clip.setFramePosition(0);
            this.clip.loop(Clip.LOOP_CONTINUOUSLY);
        }
    }

    /**
     * Méthode pour arrêter le Sound.
     * 
     * @since 0.2
     */
    public void stop() {
        if (this.clip != null && !this.attributes.name.equals(SoundAttributes.GAME.name)) {
            this.clip.stop();
        }
    }
}
