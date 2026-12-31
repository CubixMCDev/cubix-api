package fr.cubixmc.api.realm;

import fr.cubixmc.api.player.CubixPlayer;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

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

    /**
     * Ce joueur abandonne son domaine et en reçoit un neuf, sans prix ni délai. Sans effet s'il n'est pas
     * administrateur.
     */
    void restart(CubixPlayer player);

    /**
     * Ce que garde le domaine de ce joueur (celui de son équipage), sans l'ouvrir : pour lui montrer ses
     * affaires au point d'apparition. Vide s'il n'en a pas. Se termine hors du thread de jeu.
     */
    CompletableFuture<Optional<byte[]>> saved(CubixPlayer player);

    /**
     * Le domaine de ce joueur (celui de son équipage), sans l'ouvrir : son nom, son équipage, ses droits. Fermé,
     * il n'a pas d'endroit : son origine ne veut rien dire. Vide s'il n'en a pas. Se termine hors du thread de jeu.
     */
    CompletableFuture<Optional<Realm>> home(CubixPlayer player);

    /** Le marché entre les domaines de ce jeu. */
    Market market();

    /**
     * Note la valeur de ce domaine dans un classement du jeu ({@code distance}). Elle remplace
     * l'ancienne, même plus haute. En arrière-plan, et sans effet si rien n'a changé.
     */
    void score(Realm realm, String board, long value);

    /** Les premiers d'un classement ; à égalité, le premier arrivé. Hors du thread de jeu. */
    CompletableFuture<List<RankedRealm>> best(String board, int limit);
}
