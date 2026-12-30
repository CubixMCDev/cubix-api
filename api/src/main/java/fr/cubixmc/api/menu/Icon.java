package fr.cubixmc.api.menu;

import java.util.List;
import java.util.Objects;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

/**
 * Ce qu'affiche une case de menu : un objet Minecraft, son nom et sa description.
 *
 * <p>Immuable : chaque méthode {@code with…} renvoie une nouvelle icône. Le nom et la description
 * ne sont pas en italique (contrairement au défaut de Minecraft).
 *
 * <pre>{@code
 * Icon sword = Icon.of("minecraft:iron_sword", Component.text("Rush"))
 *         .withLore(Component.text("Clic : rejoindre"))
 *         .glowing();
 * Icon head = Icon.head("Pipo", Component.text("Ton profil"));
 * }</pre>
 *
 * @param material identifiant de l'objet ({@code minecraft:diamond}) ; un identifiant inconnu
 *     s'affiche comme une barrière
 * @param amount 1 à 99
 * @param head la tête à afficher, si l'objet est {@code minecraft:player_head}
 * @param model l'icône dessinée par le pack CubixMC ({@code cubix:menu/rush}), montrée à la place
 *     de l'objet chez les joueurs qui ont le pack ; les autres voient {@code material}
 * @param color la couleur d'une potion ou d'une armure de cuir ({@code 0xRRGGBB})
 * @param illustration la grande image de ce bouton chez les joueurs Bedrock (voir
 *     {@link #withIllustration})
 * @param look sa place et sa forme chez les joueurs Bedrock (voir {@link Look})
 */
public record Icon(
        String material,
        Component name,
        List<Component> lore,
        int amount,
        boolean glow,
        @Nullable Head head,
        @Nullable String model,
        @Nullable Integer color,
        @Nullable String illustration,
        @Nullable Look look) {

    public static final String PLAYER_HEAD = "minecraft:player_head";

    /** La tête d'un joueur : par son pseudo, ou par une texture encodée en Base64. */
    public sealed interface Head {
        record Owner(String name) implements Head {}

        record Texture(String base64) implements Head {}
    }

    /** Sans icône dessinée. */
    public Icon(String material, Component name, List<Component> lore, int amount, boolean glow, @Nullable Head head) {
        this(material, name, lore, amount, glow, head, null, null, null, null);
    }

    /** Sans couleur. */
    public Icon(
            String material,
            Component name,
            List<Component> lore,
            int amount,
            boolean glow,
            @Nullable Head head,
            @Nullable String model) {
        this(material, name, lore, amount, glow, head, model, null, null, null);
    }

    public Icon {
        Objects.requireNonNull(material, "material");
        Objects.requireNonNull(name, "name");
        lore = List.copyOf(lore);
        if (amount < 1 || amount > 99) {
            throw new IllegalArgumentException("Quantité hors de 1..99 : " + amount);
        }
    }

    public static Icon of(String material, Component name) {
        return new Icon(material, name, List.of(), 1, false, null);
    }

    /** Une case de décoration, sans nom. */
    public static Icon filler(String material) {
        return of(material, Component.empty());
    }

    /** La tête d'un joueur (son skin est chargé par le client). */
    public static Icon head(String playerName, Component name) {
        return new Icon(PLAYER_HEAD, name, List.of(), 1, false, new Head.Owner(playerName));
    }

    /** Une tête à texture, comme sur les sites de têtes ({@code eyJ0ZXh0dXJlcyI6…}). */
    public static Icon texture(String base64, Component name) {
        return new Icon(PLAYER_HEAD, name, List.of(), 1, false, new Head.Texture(base64));
    }

    public Icon withLore(Component... lines) {
        return withLore(List.of(lines));
    }

    public Icon withLore(List<Component> lines) {
        return new Icon(material, name, lines, amount, glow, head, model, color, illustration, look);
    }

    public Icon withName(Component newName) {
        return new Icon(material, newName, lore, amount, glow, head, model, color, illustration, look);
    }

    public Icon withAmount(int newAmount) {
        return new Icon(material, name, lore, newAmount, glow, head, model, color, illustration, look);
    }

    /** Fait briller l'objet, comme s'il était enchanté. */
    public Icon glowing() {
        return new Icon(material, name, lore, amount, true, head, model, color, illustration, look);
    }

    /** Un autre objet (pour qui n'a pas le pack), en gardant l'icône dessinée. */
    public Icon withMaterial(String newMaterial) {
        return new Icon(newMaterial, name, lore, amount, glow, head, model, color, illustration, look);
    }

    /**
     * L'icône dessinée par le pack ({@code cubix:menu/rush}) : les joueurs qui ont le pack la
     * voient à la place de l'objet. Les icônes disponibles sont listées dans le README du pack.
     */
    public Icon withModel(String newModel) {
        return new Icon(material, name, lore, amount, glow, head, newModel, color, illustration, look);
    }

    /** Colore une potion ou une armure de cuir. */
    public Icon withColor(int rgb) {
        return new Icon(material, name, lore, amount, glow, head, model, rgb, illustration, look);
    }

    /**
     * Donne une illustration à ce bouton chez les joueurs Bedrock : une vignette à côté de son nom, ou
     * une grande image pour une présentation ({@link Look.Place#GAME}). Le nom est celui d'une illustration du pack ({@code rush}, {@code familiers}…). Les
     * joueurs Java gardent l'icône.
     */
    public Icon withIllustration(String newIllustration) {
        return new Icon(material, name, lore, amount, glow, head, model, color, newIllustration, look);
    }

    /** Sa place et sa forme chez les joueurs Bedrock ; sans effet sur Java. */
    public Icon withLook(Look newLook) {
        return new Icon(material, name, lore, amount, glow, head, model, color, illustration, newLook);
    }
}
