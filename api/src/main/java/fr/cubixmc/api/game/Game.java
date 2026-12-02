package fr.cubixmc.api.game;

import fr.cubixmc.api.item.DroppedItem;
import fr.cubixmc.api.item.Item;
import fr.cubixmc.api.item.Storage;
import fr.cubixmc.api.player.CubixPlayer;
import fr.cubixmc.api.world.Position;
import java.util.List;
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

    /** La TNT s'allume dès qu'on la pose. */
    void setInstantTnt(boolean enabled);

    /** Sous cette hauteur, un joueur en survie meurt (le vide). */
    void setDeathLevel(double y);

    void clearDeathLevel();

    /** La bordure du monde : au-delà, on prend des dégâts. */
    void setBorder(double centerX, double centerZ, double size);

    /** Le bloc à cet endroit ({@code minecraft:red_bed}). */
    String block(Position position);

    /** Pose un bloc ({@code minecraft:air} pour le retirer). Un lit retiré l'est en entier. */
    void setBlock(Position position, String block);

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
}
