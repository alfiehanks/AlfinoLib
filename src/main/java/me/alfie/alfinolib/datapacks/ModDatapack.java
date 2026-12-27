package me.alfie.alfinolib.datapacks;

import com.mojang.serialization.Codec;
import me.alfie.alfinolib.networking.codec.StreamCodec;
//? if >=26.3 {
/*import net.minecraft.core.HolderLookup;
*///?} else {
import net.minecraft.core.RegistryAccess;
//?}
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import org.jetbrains.annotations.NotNull;
//? if >=26.1 {
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.Nullable;
//?} elif 1.21.1 {
/*import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceLocation;
*///?} elif 1.20.1 {
/*import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceLocation;
*///?}

import java.util.Map;

/**
 * Base class for all datapacks.
 *
 * @param <A> Raw data type decoded from JSON using the {@link Codec}
 * @param <B> Final processed data type used by your mod
 */
//? if >=26.1 {
public abstract class ModDatapack<A, B> extends SimpleJsonResourceReloadListener<A> {
//?} else {
/*public abstract class ModDatapack<A, B> extends SimpleJsonResourceReloadListener {
*///?}

    private final DatapackDefinition<B> definition;
    private final Codec<A> codec;
    //? if >=26.3 {
    /*private final HolderLookup.Provider registryAccess;

    public ModDatapack(Codec<A> codec, DatapackDefinition<B> definition, HolderLookup.Provider registryAccess) {
    *///?} else {
    private final RegistryAccess registryAccess;

    public ModDatapack(Codec<A> codec, DatapackDefinition<B> definition, RegistryAccess registryAccess) {
    //?}
        //? if >=26.1 {
        super(codec, FileToIdConverter.json(definition.key().directory()));
        //?} else {
        /*super(new Gson(), definition.key().directory());
        *///?}
        this.definition = definition;
        this.codec = codec;
        this.registryAccess = registryAccess;
    }

    //? if >=1.21.1 {
    public StreamCodec<RegistryFriendlyByteBuf, B> streamCodec() {
    //?} else {
    /*public StreamCodec<FriendlyByteBuf, B> streamCodec() {
    *///?}
        return definition.streamCodec();
    }

    public DatapackKey<B> key() {
        return definition.key();
    }

    public abstract B getData();

    //? if >=26.1 {
    @Override
    protected void apply(@NotNull Map<Identifier, A> identifierAMap, @NotNull ResourceManager resourceManager, @NotNull ProfilerFiller profilerFiller) {
    }

    /**
     * Returns value if non-null, otherwise defaultValue. Mirrors the parseOrDefault signature on older versions.
     */
    public A parseOrDefault(@Nullable A value, A defaultValue) {
        return value != null ? value : defaultValue;
    }
    //?} else {
    /*@Override
    protected void apply(@NotNull Map<ResourceLocation, JsonElement> map, @NotNull ResourceManager resourceManager, @NotNull ProfilerFiller profilerFiller) {}

    /^*
     * Helper method to parse a {@link JsonElement} into the specified codec type {@link A}.
     *
     * @param element the json element
     * @param defaultValue the value to default to if parsing fails
     * @return data of type {@link A}
     ^/
    public A parseOrDefault(JsonElement element, A defaultValue) {
        return codec.parse(RegistryOps.create(JsonOps.INSTANCE, registryAccess), element)
                .resultOrPartial(error -> Datapacks.LOGGER.error("Failed to parse JSON for datapack {}: {}", definition.key(), error))
                .orElse(defaultValue);
    }
    *///?}
}