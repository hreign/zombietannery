package com.hreign.zombietannery;

import com.hreign.zombietannery.recipe.WetRottenLeatherRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, ZombieTannery.MOD_ID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<WetRottenLeatherRecipe>> WET_ROTTEN_LEATHER =
            SERIALIZERS.register("wet_rotten_leather", () -> new RecipeSerializer<>(
                    WetRottenLeatherRecipe.MAP_CODEC,
                    WetRottenLeatherRecipe.STREAM_CODEC));

    private ModRecipes() {
    }
}
