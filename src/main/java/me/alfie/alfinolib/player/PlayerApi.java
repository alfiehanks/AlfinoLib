package me.alfie.alfinolib.player;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

/**
 * Player calls that differ between versions.
 */
public final class PlayerApi {

    /**
     * Shows a message above the hotbar.
     */
    public static void sendActionBarMessage(Player player, Component message) {
        //? if >=26.1 {
        /*player.sendOverlayMessage(message);
        *///?} else {
        player.displayClientMessage(message, true);
        //?}
    }
}
