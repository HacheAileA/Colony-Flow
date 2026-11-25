package com.hs.utils;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.util.logging.Logger;

import javax.imageio.ImageIO;

import com.hs.view.GameViewJFX;

/** 
 * Classe gérant le chargement des images.
 * 
 * @version 0.2
 */
public abstract class ImageLoader {
    // ==================== ATTRIBUTS ==================== //

    /** Chemin vers l'image d'un niveau verrouillé */public static String lockImageURL = "/images/lock.png";

    /** Logger de la classe */private static final Logger LOGGER = Logger.getLogger(ImageLoader.class.getName());
    
	// ================== CONSTRUCTEURS ================== //

	/**
	 * Constructeur privé pour résoudre le warning de Javadoc.
	 * 
	 * @since 0.2
	 */
	private ImageLoader() {
	}

	// ==================== ACCESSEURS =================== //

	// ==================== METHODES ===================== //
	
    /**
     * Méthode pour charger l'image.
     * 
     * @param folder Nom du dossier
     * @param name Nom du fichier
     * 
     * @return L'image
     * 
     * @since 0.2
     */
	public static BufferedImage load(String folder, String name) {
		try {
			URL url = GameViewJFX.class.getResource("/" + folder + "/" + name);
			if (url != null) {
				return ImageIO.read(url);
			} else {
				throw new IOException("[ERREUR] Le chemin n'est pas valide");
			}
		} catch (IOException e) {
			LOGGER.severe("Impossible de charger le niveau " + name + " : " + e.getMessage());
		}
		return null;
	}

	/**
	 * Méthode pour récupérer l'URL d'une image.
	 * 
	 * @param imagePath Nom de l'image
	 * 
	 * @return URL
	 * 
	 * @since 0.2
	 */
    public static URL getUrl(String imagePath) {
        return GameViewJFX.class.getResource(imagePath);
    }
}
