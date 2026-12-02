package fr.cubixmc.api.command;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.BiConsumer;
import org.jspecify.annotations.Nullable;

/**
 * Une commande d'un module.
 *
 * <pre>{@code
 * context.commands().register(Command.builder("game")
 *         .permission("cubix.admin")
 *         .suggest("start", "stop")
 *         .executes((sender, args) -> ...)
 *         .build());
 * }</pre>
 *
 * @param name le nom, sans barre oblique
 * @param aliases les autres noms
 * @param permission ce qu'il faut pour la voir et la lancer ({@code null} : tout le monde) ; sans,
 *     la commande n'existe pas pour le joueur
 * @param suggestions proposées pour le premier argument
 * @param executor lancée sur le thread de jeu, avec les arguments tapés
 */
public record Command(
        String name,
        List<String> aliases,
        @Nullable String permission,
        List<String> suggestions,
        BiConsumer<CommandSender, List<String>> executor) {

    public Command {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(executor, "executor");
        aliases = List.copyOf(aliases);
        suggestions = List.copyOf(suggestions);
    }

    public static Builder builder(String name) {
        return new Builder(name);
    }

    public static final class Builder {

        private final String name;
        private final List<String> aliases = new ArrayList<>();
        private @Nullable String permission;
        private final List<String> suggestions = new ArrayList<>();
        private BiConsumer<CommandSender, List<String>> executor = (sender, args) -> {};

        private Builder(String name) {
            this.name = name;
        }

        public Builder aliases(String... names) {
            aliases.addAll(List.of(names));
            return this;
        }

        public Builder permission(String needed) {
            this.permission = needed;
            return this;
        }

        public Builder suggest(String... firstArguments) {
            suggestions.addAll(List.of(firstArguments));
            return this;
        }

        public Builder executes(BiConsumer<CommandSender, List<String>> run) {
            this.executor = run;
            return this;
        }

        public Command build() {
            return new Command(name, aliases, permission, suggestions, executor);
        }
    }
}
