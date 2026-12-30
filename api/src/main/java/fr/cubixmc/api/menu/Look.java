package fr.cubixmc.api.menu;

import org.jspecify.annotations.Nullable;

/**
 * La forme d'un bouton chez les joueurs Bedrock, dont les menus sont de vraies pages : une
 * présentation illustrée, un réglage, une récompense du pass, un bouton du bas… Sans elle, un bouton
 * est une ligne de la page. Les joueurs Java gardent le coffre.
 *
 * <pre>{@code
 * Icon.of("minecraft:emerald", shop).withLook(Look.of(Look.Place.ASIDE));
 * Icon.head("Pipo", name).withLook(Look.of(Look.Place.PLAYER, Look.State.READY));
 * }</pre>
 *
 * @param badge le nombre mis en avant par {@link Place#PROGRESS} (un niveau)
 * @param percent l'avancement de {@link Place#PROGRESS}, de 0 à 100
 */
public record Look(Place place, State state, @Nullable String badge, int percent) {

    /** Où va le bouton. */
    public enum Place {
        /** Dans la liste, comme d'habitude. */
        LIST,
        /** En bas à gauche, après Retour. */
        FOOTER,
        /** En bas à droite : l'action principale du menu (un seul bouton). */
        ASIDE,
        /** Au milieu de la page, pour un menu encore vide. */
        NOTICE,
        /**
         * Un jeu : une présentation sur toute la largeur, avec son illustration
         * ({@link Icon#withIllustration}), son texte et un bouton « Jouer ».
         */
        GAME,
        /** Une rubrique mise en avant : comme un jeu, avec un bouton « Voir ». */
        FEATURE,
        /** Un réglage : son nom à gauche, son interrupteur à droite. */
        SETTING,
        /** Un joueur dans une liste : sa tête, son nom, où il est. */
        PLAYER,
        /** Une place du groupe, quatre par ligne. */
        MEMBER,
        /** Une récompense de la voie du haut ; le menu devient un parcours sur toute la largeur. */
        TRACK_TOP,
        /** Un niveau du parcours, entre les deux voies. */
        TRACK_LEVEL,
        /** Une récompense de la voie du bas. */
        TRACK_BOTTOM,
        /** Le bandeau d'un parcours : un niveau, un titre et une barre d'avancement. */
        PROGRESS
    }

    /** Ce que le bouton montre en plus. */
    public enum State {
        NONE,
        /** À prendre, ou en ligne : mis en valeur. */
        READY,
        /** Fait, porté, réclamé : une coche. */
        DONE,
        /** Pas encore accessible : un cadenas. */
        LOCKED,
        /** Le chef d'un groupe : une couronne. */
        LEADER,
        /** Une place libre. */
        EMPTY
    }

    public Look {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Avancement hors de 0..100 : " + percent);
        }
    }

    public static Look of(Place place) {
        return of(place, State.NONE);
    }

    public static Look of(Place place, State state) {
        return new Look(place, state, null, 0);
    }

    public static Look progress(String badge, int percent) {
        return new Look(Place.PROGRESS, State.NONE, badge, percent);
    }
}
