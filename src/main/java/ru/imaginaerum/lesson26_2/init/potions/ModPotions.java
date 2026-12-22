package ru.imaginaerum.lesson26_2.init.potions;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import ru.imaginaerum.lesson26_2.Lesson26_2;
import ru.imaginaerum.lesson26_2.init.effects.ModEffects;

public class ModPotions {
    public static final DeferredRegister<Potion> POTIONS =
            DeferredRegister.create(BuiltInRegistries.POTION, Lesson26_2.MODID);

    public static final Holder<Potion> STINKY_POTION = POTIONS.register("stinky_potion",
            () -> new Potion("stinky_potion", new MobEffectInstance(ModEffects.STINKY_EFFECT, 1200, 0)));

   public static void register(IEventBus eventBus) {
        POTIONS.register(eventBus);
    }
}