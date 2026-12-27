package fr.cubixmc.api.player;

import fr.cubixmc.api.economy.Wallet;
import fr.cubixmc.api.item.PlayerInventory;
import fr.cubixmc.api.item.Storage;
import fr.cubixmc.api.menu.Menu;
import fr.cubixmc.api.menu.MenuView;
import fr.cubixmc.api.rank.Rank;
import fr.cubixmc.api.sidebar.Sidebar;
import fr.cubixmc.api.world.Position;
import java.time.Duration;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.jspecify.annotations.Nullable;

/**
 * Un joueur connecté à ce serveur.
 *
 * <p>Hérite d'{@link Audience} : messages, titres, sons, barre d'action, etc.
 */
public interface CubixPlayer extends Audience {

    UUID uuid();

    String name();

    /** Joueur Bedrock (via Geyser) : le moteur adapte alors menus et affichages. */
    boolean isBedrock();

    /** Son client a chargé le pack du réseau : il voit nos dessins et nos étiquettes. */
    default boolean hasPack() {
        return false;
    }

    /** Langue des messages : choisie par le joueur, sinon celle de son client, sinon le français. */
    Locale locale();

    /** Grade actuel. Suit les changements faits ailleurs sur le réseau. */
    Rank rank();

    /** Permission accordée par le grade du joueur ({@code cubix.staff}, {@code cubix.perk.hub.fly}…). */
    boolean hasPermission(String permission);

    /** Ses coins et cristaux. */
    Wallet wallet();

    /** Son niveau (1 au départ). */
    int level();

    /** Son expérience dans ce niveau. */
    int experience();

    /** L'expérience qu'il faut pour passer au niveau suivant. */
    int experienceNeeded();

    /** Ouvre un menu (en ferme un autre s'il y en avait un). Sur le thread de jeu. */
    MenuView openMenu(Menu menu);

    /** Ferme le menu ouvert, s'il y en a un. */
    void closeMenu();

    /** Sa barre de côté. */
    Sidebar sidebar();

    /** Les objets verrouillés de sa barre rapide. */
    Hotbar hotbar();

    /**
     * Cherche une partie pour lui (et son groupe s'il en est le chef) :
     * le proxy l'envoie sur un serveur libre, ou le met dans la file. Il est prévenu dans sa langue
     * si le mode n'existe pas ou s'il n'est pas le chef de son groupe.
     *
     * @param mode type des serveurs de jeu ({@code rush_1v1}, {@code hungergames}…)
     */
    void play(String mode);

    /**
     * Exécute une commande comme s'il l'avait tapée, sous ses permissions : celles de ce serveur,
     * sinon celles du proxy ({@code friends add Pipo}, {@code party invite Pipo}…).
     *
     * @param command avec ou sans la barre oblique
     */
    void performCommand(String command);

    /** L'envoie sur ce serveur du réseau (hub choisi dans un menu…). */
    void connect(String server);

    /**
     * Change sa langue pour tout le réseau, comme {@code /lang}.
     *
     * @param locale une langue proposée, ou {@code null} pour suivre celle de son client
     */
    void setLanguage(@Nullable Locale locale);

    /** Ouvre le choix de la langue du réseau, celui de {@code /lang}. Sur le thread de jeu. */
    void openLanguageMenu();

    /** Où il se trouve (ses pieds). */
    Position position();

    /** Son regard à l'horizontale, en degrés (0 : vers le sud, comme Minecraft). */
    float yaw();

    /** Son regard à la verticale, en degrés (-90 : vers le haut, 90 : vers le bas). */
    float pitch();

    /** Touche-t-il le sol ? */
    boolean onGround();

    /** Le propulse, en blocs par tick (comme Minecraft : 1 vers le haut fait un bond). */
    void setVelocity(double x, double y, double z);

    /** Le sol bouge sous ses pieds : il suit, sans perdre son élan ni son regard. */
    void carry(double x, double y, double z);

    /** Le téléporte sur ce serveur, en gardant son regard. */
    void teleport(Position position);

    /** Le téléporte sur ce serveur, tourné dans cette direction (0 : vers le sud, 90 : vers l'ouest). */
    void teleport(Position position, float yaw);

    /** Le ramène au point d'apparition du serveur. */
    void teleportToSpawn();

    /**
     * S'il se déconnecte, peut-il revenir ici (dans les 15 minutes) ? Un jeu le met à vrai au
     * début de la partie, à faux quand le joueur est éliminé ou que la partie se termine.
     */
    void setRejoinable(boolean rejoinable);

    /** Une de ses préférences, lue à son arrivée sur ce serveur. Ne bloque jamais. */
    <T> T preference(Preference<T> preference);

    /** Change une de ses préférences, pour tout le réseau. */
    <T> CompletableFuture<Void> setPreference(Preference<T> preference, T value);

