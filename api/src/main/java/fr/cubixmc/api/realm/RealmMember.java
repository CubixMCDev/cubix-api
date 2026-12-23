package fr.cubixmc.api.realm;

import java.util.UUID;

/** Un joueur qui a un rôle dans un domaine. */
public record RealmMember(UUID uuid, String name, RealmRole role) {}
