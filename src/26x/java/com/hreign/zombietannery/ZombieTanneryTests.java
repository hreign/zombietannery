package com.hreign.zombietannery;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

import com.mojang.serialization.MapCodec;
import com.hreign.zombietannery.recipe.WetRottenLeatherRecipe;
import net.minecraft.core.Holder;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.GameTestInstance;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

/**
 * Data-driven game test that loads the {@code wet_rotten_leather} recipe and checks
 * that it matches 1 rotten leather + 1 water bucket, produces wet rotten leather and
 * gives the empty bucket back.
 */
public final class ZombieTanneryTests {

    public static void onRegisterGameTests(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment =
                event.registerEnvironment(Identifier.fromNamespaceAndPath(ZombieTannery.MOD_ID, "default"));
        TestData<Holder<TestEnvironmentDefinition<?>>> data = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 200, 1, true);
        event.registerTest(
                Identifier.fromNamespaceAndPath(ZombieTannery.MOD_ID, "wet_rotten_leather"),
                new RecipeTestInstance(data, ZombieTanneryTests::checkWetRottenLeather));
    }

    private static void checkWetRottenLeather(GameTestHelper helper) {
        RecipeManager manager = helper.getLevel().recipeAccess();
        ResourceKey<Recipe<?>> key = ResourceKey.create(Registries.RECIPE,
                Identifier.fromNamespaceAndPath(ZombieTannery.MOD_ID, "wet_rotten_leather"));

        Optional<RecipeHolder<?>> holder = manager.byKey(key);
        if (holder.isEmpty()) {
            helper.fail("wet_rotten_leather recipe did not load");
            return;
        }
        if (!(holder.get().value() instanceof WetRottenLeatherRecipe recipe)) {
            helper.fail("wet_rotten_leather has unexpected serializer");
            return;
        }

        CraftingInput input = CraftingInput.of(2, 1, List.of(
                new ItemStack(ModItems.ROTTEN_LEATHER.get()),
                new ItemStack(Items.WATER_BUCKET)));

        if (!recipe.matches(input, helper.getLevel())) {
            helper.fail("recipe does not match 1 rotten leather + 1 water bucket");
            return;
        }

        ItemStack result = recipe.assemble(input);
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

    private static final class RecipeTestInstance extends GameTestInstance {
        private final Consumer<GameTestHelper> check;

        private RecipeTestInstance(TestData<Holder<TestEnvironmentDefinition<?>>> info,
                                   Consumer<GameTestHelper> check) {
            super(info);
            this.check = check;
        }

        @Override
        public void run(GameTestHelper helper) {
            this.check.accept(helper);
        }

        @Override
        public MapCodec<? extends GameTestInstance> codec() {
            return MapCodec.unit(this);
        }

        @Override
        protected MutableComponent typeDescription() {
            return Component.translatable("zombietannery.test.type");
        }
    }

    private ZombieTanneryTests() {
    }
}
