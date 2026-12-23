package fr.cubixmc.api.realm;

import fr.cubixmc.api.player.CubixPlayer;
import fr.cubixmc.api.world.Position;

/** Un domaine en train d'être joué. Tout est appelé sur le thread de jeu. */
public interface OpenRealm {

    /** Où arrivent ses joueurs. */
    Position arrival();

    /** Ce joueur arrive (déjà à {@link #arrival()}). */
    void enter(CubixPlayer player);

    /** Il part : vers un autre domaine, ou du serveur. */
    void leave(CubixPlayer player);

    /**
     * L'état complet, à garder. Appelé régulièrement et à la fermeture : c'est le moteur qui écrit.
     */
    byte[] save();

    /**
     * Le domaine ferme, plus personne n'y est. Les blocs, les coffres et les entités de sa zone sont
     * retirés par le moteur.
     */
    void close();

    /** L'équipage, le nom ou un réglage a changé. */
    default void changed() {}

    /** Une commande du domaine qui se joue sur place ({@code sethome}). */
    default void command(CubixPlayer player, String action) {}
}