    /** Cache (ou montre à nouveau) les autres joueurs à ses yeux, sur ce serveur. Le staff reste visible. */
    default void setPlayersHidden(boolean hidden) {
        setShownPlayers(hidden ? Preference.Allowed.NOBODY : Preference.Allowed.EVERYONE, Set.of());
    }

    /** Les autres joueurs lui sont-ils cachés (tous, ou tous sauf ses amis) ? */
    default boolean playersHidden() {
        return shownPlayers() != Preference.Allowed.EVERYONE;
    }

    /**
     * Qui il voit parmi les autres joueurs, sur ce serveur : tout le monde, ses amis seulement
     * ({@code friends}, à donner avec {@code FRIENDS}), personne. Le staff reste visible.
     */
    void setShownPlayers(Preference.Allowed shown, Set<UUID> friends);

    Preference.Allowed shownPlayers();

    /**
     * Pose une question dans le chat (ferme le menu ouvert) : sa réponse suivante est captée, jamais
     * diffusée. Seul moyen de saisir un texte pour un joueur Bedrock. {@code annuler} abandonne.
     *
     * @param answer reçoit la réponse, sur le fil du chat
     */
    void ask(Component question, Consumer<String> answer);

    /** Est-ce sa première venue sur le réseau ? */
    boolean firstVisit();

    /** Le grade acheté en plus du principal, s'il y en a un. */
    Optional<Rank> secondaryRank();

    /** Remplit la barre d'expérience : le niveau affiché et la progression (0 à 1). */
    void showExperience(int level, float progress);

    // --- En jeu ---

    GameMode gameMode();

    void setGameMode(GameMode mode);

    /** Son inventaire (barre rapide, armure…). */
    PlayerInventory inventory();

    /** Sa vie, en demi-cœurs (20 : pleine). */
    float health();

    void setHealth(float health);

    /** Vie et faim pleines, saturation à zéro, plus d'effets ni de feu. */
    void heal();

    /** Sa barre de faim (0 à 20). */
    int food();

    /**
     * L'air qui lui reste, de 0 à 1 : sous l'eau, la rangée de bulles le montre. Le jeu ne compte
     * rien lui-même et ne noie personne.
     */
    void setAir(double share);

    /** Change sa barre de faim (0 à 20) et sa saturation. */
    void setFood(int food, float saturation);

    void addEffect(Effect effect);

    /** Retire cet effet ({@code minecraft:slowness}). */
    void removeEffect(String type);

    void clearEffects();

    /** Peut voler, et vole. */
    void setFlying(boolean flying);

    /**
     * Le blesse comme un coup (armure comprise).
     *
     * @param attacker celui à qui revient le coup, ou {@code null}
     */
    void damage(float amount, @Nullable CubixPlayer attacker);

    /** L'enflamme pour cette durée ({@link Duration#ZERO} : l'éteint). */
    void setOnFire(Duration duration);

    /** Toutes ses boussoles pointent vers cet endroit. */
    void setCompassTarget(Position target);

    /** Accroupi. */
    boolean sneaking();

    /** Invisible pour tous les autres joueurs (pendant sa réapparition…). */
    void setHidden(boolean hidden);

    /** Ne peut plus avancer ni sauter (il peut tomber et regarder autour de lui). */
    void setFrozen(boolean frozen);

    /**
     * Spectateur d'une partie : il vole, ne prend aucun dégât et ne touche à rien (blocs, objets,
     * joueurs) ; seuls les autres spectateurs le voient. Il garde ses objets de {@link Hotbar} (contrairement au mode
     * spectateur de Minecraft, où l'on ne peut rien utiliser).
     */
    void setSpectating(boolean spectating);

    boolean spectating();

    /**
     * En mode modération ({@code /mod}) : hors de la partie (le module ne le compte pas parmi ses
     * joueurs), invincible et ignoré des créatures.
     */
    default boolean moderating() {
        return false;
    }

    /** Membre du staff invisible pour les joueurs (seul le staff le voit). */
    default boolean vanished() {
        return false;
    }

    /**
     * Administrateur en démo ({@code /demo}) : il essaie tout, son compte est mis de côté. Les
     * cosmétiques lui sont tous prêtés ; un module peut aussi lui ouvrir ce qu'il réserve d'habitude.
     */
    default boolean demo() {
        return false;
    }

    /** La couleur de son nom au-dessus de sa tête et dans la liste des joueurs (son équipe). */
    void setNameColor(@Nullable NamedTextColor color);

    /**
     * L'assied là, tourné de ce côté ; il se relève en s'accroupissant, et se retrouve où il était.
     *
     * @param seat le dessus du siège
     */
    void sit(Position seat, float yaw);

    /** Il est assis ({@link #sit}) ou monté sur quelque chose. */
    boolean sitting();

    /** Ouvre un coffre partagé (ferme son menu). */
    void openStorage(Storage storage);
}
