package fr.cubixmc.api.world;

import fr.cubixmc.api.item.Item;
import java.util.List;
import net.kyori.adventure.text.Component;

/**
 * Le dessin transparent de ce qu'un joueur s'apprête à poser. Lui seul le voit, et rien ne change dans
 * le monde. Sur le thread de jeu.
 */
public interface Ghost {

    /** Clair : ça se pose là. */
    int FINE = 0xCFF3FF;
    /** Rouge : ça ne se pose pas. */
    int REFUSED = 0xFF5C48;

    /**
     * Le montre là, ou l'y déplace. Redonner la même chose ne coûte rien.
     *
     * @param blocks les blocs qu'il prendrait : sur Bedrock, on n'en voit que le contour
     * @param center le milieu du modèle
     * @param yaw où regarde sa façade (0 : vers le sud)
     * @param shape l'objet qui porte le modèle transparent
     * @param scale son agrandissement
     * @param color la teinte ({@code 0xRRGGBB}), {@link #FINE} ou {@link #REFUSED} par exemple
     */
    void show(List<Position> blocks, Position center, float yaw, Item shape, float scale, int color);

    /** Des lignes de texte face au joueur, à cet endroit (liste vide : rien). */
    void label(List<Component> lines, Position at);

    /** Le cache, jusqu'au prochain {@link #show}. */
    void hide();

    /** Le retire pour de bon : le joueur s'en va. */
    void remove();
}
