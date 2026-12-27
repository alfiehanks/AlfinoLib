package me.alfie.alfinolib.datapacks;

import com.mojang.logging.LogUtils;
import me.alfie.alfinolib.datapacks.client.ClientDatapackManager;
import me.alfie.alfinolib.datapacks.server.ServerDatapackManager;
//? if >=1.21.1 {
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
//?} else {
/*import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.loading.FMLEnvironment;
*///?}
import org.slf4j.Logger;

public final class Datapacks {

    public static final Logger LOGGER = LogUtils.getLogger();

    //Setup

    /**
     * Fired when the mod loads - internal use only.
     * @param modEventBus
     */
    public static void init(IEventBus modEventBus) {
        //? if >=26.1 {
        NeoForge.EVENT_BUS.addListener(ServerDatapackManager::onServerStart);
        NeoForge.EVENT_BUS.addListener(ServerDatapackManager::onServerFinished);
        NeoForge.EVENT_BUS.addListener(ServerDatapackManager::onServerReload);
        NeoForge.EVENT_BUS.addListener(ServerDatapackManager::onServerStop);

        if (FMLEnvironment.getDist().isClient()) {
            NeoForge.EVENT_BUS.addListener(ClientDatapackManager::onServerLeave);
        }
        //?} elif 1.21.1 {
        /*NeoForge.EVENT_BUS.addListener(ServerDatapackManager::onServerStart);
        NeoForge.EVENT_BUS.addListener(ServerDatapackManager::onServerFinished);
        NeoForge.EVENT_BUS.addListener(ServerDatapackManager::onServerReload);
        NeoForge.EVENT_BUS.addListener(ServerDatapackManager::onServerStop);

        if (FMLEnvironment.dist.isClient()) {
            NeoForge.EVENT_BUS.addListener(ClientDatapackManager::onServerLeave);
        }
        *///?} elif 1.20.1 {
        /*MinecraftForge.EVENT_BUS.addListener(ServerDatapackManager::onServerStart);
        MinecraftForge.EVENT_BUS.addListener(ServerDatapackManager::onServerFinished);
        MinecraftForge.EVENT_BUS.addListener(ServerDatapackManager::onServerReload);
        MinecraftForge.EVENT_BUS.addListener(ServerDatapackManager::onServerStop);

        if (FMLEnvironment.dist.isClient()) {
            MinecraftForge.EVENT_BUS.addListener(ClientDatapackManager::onServerLeave);
        }
        *///?}

        modEventBus.addListener(SyncClientDatapackPacket::register);
    }

}
