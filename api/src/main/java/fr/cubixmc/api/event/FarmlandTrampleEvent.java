package fr.cubixmc.api.event;

import fr.cubixmc.api.player.CubixPlayer;
import fr.cubixmc.api.world.Position;

/** Un joueur retombe sur une terre labourée, qui va redevenir de la terre. Annulé, la culture tient bon. */
public final class FarmlandTrampleEvent implements CubixEvent, Cancellable {

    private final CubixPlayer player;
    private final Position position;
    private boolean cancelled;

    public FarmlandTrampleEvent(CubixPlayer player, Position position) {
        this.player = player;
        this.position = position;
    }

    public CubixPlayer player() {
        return player;
    }

    /** Coordonnées entières de la terre labourée. */
    public Position position() {
        return position;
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
