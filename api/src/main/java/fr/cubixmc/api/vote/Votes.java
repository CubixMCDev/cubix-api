package fr.cubixmc.api.vote;

import fr.cubixmc.api.player.CubixPlayer;
import java.util.Collection;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Les votes reçus, pour qu'un jeu les fête à sa façon. Les coins et les cristaux d'un vote sont déjà remis par le
 * proxy : un module ne fait que compter.
 *
 * <p>Un module qui récompense garde lui-même jusqu'où il a compté (une {@code Preference}) : la différence est ce
 * qu'il doit encore.
 */
public interface Votes {

    /**
     * Les comptes à un instant donné.
     *
     * @param players les votes de chaque joueur demandé, depuis toujours ; absent : aucun
     * @param network les votes de tout le réseau, depuis toujours
     */
    record Tally(Map<UUID, Integer> players, int network) {
        public Tally {
            players = Map.copyOf(players);
        }

        public int of(CubixPlayer player) {
            return players.getOrDefault(player.uuid(), 0);
        }
    }

    /** Une seule lecture pour tous ces joueurs. Arrive hors du thread de jeu. */
    CompletableFuture<Tally> tally(Collection<CubixPlayer> players);
}
