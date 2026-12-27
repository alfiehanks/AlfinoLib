package me.alfie.alfinolib.networking;

import com.mojang.logging.LogUtils;
import me.alfie.alfinolib.networking.codec.StreamCodec;
import me.alfie.alfinolib.util.ResourceId;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import org.slf4j.Logger;
//? if >=26.1 {
/*import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModLoader;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

import java.util.HashMap;
import java.util.Map;
*///?} elif 1.21.1 {
/*import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModLoader;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

import java.util.HashMap;
import java.util.Map;
*///?} elif 1.20.1 {
import me.alfie.alfinolib.AlfinoLib;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoader;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.Optional;
import java.util.function.Supplier;
//?}

/**
 * Main networking class
 */
public final class Networking {

    private static final Logger LOGGER = LogUtils.getLogger();

    public enum Side {
        CLIENT,
        SERVER
    }

    //? if >=1.21.1 {
    /*private static final Map<Class<?>, CustomPacketPayload.Type<?>> TYPES = new HashMap<>();
    *///?} else {
    private static final String PROTOCOL_VERSION = "1";
    private static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceId(AlfinoLib.MODID, "main").mc(),
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );
    private static int packetId = 0;
    //?}

    public static <P extends NetworkPacket<P>> void sendToServer(P packet) {
        //? if >=26.1 {
        /*ClientPacketDistributor.sendToServer(packet);
        *///?} elif 1.21.1 {
        /*PacketDistributor.sendToServer(packet);
        *///?} elif 1.20.1 {
        CHANNEL.sendToServer(packet);
        //?}
    }

    public static <P extends NetworkPacket<P>> void sendToClient(ServerPlayer serverPlayer, P packet) {
        //? if >=1.21.1 {
        /*PacketDistributor.sendToPlayer(serverPlayer, packet);
        *///?} else {
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> serverPlayer), packet);
        //?}
    }

    //Packet registration, called by NetworkRegisterEvent

    //? if >=1.21.1 {
    /*static <P extends NetworkPacket<P>> void registerPacket(Side playToSide, ResourceId id, Class<P> type,
                                                            StreamCodec<FriendlyByteBuf, P> codec, PayloadRegistrar registrar) {
        CustomPacketPayload.Type<P> payloadType = new CustomPacketPayload.Type<>(id.mc());
        TYPES.put(type, payloadType);

        switch (playToSide) {
            case CLIENT -> registrar.playToClient(payloadType, codec.toMinecraftStreamCodec(),
                    (packet, context) -> packet.exec(new PacketContext(context.player(), Side.CLIENT)));

            case SERVER -> registrar.playToServer(payloadType, codec.toMinecraftStreamCodec(),
                    (packet, context) -> packet.exec(new PacketContext(context.player(), Side.SERVER)));
        }

        Networking.LOGGER.info("Registered packet {} on {}", id, playToSide.name());
    }

    /^* The NeoForge type of a registered packet, used by {@link NetworkPacket#type()}. ^/
    static CustomPacketPayload.Type<?> type(Class<?> packet) {
        CustomPacketPayload.Type<?> type = TYPES.get(packet);
        if (type == null) throw new IllegalStateException("Packet " + packet.getName() + " was sent before it was registered");
        return type;
    }
    *///?} else {
    static <P extends NetworkPacket<P>> void registerPacket(Side playToSide, ResourceId id, Class<P> type, StreamCodec<FriendlyByteBuf, P> codec) {
        NetworkDirection direction = playToSide == Side.CLIENT ? NetworkDirection.PLAY_TO_CLIENT : NetworkDirection.PLAY_TO_SERVER;

        CHANNEL.registerMessage(
                packetId++,
                type,
                (packet, buf) -> codec.encode(buf, packet),
                codec::decode,
                (packet, context) -> handle(packet, context, playToSide),
                Optional.of(direction));

        Networking.LOGGER.info("Registered packet {} on {}", id, playToSide.name());
    }

    private static <P extends NetworkPacket<P>> void handle(P packet, Supplier<NetworkEvent.Context> contextSupplier, Side side) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> packet.exec(new PacketContext(side == Side.CLIENT ? ClientPlayer.get() : context.getSender(), side)));
        context.setPacketHandled(true);
    }
    //?}

    //Setup

    /**
     * Fired when the mod loads - internal use only.
     * @param modEventBus
     */
    public static void init(IEventBus modEventBus) {
        modEventBus.addListener(Networking::postNetworkRegisterEvent);
    }

    //? if >=1.21.1 {
    /*private static void postNetworkRegisterEvent(RegisterPayloadHandlersEvent event) {
        Networking.LOGGER.debug("Listening for packet registrations...");
        ModLoader.postEvent(new NetworkRegisterEvent(event.registrar("1")));
    }
    *///?} else {
    private static void postNetworkRegisterEvent(FMLCommonSetupEvent event) {
        Networking.LOGGER.debug("Listening for packet registrations...");
        ModLoader.get().postEvent(new NetworkRegisterEvent());
    }
    //?}
}
