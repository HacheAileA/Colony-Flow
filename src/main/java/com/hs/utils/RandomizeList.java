package com.hs.utils;

import java.util.List;
import java.util.Random;

/**
 * Classe RandomizeList permettant d'orgzniser aléatoirement une liste.
 * 
 * @since 0.1
 * 
 * @version 0.1
 */
public abstract class RandomizeList {

    /**
     * Méthode d'organisation d'une liste aléatoirement avec l'algorithme de Fisher-Yates.
     * 
     * @param <E> Type de la liste
     * @param list Liste a trier
     * 
     * @since 0.1
     */
    public static <E> void randomize(List<E> list) {
        Random rd = new Random();

        for (int i = list.size() - 1; i > 0; i--) {
            int x = rd.nextInt(i + 1);

            E temp = list.get(i);
            list.set(i, list.get(x));
            list.set(x, temp);
        }
    }
}
