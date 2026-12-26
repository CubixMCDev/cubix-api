package fr.cubixmc.api.player;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Function;

/**
 * Une préférence d'un joueur, gardée pour tout le réseau. On la lit par
 * {@link CubixPlayer#preference(Preference)} et on la change par
 * {@link CubixPlayer#setPreference(Preference, Object)}.
 *
 * <p>La clé ne doit plus changer : elle sert de nom en base.
 *
 * @param <T> {@link Boolean} ou {@link Allowed}
 */
public final class Preference<T> {

    /** Qui a le droit de faire quelque chose au joueur (l'inviter, lui écrire). */
    public enum Allowed {
        EVERYONE,
        FRIENDS,
        NOBODY
    }

    /** Recevoir des demandes d'ami. */
    public static final Preference<Boolean> FRIEND_REQUESTS = bool("friend-requests", true);

    /** Qui peut l'inviter dans un groupe. */
    public static final Preference<Allowed> PARTY_INVITES = allowed("party-invites", Allowed.EVERYONE);

    /** Qui peut lui envoyer un message privé (le staff le peut toujours). */
    public static final Preference<Allowed> PRIVATE_MESSAGES = allowed("private-messages", Allowed.EVERYONE);

    /** Suivre le chef de son groupe quand il change de serveur. */
    public static final Preference<Boolean> PARTY_FOLLOW = bool("party-follow", true);

    /**
     * Qui il voit au hub : tout le monde, ses amis seulement, personne (le staff reste visible).
     * L'ancienne valeur oui/non se lit encore.
     */
    public static final Preference<Allowed> SHOW_PLAYERS =
            new Preference<>("show-players", Allowed.EVERYONE, List.of(Allowed.values()), raw -> switch (raw.strip()) {
                case "true" -> Optional.of(Allowed.EVERYONE);
                case "false" -> Optional.of(Allowed.NOBODY);
                default -> parseAllowed(raw);
            });

    /** Effets de sang en jeu. */
    public static final Preference<Boolean> BLOOD = bool("blood", true);

    /** Le nom donné à son familier (vide : celui du cosmétique). Pas dans le menu. */
    public static final Preference<String> PET_NAME =
            new Preference<>("pet-name", "", List.of(""), raw -> Optional.of(raw.strip()));

    /**
     * La tenue de son familier d'épaule, écrite par le module qui le montre ({@code tete:diamond,…}).
     * Pas dans le menu.
     */
    public static final Preference<String> SHOULDER_OUTFIT =
            new Preference<>("shoulder-outfit", "", List.of(""), raw -> Optional.of(raw.strip()));

    /**
     * L'affection de son familier et les soins du jour, écrits par le module qui le montre. Pas dans
     * le menu.
     */
    public static final Preference<String> PET_CARE =
            new Preference<>("pet-care", "", List.of(""), raw -> Optional.of(raw.strip()));

    /**
     * L'accueil des nouveaux joueurs au hub : les étapes faites ({@code daily,play}), ou {@code fini}.
     * Pas dans le menu.
     */
    public static final Preference<String> WELCOME =
            new Preference<>("welcome", "", List.of(""), raw -> Optional.of(raw.strip()));

    /** Le plus long texte qu'on puisse garder avec {@link #note}. */
    public static final int NOTE_LENGTH = 255;

    /** Toutes, dans l'ordre du menu. */
    public static final List<Preference<?>> ALL =
            List.of(FRIEND_REQUESTS, PARTY_INVITES, PRIVATE_MESSAGES, PARTY_FOLLOW, SHOW_PLAYERS, BLOOD);

    private final String key;
    private final T fallback;
    private final List<T> choices;
    private final Function<String, Optional<T>> parser;

    private Preference(String key, T fallback, List<T> choices, Function<String, Optional<T>> parser) {
        this.key = key;
        this.fallback = fallback;
        this.choices = List.copyOf(choices);
        this.parser = parser;
    }

    /**
     * Un texte qu'un module garde sur un joueur, pour tout le réseau. Hors du menu des préférences.
     *
     * @param key {@code module.sujet}, qui ne doit plus changer ; 64 signes au plus
     * @see #NOTE_LENGTH
     */
    public static Preference<String> note(String key) {
        return new Preference<>(key, "", List.of(""), raw -> Optional.of(raw.strip()));
    }

    private static Preference<Boolean> bool(String key, boolean fallback) {
        return new Preference<>(key, fallback, List.of(true, false), raw -> switch (raw) {
            case "true" -> Optional.of(true);
            case "false" -> Optional.of(false);
            default -> Optional.empty();
        });
    }

    private static Preference<Allowed> allowed(String key, Allowed fallback) {
        return new Preference<>(key, fallback, List.of(Allowed.values()), Preference::parseAllowed);
    }

    private static Optional<Allowed> parseAllowed(String raw) {
        try {
            return Optional.of(Allowed.valueOf(raw.strip().toUpperCase(Locale.ROOT)));
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }

    public String key() {
        return key;
    }

    public T fallback() {
        return fallback;
    }

    /** Les valeurs possibles, dans l'ordre où un clic les fait défiler. */
    public List<T> choices() {
        return choices;
    }

    /** La valeur suivante, pour un bouton qui fait défiler les choix. */
    public T next(T current) {
        int index = choices.indexOf(current);
        return choices.get((index + 1) % choices.size());
    }

    /** Lit une valeur enregistrée ; rien si elle n'a pas de sens. */
    public Optional<T> parse(String raw) {
        return parser.apply(raw);
    }

    /** Écrit une valeur pour l'enregistrer. */
    public String write(T value) {
        return value instanceof Allowed allowed ? allowed.name().toLowerCase(Locale.ROOT) : String.valueOf(value);
    }

    @Override
    public String toString() {
        return key;
    }
}
