package com.longwindy.feastrip.datagen;

import com.longwindy.feastrip.Feastrip;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

/**
 * 方块标签生成器
 * 自动生成方块标签文件
 */
public class ModBlockTagsProvider extends BlockTagsProvider {

    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                                @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, Feastrip.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        // TODO: 在这里添加方块标签
        // 示例：添加到可用镐挖掘标签
        // this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
        //         .add(ModBlocks.EXAMPLE_BLOCK.get());

        // 示例：添加到需要石镐等级标签
        // this.tag(BlockTags.NEEDS_STONE_TOOL)
        //         .add(ModBlocks.EXAMPLE_BLOCK.get());

        // 示例：添加到可用斧挖掘标签
        // this.tag(BlockTags.MINEABLE_WITH_AXE)
        //         .add(ModBlocks.CUSTOM_COOKING_TABLE.get());

        // 示例：添加到需要铁镐等级标签
        // this.tag(BlockTags.NEEDS_IRON_TOOL)
        //         .add(ModBlocks.HARD_BLOCK.get());
    }
}
