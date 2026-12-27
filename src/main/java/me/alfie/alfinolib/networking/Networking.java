package me.alfie.alfinolib.networking;

import com.mojang.logging.LogUtils;
import me.alfie.alfinolib.networking.codec.StreamCodec;
import net.minecraft.server.level.ServerPlayer;
import org.slf4j.Logger;
//? if >=26.1 {
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModLoader;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
//?} elif 1.21.1 {
/*import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModLoader;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
*///?} elif 1.20.1 {
/*import io.netty.buffer.ByteBuf;
import me.alfie.alfinolib.AlfinoLib;
import me.alfie.alfinolib.util.ResourceId;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoader;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.function.Supplier;
*///?}

/**
 * Main networking class
 */
public final class Networking {

    private static final Logger LOGGER = LogUtils.getLogger();

    //? if >=26.1 {
    public enum Side {
        CLIENT,
        SERVER
    }

    public static <P extends NetworkPacket<P>> void sendToServer(P packet) {
        ClientPacketDistributor.sendToServer(packet);
    }

    public static <P extends NetworkPacket<P>> void sendToClient(ServerPlayer serverPlayer, P packet) {
        PacketDistributor.sendToPlayer(serverPlayer, packet);
    }

    //Packet StreamCodec must use RegistryFriendlyByteBuf
    static <P extends NetworkPacket<P>> void registerPacket(Side playToSide,
                                                            CustomPacketPayload.Type<P> type,
                                                            StreamCodec<RegistryFriendlyByteBuf, P> codec,
                                                            PayloadRegistrar registrar) {
        switch (playToSide) {
            case CLIENT -> registrar.playToClient(
                    type, codec.toMinecraftStreamCodec(),
                    NetworkPacket::exec);

            case SERVER -> registrar.playToServer(
                    type, codec.toMinecraftStreamCodec(),
                    NetworkPacket::exec);
        }

        Networking.LOGGER.info("Registered packet for {} on {}", type.id(), playToSide.name());
    }
    //?} elif 1.21.1 {
    /*public enum Side {
        CLIENT,
        SERVER
    }

    public static <P extends NetworkPacket<P>> void sendToServer(P packet) {
        PacketDistributor.sendToServer(packet);
    }

    public static <P extends NetworkPacket<P>> void sendToClient(ServerPlayer serverPlayer, P packet) {
        PacketDistributor.sendToPlayer(serverPlayer, packet);
    }

    //Packet StreamCodec must use RegistryFriendlyByteBuf
    static <P extends NetworkPacket<P>> void registerPacket(Side playToSide,
                                                            CustomPacketPayload.Type<P> type,
                                                            StreamCodec<RegistryFriendlyByteBuf, P> codec,
                                                            PayloadRegistrar registrar) {
        switch (playToSide) {
            case CLIENT -> registrar.playToClient(
                    type, codec.toMinecraftStreamCodec(),
                    NetworkPacket::exec);

            case SERVER -> registrar.playToServer(
                    type, codec.toMinecraftStreamCodec(),
                    NetworkPacket::exec);
        }

        Networking.LOGGER.info("Registered packet for {} on {}", type.id(), playToSide.name());
    }
    *///?} elif 1.20.1 {
    /*private static final String PROTOCOL_VERSION = "1";
    public static final SimpleChannel INSTANCE = NetworkRegistry.newSimpleChannel(
            new ResourceId(AlfinoLib.MODID, "main").mc(),
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );
    private static int packetId = 0;

    public static <P extends NetworkPacket<P>> void sendToServer(P packet) {
        INSTANCE.sendToServer(packet);
    }

    public static <P extends NetworkPacket<P>> void sendToClient(ServerPlayer serverPlayer, P packet) {
        INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer), packet);
    }

    //Packet StreamCodec must use FriendlyByteBuf
    static <P extends NetworkPacket<P>> void registerPacket(Class<P> type, StreamCodec<FriendlyByteBuf, P> codec) {
        PacketCodec<P, FriendlyByteBuf> packetCodec = PacketCodec.from(codec);

        INSTANCE.registerMessage(
                packetId++,
                type,
                packetCodec::encode,
                packetCodec::decode,
                Networking::handle);

        Networking.LOGGER.debug("Registered packet for {}", type);
    }

    private static <P extends NetworkPacket<P>> void handle(P packet, Supplier<NetworkEvent.Context> contextSupplier) {
        contextSupplier.get().enqueueWork(
                () -> packet.exec(contextSupplier.get())
        );
        contextSupplier.get().setPacketHandled(true);
    }

    /^*
     * Forge expects the packet's codec as {@code <Packet, Buffer>}, however, StreamCodec uses {@code <Buffer, Packet>}
     * This interface is used internally to wrap the packet's StreamCodec.
     * @param <B>
     * @param <P>
     ^/
    private interface PacketCodec<P extends NetworkPacket<P>, B extends ByteBuf> {
        void encode(P packet, B buf);
        P decode(B buf);

        static <P extends NetworkPacket<P>, B extends ByteBuf> PacketCodec<P, B> from(StreamCodec<B, P> codec) {
            return new PacketCodec<>() {
                @Override public void encode(P packet, B buf) { codec.encode(buf, packet); }
                @Override public P decode(B buf) { return codec.decode(buf); }
            };
        }
    }
    *///?}

    //Setup
    /**
     * Fired when the mod loads - internal use only.
     * @param modEventBus
     */
    public static void init(IEventBus modEventBus) {
        modEventBus.addListener(Networking::postNetworkRegisterEvent);
    }

    //? if >=1.21.1 {
    private static void postNetworkRegisterEvent(RegisterPayloadHandlersEvent event) {
        Networking.LOGGER.debug("Listening for packet registrations...");
        ModLoader.postEvent(new NetworkRegisterEvent(Networking::registerPacket, event.registrar("1")));
    }
    //?} else {
    /*private static void postNetworkRegisterEvent(FMLCommonSetupEvent event) {
        Networking.LOGGER.debug("Listening for packet registrations...");
        ModLoader.get().postEvent(new NetworkRegisterEvent(Networking::registerPacket));
    }
    *///?}
}
