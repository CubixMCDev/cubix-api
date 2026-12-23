package fr.cubixmc.api.realm;

import fr.cubixmc.api.player.CubixPlayer;
import java.util.Optional;

/**
 * Les domaines de ce type de serveur. Un serveur en porte plusieurs à la fois, chacun dans sa zone du
 * monde. Le réseau en ouvre un quand son équipage arrive, le ferme quand il est vide depuis un moment,
 * et démarre un autre serveur avant que celui-ci soit plein.
 */
public interface Realms {

    /** Ce serveur accueille des domaines. À appeler une fois, dans {@code onEnable}. */
    void host(RealmHost host);

    /** Le domaine où se trouve ce joueur. */
    Optional<Realm> of(CubixPlayer player);

    /** Le ramène au point d'apparition du serveur, hors de tout domaine. Sur le thread de jeu. */
    void toLobby(CubixPlayer player);
}
