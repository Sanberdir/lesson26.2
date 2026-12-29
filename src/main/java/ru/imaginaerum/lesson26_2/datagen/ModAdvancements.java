package ru.imaginaerum.lesson26_2.datagen;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.predicates.LocationPredicate;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.advancements.triggers.ItemUsedOnLocationTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.advancements.AdvancementProvider;
import net.minecraft.data.advancements.AdvancementSubProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import ru.imaginaerum.lesson26_2.Lesson26_2;
import ru.imaginaerum.lesson26_2.init.blocks.LessonBlocks;
import ru.imaginaerum.lesson26_2.init.items.LessonItems;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

import static net.minecraft.advancements.triggers.ItemUsedOnLocationTrigger.TriggerInstance.placedBlock;

public class ModAdvancements extends AdvancementProvider {
    public ModAdvancements(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, List.of(new Lesson262Advancements()));
    }

    public static class Lesson262Advancements implements AdvancementSubProvider {
        @Override
        public void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> output) {
            var items = registries.lookupOrThrow(Registries.ITEM);

            AdvancementHolder root = Advancement.Builder.advancement()
                    .display(
                            LessonItems.AZURITE,
                            Component.translatable("advancements.lesson26_2.root.title"),
                            Component.translatable("advancements.lesson26_2.root.description"),
                            Identifier.withDefaultNamespace("gui/advancements/backgrounds/adventure"),
                            AdvancementType.TASK,
                            false,
                            false,
                            false
                    )
                    .addCriterion("has_azurite", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, LessonItems.AZURITE.asItem())))
                    .save(output, Identifier.fromNamespaceAndPath(Lesson26_2.MODID, "lesson26_2/root"));

            AdvancementHolder plantSeed = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            LessonItems.RICE_SHOOT,
                            Component.translatable("advancements.lesson26_2.plant_custom.title"),
                            Component.translatable("advancements.lesson26_2.plant_custom.description"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    )
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .addCriterion("berries", placedBlock(LessonBlocks.GOJI_BERRY_BUSH.get()))
                    .addCriterion("rice", placedBlock(LessonBlocks.RICE_CROP.get()))
                    .addCriterion("onion", placedBlock(LessonBlocks.ONION_CROP.get()))
                    .save(output, "lesson26_2/plant_custom");

            AdvancementHolder metalDetector = Advancement.Builder.advancement()
                    .parent(plantSeed)
                    .display(
                            LessonItems.METAL_DETECTOR,
                            Component.translatable("advancements.lesson26_2.metal_detector.title"),
                            Component.translatable("advancements.lesson26_2.metal_detector.description"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    )
                    .addCriterion("metal_detector", ItemUsedOnLocationTrigger.TriggerInstance.itemUsedOnBlock(LocationPredicate.Builder.location().setCanSeeSky(true),
                            ItemPredicate.Builder.item().of(items, LessonItems.METAL_DETECTOR.asItem())))
                    .save(output, Identifier.fromNamespaceAndPath(Lesson26_2.MODID, "lesson26_2/metal_detector"));

        }
    }
}