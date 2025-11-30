package com.longwindy.feastrip.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/**
 * 显示手持物品标签的命令
 * 使用方法：/showtags
 */
public class ShowItemTagsCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal("showtags")
                        .executes(ShowItemTagsCommand::execute)
        );
    }

    private static int execute(CommandContext<CommandSourceStack> context) {
        CommandSourceStack source = context.getSource();

        // 获取执行命令的玩家
        if (source.getEntity() instanceof Player player) {
            // 获取玩家主手物品
            ItemStack heldItem = player.getMainHandItem();

            if (heldItem.isEmpty()) {
                player.sendSystemMessage(Component.literal("§c你没有手持任何物品！"));
                return 0;
            }

            // 显示物品信息
            player.sendSystemMessage(Component.literal("§6========== 物品标签信息 =========="));
            player.sendSystemMessage(Component.literal("§e物品: §f" + heldItem.getHoverName().getString()));

            // 获取物品的注册名
            String registryName = net.minecraftforge.registries.ForgeRegistries.ITEMS.getKey(heldItem.getItem()).toString();
            player.sendSystemMessage(Component.literal("§e注册名: §f" + registryName));

            player.sendSystemMessage(Component.literal(""));
            player.sendSystemMessage(Component.literal("§e标签列表:"));

            // 获取并显示所有标签
            var tags = heldItem.getTags().toList();

            if (tags.isEmpty()) {
                player.sendSystemMessage(Component.literal("§7  (该物品没有任何标签)"));
            } else {
                for (var tag : tags) {
                    String tagString = tag.location().toString();
                    player.sendSystemMessage(Component.literal("§a  • §f" + tagString));
                }
            }

            player.sendSystemMessage(Component.literal("§6=============================="));
            return 1;
        }

        return 0;
    }
}
