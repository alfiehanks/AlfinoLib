package me.alfie.alfinolib.debug.datapack;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import me.alfie.alfinolib.networking.codec.CommonCodecs;
import me.alfie.alfinolib.networking.codec.StreamCodec;
import me.alfie.alfinolib.networking.codec.StreamCodecBuilder;
//? if >=1.21.1 {
/*import net.minecraft.network.RegistryFriendlyByteBuf;
*///?} else {
import net.minecraft.network.FriendlyByteBuf;
//?}

/**
 * Test data example that holds a string and an int
 */
public record TestData(String testString) {

    static final Codec<TestData> CODEC = RecordCodecBuilder.create(
            testDataInstance -> testDataInstance.group(
                    Codec.STRING.fieldOf("testString").forGetter(TestData::testString)
            ).apply(testDataInstance, TestData::new)
    );

    //? if >=1.21.1 {
    /*static final StreamCodec<RegistryFriendlyByteBuf, TestData> STREAM_CODEC = StreamCodecBuilder.<RegistryFriendlyByteBuf, TestData>create()
            .add(CommonCodecs.STRING, TestData::testString)
            .build(TestData::new);
    *///?} else {
    static final StreamCodec<FriendlyByteBuf, TestData> STREAM_CODEC = StreamCodecBuilder.<FriendlyByteBuf, TestData>create()
            .add(CommonCodecs.STRING, TestData::testString)
            .build(TestData::new);
    //?}
}
