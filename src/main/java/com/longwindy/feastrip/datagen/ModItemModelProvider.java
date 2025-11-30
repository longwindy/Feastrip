package com.longwindy.feastrip.datagen;

import com.longwindy.feastrip.Feastrip;
import com.longwindy.feastrip.core.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

/**
 * 物品模型生成器
 * 自动生成物品的 models/item 文件
 */
public class ModItemModelProvider extends ItemModelProvider {

    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Feastrip.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        // 食物类物品
        simpleItem(ModItems.GOLDEN_BREAD);

        // 食材类物品
        simpleItem(ModItems.STRAWBERRY);
        simpleItem(ModItems.TOMATO);
        simpleItem(ModItems.ONION);
        simpleItem(ModItems.RICE);
        simpleItem(ModItems.CHEESE);

        // 燃料类物品
        simpleItem(ModItems.WAX);

        // TODO: 在这里添加更多物品模型
        // 示例：手持工具
        // handheldItem(ModItems.COOKING_KNIFE);
    }

    /**
     * 创建简单的 2D 物品模型
     */
    private ItemModelBuilder simpleItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("minecraft:item/generated"))
                .texture("layer0",
                        ResourceLocation.parse(Feastrip.MOD_ID + ":item/" + item.getId().getPath()));
    }

    /**
     * 创建手持工具模型
     */
    private ItemModelBuilder handheldItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("minecraft:item/handheld"))
                .texture("layer0",
                        ResourceLocation.parse(Feastrip.MOD_ID + ":item/" + item.getId().getPath()));
    }
}
