package me.alfie.alfinolib.commands;

import com.mojang.brigadier.CommandDispatcher;
import me.alfie.alfinolib.debug.RequestClientTestPacket;
import net.minecraft.commands.CommandSourceStack;
//? if >=1.21.1 {
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
*///?} else {
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
//?}

import java.util.ArrayList;

public class Commands {

    private static final ArrayList<ModCommand> COMMANDS = new ArrayList<>();

    public static void init(IEventBus modEventBus) {
        //? if >=1.21.1 {
        /*NeoForge.EVENT_BUS.addListener(Commands::registerCommands);
        *///?} else {
        MinecraftForge.EVENT_BUS.addListener(Commands::registerCommands);
        //?}

        modEventBus.addListener(RequestClientTestPacket::register);
    }

    /**
     * Internal use only
     * @param event
     */
    private static void registerCommands(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();

        for(ModCommand command : COMMANDS) {
            command.build(dispatcher);
        }
    }

    public static void register(ModCommand command) {
        COMMANDS.add(command);
    }

}
