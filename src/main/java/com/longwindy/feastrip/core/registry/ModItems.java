package com.longwindy.feastrip.core.registry;

import com.longwindy.feastrip.Feastrip;
import com.longwindy.feastrip.item.FuelItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * 物品注册类
 * 所有mod物品都在这里注册
 */
public class ModItems {
    // 创建DeferredRegister用于注册物品
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Feastrip.MOD_ID);

    // ==================== 食物类物品 ====================

    /**
     * 金面包
     * 一种由黄金和面包制作的特殊食物
     * 效果：生命恢复II（10秒）+ 伤害吸收I（1分钟）
     */
    public static final RegistryObject<Item> GOLDEN_BREAD =
        ITEMS.register("golden_bread",
                () -> new Item(new Item.Properties()
                    .food(new FoodProperties.Builder()
                            .nutrition(6)           // 饱食度
                            .saturationMod(1.2f)    // 饱和度
                            // 生命恢复II效果，持续10秒（200 ticks）
                            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 200, 1), 1.0F)
                            // 伤害吸收I效果，持续1分钟（1200 ticks）
                            .effect(() -> new MobEffectInstance(MobEffects.ABSORPTION, 1200, 0), 1.0F)
                            .alwaysEat()            // 即使饱食度满也可以食用
                            .build())));

    // ==================== 食材类物品 ====================

    /**
     * 草莓
     * 一种新鲜的水果食材，可以直接食用
     * 提供少量饱食度恢复
     */
    public static final RegistryObject<Item> STRAWBERRY =
        ITEMS.register("strawberry",
                () -> new Item(new Item.Properties()
                    .food(new FoodProperties.Builder()
                            .nutrition(2)
                            .saturationMod(0.3f)
                            .fast()
                            .build())));

    /**
     * 番茄
     * 一种多用途的蔬菜食材，可以直接食用或用于烹饪
     * 是东西方菜系的核心食材
     */
    public static final RegistryObject<Item> TOMATO =
        ITEMS.register("tomato",
                () -> new Item(new Item.Properties()
                    .food(new FoodProperties.Builder()
                            .nutrition(3)
                            .saturationMod(0.2f)
                            .build())));

    /**
     * 洋葱
     * 基础烹饪食材，几乎所有炒菜的基础
     * 可以直接食用（虽然有点辣）
     */
    public static final RegistryObject<Item> ONION =
        ITEMS.register("onion",
                () -> new Item(new Item.Properties()
                    .food(new FoodProperties.Builder()
                            .nutrition(2)
                            .saturationMod(0.3f)
                            .build())));

    /**
     * 大米
     * 亚洲菜系的主食基础，需要烹饪后食用
     * 可以制作米饭、炒饭、寿司等
     */
    public static final RegistryObject<Item> RICE =
        ITEMS.register("rice",
                () -> new Item(new Item.Properties()));

    /**
     * 奶酪
     * 由牛奶制作的乳制品，可以直接食用
     * 西餐的重要食材，用于披萨、汉堡等
     */
    public static final RegistryObject<Item> CHEESE =
        ITEMS.register("cheese",
                () -> new Item(new Item.Properties()
                    .food(new FoodProperties.Builder()
                            .nutrition(3)
                            .saturationMod(0.5f)
                            .build())));

    // ==================== 调料类物品 ====================
    // TODO: 在这里添加调料物品
    // 例如：
    // public static final RegistryObject<Item> SALT = ITEMS.register("salt",
    //         () -> new Item(new Item.Properties()));

    // ==================== 工具类物品 ====================
    // TODO: 在这里添加工具物品
    // 例如：
    // public static final RegistryObject<Item> COOKING_KNIFE = ITEMS.register("cooking_knife",
    //         () -> new Item(new Item.Properties().durability(250)));

    // ==================== 燃料类物品 ====================

    /**
     * 蜡
     * 可以作为燃料使用，燃烧时间为煤炭的一半
     * 燃烧时间：800 ticks (40秒)
     */
    public static final RegistryObject<Item> WAX =
        ITEMS.register("wax",
                () -> new FuelItem(new Item.Properties(), 800));

    // ==================== 其他物品 ====================
    // TODO: 在这里添加其他类型的物品

    /**
     * 注册所有物品到mod事件总线
     * 必须在mod主类的构造函数中调用
     *
     * @param eventBus mod事件总线
     */
    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
