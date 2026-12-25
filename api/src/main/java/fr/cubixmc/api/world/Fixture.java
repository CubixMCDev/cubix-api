package fr.cubixmc.api.world;

import fr.cubixmc.api.item.Item;

/**
 * Une machine posée, d'un ou plusieurs blocs, que le pack montre d'un seul modèle. Ses blocs restent
 * dans le monde : on les clique et on les casse comme d'habitude, et qui n'a pas le pack les voit.
 * Sur le thread de jeu.
 */
public interface Fixture {

    /** Change de dessin : allumée, pleine, en marche… */
    void shape(Item shape);

    /** Retire le modèle ; les blocs redeviennent visibles, à charge du jeu de les enlever. */
    void remove();
}
