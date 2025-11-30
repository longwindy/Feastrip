package com.longwindy.feastrip.datagen;

import com.longwindy.feastrip.core.registry.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;
import java.util.Set;

/**
 * 战利品表生成器
 * 自动生成方块的战利品表
 */
public class ModLootTableProvider extends LootTableProvider {

    public ModLootTableProvider(PackOutput pOutput) {
        super(pOutput, Set.of(), List.of(
                new SubProviderEntry(ModBlockLootTables::new, LootContextParamSets.BLOCK)
        ));
    }

    /**
     * 方块战利品表子提供器
     */
    public static class ModBlockLootTables extends BlockLootSubProvider {

        public ModBlockLootTables() {
            super(Set.of(), FeatureFlags.REGISTRY.allFlags());
        }

        @Override
        protected void generate() {
            // TODO: 在这里添加方块的战利品表
            // 示例：方块掉落自身
            // this.dropSelf(ModBlocks.EXAMPLE_BLOCK.get());

            // 示例：需要精准采集
            // this.add(ModBlocks.ORE_BLOCK.get(),
            //         block -> createSilkTouchDispatchTable(block,
            //                 this.applyExplosionDecay(block,
            //                         LootItem.lootTableItem(ModItems.ORE_DROP.get())
            //                                 .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 5.0F)))
            //                                 .apply(ApplyBonusCount.addOreBonusCount(Enchantments.BLOCK_FORTUNE)))));
        }

        @Override
        protected Iterable<Block> getKnownBlocks() {
            return ModBlocks.BLOCKS.getEntries().stream()
                    .map(RegistryObject::get)
                    ::iterator;
        }
    }
}
