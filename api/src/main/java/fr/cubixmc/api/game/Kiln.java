package fr.cubixmc.api.game;

import fr.cubixmc.api.item.Item;
import org.jspecify.annotations.Nullable;

/**
 * Où en est un four.
 *
 * @param input ce qui cuit ou attend de cuire
 * @param output ce qui est prêt
 * @param progress de 0 à 1
 */
public record Kiln(@Nullable Item input, @Nullable Item output, double progress, boolean lit) {}
