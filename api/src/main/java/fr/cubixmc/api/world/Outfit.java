package fr.cubixmc.api.world;

import org.jspecify.annotations.Nullable;

/**
 * Ce que porte un mannequin : une pièce par emplacement ({@code minecraft:diamond_helmet}…), ou
 * {@code null} pour rien.
 */
public record Outfit(
        @Nullable String helmet,
        @Nullable String chestplate,
        @Nullable String leggings,
        @Nullable String boots,
        @Nullable String mainHand,
        @Nullable String offHand) {

    public static final Outfit NONE = new Outfit(null, null, null, null, null, null);
}
