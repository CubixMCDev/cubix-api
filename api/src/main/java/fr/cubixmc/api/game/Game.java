package fr.cubixmc.api.game;

import fr.cubixmc.api.item.DroppedItem;
import fr.cubixmc.api.item.Item;
import fr.cubixmc.api.item.Storage;
import fr.cubixmc.api.player.CubixPlayer;
import fr.cubixmc.api.world.Creature;
import fr.cubixmc.api.world.Position;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

/**
 * La partie de ce serveur. Tout est coupé au départ (un hub n'a besoin de rien de tout ça) : un jeu
 * active ce qu'il lui faut. Sur le thread de jeu, sauf mention contraire.
 *
 * <p>Ce que le moteur fait pour le jeu, une fois activé : combat de Minecraft (coups, recul,
 * critiques, armures, enchantements, arcs, potions, bouclier, totem, faim, chute, TNT et
 * explosions), blocs posés et cassés en survie (lits de deux blocs compris, l'objet du bloc tombe),
 * objets jetés et ramassés, briquet. La mort ne montre jamais l'écran de mort : le joueur reste
 * debout, soigné, et le module le place ({@link fr.cubixmc.api.event.PlayerDeathEvent}).
 */
public interface Game {

    GameState state();

    /** Change l'état annoncé au réseau. Sur n'importe quel fil. */
    void setState(GameState state);

    /** Le nombre de places annoncé au réseau. Sur n'importe quel fil. */
    void setMaxPlayers(int max);

    /** Le combat de Minecraft (sinon, personne ne prend de dégâts des autres). */
    void setCombat(boolean enabled);

    /** Poser et casser des blocs en survie, jeter et ramasser des objets. */
    void setBuilding(boolean enabled);

    /**
     * La régénération rapide de Minecraft (la saturation). Coupée, la barre de faim descend et se
     * remplit normalement mais la saturation reste à zéro : on se soigne lentement.
     */
    void setFastRegeneration(boolean enabled);

    /**
     * La faim de Minecraft (allumée au départ). Coupée, la barre ne descend plus et un
     * ventre vide ne blesse plus. Hors partie ({@link GameState#WAITING}, {@link GameState#ENDING}), elle ne descend jamais.
     */
    void setHunger(boolean enabled);

    /**
     * Où les arbres et les fruits des plantes ont le droit de s'étendre (partout au départ).
     *
     * @param zone vrai si ce bloc peut être occupé
     */
    void setGrowthZone(Predicate<Position> zone);

    /** La TNT s'allume dès qu'on la pose. */
    void setInstantTnt(boolean enabled);

    /** Sous cette hauteur, un joueur en survie meurt (le vide). */
    void setDeathLevel(double y);

    void clearDeathLevel();

    /** La bordure du monde : au-delà, on prend des dégâts. */
    void setBorder(double centerX, double centerZ, double size);

    /** La bordure passe à cette taille petit à petit, en {@code duration}. */
    void setBorder(double centerX, double centerZ, double size, Duration duration);

    /**
     * La survie de Minecraft : chaque bloc donne son butin (outil requis, silex, pommes, minerais,
     * expérience) et use l'outil, l'établi et la grille 2 × 2 fabriquent (recettes choisies du
     * moteur), fourneaux, coffres posés, seaux, eau et lave qui coulent, feu, lave et feu qui
     * brûlent, table d'enchantement et fioles d'expérience. À activer avec {@link
     * #setBuilding(boolean)}.
     */
    void setSurvival(boolean enabled);

    /**
     * Les recettes de Minecraft : la grille 2 × 2 et l'établi (oui par défaut). À couper quand le jeu a
     * ses propres recettes.
     */
    void setCrafting(boolean enabled);

    /** La pluie (pour tout le monde). */
    void setRain(boolean rain);

    /** La hauteur du plus haut bloc plein à cette colonne (feuillage et eau non compris). */
    int surfaceY(int x, int z);

    /** Rien au-dessus de cette position jusqu'au ciel (sous la pluie, on est mouillé). */
    boolean underOpenSky(Position position);

    /** Casse un bloc comme un joueur en survie : son butin tombe. */
    void breakBlock(Position position);

    /** Le bloc plein que ce joueur regarde, à {@code distance} blocs au plus. */
    Optional<Position> targetBlock(CubixPlayer player, double distance);

    /** Comme {@link #targetBlock}, avec la case où il poserait un bloc. */
    Optional<AimedBlock> aimedBlock(CubixPlayer player, double distance);

    /** Comment se poserait cet objet, là où regarde ce joueur ; vide : ce n'est pas un bloc, ou il ne vise rien. */
    Optional<Placement> placement(CubixPlayer player, String material, double distance);

