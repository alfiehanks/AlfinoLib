package me.alfie.alfinolib.structure;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
//? if <26.3 {
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
//?}

/**
 * Base class for structure processors. Minecraft asks processors for their type before 26.3 and for their codec from 26.3,
 * so this answers both from {@link #processorCodec()}. Register it with {@link StructureApi#registerProcessor}.
 * <br>StructureProcessor is an interface from 26.3, with the same methods to override.
 */
//? if >=26.3 {
/*public abstract class ModStructureProcessor implements StructureProcessor {
*///?} else {
public abstract class ModStructureProcessor extends StructureProcessor {
//?}

    /**
     * @return the codec this processor was registered with
     */
    protected abstract MapCodec<? extends StructureProcessor> processorCodec();

    //? if >=26.3 {
    /*@Override
    public final MapCodec<? extends StructureProcessor> codec() {
        return processorCodec();
    }
    *///?} else {
    @Override
    protected final StructureProcessorType<?> getType() {
        return StructureApi.type(processorCodec());
    }
    //?}
}
