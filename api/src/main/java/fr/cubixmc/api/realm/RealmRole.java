package fr.cubixmc.api.realm;

import java.util.Locale;
import java.util.Optional;

/**
 * La place d'un joueur dans un domaine, de la plus haute à la plus basse. Un rôle peut tout ce que
 * peuvent les rôles sous lui.
 */
public enum RealmRole {
    /** Le propriétaire : un seul par domaine. */
    OWNER(1000),
    /** Le second : il gère l'équipage avec le propriétaire. */
    DEPUTY(900),
    MEMBER(500),
    /** De confiance : il aide quand il veut, et garde son propre domaine. */
    TRUSTED(400),
    /** Invité pour la séance : il perd ce rôle quand le domaine se ferme. */
    HELPER(200),
    VISITOR(0),
    BANNED(-1);

    private final int weight;

    RealmRole(int weight) {
        this.weight = weight;
    }

    public boolean atLeast(RealmRole other) {
        return weight >= other.weight;
    }

    public boolean above(RealmRole other) {
        return weight > other.weight;
    }

    /** Fait partie de l'équipage : c'est son domaine, et il n'en a pas d'autre. */
    public boolean crew() {
        return atLeast(MEMBER);
    }

    /** Le nom dans les commandes et les fichiers de langue ({@code trusted}). */
    public String key() {
        return name().toLowerCase(Locale.ROOT);
    }

    public static Optional<RealmRole> parse(String key) {
        for (RealmRole role : values()) {
            if (role.key().equalsIgnoreCase(key)) {
                return Optional.of(role);
            }
        }
        return Optional.empty();
    }
}
