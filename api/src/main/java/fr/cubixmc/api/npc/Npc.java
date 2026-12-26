package fr.cubixmc.api.npc;

import net.kyori.adventure.text.Component;

/** Un personnage cliquable. */
public interface Npc {

    /** Change le nom affiché au-dessus. */
    void setName(Component name);

    /** Le temps d'une phrase, il parle avec les mains ({@link Npcs#spawnPerson}) ; les autres ne font rien. */
    default void speak() {}

    void remove();
}
