package fr.cubixmc.api.world;

import fr.cubixmc.api.player.CubixPlayer;
import java.util.function.Consumer;

/** Un familier qui suit son maître. Sur le thread de jeu, sauf {@link #remove()}. */
public interface Pet {

    /** Un clic droit sur le familier. */
    record Click(CubixPlayer player, boolean sneaking) {}

    void remove();

    /**
     * Appelé au clic droit d'un joueur sur le familier, sur le thread de jeu. Un seul écouteur : le
     * dernier remplace le précédent. Le compagnon d'épaule ne se clique pas.
     */
    void onClick(Consumer<Click> listener);

    /**
     * Ce joueur monte sur son dos : le familier va où il regarde, avec les touches de marche, et
     * saute avec lui. Il descend en s'accroupissant. Sans effet sur le compagnon d'épaule.
     */
    void ride(CubixPlayer rider);

    /** Quelqu'un est sur son dos. */
    boolean ridden();

    /** Une petite fête : il bondit, avec ces particules ({@code minecraft:heart}) et ce son. */
    void cheer(String particle, String sound);
}
