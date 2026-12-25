package ru.imaginaerum.lesson26_2.datagen;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageEffects;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.level.Level;
import ru.imaginaerum.lesson26_2.Lesson26_2;

public class ModDamageTypes {
    public static final ResourceKey<DamageType> STINKY = ResourceKey.create(Registries.DAMAGE_TYPE,
            Identifier.fromNamespaceAndPath(Lesson26_2.MODID, "stinky"));

    public static void bootstrap(BootstrapContext<DamageType> context) {
        context.register(STINKY, new DamageType("stinky", 0.1f, DamageEffects.HURT));
    }

    public static DamageSource create(Level level, ResourceKey<DamageType> key) {
        return new DamageSource(level.registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(key));
    }
}