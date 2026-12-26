package fr.cubixmc.api.npc;

import fr.cubixmc.api.menu.Icon;
import fr.cubixmc.api.player.CubixPlayer;
import fr.cubixmc.api.world.Position;
import java.util.List;
import java.util.function.Consumer;
import net.kyori.adventure.text.Component;

/**
 * Les personnages cliquables d'un module, retirés à son arrêt : un objet ou une tête porté par un
 * socle invisible, visible et cliquable sur Java comme sur Bedrock.
 */
public interface Npcs {

    /**
     * Fait apparaître un personnage.
     *
     * @param look ce que le personnage porte (une tête, un bloc…)
     * @param name le nom au-dessus, le même pour tous ; {@code Component.empty()} n'en montre pas
     *     (un hologramme écrit alors le nom dans la langue de chacun)
     * @param onClick appelé au clic droit, sur le thread de jeu
     */
    Npc spawn(Position position, Icon look, Component name, Consumer<CubixPlayer> onClick);

    /**
     * Fait apparaître une créature qui sert de personnage (un marchand) : immobile, invulnérable,
     * muette, insensible aux explosions.
     *
     * @param position où elle se tient, et son regard ({@code yaw})
     * @param name le nom au-dessus, le même pour tous
     * @param onClick appelé au clic droit, sur le thread de jeu
     */
    Npc spawnMob(Position position, float yaw, Mob mob, Component name, Consumer<CubixPlayer> onClick);

    /**
     * Fait apparaître une personne en modèles du pack : elle respire, fait le geste de son métier, regarde
     * autour d'elle, salue qui s'approche et le suit des yeux. Sans nom au-dessus d'elle : un hologramme
     * l'écrit dans la langue de chacun.
     *
     * @param position où elle se tient
     * @param yaw son regard quand elle est seule
     * @param model le nom de ses modèles ({@code cubix:derive/ilda}) : ce nom pour le tronc, et suivi de
     *     {@code -tete}, {@code -bras-gauche}, {@code -bras-droit}, {@code -jambe-gauche}, {@code
     *     -jambe-droite} pour le reste
     * @param gesture ce qu'elle fait quand elle est seule
     * @param other ce que voit à sa place qui n'a pas le pack (Bedrock)
     * @param onClick appelé au clic, sur le thread de jeu
     */
    Npc spawnPerson(
            Position position, float yaw, String model, Gesture gesture, Mob other, Consumer<CubixPlayer> onClick);

    /**
     * Une personne en modèles du pack, comme {@link #spawnPerson}, qui se promène : elle fait le tour de ces
     * points sans fin, s'arrête parfois, et laisse passer qui se met devant elle.
     *
     * @param route au moins deux points, sans mur entre deux points qui se suivent (le dernier rejoint le
     *     premier)
     * @param speed en blocs par seconde
     */
    Npc spawnWalker(List<Position> route, double speed, String model, Mob other, Consumer<CubixPlayer> onClick);
}
