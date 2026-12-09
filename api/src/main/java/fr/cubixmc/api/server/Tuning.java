package fr.cubixmc.api.server;

/**
 * Les réglages du réseau changés à chaud ({@code /reglage}, le menu d'administration, le site).
 * Ils sont déclarés par la plateforme, avec leur valeur par défaut et leurs bornes ; un jeu ne fait
 * que les lire, au moment de s'en servir et jamais une fois pour toutes au démarrage, pour suivre
 * un changement sans redémarrer. Une lecture ne coûte rien (valeurs en mémoire).
 */
public interface Tuning {

    /**
     * Un réglage entier ({@code hg.victoire-coins}).
     *
     * @throws IllegalArgumentException réglage inconnu ou qui n'est pas un entier
     */
    int integer(String key);

    /**
     * Un réglage oui ou non.
     *
     * @throws IllegalArgumentException réglage inconnu ou qui n'est pas un booléen
     */
    boolean bool(String key);
}
