package fr.cubixmc.api.game;

import fr.cubixmc.api.world.Position;

/**
 * Ce que poserait un joueur, sans le poser : de quoi le lui montrer avant.
 *
 * @param block le bloc qu'il regarde
 * @param place où ça se poserait
 * @param state le bloc tel qu'il serait, tourné et relié : {@code minecraft:oak_stairs[facing=east,half=bottom,…]}
 * @param fits la place lui convient (une porte veut un sol, une culture sa terre)
 */
public record Placement(Position block, Position place, String state, boolean fits) {}
