package fr.cubixmc.api.scheduler;

import java.time.Duration;
import java.util.Collection;
import java.util.function.Consumer;

/**
 * Planification de tâches.
 *
 * <p>{@link #runLater} et {@link #runRepeating} s'exécutent sur le thread de jeu ; {@link #runAsync}
 * sur un thread virtuel, pour le réseau ou la base de données.
 */
public interface Scheduler {

    Task runLater(Duration delay, Runnable task);

    Task runRepeating(Duration initialDelay, Duration period, Runnable task);

    Task runAsync(Runnable task);

    /**
     * Fait ce travail pour chacun, plusieurs à la fois sur des cœurs différents, et rend la main une fois
     * tout fini. À appeler du thread de jeu, qui en prend sa part. À quelques-uns, ils passent l'un après
     * l'autre : ce serait plus long autrement.
     *
     * <p>Chacun ne doit toucher qu'à ce qui est à lui (son radeau, son arène, ses joueurs) ; pour le reste,
     * {@link #runInTurn}. Le monde, les entités, les sons et les messages du moteur le supportent déjà. Une
     * erreur chez l'un n'arrête pas les autres.
     */
    <T> void runTogether(Collection<T> all, Consumer<? super T> work);

    /**
     * Pendant {@link #runTogether}, ce qui touche à ce que tous partagent : un seul à la fois. Aussi permis
     * en dehors, sans effet.
     */
    void runInTurn(Runnable task);
}
