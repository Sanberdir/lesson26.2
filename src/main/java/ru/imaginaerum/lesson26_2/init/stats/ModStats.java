package ru.imaginaerum.lesson26_2.init.stats;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import ru.imaginaerum.lesson26_2.Lesson26_2;

import java.util.function.Supplier;

public class ModStats {

    public static final DeferredRegister<Identifier> CUSTOM_STATS =
            DeferredRegister.create(BuiltInRegistries.CUSTOM_STAT, Lesson26_2.MODID);

    public static final Supplier<Identifier> VALUABLES_FOUND = makeCustomStat("valuables_found");


    private static Supplier<Identifier> makeCustomStat(String key) {
        Identifier statIdentifier = Identifier.fromNamespaceAndPath(Lesson26_2.MODID, key);
        return CUSTOM_STATS.register(key, () -> statIdentifier);
    }

}
