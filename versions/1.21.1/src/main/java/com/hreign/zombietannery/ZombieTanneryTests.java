package com.hreign.zombietannery;

import java.util.List;
import java.util.Optional;

import com.hreign.zombietannery.recipe.WetRottenLeatherRecipe;
import net.minecraft.core.NonNullList;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(ZombieTannery.MOD_ID)
@PrefixGameTestTemplate(false)
public final class ZombieTanneryTests {

    @GameTest(template = "test_area", timeoutTicks = 200)
    public static void wetRottenLeatherReturnsBucket(GameTestHelper helper) {
        RecipeManager manager = helper.getLevel().getRecipeManager();

        List<RecipeHolder<CraftingRecipe>> recipes =
                manager.getAllRecipesFor(RecipeType.CRAFTING);

        Optional<RecipeHolder<WetRottenLeatherRecipe>> holder = recipes.stream()
                .filter(r -> r.id().getNamespace().equals(ZombieTannery.MOD_ID))
                .filter(r -> r.value() instanceof WetRottenLeatherRecipe)
                .map(r -> new RecipeHolder<>(r.id(), (WetRottenLeatherRecipe) r.value()))
                .findFirst();

        if (holder.isEmpty()) {
            helper.fail("wet_rotten_leather recipe did not load");
            return;
        }

        WetRottenLeatherRecipe recipe = holder.get().value();
        CraftingInput input = CraftingInput.of(2, 1, List.of(
                new ItemStack(ModItems.ROTTEN_LEATHER.get()),
                new ItemStack(Items.WATER_BUCKET)
        ));

        if (!recipe.matches(input, helper.getLevel())) {
            helper.fail("recipe does not match 1 rotten leather + 1 water bucket");
            return;
        }

        ItemStack result = recipe.assemble(input, helper.getLevel().registryAccess());
        if (!result.is(ModItems.WET_ROTTEN_LEATHER.get())) {
            helper.fail("recipe did not produce wet rotten leather");
            return;
        }

        NonNullList<ItemStack> remaining = recipe.getRemainingItems(input);
        long buckets = remaining.stream().filter(stack -> stack.is(Items.BUCKET)).count();
        if (buckets != 1) {
            helper.fail("expected 1 empty bucket returned, got " + buckets);
            return;
        }

        helper.succeed();
    }

    private ZombieTanneryTests() {
    }
}
