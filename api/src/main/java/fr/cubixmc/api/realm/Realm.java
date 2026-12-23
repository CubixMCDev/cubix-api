package fr.cubixmc.api.realm;

import fr.cubixmc.api.player.CubixPlayer;
import fr.cubixmc.api.world.Position;
import java.time.Duration;
import java.util.List;
import java.util.UUID;

/**
 * Un domaine ouvert sur ce serveur. Toujours à jour : l'équipage, le nom et les réglages suivent les
 * commandes tapées n'importe où sur le réseau.
 */
public interface Realm {

    /**
     * La largeur de la zone d'un domaine, en blocs, centrée sur {@link #origin()}. Rien de ce qu'il
     * pose ne doit en sortir : la zone voisine est à un autre équipage.
     */
    int ZONE = 1024;

    UUID id();

    /** Le nom choisi, sinon celui du propriétaire. */
    String name();

    /**
     * Le centre de sa zone, à la hauteur 0. Il change d'une ouverture à l'autre : une sauvegarde ne
     * retient que des positions par rapport à lui.
     */
    Position origin();

    /** Ceux qui y ont un rôle, le propriétaire en premier (bannis compris). */
    List<RealmMember> members();

    /** Le rôle de ce joueur ({@link RealmRole#VISITOR} s'il n'en a pas). */
    RealmRole role(UUID player);

    /** Le rôle demandé pour cette action. */
    RealmRole required(RealmFlag flag);

    default boolean allows(CubixPlayer player, RealmFlag flag) {
        return role(player.uuid()).atLeast(required(flag));
    }

    /** Le temps écoulé depuis la dernière fermeture (zéro pour un domaine neuf). */
    Duration away();
}
