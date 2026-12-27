package me.alfie.alfinolib.datapacks;

import me.alfie.alfinolib.datapacks.server.ServerDatapackRegistry;
//? if >=26.3 {
/*import net.minecraft.core.HolderLookup;
*///?} else {
import net.minecraft.core.RegistryAccess;
//?}


//? if >= 26.1 {
    import net.neoforged.neoforge.event.AddServerReloadListenersEvent;
    import net.neoforged.neoforge.common.NeoForge;
//?} elif 1.21.1 {
     /*import net.neoforged.neoforge.event.AddReloadListenerEvent;
    import net.neoforged.neoforge.common.NeoForge;
*///?} elif 1.20.1 {
    /*import net.minecraftforge.common.MinecraftForge;
    import net.minecraftforge.event.AddReloadListenerEvent;
*///?}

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

    //? if >=26.3 {
    /*public static <A, B, D extends ModDatapack<A, B>> void register(DatapackDefinition<B> definition, Function<HolderLookup.Provider, D> factory) {
    *///?} else {
    public static <A, B, D extends ModDatapack<A, B>> void register(DatapackDefinition<B> definition, Function<RegistryAccess, D> factory) {
    //?}
        DatapackDefinition<?> existing = DEFINITIONS.put(definition.key(), definition);

        if(existing != null) {
            throw new IllegalStateException(
                    "Duplicate datapack definition registered for " + definition.key()
            );
        }

        //? if >=26.3 {
            /*NeoForge.EVENT_BUS.addListener((AddServerReloadListenersEvent event) -> {
                ServerDatapackRegistry.register(
                        event,
                        () -> factory.apply(event.getServerResources().getRegistryLookup())
                );
            });
        *///?} elif >= 26.1 {
            NeoForge.EVENT_BUS.addListener((AddServerReloadListenersEvent event) -> {
                ServerDatapackRegistry.register(
                        event,
                        () -> factory.apply(event.getRegistryAccess())
                );
            });
        //?} elif 1.21.1 {
            
                /*NeoForge.EVENT_BUS.addListener((AddReloadListenerEvent event) -> {
                    ServerDatapackRegistry.register(
                            event,
                            () -> factory.apply(event.getRegistryAccess())
                    );
                });
             
        *///?} elif 1.20.1 {
            /*MinecraftForge.EVENT_BUS.addListener((AddReloadListenerEvent event) -> {
                ServerDatapackRegistry.register(
                        event,
                        () -> factory.apply(event.getRegistryAccess())
                );
            });
        *///?}

    }

    public static void clear() {
        DEFINITIONS.clear();
    }

    @SuppressWarnings("unchecked")
    public static <T> DatapackDefinition<T> get(DatapackKey<T> key) {
        return (DatapackDefinition<T>) DEFINITIONS.get(key);
    }
}
