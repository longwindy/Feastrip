package com.longwindy.feastrip.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import org.jetbrains.annotations.Nullable;

/**
 * 燃料物品类
 * 用于创建可以在熔炉中作为燃料使用的物品
 *
 * 燃烧时间参考：
 * - 木棍: 100 ticks (5秒)
 * - 木板: 300 ticks (15秒)
 * - 煤炭: 1600 ticks (80秒)
 * - 煤炭块: 16000 ticks (800秒)
 * - 岩浆桶: 20000 ticks (1000秒)
 */
public class FuelItem extends Item {
    private final int burnTime;

    /**
     * 创建一个燃料物品
     *
     * @param properties 物品属性
     * @param burnTime 燃烧时间（单位：ticks，20 ticks = 1秒）
     */
    public FuelItem(Properties properties, int burnTime) {
        super(properties);
        this.burnTime = burnTime;
    }

    /**
     * 获取物品的燃烧时间
     *
     * @param itemStack 物品堆
     * @param recipeType 配方类型（通常为熔炉配方）
     * @return 燃烧时间（ticks），返回0表示不能作为燃料
     */
    @Override
    public int getBurnTime(ItemStack itemStack, @Nullable RecipeType<?> recipeType) {
        return this.burnTime;
    }
}
