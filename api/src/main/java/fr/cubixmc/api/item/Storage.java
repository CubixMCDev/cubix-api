package fr.cubixmc.api.item;

import fr.cubixmc.api.player.CubixPlayer;
import java.util.List;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

/**
 * Un coffre : partagé sans exister dans le monde (le coffre d'une équipe), ou posé dans le monde
 * ({@link fr.cubixmc.api.game.Game#chest}). Chacun y range et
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

    /** Range un objet dans la première place libre ; ce qui ne tient pas est perdu. */
    void add(Item item);

    /** Le nombre de cases ({@code rows() × 9}). */
    default int size() {
        return rows() * 9;
    }

    /** Met un objet dans une case ({@code null} : la vide). */
    void set(int slot, @Nullable Item item);

    void clear();
}
