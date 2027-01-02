package fr.cubixmc.api.world;

import fr.cubixmc.api.item.Item;
import fr.cubixmc.api.player.CubixPlayer;
import java.util.List;
import java.util.function.Consumer;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

/**
 * Un objet ou un animal que le jeu déplace lui-même, à chaque tick : ni gravité, ni intelligence, ni
 * dégâts. Vu de la même façon sur Java et sur Bedrock. Sur le thread de jeu.
 */
public interface Prop {

    Position position();

    /** Le pose là, tourné dans cette direction (0 : vers le sud). */
    void move(Position to, float yaw);

    /**
     * Comme {@link #move(Position, float)}, penché vers le bas ({@code pitch} positif) ou vers le haut : un
     * oiseau qui plonge, un dauphin qui saute. Un objet, lui, reste à plat.
     */
    default void move(Position to, float yaw, float pitch) {
        move(to, yaw);
    }

    /**
     * Donne à un animal la forme d'un modèle du pack : ceux qui l'ont ne voient plus que lui, les
     * autres gardent l'animal. Rappelé avec un autre dessin, il change d'image : c'est ainsi qu'il
     * s'anime. Sans effet sur un objet.
     *
     * @param shape l'objet qui porte le modèle, tourné vers le nord
     * @param scale son agrandissement
     * @param lift de combien son milieu dépasse les pieds de l'animal, en blocs
     */
    void shape(Item shape, float scale, double lift);

    /**
     * Montre ces images du pack l'une après l'autre, sans fin : de l'eau qui coule, des ailes qui battent.
     * Seulement pour un décor ({@link Effects#spawnScenery}).
     *
     * @param ticks la durée de chacune
     */
    default void animate(List<Item> shapes, int ticks) {}

    /**
     * Il a sa propre lumière, comme une lanterne : il ne sera jamais plus sombre que ça, même la nuit.
     * Seulement pour un décor ({@link Effects#spawnScenery}).
     *
     * @param level de 0 (aucune) à 15
     */
    default void glow(int level) {}

    /**
     * La place où on peut le toucher, en blocs, depuis son pied ; à dire avant {@link #onHit}. Seulement pour
     * un décor ({@link Effects#spawnScenery}).
     */
    default void reach(float width, float height) {}

    /** Appelé quand un joueur le frappe ; un décor se touche aussi d'un clic droit. */
    void onHit(Consumer<CubixPlayer> action);

    /** Rougit un instant, comme un animal blessé (sans effet sur un objet). */
    void flinch();

    /** Un texte au-dessus de lui, qui le suit ({@code null} : rien). Sans effet sur un objet. */
    void label(@Nullable Component text);

    boolean removed();

    void remove();
}
