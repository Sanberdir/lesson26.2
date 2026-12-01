package ru.imaginaerum.lesson26_2.datagen;

import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import ru.imaginaerum.lesson26_2.init.blocks.LessonBlocks;
import ru.imaginaerum.lesson26_2.init.blocks.custom.OnionCropBlock;
import ru.imaginaerum.lesson26_2.init.blocks.custom.RiceCropBlock;
import ru.imaginaerum.lesson26_2.init.items.LessonItems;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    public ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        var enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        dropSelf(LessonBlocks.AZURITE_BLOCK.get());
        dropSelf(LessonBlocks.RAW_AZURITE_BLOCK.get());

        add(LessonBlocks.AZURITE_ORE.get(),
                createOreDrop(LessonBlocks.AZURITE_ORE.get(), LessonItems.RAW_AZURITE.get()));
        add(LessonBlocks.AZURITE_DEEPSLATE_ORE.get(),
                createOreDrop(LessonBlocks.AZURITE_DEEPSLATE_ORE.get(), LessonItems.RAW_AZURITE.get()));

        add(LessonBlocks.AZURITE_NETHER_ORE.get(),
                createMultipleOreDrops(LessonBlocks.AZURITE_NETHER_ORE.get(), LessonItems.RAW_AZURITE.get(), 4, 7));
        add(LessonBlocks.AZURITE_END_ORE.get(),
                createMultipleOreDrops(LessonBlocks.AZURITE_END_ORE.get(), LessonItems.RAW_AZURITE.get(), 5, 9));

        dropSelf(LessonBlocks.MAGIC_BLOCK.get());
        dropSelf(LessonBlocks.AZURITE_STAIRS.get());
        add(LessonBlocks.AZURITE_SLAB.get(), this::createSlabItemTable);

        dropSelf(LessonBlocks.AZURITE_PRESSURE_PLATE.get());
        dropSelf(LessonBlocks.AZURITE_BUTTON.get());
        dropSelf(LessonBlocks.AZURITE_FENCE.get());
        dropSelf(LessonBlocks.AZURITE_FENCE_GATE.get());
        dropSelf(LessonBlocks.AZURITE_WALL.get());

        dropSelf(LessonBlocks.AZURITE_LAMP.get());
        dropSelf(LessonBlocks.PEDESTAL_BLOCK.get());

        dropSelf(LessonBlocks.AZURITE_TRAPDOOR.get());

        add(LessonBlocks.AZURITE_DOOR.get(), this::createDoorTable);

        add(LessonBlocks.ONION_CROP.get(), createCropDrops(LessonBlocks.ONION_CROP.get(),
                LessonItems.ONION.get(), LessonItems.ONION_SEEDS.get(), LootItemBlockStatePropertyCondition.hasBlockStateProperties(LessonBlocks.ONION_CROP.get())
                        .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(OnionCropBlock.AGE, 3))));

        this.add(LessonBlocks.GOJI_BERRY_BUSH.get(), block -> this.applyExplosionDecay(block, LootTable.lootTable().withPool(
                LootPool.lootPool().when(
                                LootItemBlockStatePropertyCondition.hasBlockStateProperties(LessonBlocks.GOJI_BERRY_BUSH.get())
                                        .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(SweetBerryBushBlock.AGE, 3)))
                        .add(LootItem.lootTableItem(LessonItems.GOJI_BERRIES))
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 3.0F)))
                        .apply(ApplyBonusCount.addUniformBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))
        ).withPool(LootPool.lootPool().when(
                                LootItemBlockStatePropertyCondition.hasBlockStateProperties(LessonBlocks.GOJI_BERRY_BUSH.get())
                                        .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(SweetBerryBushBlock.AGE, 2))
                        ).add(LootItem.lootTableItem(LessonItems.GOJI_BERRIES))
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))
                        .apply(ApplyBonusCount.addUniformBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))
        )));
        add(LessonBlocks.RICE_CROP.get(), createCropDrops(LessonBlocks.RICE_CROP.get(),
                LessonItems.RICE_SHOOT.get(), LessonItems.RICE_SHOOT.get(), LootItemBlockStatePropertyCondition.hasBlockStateProperties(LessonBlocks.RICE_CROP.get())
                        .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(RiceCropBlock.AGE, 7))));
    }

    protected LootTable.Builder createMultipleOreDrops(Block block, Item item, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(block, this.applyExplosionDecay(block,
                LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                        .apply(ApplyBonusCount.addOreBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return LessonBlocks.LESSON_BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}