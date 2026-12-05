package net.exutic.evilfrenchmen.datagen;

import net.exutic.evilfrenchmen.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SmokingRecipe;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {

                List<ItemLike> DOUGH_SMELTABLES = List.of(ModItems.DOUGH);

                oreSmelting(
                        DOUGH_SMELTABLES,
                        RecipeCategory.FOOD,
                        CookingBookCategory.FOOD,
                        ModItems.HARD_TACK,
                        0.3f,
                        200,
                        "frenchmen"
                );

                oreCooking(
                        SmokingRecipe::new,
                        DOUGH_SMELTABLES,
                        RecipeCategory.FOOD,
                        CookingBookCategory.FOOD,
                        ModItems.HARD_TACK,
                        0.3f,
                        100,
                        "frenchmen",
                        "smoking"
                );

                oreSmelting(
                        List.of(Items.WATER_BUCKET),
                        RecipeCategory.FOOD,
                        CookingBookCategory.FOOD,
                        ModItems.SEA_SALT,
                        0.3f,
                        200,
                        "frenchmen"
                );

                shapeless(RecipeCategory.FOOD, ModItems.VERJUICE, 1)
                        .requires(ModItems.GRAPES)
                        .requires(Items.GLASS_BOTTLE)
                        .group("frenchmen")
                        .unlockedBy("has_grapes", has(ModItems.GRAPES))
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.FLOUR, 1)
                        .requires(Items.WHEAT_SEEDS)
                        .group("frenchmen")
                        .unlockedBy("wheat_seeds", has(ModItems.GRAPES))
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.DOUGH, 1)
                        .requires(ModItems.FLOUR)
                        .requires(Items.WATER_BUCKET)
                        .group("frenchmen")
                        .unlockedBy("has_flour", has(ModItems.GRAPES))
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.PETIT_SALE, 1)
                        .requires(ModItems.SEA_SALT)
                        .requires(Items.COOKED_PORKCHOP)
                        .requires(Items.CARROT)
                        .requires(Items.BROWN_MUSHROOM)
                        .group("frenchmen")
                        .unlockedBy("has_porkchop", has(Items.COOKED_PORKCHOP))
                        .save(output);

            }
        };
    }

    @Override
    public String getName() {
        return "Evil Frenchmen Recipes";
    }
}
