package fr.cubixmc.api.item;

import fr.cubixmc.api.player.Effect;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

/**
 * Un objet de jeu : ce qu'un joueur tient, porte, achète ou ramasse.
 *
 * <p>Immuable : chaque méthode {@code with…} renvoie un nouvel objet. Les identifiants sont ceux de
 * Minecraft : objets ({@code minecraft:iron_sword}), enchantements ({@code minecraft:sharpness}),
 * effets ({@code minecraft:speed}).
 *
 * <pre>{@code
 * Item sword = Item.of("minecraft:diamond_sword").enchant("minecraft:sharpness", 3);
 * Item poison = Item.of("minecraft:tipped_arrow", 4)
 *         .withEffects(0x55AA00, new Effect("minecraft:poison", Duration.ofSeconds(5), 0));
 * }</pre>
 *
 * @param material l'objet ; un identifiant inconnu ne donne rien
 * @param amount 1 à 99
 * @param name le nom affiché (pas en italique), ou {@code null} pour le nom du jeu
 * @param lore la description, sous le nom
 * @param enchantments niveau de chaque enchantement
 * @param color couleur d'une armure de cuir, d'une potion ou d'une flèche ({@code 0xRRGGBB})
 * @param effects effets d'une potion ou d'une flèche à effet
 * @param unbreakable ne s'use jamais
 * @param tag marque invisible posée par le module pour reconnaître ses objets
 */
public record Item(
        String material,
        int amount,
        @Nullable Component name,
        List<Component> lore,
        Map<String, Integer> enchantments,
        @Nullable Integer color,
        List<Effect> effects,
        boolean unbreakable,
        @Nullable String tag) {

    public Item {
        Objects.requireNonNull(material, "material");
        if (amount < 1 || amount > 99) {
            throw new IllegalArgumentException("Quantité hors de 1..99 : " + amount);
        }
        lore = List.copyOf(lore);
        enchantments = Map.copyOf(enchantments);
        effects = List.copyOf(effects);
    }

    public static Item of(String material) {
        return of(material, 1);
    }

    public static Item of(String material, int amount) {
        return new Item(material, amount, null, List.of(), Map.of(), null, List.of(), false, null);
    }

    /** Est-ce cet objet ({@code minecraft:tnt}) ? */
    public boolean is(String other) {
        return material.equals(other);
    }

    public Item withAmount(int newAmount) {
        return new Item(material, newAmount, name, lore, enchantments, color, effects, unbreakable, tag);
    }

    public Item withName(Component newName) {
        return new Item(material, amount, newName, lore, enchantments, color, effects, unbreakable, tag);
    }

    public Item withLore(List<Component> lines) {
        return new Item(material, amount, name, lines, enchantments, color, effects, unbreakable, tag);
    }

    /** Ajoute (ou remplace) un enchantement. */
    public Item enchant(String enchantment, int level) {
        Map<String, Integer> more = new LinkedHashMap<>(enchantments);
        more.put(enchantment, level);
        return new Item(material, amount, name, lore, more, color, effects, unbreakable, tag);
    }

    /** Teint une armure de cuir. */
    public Item dyed(int rgb) {
        return new Item(material, amount, name, lore, enchantments, rgb, effects, unbreakable, tag);
    }

    /** Les effets d'une potion ou d'une flèche, et sa couleur. */
    public Item withEffects(int rgb, Effect... newEffects) {
        return new Item(material, amount, name, lore, enchantments, rgb, List.of(newEffects), unbreakable, tag);
    }

    public Item withUnbreakable() {
        return new Item(material, amount, name, lore, enchantments, color, effects, true, tag);
    }

    /** Pose une marque invisible, retrouvée sur l'objet quand le joueur le jette, le range… */
    public Item tagged(String newTag) {
        return new Item(material, amount, name, lore, enchantments, color, effects, unbreakable, newTag);
    }
}
