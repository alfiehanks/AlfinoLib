package me.alfie.alfinolib.datapacks;

import com.mojang.serialization.Codec;
import me.alfie.alfinolib.networking.codec.StreamCodec;
import me.alfie.alfinolib.util.ResourceId;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
//? if >=26.1 {
/*import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
*///?} else {
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceLocation;
//?}

import java.util.HashMap;
import java.util.Map;

/**
 * Base class for all datapacks. Implement {@link #load(Map)} to receive the datapack's files on every reload,
 * and {@link #getData()} to return the finished data.
 *
 * @param <A> Raw data type decoded from JSON using the {@link Codec}
 * @param <B> Final processed data type used by your mod
 */
//? if >=26.1 {
/*public abstract class ModDatapack<A, B> extends SimpleJsonResourceReloadListener<A> {
*///?} else {
public abstract class ModDatapack<A, B> extends SimpleJsonResourceReloadListener {
//?}

    private final DatapackDefinition<B> definition;
    private final Codec<A> codec;
    private final HolderLookup.Provider registries;

    public ModDatapack(Codec<A> codec, DatapackDefinition<B> definition, HolderLookup.Provider registries) {
        //? if >=26.1 {
        /*super(codec, FileToIdConverter.json(definition.key().directory()));
        *///?} else {
        super(new Gson(), definition.key().directory());
        //?}
        this.definition = definition;
        this.codec = codec;
        this.registries = registries;
    }

    public StreamCodec<FriendlyByteBuf, B> streamCodec() {
        return definition.streamCodec();
    }

    public DatapackKey<B> key() {
        return definition.key();
    }

    public abstract B getData();

    /**
     * Called on every reload with each file in {@code data/<namespace>/<directory>}, decoded with the codec.
     * Files that can't be decoded are logged and left out.
     * @param files each file's id (its namespace and path inside the directory, without .json) to its decoded contents
     */
    protected abstract void load(Map<ResourceId, A> files);

    //? if >=26.1 {
    /*@Override
    protected final void apply(@NotNull Map<Identifier, A> decoded, @NotNull ResourceManager resourceManager, @NotNull ProfilerFiller profilerFiller) {
        Map<ResourceId, A> files = new HashMap<>();
        decoded.forEach((id, file) -> files.put(new ResourceId(id.getNamespace(), id.getPath()), file));
        load(files);
    }
    *///?} else {
    @Override
    protected final void apply(@NotNull Map<ResourceLocation, JsonElement> json, @NotNull ResourceManager resourceManager, @NotNull ProfilerFiller profilerFiller) {
        Map<ResourceId, A> files = new HashMap<>();
        json.forEach((id, element) -> codec.parse(RegistryOps.create(JsonOps.INSTANCE, registries), element)
                .resultOrPartial(error -> Datapacks.LOGGER.error("Failed to parse {} for datapack {}: {}", id, definition.key(), error))
                .ifPresent(file -> files.put(new ResourceId(id.getNamespace(), id.getPath()), file)));
        load(files);
    }
    //?}

    /**
     * Returns value if non-null, otherwise defaultValue.
     */
    public A parseOrDefault(@Nullable A value, A defaultValue) {
        return value != null ? value : defaultValue;
    }
}
