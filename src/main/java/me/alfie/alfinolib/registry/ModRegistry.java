package me.alfie.alfinolib.registry;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
//? if >=1.21.1 {
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
*///?} else {
import net.minecraft.core.registries.Registries;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
//?}

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

/**
 * Registers a mod's blocks, items and other content. Create one per mod, register everything, then call {@link #register(IEventBus)}.
 */
public final class ModRegistry {

    private final String modid;
    private final Map<ResourceKey<?>, DeferredRegister<?>> registers = new HashMap<>();
    //? if >=1.21.1 {
    /*private final DeferredRegister.Blocks blocks;
    private final DeferredRegister.Items items;
    *///?}

    public ModRegistry(String modid) {
        this.modid = modid;
        //? if >=1.21.1 {
        /*this.blocks = DeferredRegister.createBlocks(modid);
        this.items = DeferredRegister.createItems(modid);
        *///?}
    }

    /**
     * @param block creates the block from its properties
     */
    public <T extends Block> Supplier<T> block(String name, Function<BlockBehaviour.Properties, T> block) {
        //? if >=1.21.1 {
        /*return blocks.registerBlock(name, block);
        *///?} else {
        return register(Registries.BLOCK, name, () -> block.apply(BlockBehaviour.Properties.of()));
        //?}
    }

    /**
     * @param item creates the item from its properties
     */
    public <T extends Item> Supplier<T> item(String name, Function<Item.Properties, T> item) {
        //? if >=1.21.1 {
        /*return items.registerItem(name, item);
        *///?} else {
        return register(Registries.ITEM, name, () -> item.apply(new Item.Properties()));
        //?}
    }

    /**
     * Registers the item that places a block.
     */
    public Supplier<BlockItem> blockItem(String name, Supplier<Block> block, UnaryOperator<Item.Properties> properties) {
        //? if >=26.1 {
        /*return items.registerSimpleBlockItem(name, block, properties);
        *///?} elif 1.21.1 {
        /*return items.registerSimpleBlockItem(name, block, properties.apply(new Item.Properties()));
        *///?} elif 1.20.1 {
        return item(name, itemProperties -> new BlockItem(block.get(), properties.apply(itemProperties)));
        //?}
    }

    /**
     * Registers anything that isn't a block or an item.
     */
    @SuppressWarnings("unchecked")
    public <T, V extends T> Supplier<V> register(ResourceKey<Registry<T>> registry, String name, Supplier<V> value) {
        DeferredRegister<T> register = (DeferredRegister<T>) registers.computeIfAbsent(registry,
                key -> DeferredRegister.create(registry, modid));
        return register.register(name, value);
    }

    /**
     * Adds everything to the game. Call this once from your mod's constructor, after registering.
     */
    public void register(IEventBus modEventBus) {
        //? if >=1.21.1 {
        /*blocks.register(modEventBus);
        items.register(modEventBus);
        *///?}
        registers.values().forEach(register -> register.register(modEventBus));
    }
}
