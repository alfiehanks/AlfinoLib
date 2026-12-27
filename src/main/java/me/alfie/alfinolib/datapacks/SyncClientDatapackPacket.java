package me.alfie.alfinolib.datapacks;

import me.alfie.alfinolib.AlfinoLib;
import me.alfie.alfinolib.datapacks.client.ClientDatapackManager;
import me.alfie.alfinolib.networking.NetworkPacket;
import me.alfie.alfinolib.networking.NetworkRegisterEvent;
import me.alfie.alfinolib.networking.Networking;
import me.alfie.alfinolib.networking.codec.StreamCodec;
import me.alfie.alfinolib.networking.codec.StreamCodecBuilder;
//? if >=1.21.1 {
/*import me.alfie.alfinolib.util.ResourceId;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.handling.IPayloadContext;
*///?} else {
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;
//?}

public record SyncClientDatapackPacket(DataMap dataMap) implements NetworkPacket<SyncClientDatapackPacket> {

    //? if >=1.21.1 {
    /*public static final Type<SyncClientDatapackPacket> TYPE = new Type<>(
            new ResourceId(AlfinoLib.MODID, "sync_client_datapack").mc());
    @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }

    public static final StreamCodec<RegistryFriendlyByteBuf, SyncClientDatapackPacket> STREAM_CODEC =
            StreamCodecBuilder.<RegistryFriendlyByteBuf, SyncClientDatapackPacket>create()
                    .add(DataMap.STREAM_CODEC, SyncClientDatapackPacket::dataMap)
                    .build(SyncClientDatapackPacket::new);
    *///?} else {
    public static final StreamCodec<FriendlyByteBuf, SyncClientDatapackPacket> STREAM_CODEC =
            StreamCodecBuilder.<FriendlyByteBuf, SyncClientDatapackPacket>create()
                    .add(DataMap.STREAM_CODEC, SyncClientDatapackPacket::dataMap)
                    .build(SyncClientDatapackPacket::new);
    //?}

    @Override
    //? if >=1.21.1 {
    /*public void exec(IPayloadContext context) {
    *///?} else {
    public void exec(NetworkEvent.Context context) {
    //?}
        ClientDatapackManager.setDataMap(dataMap());
        Datapacks.LOGGER.info("Received sync packet on client, updated ClientDatapackManager.");
    }

    public static void register(NetworkRegisterEvent event) {
        //? if >=1.21.1 {
        /*event.register(Networking.Side.CLIENT, SyncClientDatapackPacket.TYPE, SyncClientDatapackPacket.STREAM_CODEC);
        *///?} else {
        event.register(SyncClientDatapackPacket.class, SyncClientDatapackPacket.STREAM_CODEC);
        //?}
    }
}
