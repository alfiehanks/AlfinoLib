package me.alfie.alfinolib.sound;

import me.alfie.alfinolib.util.ResourceId;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;

/**
 * Sound calls that differ between versions.
 */
public final class SoundApi {

    /**
     * Plays a sound that only this player hears.
     */
    public static void playUISound(Player player, SoundEvent sound, float volume, float pitch) {
        //? if >=26.1 {
        /*player.level().playPlayerSound(sound, SoundSource.UI, volume, pitch);
        *///?} elif 1.21.1 {
        /*player.level().playLocalSound(player, sound, SoundSource.MASTER, volume, pitch);
        *///?} elif 1.20.1 {
        player.level().playLocalSound(player.blockPosition(), sound, SoundSource.MASTER, volume, pitch, false);
        //?}
    }

    /**
     * @return the registered sound, or null if there is none with this id, e.g. {@code minecraft:item.armor.equip_generic}
     */
    public static @Nullable SoundEvent getSound(ResourceId id) {
        //? if >=26.1 {
        /*return BuiltInRegistries.SOUND_EVENT.get(id.mc()).map(sound -> sound.value()).orElse(null);
        *///?} else {
        return BuiltInRegistries.SOUND_EVENT.containsKey(id.mc()) ? BuiltInRegistries.SOUND_EVENT.get(id.mc()) : null;
        //?}
    }
}
