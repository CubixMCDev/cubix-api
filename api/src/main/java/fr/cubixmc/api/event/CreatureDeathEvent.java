package fr.cubixmc.api.event;

import fr.cubixmc.api.player.CubixPlayer;
import fr.cubixmc.api.world.Creature;
import org.jspecify.annotations.Nullable;

/**
 * Un animal ou un monstre meurt ; son butin tombe déjà.
 *
 * @param killer le joueur qui l'a tué, ou {@code null}
 */
public record CreatureDeathEvent(
        Creature creature, @Nullable CubixPlayer killer) implements CubixEvent {}
