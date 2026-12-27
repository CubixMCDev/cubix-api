package fr.cubixmc.api.npc;

/** Ce que fait une personne quand on la laisse tranquille. */
public enum Gesture {
    /** Elle lève sa lanterne et guette. */
    WATCH,
    /** Trois coups de maillet, une pause. */
    HAMMER,
    /** Elle tient sa canne, et relance de temps en temps. */
    FISH,
    /** Elle remue, puis goûte. */
    COOK,
    /** Elle fait sauter sa bourse et montre ses marchandises. */
    TRADE,
    /** Elle suit une route sur sa carte. */
    READ,
    /** Un bâton sur l'épaule droite, qu'elle tient par le bout, même en marchant. */
    POLE,
    /** Une charge sur l'épaule gauche, une main dessus, même en marchant. */
    CRATE,
    /** Un panier au bout du bras gauche, qui ne balance pas. */
    BASKET,
    /** Elle pétrit, ou frotte, des deux mains. */
    KNEAD,
    /** Elle boit une gorgée de temps en temps. */
    DRINK,
    /** Un enfant : il sautille, les bras en l'air. */
    PLAY,
    /** Rien : elle attend, les bras ballants. Pour qui se promène. */
    IDLE
}
