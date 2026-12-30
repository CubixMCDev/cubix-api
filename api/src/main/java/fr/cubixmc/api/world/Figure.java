package fr.cubixmc.api.world;

import java.util.List;

/**
 * Un décor en plusieurs morceaux articulés : une bête qui marche, un oiseau qui bat des ailes. Le client
 * glisse d'une pose à la suivante, à la vitesse de son écran.
 */
public interface Figure extends Prop {

    /**
     * Prend ces poses l'une après l'autre, sans fin, en partant de l'une d'elles au hasard : deux bêtes
     * voisines ne bougent pas ensemble. Redonner la même liste ne change rien.
     *
     * @param poses pour chacune, un {@link Bend} par morceau
     * @param ticks le temps d'une pose à la suivante
     */
    void play(List<List<Bend>> poses, int ticks);

    /**
     * Ce qu'il fait, par un numéro propre à ce modèle (de 0 à 104). Bedrock ne suit pas les poses : son
     * pack a ses mouvements à lui, et ce numéro choisit lequel.
     */
    default void pose(int number) {}
}
