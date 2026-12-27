package me.alfie.alfinolib.util;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;

/**
 * NBT reads that differ between versions.
 */
public final class NbtApi {

    /**
     * @return the list of compounds saved under the key, or a new list if there is none
     */
    public static ListTag getCompoundList(CompoundTag tag, String key) {
        //? if >=26.1 {
        /*return tag.getList(key).orElse(new ListTag());
        *///?} else {
        return tag.contains(key, ListTag.TAG_LIST) ? tag.getList(key, ListTag.TAG_COMPOUND) : new ListTag();
        //?}
    }
}
