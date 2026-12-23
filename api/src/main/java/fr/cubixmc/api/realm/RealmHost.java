package fr.cubixmc.api.realm;

import fr.cubixmc.api.player.CubixPlayer;
import org.jspecify.annotations.Nullable;

/** Ce qui fabrique les domaines d'un jeu. */
@FunctionalInterface
public interface RealmHost {

    /**
     * Ouvre un domaine sur ce serveur, avant l'arrivée du premier joueur. Sur le thread de jeu.
     *
     * @param saved la dernière sauvegarde, ou {@code null} pour un domaine neuf. Une exception
     *     abandonne l'ouverture, et la sauvegarde reste intacte.
     */
    OpenRealm open(Realm realm, byte @Nullable [] saved);

    /**
     * Ce joueur est au point d'apparition du serveur, hors de tout domaine : il vient d'arriver, ou il
     * a quitté celui où il était. Sur le thread de jeu.
     */
    default void lobby(CubixPlayer player) {}
}
