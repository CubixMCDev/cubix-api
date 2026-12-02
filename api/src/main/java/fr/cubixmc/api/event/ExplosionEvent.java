package fr.cubixmc.api.event;

import fr.cubixmc.api.player.CubixPlayer;
import fr.cubixmc.api.world.Position;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Une explosion (TNT) va détruire des blocs.
 *
 * @param source le joueur qui a allumé la TNT
 * @param blocks les blocs détruits : le module peut en retirer (ils restent alors debout)
 */
public record ExplosionEvent(Position center, @Nullable CubixPlayer source, List<Position> blocks)
        implements CubixEvent {}
