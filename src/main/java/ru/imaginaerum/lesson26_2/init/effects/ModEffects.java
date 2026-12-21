package ru.imaginaerum.lesson26_2.init.effects;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.neoforge.registries.DeferredRegister;
import ru.imaginaerum.lesson26_2.Lesson26_2;

public class ModEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, Lesson26_2.MODID);

    public static final Holder<MobEffect> STINKY_EFFECT = MOB_EFFECTS.register("stinky",
            () -> new StinkyEffect(MobEffectCategory.HARMFUL, 0xd95218));
}