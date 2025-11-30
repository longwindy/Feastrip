package com.longwindy.feastrip.datagen;

import com.longwindy.feastrip.Feastrip;
import com.longwindy.feastrip.core.registry.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

/**
 * 物品标签生成器
 * 自动生成物品标签文件
 */
public class ModItemTagsProvider extends ItemTagsProvider {

    public ModItemTagsProvider(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider,
                               CompletableFuture<TagLookup<Block>> pBlockTags,
                               @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pLookupProvider, pBlockTags, Feastrip.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        // ==================== 草莓标签 ====================
        // forge:crops/strawberry - 草莓作物标签
        this.tag(TagKey.create(net.minecraft.core.registries.Registries.ITEM,
                        ResourceLocation.fromNamespaceAndPath("forge", "crops/strawberry")))
                .add(ModItems.STRAWBERRY.get());

        // forge:fruits/strawberry - 草莓水果标签
        this.tag(TagKey.create(net.minecraft.core.registries.Registries.ITEM,
                        ResourceLocation.fromNamespaceAndPath("forge", "fruits/strawberry")))
                .add(ModItems.STRAWBERRY.get());

        // forge:fruits - 通用水果标签
        this.tag(TagKey.create(net.minecraft.core.registries.Registries.ITEM,
                        ResourceLocation.fromNamespaceAndPath("forge", "fruits")))
                .add(ModItems.STRAWBERRY.get());

        // ==================== 番茄标签 ====================
        // forge:crops/tomato - 番茄作物标签
        this.tag(TagKey.create(net.minecraft.core.registries.Registries.ITEM,
                        ResourceLocation.fromNamespaceAndPath("forge", "crops/tomato")))
                .add(ModItems.TOMATO.get());

        // forge:vegetables/tomato - 番茄蔬菜标签
        this.tag(TagKey.create(net.minecraft.core.registries.Registries.ITEM,
                        ResourceLocation.fromNamespaceAndPath("forge", "vegetables/tomato")))
                .add(ModItems.TOMATO.get());

        // forge:vegetables - 通用蔬菜标签
        this.tag(TagKey.create(net.minecraft.core.registries.Registries.ITEM,
                        ResourceLocation.fromNamespaceAndPath("forge", "vegetables")))
                .add(ModItems.TOMATO.get())
                .add(ModItems.ONION.get());

        // ==================== 洋葱标签 ====================
        // forge:crops/onion - 洋葱作物标签
        this.tag(TagKey.create(net.minecraft.core.registries.Registries.ITEM,
                        ResourceLocation.fromNamespaceAndPath("forge", "crops/onion")))
                .add(ModItems.ONION.get());

        // forge:vegetables/onion - 洋葱蔬菜标签
        this.tag(TagKey.create(net.minecraft.core.registries.Registries.ITEM,
                        ResourceLocation.fromNamespaceAndPath("forge", "vegetables/onion")))
                .add(ModItems.ONION.get());

        // ==================== 大米标签 ====================
        // forge:crops/rice - 大米作物标签
        this.tag(TagKey.create(net.minecraft.core.registries.Registries.ITEM,
                        ResourceLocation.fromNamespaceAndPath("forge", "crops/rice")))
                .add(ModItems.RICE.get());

        // forge:grains/rice - 大米谷物标签
        this.tag(TagKey.create(net.minecraft.core.registries.Registries.ITEM,
                        ResourceLocation.fromNamespaceAndPath("forge", "grains/rice")))
                .add(ModItems.RICE.get());

        // forge:grains - 通用谷物标签
        this.tag(TagKey.create(net.minecraft.core.registries.Registries.ITEM,
                        ResourceLocation.fromNamespaceAndPath("forge", "grains")))
                .add(ModItems.RICE.get());

        // ==================== 奶酪标签 ====================
        // forge:cheese - 奶酪标签
        this.tag(TagKey.create(net.minecraft.core.registries.Registries.ITEM,
                        ResourceLocation.fromNamespaceAndPath("forge", "cheese")))
                .add(ModItems.CHEESE.get());

        // forge:dairy - 乳制品标签
        this.tag(TagKey.create(net.minecraft.core.registries.Registries.ITEM,
                        ResourceLocation.fromNamespaceAndPath("forge", "dairy")))
                .add(ModItems.CHEESE.get());

        // ==================== 通用食物标签 ====================
        // forge:foods - 所有可食用物品
        this.tag(TagKey.create(net.minecraft.core.registries.Registries.ITEM,
                        ResourceLocation.fromNamespaceAndPath("forge", "foods")))
                .add(ModItems.STRAWBERRY.get())
                .add(ModItems.TOMATO.get())
                .add(ModItems.ONION.get())
                .add(ModItems.CHEESE.get())
                .add(ModItems.GOLDEN_BREAD.get());
    }
}
