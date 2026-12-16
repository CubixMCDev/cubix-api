package fr.cubixmc.api.world;

/**
 * Le flotteur d'une canne à pêche, avec sa ligne jusqu'à la canne du joueur. Il vole, retombe et
 * flotte s'il touche l'eau. Il disparaît tout seul si le joueur lâche sa canne, s'éloigne trop ou
 * part. Sur n'importe quel fil.
 */
public interface Bobber {

    /** Où il est. */
    Position position();

    /** Il flotte sur l'eau (sinon : encore en vol, ou posé sur un bloc). */
    boolean floating();

    /** Posé sur un bloc, hors de l'eau. */
    boolean grounded();

    /** Retiré : ramené, ou la canne n'est plus en main. */
    boolean removed();

    /**
     * Le tire sur l'eau jusqu'à ce point, comme un poisson qui nage (il reste à la surface). Sans
     * effet si le point n'est pas de l'eau, ou si le flotteur ne flotte pas.
     */
    void drag(double x, double z);

    /** L'enfonce de tant de blocs sous la surface (0 : il remonte et flotte à nouveau). */
    void sink(double depth);

    void remove();
}
