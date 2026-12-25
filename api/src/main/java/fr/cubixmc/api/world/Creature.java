package fr.cubixmc.api.world;

import fr.cubixmc.api.item.ArmorSlot;
import fr.cubixmc.api.item.Item;
import fr.cubixmc.api.player.CubixPlayer;
import java.time.Duration;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

/**
 * Un animal ou un monstre de la partie ({@link fr.cubixmc.api.game.Game#spawnCreature}). Les animaux
 * errent et fuient quand on les frappe ; les monstres poursuivent le joueur le plus proche. Sur le
 * thread de jeu.
 *
 * <p>Monstres connus : {@code zombie}, {@code husk}, {@code skeleton}, {@code stray},
 * {@code wither_skeleton}, {@code spider}, {@code cave_spider}, {@code creeper},
 * {@code vindicator}, {@code pillager}, {@code ravager}. Animaux : {@code cow}, {@code pig},
 * {@code sheep}, {@code chicken}.
 */
public interface Creature {

    /** Son type ({@code minecraft:cow}). */
    String type();

    Position position();

    /** Encore en vie et dans le monde. */
    boolean alive();

    /** Un monstre poursuit ce joueur plutôt que le plus proche ({@code null} : le plus proche). */
    void setTarget(@Nullable CubixPlayer target);

    /** Le retire du monde, sans butin. */
    void remove();

    /** Sa santé, en points (un cœur : 2). */
    double health();

    /** Sa santé maximale ; il est soigné jusqu'à elle. */
    void setMaxHealth(double health);

    /** Les dégâts de ses coups au corps à corps. */
    void setAttackDamage(double damage);

    /** Son allure : 1 normale, 1,3 pour 30 % plus vite. */
    void setSpeed(double multiplier);

    /** Sa taille : 1 normale, 2 pour un géant. */
    void setScale(double scale);

    /** Une pièce d'armure portée ({@code null} : rien). */
    void setArmor(ArmorSlot slot, @Nullable Item item);

    /** L'objet tenu en main ({@code null} : rien ; un squelette garde son arc). */
    void setMainHand(@Nullable Item item);

    /**
     * Un monstre acharné poursuit le joueur en partie le plus proche où qu'il soit, même hors de
     * vue, et monte aux échelles pour l'atteindre.
     */
    void setRelentless(boolean relentless);

    /**
     * Élevée par le module : elle ne pond, ne broute et ne se reproduit plus d'elle-même, et aucun
     * joueur ne peut la nourrir à la main.
     */
    void setKept(boolean kept);

    /** Un petit ({@code false} : un adulte). Il grandit de lui-même. */
    void setBaby(boolean baby);

    void teleport(Position position);

    /** Le blesse ; {@code by} en est l'auteur (il compte comme son tueur). */
    void damage(double amount, @Nullable CubixPlayer by);

    /** Le pousse, en blocs par seconde. */
    void push(double x, double y, double z);

    /** Le met en feu. */
    void ignite(Duration duration);

    /** Le ralentit beaucoup, le temps donné. */
    void slow(Duration duration);

    /** Visible à travers les murs. */
    void setGlowing(boolean glowing);

    /** Un nom au-dessus de sa tête ({@code null} : aucun). */
    void setName(@Nullable Component name);
}
