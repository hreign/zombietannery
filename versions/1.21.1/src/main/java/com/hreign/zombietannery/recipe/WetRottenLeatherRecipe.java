package com.hreign.zombietannery.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.hreign.zombietannery.ModItems;
import com.hreign.zombietannery.ModRecipes;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

/**
 * A shapeless recipe that gives the empty bucket back when a water bucket is used
 * as an ingredient.
 */
public class WetRottenLeatherRecipe extends CustomRecipe {
    private static final Ingredient ROTTEN_LEATHER = Ingredient.of(ModItems.ROTTEN_LEATHER.get());
    private static final Ingredient WATER_BUCKET = Ingredient.of(Items.WATER_BUCKET);
    private static final NonNullList<Ingredient> INGREDIENTS = NonNullList.of(
            ROTTEN_LEATHER, WATER_BUCKET);

    public static final MapCodec<WetRottenLeatherRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            CraftingBookCategory.CODEC.optionalFieldOf("category", CraftingBookCategory.MISC)
                    .forGetter(WetRottenLeatherRecipe::category)
    ).apply(instance, WetRottenLeatherRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, WetRottenLeatherRecipe> STREAM_CODEC = StreamCodec.of(
            (buf, recipe) -> buf.writeEnum(recipe.category()),
            buf -> new WetRottenLeatherRecipe(buf.readEnum(CraftingBookCategory.class))
    );

    public WetRottenLeatherRecipe(CraftingBookCategory category) {
        super(category);
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.WET_ROTTEN_LEATHER.get();
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> ingredients = NonNullList.create();
        ingredients.addAll(INGREDIENTS);
        return ingredients;
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        int leather = 0;
        int bucket = 0;
        for (int slot = 0; slot < input.size(); slot++) {
            ItemStack stack = input.getItem(slot);
            if (stack.isEmpty()) {
                continue;
            }
            if (ROTTEN_LEATHER.test(stack)) {
                leather++;
            } else if (WATER_BUCKET.test(stack)) {
                bucket++;
            } else {
                return false;
            }
        }
        return leather == 1 && bucket == 1;
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
        return new ItemStack(ModItems.WET_ROTTEN_LEATHER.get());
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return new ItemStack(ModItems.WET_ROTTEN_LEATHER.get());
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingInput input) {
        NonNullList<ItemStack> remaining = NonNullList.withSize(input.size(), ItemStack.EMPTY);
        for (int slot = 0; slot < input.size(); slot++) {
            if (input.getItem(slot).is(Items.WATER_BUCKET)) {
                remaining.set(slot, new ItemStack(Items.BUCKET));
            }
        }
        return remaining;
    }

    public static class Serializer implements RecipeSerializer<WetRottenLeatherRecipe> {
        @Override
        public MapCodec<WetRottenLeatherRecipe> codec() {
            return MAP_CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, WetRottenLeatherRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
