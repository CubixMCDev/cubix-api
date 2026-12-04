package fr.cubixmc.api.event;

import fr.cubixmc.api.item.Item;
import fr.cubixmc.api.player.CubixPlayer;
import org.jspecify.annotations.Nullable;

/**
 * Un joueur fait un clic gauche (il agite la main principale), dans le vide, sur un bloc ou sur
 * quelqu'un.
 *
 * @param item ce qu'il tient, ou {@code null} s'il a la main vide
 */
public record PlayerSwingEvent(CubixPlayer player, @Nullable Item item) implements CubixEvent {}
