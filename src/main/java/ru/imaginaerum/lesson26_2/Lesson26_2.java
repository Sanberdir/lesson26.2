package ru.imaginaerum.lesson26_2;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import ru.imaginaerum.lesson26_2.data.ModDataComponents;
import ru.imaginaerum.lesson26_2.init.blocks.LessonBlocks;
import ru.imaginaerum.lesson26_2.init.creative_tabs.LessonTabs;
import ru.imaginaerum.lesson26_2.init.effects.ModEffects;
import ru.imaginaerum.lesson26_2.init.items.LessonItems;
import ru.imaginaerum.lesson26_2.init.potions.ModPotions;
import ru.imaginaerum.lesson26_2.init.sounds.LessonSounds;
import ru.imaginaerum.lesson26_2.init.stats.ModStats;

@Mod(Lesson26_2.MODID)
public class Lesson26_2 {
    public static final String MODID = "lesson26_2";

    public Lesson26_2(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        LessonItems.LESSON_ITEMS.register(modEventBus);
        LessonBlocks.LESSON_BLOCKS.register(modEventBus);
        LessonTabs.CREATIVE_LESSON_TABS.register(modEventBus);
        ModStats.CUSTOM_STATS.register(modEventBus);
        LessonSounds.SOUND_EVENTS.register(modEventBus);
        ModEffects.MOB_EFFECTS.register(modEventBus);
        ModPotions.POTIONS.register(modEventBus);
        NeoForge.EVENT_BUS.register(this);
        ModDataComponents.DATA_COMPONENT_TYPES.register(modEventBus);
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }
}
