package fr.cubixmc.api.item;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import fr.cubixmc.api.player.Effect;
import java.time.Duration;
import org.junit.jupiter.api.Test;

class ItemTest {

    @Test
    void eachChangeGivesANewItemAndKeepsTheRest() {
        Item base = Item.of("minecraft:diamond_sword");
        Item sword = base.enchant("minecraft:sharpness", 3).withUnbreakable().tagged("rush:epee");

        assertThat(base.enchantments()).isEmpty();
        assertThat(sword.enchantments()).containsEntry("minecraft:sharpness", 3);
        assertThat(sword.unbreakable()).isTrue();
        assertThat(sword.tag()).isEqualTo("rush:epee");
        assertThat(sword.withAmount(2).enchantments()).containsEntry("minecraft:sharpness", 3);
        assertThat(sword.is("minecraft:diamond_sword")).isTrue();
    }

    @Test
    void effectsComeWithTheirColor() {
        Item arrows = Item.of("minecraft:tipped_arrow", 4)
                .withEffects(0x55AA00, new Effect("minecraft:poison", Duration.ofSeconds(5), 0));

        assertThat(arrows.color()).isEqualTo(0x55AA00);
        assertThat(arrows.effects()).hasSize(1);
    }

    @Test
    void anAmountOutsideOneToNinetyNineIsRefused() {
        assertThatThrownBy(() -> Item.of("minecraft:stone", 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Item.of("minecraft:stone", 100)).isInstanceOf(IllegalArgumentException.class);
    }
}
