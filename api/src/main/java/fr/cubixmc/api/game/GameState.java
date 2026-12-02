package fr.cubixmc.api.game;

/** L'état d'une partie, vu par le réseau (file d'attente, autoscaler). */
public enum GameState {
    /** Accueille des joueurs (attente, compte à rebours). */
    WAITING,
    /** Partie en cours : seuls ses joueurs peuvent revenir. */
    PLAYING,
    /** Partie finie : le serveur va s'arrêter. */
    ENDING
}
