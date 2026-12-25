package fr.cubixmc.api.event;

import fr.cubixmc.api.player.CubixPlayer;
import fr.cubixmc.api.world.Creature;

/** Un joueur frappe une créature. Annulé : elle ne sent rien. */
public final class CreatureHurtEvent implements CubixEvent, Cancellable {

    private final CubixPlayer player;
    private final Creature creature;
    private boolean cancelled;

    public CreatureHurtEvent(CubixPlayer player, Creature creature) {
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
