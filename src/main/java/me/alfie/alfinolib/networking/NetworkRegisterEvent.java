package me.alfie.alfinolib.networking;

import me.alfie.alfinolib.networking.codec.StreamCodec;
import me.alfie.alfinolib.util.ResourceId;
import net.minecraft.network.FriendlyByteBuf;
//? if >=1.21.1 {
/*import net.neoforged.bus.api.Event;
import net.neoforged.fml.event.IModBusEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
*///?} else {
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.fml.event.IModBusEvent;
//?}

/**
 * Event to register packets, posted on the mod event bus.
 */
public class NetworkRegisterEvent extends Event implements IModBusEvent {

    //? if >=1.21.1 {
    /*private final PayloadRegistrar registrar;

    public NetworkRegisterEvent(PayloadRegistrar registrar) {
        this.registrar = registrar;
    }
    *///?} else {
    // Public, as Forge's event bus creates an instance with it when a listener is added
    public NetworkRegisterEvent() {
    }
    //?}

    /**
     * Registers a packet.
     * @param playToSide the side the packet is sent to
     * @param id the packet's unique id, e.g. {@code new ResourceId(MODID, "my_packet")}
     * @param type the packet's class
     * @param codec writes and reads the packet
     */
    public <P extends NetworkPacket<P>> void register(Networking.Side playToSide, ResourceId id, Class<P> type, StreamCodec<FriendlyByteBuf, P> codec) {
        //? if >=1.21.1 {
        /*Networking.registerPacket(playToSide, id, type, codec, registrar);
        *///?} else {
        Networking.registerPacket(playToSide, id, type, codec);
        //?}
    }
}
