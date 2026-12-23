package fr.cubixmc.api.world;

import fr.cubixmc.api.player.CubixPlayer;
import java.util.function.Consumer;

/**
 * Un objet ou un animal que le jeu déplace lui-même, à chaque tick : ni gravité, ni intelligence, ni
 * dégâts. Vu de la même façon sur Java et sur Bedrock. Sur le thread de jeu.
 */
public interface Prop {

    Position position();

    /** Le pose là, tourné dans cette direction (0 : vers le sud). */
    void move(Position to, float yaw);

    /** Appelé quand un joueur le frappe. */
    void onHit(Consumer<CubixPlayer> action);

    /** Rougit un instant, comme un animal blessé (sans effet sur un objet). */
    void flinch();

    boolean removed();

    void remove();
}
