package fr.cubixmc.api.npc;

import java.util.Objects;

/**
 * Une personne en modèles du pack.
 *
 * @param model le nom de ses modèles ({@code cubix:derive/ilda}) : ce nom pour le tronc, et suivi de
 *     {@code -tete}, {@code -bras-gauche}, {@code -bras-droit}, {@code -jambe-gauche}, {@code -jambe-droite}
 *     pour le reste
 * @param stature sa carrure
 * @param gesture ce qu'elle fait quand elle est seule
 * @param other ce que voit à sa place qui n'a pas le pack (Bedrock)
 */
public record Person(String model, Stature stature, Gesture gesture, Mob other) {

    public Person {
        Objects.requireNonNull(model, "model");
        Objects.requireNonNull(stature, "stature");
        Objects.requireNonNull(gesture, "gesture");
        Objects.requireNonNull(other, "other");
    }

    public Person(String model, Gesture gesture, Mob other) {
        this(model, Stature.PLAIN, gesture, other);
    }
}
