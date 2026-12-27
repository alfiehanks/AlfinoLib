package me.alfie.alfinolib.networking;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;

/**
 * The local player. In its own class so that a dedicated server never loads the client classes it uses.
 */
final class ClientPlayer {

    static Player get() {
        return Minecraft.getInstance().player;
    }
}
