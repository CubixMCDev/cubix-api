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
    /** Rien : elle attend, les bras ballants. Pour qui se promène. */
    IDLE
}
