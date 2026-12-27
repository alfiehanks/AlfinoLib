package me.alfie.alfinolib.datapacks;

import me.alfie.alfinolib.datapacks.server.ServerDatapackRegistry;
import net.minecraft.core.HolderLookup;
//? if >=26.1 {
/*import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AddServerReloadListenersEvent;
*///?} elif 1.21.1 {
/*import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AddReloadListenerEvent;
*///?} elif 1.20.1 {
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.AddReloadListenerEvent;
//?}

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * The common DatapackRegistry stored on client and server. Simply stores a DatapackKey and its definition.
 * The definition contains a reference to the DatapackKey and its StreamCodec, used for decoding data on the client.
 * Does not store actual data or datapacks, see ServerDatapackRegistry.
 */
public class DatapackRegistry {

    private static final Map<DatapackKey<?>, DatapackDefinition<?>> DEFINITIONS = new HashMap<>();

    /**
     * Registers a datapack. Call this when your mod loads.
     * @param definition the datapack's key and how its data is sent to the client
     * @param factory creates the datapack on every reload, from the server's registries
     */
    public static <A, B, D extends ModDatapack<A, B>> void register(DatapackDefinition<B> definition, Function<HolderLookup.Provider, D> factory) {
        DatapackDefinition<?> existing = DEFINITIONS.put(definition.key(), definition);

        if(existing != null) {
            throw new IllegalStateException(
                    "Duplicate datapack definition registered for " + definition.key()
            );
        }

        //? if >=26.3 {
        /*NeoForge.EVENT_BUS.addListener((AddServerReloadListenersEvent event) -> {
            D datapack = factory.apply(event.getServerResources().getRegistryLookup());
            ServerDatapackRegistry.register(datapack);
            event.addListener(datapack.key().id().mc(), datapack);
        });
        *///?} elif >=26.1 {
        /*NeoForge.EVENT_BUS.addListener((AddServerReloadListenersEvent event) -> {
            D datapack = factory.apply(event.getRegistryAccess());
            ServerDatapackRegistry.register(datapack);
            event.addListener(datapack.key().id().mc(), datapack);
        });
        *///?} elif 1.21.1 {
        /*NeoForge.EVENT_BUS.addListener((AddReloadListenerEvent event) -> {
            D datapack = factory.apply(event.getRegistryAccess());
            ServerDatapackRegistry.register(datapack);
            event.addListener(datapack);
        });
        *///?} elif 1.20.1 {
        MinecraftForge.EVENT_BUS.addListener((AddReloadListenerEvent event) -> {
            D datapack = factory.apply(event.getRegistryAccess());
            ServerDatapackRegistry.register(datapack);
            event.addListener(datapack);
        });
        //?}
    }

    public static void clear() {
        DEFINITIONS.clear();
    }

    @SuppressWarnings("unchecked")
    public static <T> DatapackDefinition<T> get(DatapackKey<T> key) {
        return (DatapackDefinition<T>) DEFINITIONS.get(key);
    }
}
