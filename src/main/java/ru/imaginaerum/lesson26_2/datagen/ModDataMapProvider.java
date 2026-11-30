package ru.imaginaerum.lesson26_2.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.Compostable;
import net.neoforged.neoforge.registries.datamaps.builtin.FurnaceFuel;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;
import ru.imaginaerum.lesson26_2.init.items.LessonItems;

import java.util.concurrent.CompletableFuture;

public class ModDataMapProvider extends DataMapProvider {
    public ModDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        builder(NeoForgeDataMaps.FURNACE_FUELS)
                .add(LessonItems.END_FIRE_STARTER.getId(), new FurnaceFuel(4800), false);

        builder(NeoForgeDataMaps.COMPOSTABLES)
                .add(LessonItems.ONION_SEEDS.getId(), new Compostable(0.3f), false)
                .add(LessonItems.ONION.getId(), new Compostable(0.5f), false);
    }
}