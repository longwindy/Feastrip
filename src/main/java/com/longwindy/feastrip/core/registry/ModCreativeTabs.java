package com.longwindy.feastrip.core.registry;

import com.longwindy.feastrip.Feastrip;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/**
 * 创造模式标签页注册类
 * 定义mod的创造模式物品栏标签页
 */
public class ModCreativeTabs {
    // 创建DeferredRegister用于注册创造模式标签页
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Feastrip.MOD_ID);

    /**
     * Feastrip主标签页
     * 包含所有mod物品和方块
     */
    public static final RegistryObject<CreativeModeTab> FEASTRIP_TAB = CREATIVE_MODE_TABS.register("feastrip_tab",
            () -> CreativeModeTab.builder()
                    // 设置标签页图标（使用金面包作为图标）
                    .icon(() -> new ItemStack(ModItems.GOLDEN_BREAD.get()))
                    // 设置标签页标题
                    .title(Component.translatable("itemGroup.feastrip_tab"))
                    // 设置标签页内容
                    .displayItems((parameters, output) -> {
                        // ==================== 添加物品到标签页 ====================

                        // 食物类
                        output.accept(ModItems.GOLDEN_BREAD.get());

                        // 食材类
                        output.accept(ModItems.STRAWBERRY.get());
                        output.accept(ModItems.TOMATO.get());
                        output.accept(ModItems.ONION.get());
                        output.accept(ModItems.RICE.get());
                        output.accept(ModItems.CHEESE.get());

                        // 燃料类
                        output.accept(ModItems.WAX.get());

                        // TODO: 在这里添加更多物品
                        // 调料类
                        // output.accept(ModItems.SALT.get());
                        // output.accept(ModItems.SOY_SAUCE.get());

                        // 工具类
                        // output.accept(ModItems.COOKING_KNIFE.get());

                        // 功能方块
                        // output.accept(ModBlocks.CUSTOM_COOKING_TABLE.get());
                    })
                    .build());

    /**
     * 注册所有创造模式标签页到mod事件总线
     * 必须在mod主类的构造函数中调用
     *
     * @param eventBus mod事件总线
     */
    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
