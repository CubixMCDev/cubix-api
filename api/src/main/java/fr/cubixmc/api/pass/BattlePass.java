package fr.cubixmc.api.pass;

import fr.cubixmc.api.player.CubixPlayer;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Le pass de combat : une saison par mois (remise à zéro le 1er, heure de Bruxelles). Les actions
 * signalées à {@link fr.cubixmc.api.progress.Progress#record} rapportent déjà de l'expérience de
 * pass ; un module en donne d'autres avec {@link #addXp}. Chaque niveau ouvre un palier sur la voie
 * gratuite et un sur la voie Élite, achetée en cristaux. Les récompenses restent cosmétiques :
 * coins, cristaux, coffres mystère.
 */
public interface BattlePass {

    enum RewardType {
        COINS,
        CRYSTALS,
        COMMON_BOX,
        RARE_BOX,
        EPIC_BOX
    }

    record Reward(RewardType type, int amount) {}

    record Tier(int level, Reward free, Reward premium) {}

    /**
     * Où en est un joueur dans la saison en cours.
     *
     * @param season {@code 2026-12}
     * @param remaining avant la saison suivante
     */
    record Status(
            String season,
            int xp,
            int level,
            boolean premium,
            List<Integer> claimedFree,
            List<Integer> claimedPremium,
            Duration remaining) {

        public boolean claimed(int tier, boolean premiumTrack) {
            return (premiumTrack ? claimedPremium : claimedFree).contains(tier);
        }
    }

    enum Claim {
        CLAIMED,
        /** Niveau pas encore atteint. */
        LOCKED,
        ALREADY_CLAIMED,
        /** Palier Élite sans la voie Élite. */
        NOT_PREMIUM
    }

    enum Upgrade {
        UPGRADED,
        ALREADY,
        NOT_ENOUGH_CRYSTALS
    }

    /** Les paliers, du niveau 1 au dernier. */
    List<Tier> tiers();

    /** L'expérience d'un niveau. */
    int xpPerLevel();

    /** Le prix de la voie Élite, en cristaux. */
    int premiumPrice();

    CompletableFuture<Status> status(CubixPlayer player);

    /** Réclame un palier atteint ; il est crédité aussitôt. */
    CompletableFuture<Claim> claim(CubixPlayer player, int level, boolean premium);

    /** Achète la voie Élite de la saison. */
    CompletableFuture<Upgrade> upgrade(CubixPlayer player);

    /**
     * Donne de l'expérience de pass (un soin, un monstre vaincu…). En arrière-plan ; ne bloque
     * jamais. Le joueur est prévenu d'un niveau passé.
     */
    void addXp(CubixPlayer player, int xp);
}
