package fr.cubixmc.api.event;

/** Un événement qu'un module peut annuler : ce qui allait se passer n'a pas lieu. */
public interface Cancellable {

    boolean isCancelled();

    void setCancelled(boolean cancelled);
}
