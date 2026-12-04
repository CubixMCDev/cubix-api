package fr.cubixmc.api.world;

import fr.cubixmc.api.player.CubixPlayer;
import org.jspecify.annotations.Nullable;

/**
 * Un animal ou un monstre de la partie ({@link fr.cubixmc.api.game.Game#spawnCreature}). Les animaux
 * errent et fuient quand on les frappe ; les monstres poursuivent le joueur le plus proche. Sur le
 * thread de jeu.
 */
public interface Creature {

    /** Son type ({@code minecraft:cow}). */
    String type();

    Position position();

    /** Encore en vie et dans le monde. */
    boolean alive();

    /** Un monstre poursuit ce joueur plutôt que le plus proche ({@code null} : le plus proche). */
    void setTarget(@Nullable CubixPlayer target);

    /** Le retire du monde, sans butin. */
    void remove();
}
