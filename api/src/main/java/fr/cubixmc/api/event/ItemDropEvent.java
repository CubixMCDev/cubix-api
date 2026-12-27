package fr.cubixmc.api.event;

import fr.cubixmc.api.item.Item;
import fr.cubixmc.api.player.CubixPlayer;

/** Un joueur jette un objet. Annulé, il le garde. */
public final class ItemDropEvent implements CubixEvent, Cancellable {

    private final CubixPlayer player;
    private final Item item;
    private boolean cancelled;
    private boolean taken;

    public ItemDropEvent(CubixPlayer player, Item item) {
        this.player = player;
        this.item = item;
    }

    public CubixPlayer player() {
        return player;
    }

    public Item item() {
        return item;
    }

    /** L'objet quitte le joueur, mais rien ne tombe : le module en fait ce qu'il veut. */
    public void takeOver() {
        taken = true;
    }

    public boolean isTaken() {
        return taken;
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
