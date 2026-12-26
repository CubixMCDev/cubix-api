package fr.cubixmc.api.realm;

import java.util.UUID;

/**
 * Une place dans un classement de domaines.
 *
 * @param name le nom choisi, sinon celui du propriétaire
 * @param owner le pseudo du propriétaire
 */
public record RankedRealm(UUID realm, String name, String owner, long value) {}
