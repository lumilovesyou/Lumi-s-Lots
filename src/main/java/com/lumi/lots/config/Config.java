package com.lumi.lots.config;

import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.Property;

import java.util.Arrays;
import java.util.List;

import static com.lumi.lots.LumisCore.MOD_ID;

public class Config {
    public static Configuration config;

    ////Categories
    public static final String CATEGORY_GENERAL = "general";
    public static final String CATEGORY_MOD_SUPPORT = "mod support";
    public static final String CATEGORY_EXPERIMENTAL = "experimental/broken";
    ////

    //General
    public static boolean doSpongeBackport;
    public static boolean invMovement;
    public static boolean musicCooldown;
    public static boolean metaKeyPasting;

    //Mod Support
    public static int etFuturumDeepslateYLevel;

    //Experimental/Broken
    public static boolean displayTrackName;
    public static boolean displayFirstPersonModel;


    private static final List<String> REQUIRES_GAME_RESTART = Arrays.asList(
            "doSpongeBackport",
            "invMovement",
            "musicCooldown"
    );

    public static void init(FMLPreInitializationEvent event) {
        config = new Configuration(event.getSuggestedConfigurationFile());
        loadConfig();
    }

    public static void loadConfig() {
        try {
            config.load();

            //Categories
            config.getCategory(CATEGORY_GENERAL)
                    .setComment("Ungrouped options that pertain only to this mod");
            config.getCategory(CATEGORY_MOD_SUPPORT)
                    .setComment("Options that pertain to other mods");
            config.getCategory(CATEGORY_EXPERIMENTAL)
                    .setComment("Options that are unfinished/broken");

            //General
            doSpongeBackport = config.getBoolean(
                    "doSpongeBackport",
                    CATEGORY_GENERAL,
                    true,
                    "Backports the functionality of sponge along with the ability to fish it"
            );
            invMovement = config.getBoolean(
                    "invMovement",
                    CATEGORY_GENERAL,
                    true,
                    "Enables the movement keys in inventories"
            );
            musicCooldown = config.getBoolean(
                    "musicCooldown",
                    CATEGORY_GENERAL,
                    true,
                    "Removes the cooldown after tracks when set to false"
            );
            metaKeyPasting = config.getBoolean(
                    "metaKeyPasting",
                    CATEGORY_GENERAL,
                    true,
                    "Allows pasting with the Meta key (generally for MacOS players)"
            );

            //Mod Support
            etFuturumDeepslateYLevel = config.getInt(
                    "etFuturumDeepslateYLevel",
                    CATEGORY_MOD_SUPPORT,
                    22,
                    -9999,
                    9999,
                    "The level at which a cobblestone generator will produce deepslate with Et Futurum installed"
            );

            //Experimental
            displayTrackName = config.getBoolean(
                "displayTrackName",
                CATEGORY_EXPERIMENTAL,
                false,
                "Shows the name of tracks in your action bar"
            );
            displayFirstPersonModel = config.getBoolean(
                    "displayFirstPersonModel",
                    CATEGORY_EXPERIMENTAL,
                    false,
                    "Shows your body in first person"
            );


            for (String categoryName : config.getCategoryNames()) {
                String translation = categoryName.toLowerCase().replace(" ", "_").replace("/", "_");
                config.getCategory(categoryName).setLanguageKey(String.format("ui.%s.config.%s.name", MOD_ID, translation));

                for (Property property : config.getCategory(categoryName).getValues().values()) {
                    property.setLanguageKey(String.format("ui.%s.config.%s.%s.name", MOD_ID, translation, property.getName()));

                    if (REQUIRES_GAME_RESTART.contains(property.getName())) {
                        property.setRequiresMcRestart(true);
                    };
                }
            }
        } finally {
            if (config.hasChanged()) {
                config.save();
            }
        }
    }
}
