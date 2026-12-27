package me.alfie.alfinolib.util.codec;

import com.mojang.serialization.Codec;
import me.alfie.alfinolib.networking.codec.StreamCodec;
import net.minecraft.network.FriendlyByteBuf;
//? if >=1.21.1 {
/*import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.network.RegistryFriendlyByteBuf;
*///?} else {
import net.minecraft.nbt.CompoundTag;

import java.util.Objects;
//?}

/**
 * Version-abstracted item extra data. On 1.20.1 this wraps NBT; on 1.21.1+ it wraps DataComponentPatch.
 * The record's field is the only part that differs between versions, as NBT and data components are different Minecraft types.
 */
//? if >=1.21.1 {
/*public record ItemData(DataComponentPatch components) {

    public static final Codec<ItemData> CODEC = DataComponentPatch.CODEC.xmap(ItemData::new, ItemData::components);

    /^* Data components need the registries, which AlfinoLib's packets always send with a RegistryFriendlyByteBuf. ^/
    public static final StreamCodec<FriendlyByteBuf, ItemData> STREAM_CODEC = StreamCodec.of(
            (buf, data) -> DataComponentPatch.STREAM_CODEC.encode((RegistryFriendlyByteBuf) buf, data.components()),
            buf -> new ItemData(DataComponentPatch.STREAM_CODEC.decode((RegistryFriendlyByteBuf) buf))
    );

    public boolean isEmpty() {
        return components.isEmpty();
    }

    public static ItemData empty() {
        return new ItemData(DataComponentPatch.EMPTY);
    }
}
*///?} else {
public record ItemData(CompoundTag tag) {

    public static final Codec<ItemData> CODEC = CompoundTag.CODEC.xmap(ItemData::new, ItemData::tag);

    public static final StreamCodec<FriendlyByteBuf, ItemData> STREAM_CODEC = StreamCodec.of(
            (buf, data) -> buf.writeNbt(data.tag()),
            buf -> new ItemData(Objects.requireNonNullElseGet(buf.readNbt(), CompoundTag::new))
    );

    public boolean isEmpty() {
        return tag == null || tag.isEmpty();
    }

    public static ItemData empty() {
        return new ItemData(new CompoundTag());
    }
}
//?}
