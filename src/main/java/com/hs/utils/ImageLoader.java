package com.hs.utils;

import java.awt.image.BufferedImage;
import java.io.FileNotFoundException;
import java.net.URL;

import javax.imageio.ImageIO;

import com.hs.error.Try;
import com.hs.view.GameViewJFX;

/** 
 * Classe gérant le chargement des images.
 * 
 * @since 0.1
 * 
 * @version 0.2
 */
public final class ImageLoader {

    // ==================== ATTRIBUTS ==================== //

    /** Chemin vers l'image d'un niveau verrouillé */public static String lockImageURL = "/images/lock.png";
    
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
     * @return L'image ou une erreur
     * 
     * @since 0.1
     */
	public static Try<BufferedImage> load(String folder, String name) {
		URL url = GameViewJFX.class.getResource("/" + folder + "/" + name);
		
		return (url == null)
				? Try.failure(new FileNotFoundException("[ERREUR] Le chemin du niveau " + name + " n'est pas valide"))
				: Try.of(() -> ImageIO.read(url));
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
