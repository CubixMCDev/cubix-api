package fr.cubixmc.api.event;

import fr.cubixmc.api.player.CubixPlayer;
import fr.cubixmc.api.world.Position;

/** Un joueur pose un bloc. Annulé, l'objet lui reste. */
public final class BlockPlaceEvent implements CubixEvent, Cancellable {

    private final CubixPlayer player;
    private final Position position;
    private final String block;
    private final String replaced;
    private boolean cancelled;

    public BlockPlaceEvent(CubixPlayer player, Position position, String block, String replaced) {
        this.player = player;
        this.position = position;
        this.block = block;
        this.replaced = replaced;
    }

    public CubixPlayer player() {
        return player;
    }

    /** Coordonnées entières du bloc posé. */
    public Position position() {
        return position;
    }

    /** Le bloc posé ({@code minecraft:tnt}). */
    public String block() {
        return block;
    }

    /** Ce qu'il remplace ({@code minecraft:air}, {@code minecraft:water}…). */
    public String replaced() {
        return replaced;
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
