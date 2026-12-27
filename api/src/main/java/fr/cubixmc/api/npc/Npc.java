package fr.cubixmc.api.npc;

import fr.cubixmc.api.world.Position;
import java.util.List;
import java.util.Optional;
import net.kyori.adventure.text.Component;

/** Un personnage cliquable. */
public interface Npc {

    /** Change le nom affiché au-dessus. */
    void setName(Component name);

    /** Le temps d'une phrase, il parle avec les mains ({@link Npcs#spawnPerson}) ; les autres ne font rien. */
    default void speak() {}

    /**
     * Une personne ({@link Npcs#spawnPerson}) suit ce chemin une fois, marches comprises ; elle se lève si elle
     * était assise, et laisse passer qui se met devant elle. Un nouveau chemin remplace l'ancien. Elle
     * n'avance que si un joueur est assez près pour la voir.
     *
     * @param path sans mur entre deux points qui se suivent
     * @param speed en blocs par seconde
     * @param arrived au bout du chemin, sur le thread de jeu
     */
    default void walk(List<Position> path, double speed, Runnable arrived) {}

    /**
     * Elle court le long de ce chemin sans regarder où elle va, comme un enfant. Si quelqu'un, personnage ou
     * joueur, se trouve sur sa route, elle lui rentre dedans et s'arrête là.
     *
     * @param crashed au choc, à la place de {@code arrived} : au jeu de la faire tomber ({@link #tumble})
     */
    default void dash(List<Position> path, double speed, Runnable arrived, Runnable crashed) {}

    /** Elle s'est cognée : elle tombe assise, étourdie, puis se relève. {@code up} : une fois debout. */
    default void tumble(Runnable up) {}

    /** Elle s'assied là, tournée de ce côté : {@code seat} est le dessus du siège. */
    default void sit(Position seat, float yaw) {}

    /** Ce qu'elle fait désormais quand elle est seule, tournée de ce côté. */
    default void act(Gesture gesture, float yaw) {}

    /** Où elle se tient ({@link Npcs#spawnPerson}). */
    default Optional<Position> position() {
        return Optional.empty();
    }

    void remove();
}