    /**
     * Le contenu du coffre posé à cet endroit (le bloc doit être un coffre) : le remplir, le vider.
     * Les deux moitiés d'un double coffre partagent le même contenu.
     */
    Storage chest(Position position);

    /** Le contenu des coffres et tonneaux déjà remplis à {@code radius} blocs au plus, les plus proches d'abord. */
    List<Storage> chests(Position center, double radius);

    /** Pose la tête de ce joueur (avec son visage) à cet endroit. */
    void setPlayerHead(Position position, CubixPlayer owner);

    /**
     * Un éclair qui touche : les joueurs à moins de 3 blocs prennent {@code damage} et brûlent.
     *
     * @param source le joueur à qui reviennent les dégâts
     */
    void strikeLightning(Position position, @Nullable CubixPlayer source, float damage);

    /**
     * Fait apparaître un animal ({@code minecraft:pig}, {@code cow}, {@code sheep}, {@code
     * chicken}) ou un monstre ({@code minecraft:zombie}). Les animaux donnent leur viande (cuite
     * s'ils brûlaient), les monstres poursuivent les joueurs en survie.
     */
    Creature spawnCreature(String type, Position position);

    /**
     * Les animaux de la carte, comme en vanilla mais en nombre suffisant : des groupes selon le
     * biome (moutons, cochons, vaches, poules), quelques-uns dans les enclos des fermes et des
     * villages, puis de nouveaux groupes loin des joueurs quand il en manque. Le nombre suit celui
     * des joueurs en partie. Seulement sur un monde généré par le moteur ; ailleurs, rien.
     */
    void setWildlife(boolean enabled);

    /**
     * Les monstres du noir, comme en vanilla : zombies, squelettes (à l'arc), araignées et creepers
     * apparaissent dans les grottes sans lumière près des joueurs en partie, par petits groupes, et
     * disparaissent loin d'eux. Zombies et squelettes brûlent au soleil. Seulement sur un monde
     * généré par le moteur ; ailleurs, rien.
     */
    void setMonsters(boolean enabled);

    /** Retire tous les animaux et monstres. */
    void clearCreatures();

    /** Le bloc à cet endroit ({@code minecraft:red_bed}). */
    String block(Position position);

    /**
     * Jusqu'où monte le bloc de cet endroit, depuis son bas : 1 pour un bloc entier ou une dalle haute, 0,5
     * pour une demi-dalle, 0 pour ce qu'on traverse (l'air, l'eau, une fleur).
     */
    double height(Position position);

    /** Une culture mûre à cet endroit : la cueillir rapporte sa récolte. */
    boolean ripe(Position position);

    /** Où en est le four posé là ; vide si personne ne l'a encore ouvert. */
    Optional<Kiln> kiln(Position position);

    /** Une propriété du bloc (« lit » d'un four…), vide s'il ne l'a pas. */
    String blockProperty(Position position, String name);

    /**
     * Pose un bloc ({@code minecraft:air} pour le retirer). Un lit retiré l'est en entier. Un état
     * avec ses propriétés est accepté ({@code minecraft:chest[facing=north,type=left]}).
     */
    void setBlock(Position position, String block);

    /**
     * Change beaucoup de blocs d'un coup, en un seul envoi par morceau de monde : pour ce qui bouge en
     * entier (une île qui dérive). Des blocs simples seulement ; rien autour ne réagit.
     */
    void setBlocks(Map<Position, String> blocks);

    /**
     * Pose un objet au sol.
     *
     * @param velocity en blocs par tick
     * @param owner le seul joueur qui le voit et peut le ramasser ({@code null} : tout le monde)
     */
    DroppedItem drop(Position at, Item item, Position velocity, @Nullable CubixPlayer owner);

    /** Les objets au sol à moins de {@code radius} blocs. */
    List<DroppedItem> droppedItems(Position center, double radius);

    /** Retire tous les objets au sol. */
    void clearDroppedItems();

    /** Un coffre partagé, qui n'existe pas dans le monde (coffre d'équipe). */
    Storage createStorage(Component title, int rows);

    /**
     * Allume une TNT à cet endroit.
     *
     * @param source le joueur à qui reviennent les dégâts
     */
    void primeTnt(Position at, @Nullable CubixPlayer source);

    /**
     * Arrête le serveur à la fin de la partie : les joueurs encore là repartent au hub, puis le
     * serveur redémarre à neuf (carte comprise) pour la partie suivante. Sur n'importe quel fil.
     */
    void stopServer();

    /**
     * Copie les blocs entre ces deux coins compris, avec le contenu des coffres et des fourneaux.
     * L'air n'y est pas retenu.
     */
    byte[] captureZone(Position from, Position to);

    /** Repose une copie, son premier coin ici. Les cultures reprennent leur pousse. */
    void restoreZone(Position from, byte[] zone);
}
