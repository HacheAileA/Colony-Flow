package com.hs.controller;

import java.util.Iterator;

import com.hs.model.Box;
import com.hs.model.Level;
import com.hs.model.Pixel;

public final class LevelController {

    // ==================== ATTRIBUTS ==================== //

    /** GameController principal */private GameController controller;

    // ================== CONSTRUCTEURS ================== //

    public LevelController(GameController controller) {
        this.controller = controller;
    }

    // ==================== METHODES ===================== //

    protected void organizeBoxOrder(Level level) {
        for (int i = 0; i < level.getLevelImage().getWidth(); i++) {
            for (int j = 0; j < level.getLevelImage().getHeight(); j++) {
                int rgb = level.getLevelImage().getRGB(i, j);
                Pixel pixel = new Pixel(rgb);

                Iterator<Box> it = level.getBoxVisibles().iterator();
                while (it.hasNext()) {
                    Box box = it.next();

                    if (box.getPixel().equals(pixel) && box.getRest() > 0) {
                        level.getLevelImage().setRGB(i, j, -1);
                        box.decrementeRest();

                        if (box.getRest() == 0) {
                            it.remove();
                        }
                        break;
                    }
                }
            }
        }
    }

    protected void chooseBox(Level level, Box box) {
        if (box != null && !box.isVisible() && level.getBoxHidden().contains(box)) {
            if (level.getBoxVisibles().size() < Level.MAX_BOX_VISIBLE) {
                level.getBoxVisibles().add(box);
                level.getBoxHidden().remove(box);

                box.setVisible();
                System.out.println("[LOG] Déplacement de la box : " + box);
            } else {
                System.out.println("[LOG] Aucune place disponible pour la box : " + box);
            }
        } else {
            System.out.println("[LOG] Impossible de choisir la box : " + box);
        }
    }
}
