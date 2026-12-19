package ru.imaginaerum.lesson26_2.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.common.data.SoundDefinitionsProvider;
import ru.imaginaerum.lesson26_2.Lesson26_2;
import ru.imaginaerum.lesson26_2.init.sounds.LessonSounds;

public class LessonSoundsProvider extends SoundDefinitionsProvider {
    public LessonSoundsProvider(PackOutput output) {
        super(output, Lesson26_2.MODID);
    }

    @Override
    public void registerSounds() {
        add(LessonSounds.VALUABLES_FOUND.get(), definition().subtitle("sounds.lesson26_2.valuables_found")
                .with(sound(Identifier.fromNamespaceAndPath(Lesson26_2.MODID, "valuables_found"))));
        add(LessonSounds.VALUABLES_NOT_FOUND.get(), definition().subtitle("sounds.lesson26_2.valuables_not_found")
                .with(sound(Identifier.fromNamespaceAndPath(Lesson26_2.MODID, "valuables_not_found"))));

        add(LessonSounds.BAR_BRAWL.get(), definition().subtitle("sounds.lesson26_2.bar_brawl")
                .with(sound(Identifier.fromNamespaceAndPath(Lesson26_2.MODID, "bar_brawl")).stream()));
    }
}