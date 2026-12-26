package fr.cubixmc.api.realm;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Le marché d'un jeu à domaines : un équipage propose ce qu'il a en trop contre ce qui lui manque, et
 * un autre accepte, même sur un autre serveur ou quand le premier est absent. Des objets contre des
 * objets, jamais de coins.
 *
 * <p>Le module retire lui-même les objets du joueur <b>avant</b> d'appeler, et les lui rend si la
 * réponse est non. Tout arrive hors du thread de jeu : pour toucher au monde ensuite, repasser par le
 * {@code Scheduler} du module.
 */
public interface Market {

    /** Tant d'une même sorte d'objet, sans usure ni marque. */
    record Goods(String material, int amount) {
        public Goods {
            if (amount < 1) {
                throw new IllegalArgumentException("Quantité invalide : " + amount);
            }
        }
    }

    /**
     * Une annonce.
     *
     * @param realm le domaine qui la propose
     * @param from le nom de ce domaine
     * @param given ce qu'on reçoit en l'acceptant
     * @param wanted ce qu'il faut donner
     */
    record Offer(long id, UUID realm, String from, Goods given, Goods wanted) {}

    /** Les annonces en cours de tous les domaines du jeu, les plus récentes d'abord. */
    CompletableFuture<List<Offer>> offers();

    /** Publie une annonce. Faux : ce domaine en a déjà trop, ou n'existe plus. */
    CompletableFuture<Boolean> post(Realm realm, Goods given, Goods wanted);

    /** Accepte l'annonce d'un autre domaine. Vide : quelqu'un l'a prise avant, ou elle est finie. */
    CompletableFuture<Optional<Offer>> accept(Realm realm, long offer);

    /** Retire sa propre annonce. Vide : elle vient d'être prise, ou elle est finie. */
    CompletableFuture<Optional<Offer>> withdraw(Realm realm, long offer);

    /** Ce qui attend ce domaine : le prix de ses ventes, et ses annonces restées sans réponse. */
    CompletableFuture<List<Goods>> waiting(Realm realm);

    /** Prend tout ce qui attend : à donner aussitôt, il n'y est plus. */
    CompletableFuture<List<Goods>> collect(Realm realm);

    /** Laisse des objets à ce domaine, pour plus tard (le joueur est parti avant de les recevoir). */
    CompletableFuture<Void> deposit(Realm realm, List<Goods> goods);
}
