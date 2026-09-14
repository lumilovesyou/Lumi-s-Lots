package com.lumi.lots.config;

import cpw.mods.fml.client.config.GuiConfig;
import cpw.mods.fml.client.config.IConfigElement;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.StatCollector;
import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.ConfigElement;

import java.util.ArrayList;
import java.util.List;

import static com.lumi.lots.LumisCore.MOD_ID;

public class ConfigGui extends GuiConfig {
    public ConfigGui(GuiScreen parentScreen) {
        super(
                parentScreen,
                getConfigElements(),
                MOD_ID,
                false,
                false,
                StatCollector.translateToLocal(String.format("ui.%s.config.title", MOD_ID))
        );
    }

    private static List<IConfigElement> getConfigElements() {
        List<IConfigElement> list = new ArrayList<>();

        for (String categoryName : Config.config.getCategoryNames()) {
            ConfigCategory category = Config.config.getCategory(categoryName);

            if (category.isChild()) continue;
            if (category.getChildren().isEmpty() && category.getValues().isEmpty()) continue;

            list.add(new ConfigElement(category));
        }

        return list;
    }
}
