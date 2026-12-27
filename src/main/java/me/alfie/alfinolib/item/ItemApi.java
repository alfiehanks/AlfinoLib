package me.alfie.alfinolib.item;

import me.alfie.alfinolib.util.ResourceId;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
//? if >=26.1 {
/*import net.minecraft.core.component.DataComponents;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.storage.TagValueOutput;
*///?} elif 1.21.1 {
/*import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.CustomData;
*///?}

import java.util.function.Consumer;

/**
 * Item stack calls that differ between versions.
 */
public final class ItemApi {

    /**
     * @return true if both stacks are the same item with the same data (data components, or NBT on 1.20.1)
     */
    public static boolean isSameItemAndData(ItemStack a, ItemStack b) {
        //? if >=1.21.1 {
        /*return ItemStack.isSameItemSameComponents(a, b);
        *///?} else {
        return ItemStack.isSameItemSameTags(a, b);
        //?}
    }

    public static boolean isEnchantable(ItemStack stack) {
        //? if >=26.1 {
        /*return stack.has(DataComponents.ENCHANTABLE);
        *///?} else {
        return stack.getItem().isEnchantable(stack);
        //?}
    }

    /**
     * @return one of the item with this id, or an empty stack if there is none
     */
    public static ItemStack getStack(ResourceId id) {
        //? if >=26.1 {
        /*return BuiltInRegistries.ITEM.get(id.mc())
                .map(item -> new ItemStack(item, 1))
                .orElse(ItemStack.EMPTY);
        *///?} else {
        return BuiltInRegistries.ITEM.containsKey(id.mc())
                ? new ItemStack(BuiltInRegistries.ITEM.get(id.mc()))
                : ItemStack.EMPTY;
        //?}
    }

    /**
     * Saves the stack as NBT.
     */
    public static CompoundTag save(ItemStack stack, HolderLookup.Provider registries) {
        //? if >=26.1 {
        /*TagValueOutput out = TagValueOutput.createWithContext(new ProblemReporter.Collector(), registries);
        out.storeNullable("item", ItemStack.CODEC, stack);
        return out.buildResult().getCompoundOrEmpty("item");
        *///?} elif 1.21.1 {
        /*return (CompoundTag) stack.save(registries);
        *///?} elif 1.20.1 {
        return stack.save(new CompoundTag());
        //?}
    }

    /**
     * A copy of the mod data saved on the stack. Change it with {@link #updateCustomData(ItemStack, Consumer)}.
     * <br>This is the custom_data component, or the stack's NBT on 1.20.1, so use keys that won't clash with other mods.
     */
    public static CompoundTag getCustomData(ItemStack stack) {
        //? if >=1.21.1 {
        /*CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data == null ? new CompoundTag() : data.copyTag();
        *///?} else {
        CompoundTag tag = stack.getTag();
        return tag == null ? new CompoundTag() : tag.copy();
        //?}
    }

    /**
     * Changes the mod data saved on the stack, see {@link #getCustomData(ItemStack)}.
     */
    public static void updateCustomData(ItemStack stack, Consumer<CompoundTag> update) {
        //? if >=1.21.1 {
        /*CustomData.update(DataComponents.CUSTOM_DATA, stack, update);
        *///?} else {
        update.accept(stack.getOrCreateTag());
        //?}
    }
}
