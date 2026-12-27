package me.alfie.alfinolib.datapacks;

import com.mojang.logging.LogUtils;
import me.alfie.alfinolib.datapacks.client.ClientDatapackManager;
import me.alfie.alfinolib.datapacks.server.ServerDatapackManager;
//? if >=26.1 {
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.loading.FMLEnvironment;
*///?} elif 1.21.1 {
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.loading.FMLEnvironment;
*///?} elif 1.20.1 {
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.loading.FMLEnvironment;
//?}
import org.slf4j.Logger;

public final class Datapacks {

    public static final Logger LOGGER = LogUtils.getLogger();

    //Setup

    /**
     * Fired when the mod loads - internal use only.
     * @param modEventBus
     */
    public static void init(IEventBus modEventBus) {
        ServerDatapackManager.registerListeners();

        //? if >=26.1 {
        /*if (FMLEnvironment.getDist().isClient()) {
        *///?} else {
        if (FMLEnvironment.dist.isClient()) {
        //?}
            ClientDatapackManager.registerListeners();
        }

        modEventBus.addListener(SyncClientDatapackPacket::register);
    }

}
