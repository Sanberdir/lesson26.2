package ru.imaginaerum.lesson26_2.datagen;

import net.minecraft.core.Holder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Util;
import net.minecraft.world.item.JukeboxSong;
import ru.imaginaerum.lesson26_2.init.sounds.LessonSounds;

public class ModJukeboxSongs {
    public static void bootstrap(BootstrapContext<JukeboxSong> context) {
        register(context, LessonSounds.BAR_BRAWL_KEY, ((Holder.Reference<SoundEvent>) LessonSounds.BAR_BRAWL.getDelegate()), 162, 15);

    }

    private static void register(BootstrapContext<JukeboxSong> context, ResourceKey<JukeboxSong> key,
                                 Holder.Reference<SoundEvent> soundEvent, int lengthInSeconds, int comparatorOutput) {
        context.register(key, new JukeboxSong(soundEvent,
                Component.translatable(Util.makeDescriptionId("jukebox_song", key.identifier())), lengthInSeconds, comparatorOutput));
    }
}