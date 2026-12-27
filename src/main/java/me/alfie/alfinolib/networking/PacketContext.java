package me.alfie.alfinolib.networking;

import net.minecraft.world.entity.player.Player;

/**
 * Passed to {@link NetworkPacket#exec(PacketContext)}.
 * @param player the player that sent the packet if the server received it, or the local player if the client received it
 * @param side the side that received the packet
 */
public record PacketContext(Player player, Networking.Side side) {
}
