package me.alfie.alfinolib.networking;

//? if >=1.21.1 {
/*import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
*///?}

/**
 * A packet. Register it in {@link NetworkRegisterEvent}, then send it with {@link Networking}.
 * @param <P> the packet's own type
 */
//? if >=1.21.1 {
/*public interface NetworkPacket<P extends NetworkPacket<P>> extends CustomPacketPayload {
*///?} else {
public interface NetworkPacket<P extends NetworkPacket<P>> {
//?}

    /**
     * Handles the packet, on the main thread of the side that received it.
     */
    void exec(PacketContext context);

    //? if >=1.21.1 {
    /*/^*
     * NeoForge's id for this packet, from when it was registered. There is no need to override this.
     ^/
    @Override
    default Type<? extends CustomPacketPayload> type() {
        return Networking.type(getClass());
    }
    *///?}
}
