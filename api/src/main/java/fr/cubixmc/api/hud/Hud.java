package fr.cubixmc.api.hud;

import fr.cubixmc.api.player.CubixPlayer;
import fr.cubixmc.api.rank.Rank;
import fr.cubixmc.api.world.Position;
import java.util.List;
import net.kyori.adventure.text.Component;

/**
 * Le haut de l'écran, au-dessus des barres de boss ordinaires.
 *
 * <ul>
 *   <li>la boussole : les points cardinaux défilent quand le joueur tourne, avec des repères
 *       (un portail, un personnage) à leur direction. Elle demande le pack CubixMC : sans lui
 *       (refusé, ou Bedrock), elle ne s'affiche pas ;
 *   <li>la ligne : un texte sous la boussole (minuteur, objectif). Elle s'affiche pour tous ;
 *       sans le pack, elle garde l'aspect d'une barre de boss.
 * </ul>
 *
 * <p>Tout est retiré à l'arrêt du module. Sur n'importe quel thread.
 */
public interface Hud {

    /**
     * Un repère sur la boussole.
     *
     * @param label court, en capitales de préférence (la largeur du texte doit être connue)
     */
    record Marker(Position position, Component label) {}

    /** Montre la boussole à ce joueur (ou change ses repères). */
    void compass(CubixPlayer player, List<Marker> markers);

    void hideCompass(CubixPlayer player);

    /** La ligne sous la boussole ; {@link Component#empty()} la retire. */
    void line(CubixPlayer player, Component text);

    /**
     * Deux encadrés posés sur la barre de vie (à gauche) et la barre de nourriture (à droite), pour
     * un lobby où elles ne servent à rien. Pack requis ; sans lui, les barres restent. Les textes
     * n'emploient que des lettres sans accent, des chiffres et les symboles ⛃ et ✦ (la police
     * descendue du pack n'a qu'eux).
     */
    void panels(CubixPlayer player, Component left, Component right);

    void clearPanels(CubixPlayer player);

    /**
     * Une barre de soif, dix gouttes au-dessus de la nourriture (pack requis, ou Bedrock ; sinon rien).
     * Ne va pas avec {@link #panels}. À rappeler quand elle change.
     *
     * @param level de 0 à 20, une demi-goutte par point
     * @param raised un cran plus haut, pour laisser la place aux bulles d'air
     */
    void thirst(CubixPlayer player, int level, boolean raised);

    /**
     * Avec la barre de soif : ce qui tient encore au ventre, un contour doré sur les gigots de la barre de
     * faim, comme la saturation de Minecraft. {@link #clearThirst} l'efface aussi.
     *
     * @param level de 0 à 20, un demi-gigot par point
     */
    void reserve(CubixPlayer player, int level);

    void clearThirst(CubixPlayer player);

    /**
     * Le message de la barre d'action. Passer par ici plutôt que {@code sendActionBar} : avec les
     * encadrés, les deux partagent la même barre.
     */
    void actionBar(CubixPlayer player, Component text);

    /**
     * Prévient le joueur de ce qu'il vient de recevoir : « +2 Planche », empilé à droite de la barre
     * d'objets quelques secondes (dans la barre d'action sans le pack). Deux fois le même objet : la
     * quantité s'ajoute.
     *
     * @param icon l'objet Minecraft ou le modèle du pack, {@code xp} ou {@code coins} ; inconnu : pas
     *     d'image
     * @param name du texte simple, pas un nom traduit par le client : sa largeur doit être connue
     */
    void gain(CubixPlayer player, String icon, Component name, int amount);

    /**
     * Quelqu'un parle dans le chat : trois lignes de texte, son portrait encadré à leur gauche. Sans le pack, le
     * texte seul.
     *
     * @param portrait le nom d'un portrait du pack (dossier de ses dessins : {@code outils/portraits.py})
     * @param text trois lignes, séparées par {@code <newline>}, de 270 pixels au plus
     */
    void say(CubixPlayer player, String portrait, Component text);

    /**
     * Le logo CubixMC pour ce joueur : dessiné (pixel art du pack) s'il a le pack, en texte sinon.
     * Pour un titre, la barre de côté, un message d'accueil.
     */
    Component logo(CubixPlayer player);

    /** Le joueur a-t-il le pack (la boussole lui est visible) ? */
    boolean equipped(CubixPlayer player);

    /**
     * Lance {@code action} quand le pack du joueur est chargé (tout de suite s'il l'est déjà), au
     * plus tard après quelques secondes sans lui (refusé, Bedrock). Pour un message d'arrivée qui
     * porte des dessins du pack. Sur le thread de jeu ; rien si le joueur est parti.
     */
    void whenReady(CubixPlayer player, Runnable action);

    /** Un grade tel que {@code viewer} doit le voir : en badge s'il a le pack, en texte sinon. */
    default Component rank(CubixPlayer viewer, Rank rank) {
        return equipped(viewer) ? rank.badge() : rank.display();
    }
}
