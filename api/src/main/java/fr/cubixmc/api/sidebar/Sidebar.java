package fr.cubixmc.api.sidebar;

import java.util.List;
import net.kyori.adventure.text.Component;

/**
 * La barre de côté d'un joueur (le « scoreboard ») : un titre et jusqu'à {@link #MAX_LINES} lignes,
 * sans numéros à droite. Propre à chaque joueur, donc dans sa langue.
 *
 * <p>Appeler {@link #show} aussi souvent que voulu (chaque seconde pour un minuteur) : seules les
 * lignes qui changent sont renvoyées au client. Sur le thread de jeu uniquement.
 */
public interface Sidebar {

    int MAX_LINES = 15;

    /**
     * Affiche ou remplace la barre.
     *
     * @param lines de haut en bas ; au-delà de {@link #MAX_LINES}, les dernières sont ignorées. Une
     *     ligne vide fait un espace.
     */
    void show(Component title, List<Component> lines);

    /**
     * Affiche la barre en blocs (un profil, des monnaies, une adresse…) : encadrés pour qui a le pack
     * CubixMC, séparés par une ligne vide sinon. Un bloc vide est sauté. Avec le pack, chaque bloc
     * coûte une ligne de plus (son cadre), plus une pour fermer le dernier : {@link #MAX_LINES} au
     * total. Une ligne d'un bloc tient dans 130 px (une vingtaine de caractères).
     */
    void showBlocks(Component title, List<List<Component>> blocks);

    /**
     * Comme {@link #showBlocks}, mais en colonne sur la droite de l'écran pour qui a le pack, un encadré par
     * bloc, au lieu d'une seule ligne en haut : pour un jeu où l'on a le temps de lire. « Nom : valeur » met la
     * valeur à droite ; une ligne en gras est un titre.
     */
    default void showColumn(Component title, List<List<Component>> blocks) {
        showBlocks(title, blocks);
    }

    /**
     * La même colonne, avec ce qu'il y a à faire en ce moment : pour qui a le pack sur Java, un panneau en
     * haut au milieu de l'écran.
     *
     * @param focus une ou deux lignes ; celles qui sont aussi dans {@code blocks} ne sont pas répétées en
     *     colonne. Une ligne seule peut prendre la largeur des deux.
     */
    default void showColumn(Component title, List<List<Component>> blocks, List<Component> focus) {
        showColumn(title, blocks);
    }

    /** Retire la barre. */
    void hide();

    boolean isShown();
}
