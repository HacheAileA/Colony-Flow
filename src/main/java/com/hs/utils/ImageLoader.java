package com.hs.utils;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

import javax.imageio.ImageIO;

import com.hs.view.GameView;

public abstract class ImageLoader {
    
    /**
     * Méthode pour charger l'image.
     * 
     * @param folder Nom du dossier
     * @param name Nom du fichier
     * 
     * @return L'image
     * 
     * @since 0.1
     */
    public static BufferedImage load(String folder, String name) {
        try {
            URL url = GameView.class.getResource("/" + folder + "/" + name);
            if (url != null) {
                return ImageIO.read(url);
            } else {
                throw new IOException("[ERREUR] Le chemin n'est pas valide");
            }
        } catch (IOException e) {
            System.err.println("[ERREUR] Impossible de charger le niveau " + name + " : " + e.getMessage());
        }
        return null;    
    }
}
