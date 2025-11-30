package com.longwindy.feastrip.datagen;

import com.longwindy.feastrip.Feastrip;
import com.longwindy.feastrip.core.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;

import java.util.function.Consumer;

/**
 * 配方生成器
 * 自动生成合成配方、熔炼配方等
 */
public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {

    public ModRecipeProvider(PackOutput pOutput) {
        super(pOutput);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> consumer) {
        // 金面包合成配方
        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, ModItems.GOLDEN_BREAD.get())
                .pattern("###")
                .pattern("#X#")
                .pattern("###")
                .define('#', Items.GOLD_INGOT)
                .define('X', Items.BREAD)
                .unlockedBy(getHasName(Items.BREAD), has(Items.BREAD))
                .save(consumer);

        oreSmelting(consumer, Items.BREAD, RecipeCategory.FOOD,
                ModItems.GOLDEN_BREAD.get(), 0.7f, 200, "golden_bread");

        oreSmoking(consumer, Items.BREAD, RecipeCategory.FOOD,
                ModItems.GOLDEN_BREAD.get(), 0.7f, 100, "golden_bread");

        // 蜡合成配方（使用蜂蜡1:1无序合成）
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.WAX.get())
                .requires(Items.HONEYCOMB)
                .unlockedBy(getHasName(Items.HONEYCOMB), has(Items.HONEYCOMB))
                .save(consumer);

        // TODO: 在这里添加更多配方
    }

    /**
     * 熔炉烧制配方辅助方法
     */
    protected static void oreSmelting(Consumer<FinishedRecipe> consumer, ItemLike ingredient,
                                     RecipeCategory category, ItemLike result,
                                     float experience, int cookingTime, String group) {
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(ingredient), category, result,
                        experience, cookingTime)
                .group(group)
                .unlockedBy(getHasName(ingredient), has(ingredient))
                .save(consumer, ResourceLocation.fromNamespaceAndPath(Feastrip.MOD_ID,
                        getItemName(result) + "_from_smelting"));
    }

    /**
     * 烟熏炉烧制配方辅助方法
     */
    protected static void oreSmoking(Consumer<FinishedRecipe> consumer, ItemLike ingredient,
                                    RecipeCategory category, ItemLike result,
                                    float experience, int cookingTime, String group) {
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(ingredient), category, result,
                        experience, cookingTime)
                .group(group)
                .unlockedBy(getHasName(ingredient), has(ingredient))
                .save(consumer, ResourceLocation.fromNamespaceAndPath(Feastrip.MOD_ID,
                        getItemName(result) + "_from_smoking"));
    }

    /**
     * 高炉烧制配方辅助方法
     */
    protected static void oreBlasting(Consumer<FinishedRecipe> consumer, ItemLike ingredient,
                                     RecipeCategory category, ItemLike result,
                                     float experience, int cookingTime, String group) {
        SimpleCookingRecipeBuilder.blasting(Ingredient.of(ingredient), category, result,
                        experience, cookingTime)
                .group(group)
                .unlockedBy(getHasName(ingredient), has(ingredient))
                .save(consumer, ResourceLocation.fromNamespaceAndPath(Feastrip.MOD_ID,
                        getItemName(result) + "_from_blasting"));
    }
}
