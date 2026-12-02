package fr.cubixmc.api.event;

import fr.cubixmc.api.player.CubixPlayer;
import fr.cubixmc.api.world.Position;

/** Un joueur casse un bloc. Annulé, le bloc reste. */
public final class BlockBreakEvent implements CubixEvent, Cancellable {

    private final CubixPlayer player;
    private final Position position;
    private final String block;
    private boolean cancelled;
    private boolean drops = true;

    public BlockBreakEvent(CubixPlayer player, Position position, String block) {
        this.player = player;
        this.position = position;
        this.block = block;
    }

    public CubixPlayer player() {
        return player;
    }

    /** Coordonnées entières du bloc. */
    public Position position() {
        return position;
    }

    /** Son type ({@code minecraft:red_bed}). */
    public String block() {
        return block;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    /** L'objet du bloc tombe-t-il ? */
    public boolean drops() {
        return drops;
    }

    public void setDrops(boolean drops) {
        this.drops = drops;
    }
}
