package me.alfie.alfinolib.datapacks.client;

import me.alfie.alfinolib.AlfinoLib;
import me.alfie.alfinolib.datapacks.DataMap;
import me.alfie.alfinolib.datapacks.DatapackKey;
import me.alfie.alfinolib.datapacks.Datapacks;
import net.minecraft.client.Minecraft;
//? if >=1.21.1 {
/*import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.common.NeoForge;
*///?} else {
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.common.MinecraftForge;
//?}

import java.util.HashMap;

//? if >=1.21.1 {
/*@Mod(value = AlfinoLib.MODID, dist = Dist.CLIENT)
*///?}
public class ClientDatapackManager {

    private static DataMap dataMap = new DataMap(new HashMap<>());

    public static void setDataMap(DataMap newDataMap) {
        dataMap = newDataMap;
        //? if >=1.21.1 {
        /*NeoForge.EVENT_BUS.post(new ClientDatapackUpdatedEvent(Minecraft.getInstance().player));
        *///?} else {
        MinecraftForge.EVENT_BUS.post(new ClientDatapackUpdatedEvent(Minecraft.getInstance().player));
        //?}
    }

    /**
     * Listens for the client leaving a world - internal use only.
     */
    public static void registerListeners() {
        //? if >=1.21.1 {
        /*NeoForge.EVENT_BUS.addListener(ClientDatapackManager::onServerLeave);
        *///?} else {
        MinecraftForge.EVENT_BUS.addListener(ClientDatapackManager::onServerLeave);
        //?}
    }

    private static void onServerLeave(ClientPlayerNetworkEvent.LoggingOut event) {
        Datapacks.LOGGER.info("Client disconnected, clearing client dataMap");
        dataMap = new DataMap(new HashMap<>());
    }

    public static <T> T get(DatapackKey<T> key) {
        return dataMap.get(key);
    }
}
