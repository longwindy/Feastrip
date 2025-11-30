package com.longwindy.feastrip.datagen;

import com.longwindy.feastrip.Feastrip;
import com.longwindy.feastrip.core.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

/**
 * 本地化生成器
 * 自动生成语言文件
 */
public class ModLanguageProvider extends LanguageProvider {
    private final String locale;

    public ModLanguageProvider(PackOutput output, String locale) {
        super(output, Feastrip.MOD_ID, locale);
        this.locale = locale;
    }

    @Override
    protected void addTranslations() {
        if (locale.equals("en_us")) {
            addEnglishTranslations();
        } else if (locale.equals("zh_cn")) {
            addChineseTranslations();
        }
    }

    /**
     * 英文翻译
     */
    private void addEnglishTranslations() {
        // 创造模式标签页
        add("itemGroup.feastrip_tab", "Feastrip");

        // 物品
        add(ModItems.GOLDEN_BREAD.get(), "Golden Bread");
        add(ModItems.STRAWBERRY.get(), "Strawberry");
        add(ModItems.TOMATO.get(), "Tomato");
        add(ModItems.ONION.get(), "Onion");
        add(ModItems.RICE.get(), "Rice");
        add(ModItems.CHEESE.get(), "Cheese");
        add(ModItems.WAX.get(), "Wax");

        // TODO: 在这里添加更多翻译
    }

    /**
     * 中文翻译
     */
    private void addChineseTranslations() {
        // 创造模式标签页
        add("itemGroup.feastrip_tab", "食光之旅");

        // 物品
        add(ModItems.GOLDEN_BREAD.get(), "金面包");
        add(ModItems.STRAWBERRY.get(), "草莓");
        add(ModItems.TOMATO.get(), "番茄");
        add(ModItems.ONION.get(), "洋葱");
        add(ModItems.RICE.get(), "大米");
        add(ModItems.CHEESE.get(), "奶酪");
        add(ModItems.WAX.get(), "蜡");

        // TODO: 在这里添加更多翻译
    }
}
