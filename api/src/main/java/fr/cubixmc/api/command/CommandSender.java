package fr.cubixmc.api.command;

import fr.cubixmc.api.player.CubixPlayer;
import java.util.Locale;
import java.util.Optional;
import net.kyori.adventure.audience.Audience;

/** Qui lance une commande : un joueur ou la console. */
public interface CommandSender extends Audience {

    /** Le joueur, si ce n'est pas la console. */
    Optional<CubixPlayer> player();

    boolean hasPermission(String permission);

    /** Sa langue (le français pour la console). */
    Locale locale();
}
