package fr.cubixmc.api.event;

import fr.cubixmc.api.player.CubixPlayer;
import fr.cubixmc.api.world.Position;

/**
 * Un joueur fait un clic droit sur un bloc (main principale). Annulé, rien ne se passe : le coffre
 * reste fermé, la porte ne bouge pas, l'objet en main n'est ni posé ni utilisé sur ce bloc.
 */
public final class PlayerClickBlockEvent implements CubixEvent, Cancellable {

    private final CubixPlayer player;
    private final Position block;
    private final String blockKey;
    private boolean cancelled;

    public PlayerClickBlockEvent(CubixPlayer player, Position block, String blockKey) {
        this.player = player;
        this.block = block;
        this.blockKey = blockKey;
    }

    public CubixPlayer player() {
        return player;
    }

    /** Coordonnées entières du bloc. */
    public Position block() {
        return block;
    }

    /** Son type ({@code minecraft:oak_wall_sign}…). */
    public String blockKey() {
        return blockKey;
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
