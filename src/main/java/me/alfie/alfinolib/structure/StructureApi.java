package me.alfie.alfinolib.structure;

import com.mojang.serialization.MapCodec;
import me.alfie.alfinolib.registry.ModRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
//? if <26.3 {
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
//?}

/**
 * Structure helpers that differ between versions.
 */
public final class StructureApi {

    //? if <26.3 {
    private static final Map<MapCodec<?>, Supplier<? extends StructureProcessorType<?>>> TYPES = new HashMap<>();
    //?}

    /**
     * Registers a structure processor. Its class should extend {@link ModStructureProcessor}.
     * <br>Before 26.3 this registers a StructureProcessorType for the codec, and from 26.3 the codec itself.
     */
    public static <T extends StructureProcessor> void registerProcessor(ModRegistry registry, String name, MapCodec<T> codec) {
        //? if >=26.3 {
        /*registry.register(Registries.STRUCTURE_PROCESSOR, name, () -> codec);
        *///?} elif >=1.21.1 {
        /*TYPES.put(codec, registry.register(Registries.STRUCTURE_PROCESSOR, name, () -> (StructureProcessorType<T>) () -> codec));
        *///?} else {
        TYPES.put(codec, registry.register(Registries.STRUCTURE_PROCESSOR, name, () -> (StructureProcessorType<T>) codec::codec));
        //?}
    }

    //? if <26.3 {
    /** The type registered for a processor's codec, used by {@link ModStructureProcessor}. */
    static StructureProcessorType<?> type(MapCodec<?> codec) {
        Supplier<? extends StructureProcessorType<?>> type = TYPES.get(codec);
        if (type == null) throw new IllegalStateException("Structure processor codec " + codec + " was used before it was registered");
        return type.get();
    }
    //?}
}
