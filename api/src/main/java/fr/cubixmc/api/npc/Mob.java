package fr.cubixmc.api.npc;

import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Une créature qui sert de personnage (un marchand) : immobile, invulnérable, muette.
 *
 * @param type l'entité ({@code minecraft:villager})
 * @param baby en petit
 * @param profession le métier d'un villageois ({@code minecraft:butcher}…)
 */
public record Mob(String type, boolean baby, @Nullable String profession) {

    public Mob {
        Objects.requireNonNull(type, "type");
    }

    public static Mob villager(String profession, boolean baby) {
        return new Mob("minecraft:villager", baby, profession);
    }
}
