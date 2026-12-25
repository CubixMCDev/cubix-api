package fr.cubixmc.api.event;

import fr.cubixmc.api.player.CubixPlayer;
import fr.cubixmc.api.world.Creature;

/** Un joueur fait un clic droit sur une créature (main principale). Annulé : elle n'est pas nourrie. */
public final class CreatureClickEvent implements CubixEvent, Cancellable {

    private final CubixPlayer player;
    private final Creature creature;
    private boolean cancelled;

    public CreatureClickEvent(CubixPlayer player, Creature creature) {
        this.player = player;
        this.creature = creature;
    }

    public CubixPlayer player() {
        return player;
    }

    /** Deux événements sur la même bête donnent des créatures égales ({@code equals}). */
    public Creature creature() {
        return creature;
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
