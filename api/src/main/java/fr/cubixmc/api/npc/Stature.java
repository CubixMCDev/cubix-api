package fr.cubixmc.api.npc;

/**
 * La carrure d'une personne en modèles du pack : les mêmes dessins donnent un grand maigre, une petite
 * ronde ou un enfant.
 *
 * @param height sa taille (1 : celle d'un joueur)
 * @param girth sa largeur, membres compris
 * @param head la taille de sa tête, par rapport au reste
 */
public record Stature(double height, double girth, double head) {

    public static final Stature PLAIN = new Stature(1, 1, 1);
    public static final Stature TALL = new Stature(1.1, 0.94, 0.93);
    public static final Stature SLIM = new Stature(0.98, 0.84, 0.98);
    public static final Stature STOUT = new Stature(0.95, 1.34, 1.04);
    public static final Stature SHORT = new Stature(0.86, 1.06, 1.1);
    public static final Stature TEEN = new Stature(0.8, 0.92, 1.14);
    public static final Stature CHILD = new Stature(0.62, 1.08, 1.42);

    public Stature {
        if (height <= 0 || girth <= 0 || head <= 0) {
            throw new IllegalArgumentException("Carrure impossible : " + height + ", " + girth + ", " + head);
        }
    }
}
