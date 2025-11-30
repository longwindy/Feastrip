package com.longwindy.feastrip.core.registry;

import com.longwindy.feastrip.Feastrip;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

/**
 * 方块注册类
 * 所有mod方块都在这里注册
 */
public class ModBlocks {
    // 创建DeferredRegister用于注册方块
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, Feastrip.MOD_ID);

    // ==================== 功能方块 ====================
    // TODO: 在这里添加功能方块
    // 例如：
    // public static final RegistryObject<Block> CUSTOM_COOKING_TABLE = registerBlock("custom_cooking_table",
    //         () -> new CustomCookingTableBlock(BlockBehaviour.Properties.copy(Blocks.CRAFTING_TABLE)));

    // ==================== 装饰方块 ====================
    // TODO: 在这里添加装饰方块

    /**
     * 注册方块的辅助方法
     * 同时注册方块和对应的BlockItem
     *
     * @param name 方块注册名
     * @param block 方块供应商
     * @return 注册的方块对象
     */
    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> blocks = BLOCKS.register(name, block);
        registerBlockItem(name, blocks);
        return blocks;
    }

    /**
     * 注册方块物品
     * 使方块可以作为物品存在于物品栏中
     *
     * @param name 物品注册名
     * @param block 对应的方块
     */
    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    /**
     * 注册所有方块到mod事件总线
     * 必须在mod主类的构造函数中调用
     *
     * @param eventBus mod事件总线
     */
    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
