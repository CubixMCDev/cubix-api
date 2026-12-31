package fr.cubixmc.api.world;

import fr.cubixmc.api.item.Item;
import fr.cubixmc.api.player.CubixPlayer;
import java.time.Duration;
import java.util.List;
import net.kyori.adventure.text.Component;

/** Effets visuels dans le monde du serveur : particules et feux d'artifice. Sur n'importe quel fil. */
public interface Effects {

    /**
     * Des particules, vues par tous les joueurs proches.
     *
     * @param particle clé Minecraft ({@code minecraft:flame}, {@code minecraft:heart}…) ; une clé
     *     inconnue ne fait rien
     * @param spread écart autour du point, dans chaque direction
     */
    void particles(String particle, Position at, int count, double spread);

    /** Des particules que seul ce joueur voit. */
    void particles(CubixPlayer viewer, String particle, Position at, int count, double spread);

    /**
     * Un feu d'artifice qui éclate aussitôt.
     *
     * @param colors couleurs en {@code 0xRRGGBB}
     */
    void firework(Position at, List<Integer> colors);

    /** Un son entendu autour de ce point ({@code minecraft:entity.slime.jump}…). */
    void sound(Position at, String sound, float volume, float pitch);

    /**
     * Lance un objet qui vole puis disparaît dans un nuage de particules (au sol, ou au bout de trois
     * secondes). Purement visuel : il ne touche personne.
     *
     * @param item l'objet ({@code minecraft:snowball}, {@code minecraft:tnt}…)
     * @param velocity en blocs par tick
     * @param burst les particules à l'arrivée ({@code minecraft:explosion}…)
     */
    void throwItem(Position from, Position velocity, String item, String burst);

    /**
     * Un animal (ou une autre entité) qui apparaît puis disparaît, sans intelligence : chauves-souris
     * qui s'envolent, vaches lancées…
     *
     * @param entity type d'entité ({@code minecraft:bat}…)
     * @param velocity en blocs par tick
     */
    void spawnTemporary(String entity, Position at, Position velocity, Duration life);

    /**
     * Lance un flotteur de pêche depuis la canne que le joueur tient, dans la direction où il
     * regarde. Il faut qu'il tienne une canne à pêche, sinon la ligne ne se voit pas.
     *
     * @param power vitesse de départ, en blocs par tick (0,5 : un lancer doux ; 1,2 : un grand lancer)
     */
    Bobber castBobber(CubixPlayer owner, double power);

    /**
     * Comme {@link #castBobber}, mais c'est un modèle du pack qui part, au bout d'une vraie corde tenue par le
     * joueur : un grappin. Il tient toujours une canne à pêche, habillée autrement par le pack.
     *
     * @param shape l'objet qui porte le modèle, le nez vers le nord, sa corde attachée à l'arrière
     * @param scale son agrandissement
     */
    Bobber castGrapple(CubixPlayer owner, double power, Item shape, float scale);

    /** Un éclair, sans dégâts ni feu. */
    void lightning(Position at);

    /**
     * Un familier qui suit son maître sur ce serveur, avec son nom au-dessus. Toujours en petit :
     * le bébé de son espèce quand elle en a un, sinon en modèle réduit.
     *
     * @param entity type d'entité ({@code minecraft:wolf}…)
     */
    Pet spawnPet(CubixPlayer owner, String entity, Component name);

    /**
     * Un petit compagnon posé sur l'épaule droite de son maître, comme un perroquet : un support
     * d'armure miniature habillé de {@code outfit}, qui suit chacun de ses mouvements. Sans casque
     * dans {@code outfit}, il porte la tête de son maître.
     */
    Pet spawnShoulderPet(CubixPlayer owner, Outfit outfit);

    /**
     * Montre un bloc à ce joueur seulement, puis remet le vrai ({@code minecraft:nether_portal} à
     * l'arrivée, par exemple). Rien ne change dans le monde.
     */
    void flashBlock(CubixPlayer viewer, Position at, String block, Duration duration);

    /**
     * L'effet d'un portail du Nether, chez ce joueur seulement : le voile violet qui tourne, le
     * son d'entrée. Son jeu le dessine lui-même, comme s'il se tenait dans un portail : deux blocs
     * de portail envoyés à lui seul, à ses pieds et à sa tête. Il est recentré sur son bloc (de
     * quelques centimètres), ce qui met sa caméra entre les deux faces du portail : il ne voit pas
     * les blocs, seulement l'effet. L'effet monte en 4 secondes environ puis retombe : 2 à 4
     * secondes rendent bien. Rien ne change dans le monde.
     */
    void portalEffect(CubixPlayer viewer, Duration duration);

    /** Un bloc ou un objet qui flotte là, visible de loin, que personne ne ramasse. Sur le thread de jeu. */
    Prop spawnProp(Position at, Item item);

    /**
     * Habille ces blocs d'un modèle du pack.
     *
     * @param blocks les blocs de la machine, déjà posés
     * @param center le milieu du modèle
     * @param yaw où regarde sa façade (0 : vers le sud)
     * @param shape l'objet qui porte le modèle, façade au nord
     */
    Fixture spawnFixture(List<Position> blocks, Position center, float yaw, Item shape);

    /**
     * Un modèle du pack qui bouge et qu'on ne touche pas : une montgolfière, un oiseau, l'eau d'une fontaine.
     * Sur le thread de jeu.
     *
     * @param at le milieu du modèle
     * @param shape l'objet qui porte le modèle, tourné vers le nord
     * @param scale son agrandissement
     */
    Prop spawnScenery(Position at, Item shape, float scale);

    /**
     * Comme {@link #spawnScenery}, en plusieurs morceaux articulés. Sur le thread de jeu.
     *
     * @param look le modèle entier, pour Bedrock
     * @param limbs le corps d'abord, puis ce qu'il porte
     */
    Figure spawnFigure(Position at, Item look, List<Limb> limbs, float scale);

    /** Un dessin transparent, caché au départ, que seul ce joueur verra. Sur le thread de jeu. */
    Ghost spawnGhost(CubixPlayer viewer);

    /** Un animal sans vie propre ({@code minecraft:dolphin}), agrandi {@code scale} fois. Sur le thread de jeu. */
    Prop spawnProp(Position at, String entity, float scale);

    /**
     * Change le temps qu'il fait pour ce joueur seulement, jusqu'au prochain appel ou à son départ du
     * serveur. La brume s'arrête aux terrains déjà chargés : la redemander après une téléportation.
     *
     * @param strength de 0 à 1 ; à faire monter peu à peu pour la pluie, la brume vient d'un coup
     */
    void sky(CubixPlayer viewer, Sky sky, double strength);

    /** De la poussière colorée ({@code 0xAA00FF}), vue de tous. */
    void dust(Position at, int color, float size, int count, double spread);

    /** La même, vue de ce joueur seulement. */
    void dust(CubixPlayer viewer, Position at, int color, float size, int count, double spread);
}
