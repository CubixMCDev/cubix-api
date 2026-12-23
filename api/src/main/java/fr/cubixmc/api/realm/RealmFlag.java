package fr.cubixmc.api.realm;

import java.util.Locale;
import java.util.Optional;

/**
 * Ce que le propriétaire règle : à partir de quel rôle on peut faire chaque chose dans son domaine.
 */
public enum RealmFlag {
    /** Venir le visiter. */
    VISIT(RealmRole.VISITOR),
    /** Récolter : attraper des débris, pêcher, se battre. */
    GATHER(RealmRole.HELPER),
    /** Se servir des machines, des cultures et des portes. */
    USE(RealmRole.HELPER),
    /** Construire, casser, agrandir. */
    BUILD(RealmRole.TRUSTED),
    /** Ouvrir les coffres et les fours. */
    CONTAINERS(RealmRole.MEMBER),
    /** Diriger : ancre, voiles, cap. */
    STEER(RealmRole.MEMBER),
    /** Inviter dans l'équipage. */
    INVITE(RealmRole.DEPUTY);

    private final RealmRole standard;

    RealmFlag(RealmRole standard) {
        this.standard = standard;
    }

    /** Le rôle demandé tant que le propriétaire n'a rien changé. */
    public RealmRole standard() {
        return standard;
    }

    public String key() {
        return name().toLowerCase(Locale.ROOT);
    }

    public static Optional<RealmFlag> parse(String key) {
        for (RealmFlag flag : values()) {
            if (flag.key().equalsIgnoreCase(key)) {
                return Optional.of(flag);
            }
        }
        return Optional.empty();
    }
}
