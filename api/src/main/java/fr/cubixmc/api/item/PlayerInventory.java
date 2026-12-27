package fr.cubixmc.api.item;

import java.util.List;
import java.util.Optional;
import org.jspecify.annotations.Nullable;

/**
 * L'inventaire d'un joueur : barre rapide (cases 0 à 8), reste de l'inventaire (9 à 35), armure et
 * seconde main. Les objets verrouillés de sa {@link fr.cubixmc.api.player.Hotbar} n'y sont jamais
 * comptés. Sur le thread de jeu uniquement.
 */
public interface PlayerInventory {

    int SIZE = 36;

    /** Ajoute l'objet en complétant les piles ; ce qui ne rentre pas tombe à ses pieds. */
    void give(Item item);

    /** Combien il en porte (inventaire et seconde main, armure exclue). */
    int count(String material);

    /**
     * Retire jusqu'à {@code amount} exemplaires de cet objet.
     *
     * @return combien ont été retirés
     */
    int remove(String material, int amount);

    /** L'objet d'une case (0 à 35). */
    Optional<Item> get(int slot);

    /** Remplace l'objet d'une case ({@code null} : la vide). */
    void set(int slot, @Nullable Item item);

    Optional<Item> armor(ArmorSlot slot);

    void setArmor(ArmorSlot slot, @Nullable Item item);

    /** La case tenue en main (0 à 8). */
    int heldSlot();

    /** L'objet tenu en main. */
    Optional<Item> mainHand();

    /** Tout ce qu'il porte, armure et seconde main comprises. */
    List<Item> contents();

    /**
     * Tout ce qu'il porte, à l'identique (usure, enchantements, cases), pour {@link #load}. Les objets
     * verrouillés de la barre rapide n'en font pas partie.
     */
    byte[] save();

    /** Remplace tout ce qu'il porte par ce qu'a donné {@link #save}. */
    void load(byte[] saved);

    /** Vide tout, armure, seconde main et objets verrouillés compris. */
    void clear();
}
