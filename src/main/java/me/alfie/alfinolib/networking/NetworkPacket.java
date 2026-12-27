package me.alfie.alfinolib.networking;

//? if >=1.21.1 {
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.handling.IPayloadContext;
//?} else {
/*import net.minecraftforge.network.NetworkEvent;
*///?}

//? if >=1.21.1 {
public interface NetworkPacket<P extends CustomPacketPayload> extends CustomPacketPayload {

    void exec(IPayloadContext context);

}
//?} else {
/*public interface NetworkPacket<P> {

    void exec(NetworkEvent.Context context);

}
*///?}
