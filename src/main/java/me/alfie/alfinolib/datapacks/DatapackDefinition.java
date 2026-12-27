package me.alfie.alfinolib.datapacks;

import me.alfie.alfinolib.networking.codec.StreamCodec;
//? if >=1.21.1 {
import net.minecraft.network.RegistryFriendlyByteBuf;
//?} else {
/*import net.minecraft.network.FriendlyByteBuf;
*///?}

//? if >=1.21.1 {
public record DatapackDefinition<T>(DatapackKey<T> key, StreamCodec<RegistryFriendlyByteBuf, T> streamCodec) {
//?} else {
/*public record DatapackDefinition<T>(DatapackKey<T> key, StreamCodec<FriendlyByteBuf, T> streamCodec) {
*///?}
}
