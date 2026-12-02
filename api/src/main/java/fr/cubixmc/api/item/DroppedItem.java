package fr.cubixmc.api.item;

import fr.cubixmc.api.world.Position;
import java.util.Optional;
import java.util.UUID;

/** Un objet posé au sol. */
public interface DroppedItem {

    Item item();

    Position position();

    /** Le seul joueur qui le voit et peut le ramasser, s'il est réservé. */
    Optional<UUID> owner();

    /** Est-il encore au sol ? */
    boolean exists();

    void remove();
}
