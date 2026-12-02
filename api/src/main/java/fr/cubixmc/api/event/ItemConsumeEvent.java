package fr.cubixmc.api.event;

import fr.cubixmc.api.item.Item;
import fr.cubixmc.api.player.CubixPlayer;

/** Un joueur a mangé ou bu quelque chose. */
public record ItemConsumeEvent(CubixPlayer player, Item item) implements CubixEvent {}
