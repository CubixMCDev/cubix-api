package fr.cubixmc.api.world;

import fr.cubixmc.api.item.Item;
import java.util.List;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

/**
 * Une machine posée, d'un ou plusieurs blocs, que le pack montre d'un seul modèle. Ses blocs restent
 * dans le monde : on les clique et on les casse comme d'habitude, et qui n'a pas le pack les voit.
 * Sur le thread de jeu.
 */
public interface Fixture {

    /** Change de dessin : allumée, pleine, en marche… */
    void shape(Item shape);

    /**
     * Ce qu'on voit sur la machine : l'aliment qui cuit, l'objet qu'on vient de fabriquer, une roue.
     *
     * @param right de combien il est à droite du milieu, pour qui regarde la façade, en blocs
     * @param up de combien il est au-dessus du milieu
     * @param front de combien il est en avant du milieu
     * @param lying posé à plat, sinon debout
     * @param turns combien de tours par minute, 50 au plus (0 : immobile)
     * @param piece une pièce de la machine : elle ne se montre qu'avec le modèle
     */
    record Part(
            Item item,
            double right,
            double up,
            double front,
            float scale,
            boolean lying,
            double turns,
            boolean piece) {}

    /** Montre ceci sous ce nom, à la place de ce qui y était ({@code null} : rien). Vu de tous. */
    void part(String name, @Nullable Part part);

    /**
     * Un geste d'une pièce, compté depuis sa place.
     *
     * @param tilt penchée vers la droite de qui regarde la façade, en degrés
     * @param ticks le temps qu'elle met à y arriver
     */
    record Move(double right, double up, double front, double tilt, int ticks) {}

    /** Joue ces gestes l'un après l'autre ; ils remplacent ceux qu'elle jouait encore. */
    void play(String name, List<Move> moves);

    /** Elle réagit : un petit sursaut, pour qui voit le modèle. */
    void pulse();

    /** Un texte au-dessus d'elle, vu de tous ({@code null} : rien). */
    void label(@Nullable Component text, double up);

    /** Retire le modèle ; les blocs redeviennent visibles, à charge du jeu de les enlever. */
    void remove();
}
