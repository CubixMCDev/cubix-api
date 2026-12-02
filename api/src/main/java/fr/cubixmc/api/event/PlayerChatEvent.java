package fr.cubixmc.api.event;

import fr.cubixmc.api.player.CubixPlayer;
import java.util.function.Predicate;
import net.kyori.adventure.text.Component;

/** Un joueur écrit dans le chat. Annulé, rien n'est envoyé (le module répond lui-même). */
public final class PlayerChatEvent implements CubixEvent, Cancellable {

    private final CubixPlayer player;
    private String message;
    private boolean cancelled;
    private Predicate<CubixPlayer> viewers = viewer -> true;
    private Component prefix = Component.empty();

    public PlayerChatEvent(CubixPlayer player, String message) {
        this.player = player;
        this.message = message;
    }

    public CubixPlayer player() {
        return player;
    }

    /** Le texte tapé. */
    public String message() {
        return message;
    }

    /** Change le texte envoyé (retirer le signe du chat d'équipe…). */
    public void setMessage(String newMessage) {
        this.message = newMessage;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    /** Limite qui le lit (les morts entre eux…). */
    public void restrictTo(Predicate<CubixPlayer> allowed) {
        this.viewers = this.viewers.and(allowed);
    }

    /** Peut-il le lire ? */
    public boolean visibleTo(CubixPlayer viewer) {
        return viewers.test(viewer);
    }

    /** Un mot devant la ligne ({@code [Mort]}). */
    public void setPrefix(Component prefix) {
        this.prefix = prefix;
    }

    public Component prefix() {
        return prefix;
    }
}
