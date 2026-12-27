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
 * @param model le dessin du pack CubixMC ({@code cubix:derive/crochet}), ou {@code null} ; sans le
 *     pack, on voit l'objet Minecraft
 * @param uses combien de fois il sert avant de casser ; 0 pour un objet qui ne s'use pas
 * @param worn combien de fois il a déjà servi
 * @param edible se mange, même si ce n'est pas un aliment de Minecraft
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
        @Nullable String tag,
        @Nullable String model,
        int uses,
        int worn,
        boolean edible) {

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
        return new Item(material, amount, null, List.of(), Map.of(), null, List.of(), false, null, null, 0, 0, false);
    }

    /** Est-ce cet objet ({@code minecraft:tnt}) ? */
    public boolean is(String other) {
        return material.equals(other);
    }

    public Item withAmount(int newAmount) {
        return new Item(
                material,
                newAmount,
                name,
                lore,
                enchantments,
                color,
                effects,
                unbreakable,
                tag,
                model,
                uses,
                worn,
                edible);
    }

    public Item withName(Component newName) {
        return new Item(
                material,
                amount,
                newName,
                lore,
                enchantments,
                color,
                effects,
                unbreakable,
                tag,
                model,
                uses,
                worn,
                edible);
    }

    public Item withLore(List<Component> lines) {
        return new Item(
                material,
                amount,
                name,
                lines,
                enchantments,
                color,
                effects,
                unbreakable,
                tag,
                model,
                uses,
                worn,
                edible);
    }

    /** Ajoute (ou remplace) un enchantement. */
    public Item enchant(String enchantment, int level) {
        Map<String, Integer> more = new LinkedHashMap<>(enchantments);
        more.put(enchantment, level);
        return new Item(
                material, amount, name, lore, more, color, effects, unbreakable, tag, model, uses, worn, edible);
    }

    /** Teint une armure de cuir. */
    public Item dyed(int rgb) {
        return new Item(
                material, amount, name, lore, enchantments, rgb, effects, unbreakable, tag, model, uses, worn, edible);
    }

    /** Les effets d'une potion ou d'une flèche, et sa couleur. */
    public Item withEffects(int rgb, Effect... newEffects) {
        return new Item(
                material,
                amount,
                name,
                lore,
                enchantments,
                rgb,
                List.of(newEffects),
                unbreakable,
                tag,
                model,
                uses,
                worn,
                edible);
    }

    public Item withUnbreakable() {
        return new Item(
                material, amount, name, lore, enchantments, color, effects, true, tag, model, uses, worn, edible);
    }

    /** Pose une marque invisible, retrouvée sur l'objet quand le joueur le jette, le range… */
    public Item tagged(String newTag) {
        return new Item(
                material,
                amount,
                name,
                lore,
                enchantments,
                color,
                effects,
                unbreakable,
                newTag,
                model,
                uses,
                worn,
                edible);
    }

    /**
     * Le dessin du pack CubixMC. L'objet Minecraft choisi doit être de ceux que le pack sait
     * redessiner (voir le README du pack) ; un joueur sans le pack voit l'objet ordinaire.
     */
    public Item withModel(String newModel) {
        return new Item(
                material,
                amount,
                name,
                lore,
                enchantments,
                color,
                effects,
                unbreakable,
                tag,
                newModel,
                uses,
                worn,
                edible);
    }

    /** Se mange, quel que soit l'objet Minecraft : le jeu dit ensuite ce qu'il rend. */
    public Item withEdible() {
        return new Item(
                material, amount, name, lore, enchantments, color, effects, unbreakable, tag, model, uses, worn, true);
    }

    /** Casse après tant d'usages, au lieu de ce que prévoit Minecraft. L'objet doit être un outil. */
    public Item withUses(int newUses) {
        return new Item(
                material, amount, name, lore, enchantments, color, effects, false, tag, model, newUses, worn, edible);
    }

    /** Usé de {@code points} de plus ; {@code null} : il a cassé. Un objet qui ne s'use pas reste le même. */
    public @Nullable Item wear(int points) {
        if (unbreakable || uses <= 0) {
            return this;
        }
        return worn + points >= uses
                ? null
                : new Item(
                        material,
                        amount,
                        name,
                        lore,
                        enchantments,
                        color,
                        effects,
                        unbreakable,
                        tag,
                        model,
                        uses,
                        worn + points,
                        edible);
    }
}
