package fr.cubixmc.api.event;

import fr.cubixmc.api.item.Item;
import fr.cubixmc.api.player.CubixPlayer;

/**
 * Un joueur fait un clic droit avec un objet en main principale, dans le vide ou sur un bloc.
 * Annulé, l'objet ne sert pas (on ne mange pas, l'arc ne se tend pas, le seau reste plein).
 */
public final class PlayerUseItemEvent implements CubixEvent, Cancellable {

    private final CubixPlayer player;
    private final Item item;
    private final boolean sneaking;
    private boolean cancelled;

    public PlayerUseItemEvent(CubixPlayer player, Item item, boolean sneaking) {
        this.player = player;
        this.item = item;
        this.sneaking = sneaking;
    }

    public CubixPlayer player() {
        return player;
    }

    public Item item() {
        return item;
    }

    /** Le joueur est accroupi. */
    public boolean sneaking() {
        return sneaking;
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
