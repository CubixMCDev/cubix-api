package fr.cubixmc.api.event;

import fr.cubixmc.api.player.CubixPlayer;
import org.jspecify.annotations.Nullable;

/**
 * Un joueur ramène sa canne à pêche.
 *
 * @param caught le joueur que l'hameçon avait accroché, ou {@code null}
 */
public record PlayerFishEvent(CubixPlayer player, @Nullable CubixPlayer caught) implements CubixEvent {}
