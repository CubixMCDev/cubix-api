package fr.cubixmc.api.event;

import fr.cubixmc.api.item.DroppedItem;
import fr.cubixmc.api.player.CubixPlayer;

/** Un joueur va ramasser un objet au sol. Annulé, l'objet reste. */
public final class ItemPickupEvent implements CubixEvent, Cancellable {

    private final CubixPlayer player;
    private final DroppedItem item;
    private boolean cancelled;

    public ItemPickupEvent(CubixPlayer player, DroppedItem item) {
        this.player = player;
        this.item = item;
    }

    public CubixPlayer player() {
        return player;
    }

    public DroppedItem item() {
        return item;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }
}
