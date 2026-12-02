package fr.cubixmc.api.item;

import fr.cubixmc.api.player.CubixPlayer;
import java.util.List;
import net.kyori.adventure.text.Component;

/**
 * Un coffre partagé, qui n'existe pas dans le monde (le coffre d'une équipe) : chacun y range et
 * prend comme dans un vrai coffre, et tous voient le même contenu. Sur le thread de jeu.
 */
public interface Storage {

    Component title();

    int rows();

    /** L'ouvre à ce joueur (ferme son menu ouvert). */
    void open(CubixPlayer player);

    int count(String material);

    /**
     * Retire jusqu'à {@code amount} exemplaires de cet objet.
     *
     * @return combien ont été retirés
     */
    int remove(String material, int amount);

    List<Item> contents();

    void clear();
}
