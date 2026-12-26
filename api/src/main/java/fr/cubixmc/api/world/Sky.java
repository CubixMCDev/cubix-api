package fr.cubixmc.api.world;

/** Le temps qu'il fait pour un joueur. */
public enum Sky {
    CLEAR,
    RAIN,
    /** La pluie, un ciel noir ; les éclairs restent à envoyer ({@link Effects#lightning}). */
    STORM,
    /** On n'y voit plus qu'à quelques pas. Sur une mer seulement ({@code CUBIX_TERRAIN=mer}). */
    MIST
}
