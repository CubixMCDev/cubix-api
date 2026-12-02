package fr.cubixmc.api.player;

import java.time.Duration;
import java.util.Objects;

/**
 * Un effet de potion.
 *
 * @param type l'effet ({@code minecraft:speed}, {@code minecraft:poison}…)
 * @param duration sa durée
 * @param amplifier 0 pour le niveau I, 1 pour le II…
 */
public record Effect(String type, Duration duration, int amplifier) {

    public Effect {
        Objects.requireNonNull(type, "type");
        if (duration.isNegative() || amplifier < 0) {
            throw new IllegalArgumentException("Effet invalide : " + type);
        }
    }
}
