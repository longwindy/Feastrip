package com.longwindy.feastrip.datagen;

import com.longwindy.feastrip.Feastrip;
import com.longwindy.feastrip.core.registry.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

/**
 * 方块状态和模型生成器
 * 自动生成方块的 blockstates 和 models/block 文件
 */
public class ModBlockStateProvider extends BlockStateProvider {

    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Feastrip.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        // TODO: 在这里添加方块的状态和模型
        // 示例：简单方块（六面相同材质）
        // simpleBlockWithItem(ModBlocks.EXAMPLE_BLOCK.get(),
        //         cubeAll(ModBlocks.EXAMPLE_BLOCK.get()));

        // 示例：带方向的方块
        // horizontalBlock(ModBlocks.CUSTOM_COOKING_TABLE.get(),
        //         models().orientable("custom_cooking_table",
        //                 modLoc("block/custom_cooking_table_side"),
        //                 modLoc("block/custom_cooking_table_front"),
        //                 modLoc("block/custom_cooking_table_top")));
    }
}
