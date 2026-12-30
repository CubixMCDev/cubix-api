package fr.cubixmc.api.npc;

import fr.cubixmc.api.menu.Icon;
import fr.cubixmc.api.player.CubixPlayer;
import fr.cubixmc.api.world.Position;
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
     * Pareil, avec ce que voit Bedrock, qui montre mal une tête portée.
     *
     * @param bedrock un modèle du pack ({@code cubix:derive/socle/coffre})
     */
    default Npc spawn(Position position, Icon look, String bedrock, Component name, Consumer<CubixPlayer> onClick) {
        return spawn(position, look, name, onClick);
    }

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
     * l'écrit dans la langue de chacun. {@link Npc#walk} la fait marcher, {@link Npc#sit} s'asseoir.
     *
     * @param position où elle se tient
     * @param yaw son regard quand elle est seule
     * @param onClick appelé au clic, sur le thread de jeu
     */
    Npc spawnPerson(Position position, float yaw, Person person, Consumer<CubixPlayer> onClick);
}
