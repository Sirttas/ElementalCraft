package sirttas.elementalcraft.test.interaction.jei.ingredient.subtype;

import mezz.jei.api.ingredients.subtypes.UidContext;
import net.minecraft.world.item.ItemStack;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import sirttas.elementalcraft.interaction.jei.ingredient.subtype.RuneSubtypeInterpreter;
import sirttas.elementalcraft.item.ECItems;
import sirttas.elementalcraft.rune.Runes;
import sirttas.elementalcraft.test.annotation.ElementalCraftTest;

import static sirttas.elementalcraft.assertion.Assertions.assertThat;

@ElementalCraftTest
public class RuneSubtypeInterpreterTests {

    private final RuneSubtypeInterpreter interpreter = new RuneSubtypeInterpreter();

    @Test
    @DisplayName("Check that a rune stack without a rune component returns empty legacy subtype info.")
    public void getLegacyStringSubtypeInfo_should_returnEmptyString_when_runeIsNull() {
        var stack = new ItemStack(ECItems.RUNE.get());

        assertThat(interpreter.getSubtypeData(stack, UidContext.Ingredient)).isNull();
        assertThat(interpreter.getLegacyStringSubtypeInfo(stack, UidContext.Ingredient)).isEmpty();
    }

    @Test
    @DisplayName("Check that a rune stack with a rune component returns its rune key location.")
    public void getLegacyStringSubtypeInfo_should_returnRuneLocation_when_runeIsPresent() {
        var stack = ECItems.RUNE.get().getRuneStack(Runes.WII.location());

        assertThat(interpreter.getSubtypeData(stack, UidContext.Ingredient)).isNotNull();
        assertThat(interpreter.getLegacyStringSubtypeInfo(stack, UidContext.Ingredient)).isEqualTo(Runes.WII.location().toString());
    }

}
