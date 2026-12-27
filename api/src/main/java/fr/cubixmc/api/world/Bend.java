package fr.cubixmc.api.world;

/**
 * Comment un morceau d'une {@link Figure} se tient, par rapport à celui qui le porte.
 *
 * @param pitch en degrés ; positif : il plonge du nez
 * @param yaw positif : il se tourne vers sa droite
 * @param roll positif : son côté gauche monte
 * @param x de combien il glisse, en blocs, avant agrandissement : vers la gauche
 * @param y vers le haut
 * @param z vers l'avant
 * @param size sa taille : 1 comme dessiné, 0 pour le cacher
 */
public record Bend(double pitch, double yaw, double roll, double x, double y, double z, double size) {

    /** Comme il est dessiné. */
    public static final Bend NONE = new Bend(0, 0, 0, 0, 0, 0, 1);

    public static final Bend HIDDEN = new Bend(0, 0, 0, 0, 0, 0, 0);

    public static Bend turn(double pitch, double yaw, double roll) {
        return new Bend(pitch, yaw, roll, 0, 0, 0, 1);
    }

    public Bend slide(double x, double y, double z) {
        return new Bend(pitch, yaw, roll, this.x + x, this.y + y, this.z + z, size);
    }

    public Bend sized(double size) {
        return new Bend(pitch, yaw, roll, x, y, z, size);
    }
}
