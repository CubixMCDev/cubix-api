package fr.cubixmc.api.event;

import fr.cubixmc.api.player.CubixPlayer;
import fr.cubixmc.api.world.Position;

/** Un joueur ouvre un coffre posé dans le monde (survie). Annulé, le coffre reste fermé. */
public final class PlayerOpenChestEvent implements CubixEvent, Cancellable {

    private final CubixPlayer player;
    private final Position chest;
    private boolean cancelled;

    public PlayerOpenChestEvent(CubixPlayer player, Position chest) {
        this.player = player;
        this.chest = chest;
    }

    public CubixPlayer player() {
        return player;
    }

    /** Coordonnées entières du coffre (la moitié gauche d'un double coffre). */
    public Position chest() {
        return chest;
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
