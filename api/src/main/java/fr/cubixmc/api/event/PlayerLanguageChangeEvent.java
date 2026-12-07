package fr.cubixmc.api.event;

import fr.cubixmc.api.player.CubixPlayer;

/**
 * Un joueur présent sur ce serveur vient de changer de langue (menu, {@code /lang}, autre serveur).
 * {@link CubixPlayer#locale()} renvoie déjà la nouvelle : c'est le moment de retraduire ce qu'il
 * garde affiché (objets, tableaux).
 */
public record PlayerLanguageChangeEvent(CubixPlayer player) implements CubixEvent {}
