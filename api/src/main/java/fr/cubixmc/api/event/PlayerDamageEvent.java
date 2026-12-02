package fr.cubixmc.api.event;

import fr.cubixmc.api.player.CubixPlayer;
import org.jspecify.annotations.Nullable;

/** Un joueur va prendre des dégâts. Annulé, il ne les prend pas. */
public final class PlayerDamageEvent implements CubixEvent, Cancellable {

    private final CubixPlayer player;
    private final String cause;
    private final @Nullable CubixPlayer attacker;
    private final boolean projectile;
    private boolean cancelled;
    private float amount;

    public PlayerDamageEvent(
            CubixPlayer player, String cause, @Nullable CubixPlayer attacker, boolean projectile, float amount) {
        this.amount = amount;
        this.player = player;
        this.cause = cause;
        this.attacker = attacker;
        this.projectile = projectile;
    }

    public CubixPlayer player() {
        return player;
    }

    /** Le type de dégâts de Minecraft ({@code minecraft:player_attack}, {@code minecraft:arrow}, {@code minecraft:player_explosion}, {@code minecraft:fall}…). */
    public String cause() {
        return cause;
    }

    /** Le joueur qui les inflige (de sa main, de sa flèche, de sa TNT). */
    public @Nullable CubixPlayer attacker() {
        return attacker;
    }

    /** Par une flèche ou un autre projectile. */
    public boolean projectile() {
        return projectile;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    /** Les dégâts, en demi-cœurs, avant armure. */
    public float amount() {
        return amount;
    }

    public void setAmount(float amount) {
        this.amount = Math.max(0, amount);
    }
}
