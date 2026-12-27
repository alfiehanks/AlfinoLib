package me.alfie.alfinolib.enchantment;

import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.jetbrains.annotations.Nullable;
//? if >=1.21.1 {
/*import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.enchantment.ItemEnchantments;
*///?} else {
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.Items;

import java.util.ArrayList;
import java.util.Map;
//?}

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Reads and writes enchantments, which are data components from 1.21.1 and NBT on 1.20.1.
 * <br>"Stored" enchantments are the ones on an enchanted book, which it gives to items rather than having itself.
 */
public final class EnchantmentApi {

    public static Component getName(Holder<Enchantment> enchantment) {
        //? if >=1.21.1 {
        /*return enchantment.value().description();
        *///?} else {
        return Component.translatable(enchantment.value().getDescriptionId());
        //?}
    }

    /**
     * @return the name with the level, e.g. Sharpness III
     */
    public static Component getFullName(Holder<Enchantment> enchantment, int level) {
        //? if >=1.21.1 {
        /*return Enchantment.getFullname(enchantment, level);
        *///?} else {
        return enchantment.value().getFullname(level);
        //?}
    }

    public static boolean supportsEnchantment(ItemStack stack, Holder<Enchantment> enchantment) {
        //? if >=1.21.1 {
        /*return stack.supportsEnchantment(enchantment);
        *///?} else {
        return stack.is(Items.ENCHANTED_BOOK) || enchantment.value().canEnchant(stack);
        //?}
    }

    /**
     * @return true if no other enchantment on the stack conflicts with this one
     */
    public static boolean isCompatible(ItemStack stack, Holder<Enchantment> enchantment) {
        //? if >=1.21.1 {
        /*Set<Holder<Enchantment>> others = new HashSet<>(stack.getTagEnchantments().keySet());
        others.remove(enchantment);
        return EnchantmentHelper.isEnchantmentCompatible(others, enchantment);
        *///?} else {
        Set<Enchantment> others = new HashSet<>(getEnchantmentMap(stack).keySet());
        others.remove(enchantment.value());
        return EnchantmentHelper.isEnchantmentCompatible(others, enchantment.value());
        //?}
    }

    /**
     * @return the enchantments on the stack, or the stored ones if it is an enchanted book
     */
    public static List<Holder<Enchantment>> getEnchantments(ItemStack stack) {
        //? if >=1.21.1 {
        /*return List.copyOf(getItemEnchantments(stack).keySet());
        *///?} else {
        List<Holder<Enchantment>> result = new ArrayList<>();
        for(Enchantment enchantment : getEnchantmentMap(stack).keySet()) {
            result.add(BuiltInRegistries.ENCHANTMENT.wrapAsHolder(enchantment));
        }
        return result;
        //?}
    }

    public static boolean hasEnchantments(ItemStack stack) {
        //? if >=1.21.1 {
        /*return !getItemEnchantments(stack).isEmpty();
        *///?} else {
        return !getEnchantmentMap(stack).isEmpty();
        //?}
    }

    /**
     * Gives the second stack the enchantments of the first.
     */
    public static void copyEnchantments(ItemStack from, ItemStack to) {
        //? if >=1.21.1 {
        /*EnchantmentHelper.setEnchantments(to, getItemEnchantments(from));
        *///?} else {
        setEnchantmentMap(to, getEnchantmentMap(from));
        //?}
    }

    /**
     * @return the enchantment's level on the stack, or its stored level on an enchanted book, or 0 if it doesn't have it
     */
    public static int getLevel(ItemStack stack, Holder<Enchantment> enchantment) {
        //? if >=1.21.1 {
        /*if(stack.has(DataComponents.STORED_ENCHANTMENTS)) {
            return stack.get(DataComponents.STORED_ENCHANTMENTS).getLevel(enchantment);
        } else {
            return stack.getEnchantmentLevel(enchantment);
        }
        *///?} else {
        if(stack.is(Items.ENCHANTED_BOOK)) {
            return getEnchantmentMap(stack).getOrDefault(enchantment.value(), 0);
        } else {
            return stack.getEnchantmentLevel(enchantment.value());
        }
        //?}
    }

    /**
     * Level 0 removes the enchantment.
     */
    public static void setLevel(ItemStack stack, Holder<Enchantment> enchantment, int level) {
        //? if >=1.21.1 {
        /*EnchantmentHelper.updateEnchantments(stack, enchantments -> enchantments.set(enchantment, level));
        *///?} else {
        Map<Enchantment, Integer> enchantments = getEnchantmentMap(stack);
        enchantments.remove(enchantment.value());
        if(level > 0) enchantments.put(enchantment.value(), level);
        setEnchantmentMap(stack, enchantments);
        //?}
    }

    /**
     * Replaces the stack's stored enchantments with this one, on any item.
     */
    public static void setStoredEnchantment(ItemStack stack, Holder<Enchantment> enchantment, int level) {
        //? if >=1.21.1 {
        /*ItemEnchantments.Mutable enchantments = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
        enchantments.set(enchantment, level);
        stack.set(DataComponents.STORED_ENCHANTMENTS, enchantments.toImmutable());
        *///?} else {
        ListTag enchantments = new ListTag();
        enchantments.add(EnchantmentHelper.storeEnchantment(BuiltInRegistries.ENCHANTMENT.getKey(enchantment.value()), level));
        stack.getOrCreateTag().put(EnchantedBookItem.TAG_STORED_ENCHANTMENTS, enchantments);
        //?}
    }

    /**
     * @return the first stored enchantment on the stack, or null if it has none
     */
    public static @Nullable Holder<Enchantment> getStoredEnchantment(ItemStack stack) {
        //? if >=1.21.1 {
        /*ItemEnchantments enchantments = stack.get(DataComponents.STORED_ENCHANTMENTS);
        if(enchantments == null || enchantments.isEmpty()) return null;

        return enchantments.keySet().iterator().next();
        *///?} else {
        ListTag enchantments = EnchantedBookItem.getEnchantments(stack);
        if(enchantments.isEmpty()) return null;

        ResourceLocation id = ResourceLocation.tryParse(enchantments.getCompound(0).getString("id"));
        if(id == null) return null;

        return BuiltInRegistries.ENCHANTMENT.getHolder(ResourceKey.create(Registries.ENCHANTMENT, id))
                .<Holder<Enchantment>>map(holder -> holder)
                .orElse(null);
        //?}
    }

    //? if >=1.21.1 {
    /*private static ItemEnchantments getItemEnchantments(ItemStack stack) {
        if(stack.has(DataComponents.STORED_ENCHANTMENTS)) {
            return stack.get(DataComponents.STORED_ENCHANTMENTS);
        } else {
            return stack.getTagEnchantments();
        }
    }
    *///?} else {
    private static Map<Enchantment, Integer> getEnchantmentMap(ItemStack stack) {
        if(stack.is(Items.ENCHANTED_BOOK)) {
            return EnchantmentHelper.deserializeEnchantments(EnchantedBookItem.getEnchantments(stack));
        } else {
            return stack.getAllEnchantments();
        }
    }

    private static void setEnchantmentMap(ItemStack stack, Map<Enchantment, Integer> enchantments) {
        //setEnchantments only adds to the enchantments of a book, so remove the old ones first
        if(stack.is(Items.ENCHANTED_BOOK)) stack.removeTagKey(EnchantedBookItem.TAG_STORED_ENCHANTMENTS);
        EnchantmentHelper.setEnchantments(enchantments, stack);
    }
    //?}
}
