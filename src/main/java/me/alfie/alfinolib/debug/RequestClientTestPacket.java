package me.alfie.alfinolib.debug;

import me.alfie.alfinolib.AlfinoLib;
import me.alfie.alfinolib.datapacks.client.ClientDatapackManager;
import me.alfie.alfinolib.debug.datapack.TestDatapack;
import me.alfie.alfinolib.networking.NetworkPacket;
import me.alfie.alfinolib.networking.NetworkRegisterEvent;
import me.alfie.alfinolib.networking.Networking;
import me.alfie.alfinolib.networking.PacketContext;
import me.alfie.alfinolib.networking.codec.StreamCodec;
import me.alfie.alfinolib.util.ResourceId;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;

public record RequestClientTestPacket() implements NetworkPacket<RequestClientTestPacket> {

    public static final StreamCodec<FriendlyByteBuf, RequestClientTestPacket> STREAM_CODEC =
            StreamCodec.unit(new RequestClientTestPacket());

    @Override
    public void exec(PacketContext context) {
        String testString = ClientDatapackManager.get(TestDatapack.KEY).testString();
        testString = testString.replace("%s", "client");
        context.player().sendSystemMessage(Component.literal(testString));
    }

    public static void register(NetworkRegisterEvent event) {
        event.register(Networking.Side.CLIENT, new ResourceId(AlfinoLib.MODID, "request_client_test"),
                RequestClientTestPacket.class, STREAM_CODEC);
    }
}
