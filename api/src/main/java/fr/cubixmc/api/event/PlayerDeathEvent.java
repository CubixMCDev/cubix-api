package fr.cubixmc.api.event;

import fr.cubixmc.api.item.Item;
import fr.cubixmc.api.player.CubixPlayer;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Un joueur meurt. Il n'a pas d'écran de mort : il est déjà soigné, sans effets ni feu, son
 * inventaire vidé, à l'endroit de sa mort ; au module de le placer (réapparition, spectateur).
 *
 * @param killer le dernier joueur qui l'a touché, dans les 10 dernières secondes
 * @param cause le type de dégâts de Minecraft ({@code minecraft:out_of_world} pour le vide)
 * @param projectile tué par une flèche ou un autre projectile
 * @param drops ce qui tombe là où il est mort : le module peut en retirer
 */
public record PlayerDeathEvent(
        CubixPlayer player, @Nullable CubixPlayer killer, String cause, boolean projectile, List<Item> drops)
        implements CubixEvent {}
