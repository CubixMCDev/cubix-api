package fr.cubixmc.api.game;

import fr.cubixmc.api.world.Position;

/**
 * Le bloc que regarde un joueur.
 *
 * @param block le bloc touché
 * @param place la case d'avant : là où se poserait un bloc
 */
public record AimedBlock(Position block, Position place) {}
