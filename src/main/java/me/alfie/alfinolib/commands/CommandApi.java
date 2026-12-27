package me.alfie.alfinolib.commands;

import net.minecraft.commands.CommandSourceStack;
//? if >=26.1 {
/*import net.minecraft.server.permissions.Permission;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.Permissions;
*///?}

import java.util.function.Predicate;

/**
 * Command helpers that differ between versions.
 */
public final class CommandApi {

    /**
     * For {@code .requires(...)}: the source needs this operator level.
     * @param level 0 for everyone, up to 4 for the server owner
     */
    public static Predicate<CommandSourceStack> hasPermission(int level) {
        //? if >=26.1 {
        /*if (level <= 0) return source -> true;
        Permission permission = switch (level) {
            case 1 -> Permissions.COMMANDS_MODERATOR;
            case 2 -> Permissions.COMMANDS_GAMEMASTER;
            case 3 -> Permissions.COMMANDS_ADMIN;
            default -> Permissions.COMMANDS_OWNER;
        };
        return net.minecraft.commands.Commands.hasPermission(new PermissionCheck.Require(permission));
        *///?} else {
        return source -> source.hasPermission(level);
        //?}
    }
}
