package me.alfie.alfinolib.event;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
//? if >=26.1.2 {
/*import net.neoforged.bus.api.Event;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;
*///?} elif >=1.21.1 {
/*import net.neoforged.bus.api.Event;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.level.BlockEvent;
*///?} else {
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.Event;
//?}

import java.util.function.Consumer;

/**
 * The game event bus, and events whose class differs between versions.
 */
public final class EventApi {

    /**
     * Posts an event on the game event bus.
     * @return the event, to read its results
     */
    public static <E extends Event> E post(E event) {
        //? if >=1.21.1 {
        /*NeoForge.EVENT_BUS.post(event);
        *///?} else {
        MinecraftForge.EVENT_BUS.post(event);
        //?}
        return event;
    }

    /**
     * Listens for an event on the game event bus.
     */
    public static <E extends Event> void addListener(Consumer<E> listener) {
        //? if >=1.21.1 {
        /*NeoForge.EVENT_BUS.addListener(listener);
        *///?} else {
        MinecraftForge.EVENT_BUS.addListener(listener);
        //?}
    }

    /**
     * Called when a player breaks a block, unless the break was cancelled.
     */
    public static void onBlockBreak(BlockBreakListener listener) {
        //? if >=26.1.2 {
        /*NeoForge.EVENT_BUS.addListener((BreakBlockEvent event) -> {
            if (!event.isCanceled()) listener.onBreak(event.getLevel(), event.getPos(), event.getState(), event.getPlayer());
        });
        *///?} elif >=1.21.1 {
        /*NeoForge.EVENT_BUS.addListener((BlockEvent.BreakEvent event) -> {
            if (!event.isCanceled()) listener.onBreak(event.getLevel(), event.getPos(), event.getState(), event.getPlayer());
        });
        *///?} else {
        MinecraftForge.EVENT_BUS.addListener((BlockEvent.BreakEvent event) -> {
            if (!event.isCanceled()) listener.onBreak(event.getLevel(), event.getPos(), event.getState(), event.getPlayer());
        });
        //?}
    }

    @FunctionalInterface
    public interface BlockBreakListener {
        void onBreak(LevelAccessor level, BlockPos pos, BlockState state, Player player);
    }
}
