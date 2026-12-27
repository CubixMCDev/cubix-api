package fr.cubixmc.api.world;

import fr.cubixmc.api.item.Item;

/**
 * Un morceau d'une {@link Figure}, avec l'articulation par laquelle il tient à un autre. Son modèle est
 * dessiné autour d'elle : elle tombe en son milieu.
 *
 * @param shape l'objet qui porte le modèle, tourné vers le nord
 * @param parent le numéro du morceau qui le porte, plus petit que le sien ; -1 pour le premier, le corps
 * @param x l'articulation depuis le milieu de la figure, en blocs, avant agrandissement : vers sa gauche
 * @param y vers le haut
 * @param z vers l'avant
 */
public record Limb(Item shape, int parent, double x, double y, double z) {}
