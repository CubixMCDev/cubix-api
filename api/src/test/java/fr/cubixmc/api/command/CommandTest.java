package fr.cubixmc.api.command;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class CommandTest {

    @Test
    void theBuilderKeepsNamesPermissionAndSuggestions() {
        List<List<String>> runs = new ArrayList<>();
        Command command = Command.builder("game")
                .aliases("partie")
                .permission("cubix.admin")
                .suggest("start", "stop")
                .executes((sender, args) -> runs.add(args))
                .build();

        command.executor().accept(null, List.of("start"));

        assertThat(command.name()).isEqualTo("game");
        assertThat(command.aliases()).containsExactly("partie");
        assertThat(command.permission()).isEqualTo("cubix.admin");
        assertThat(command.suggestions()).containsExactly("start", "stop");
        assertThat(runs).containsExactly(List.of("start"));
    }
}
