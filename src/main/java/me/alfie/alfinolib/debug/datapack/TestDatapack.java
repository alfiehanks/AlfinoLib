package me.alfie.alfinolib.debug.datapack;

import me.alfie.alfinolib.AlfinoLib;
import me.alfie.alfinolib.datapacks.DatapackDefinition;
import me.alfie.alfinolib.datapacks.DatapackKey;
import me.alfie.alfinolib.datapacks.ModDatapack;
import me.alfie.alfinolib.datapacks.server.ServerDatapackRegistry;
import me.alfie.alfinolib.util.ResourceId;
//? if >=26.3 {
/*import net.minecraft.core.HolderLookup;
*///?} else {
import net.minecraft.core.RegistryAccess;
//?}
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import org.jetbrains.annotations.NotNull;
//? if >=26.1 {
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.event.AddServerReloadListenersEvent;
//?} elif 1.21.1 {
/*import com.google.gson.JsonElement;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.event.AddReloadListenerEvent;
*///?} elif 1.20.1 {
/*import com.google.gson.JsonElement;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.event.AddReloadListenerEvent;
*///?}

import java.util.Map;

public class TestDatapack extends ModDatapack<TestData, TestData> {

    public static final DatapackKey<TestData> KEY = new DatapackKey<>(AlfinoLib.MODID, "test_datapack");
    public static final DatapackDefinition<TestData> DEFINITION = new DatapackDefinition<>(KEY, TestData.STREAM_CODEC);

    private TestData data;

    //? if >=26.3 {
    /*public TestDatapack(HolderLookup.Provider registryAccess) {
    *///?} else {
    public TestDatapack(RegistryAccess registryAccess) {
    //?}
        super(TestData.CODEC, DEFINITION, registryAccess);
    }

    @Override
    public TestData getData() {
        return data;
    }

    @Override
    //? if >=26.1 {
    protected void apply(@NotNull Map<Identifier, TestData> map, @NotNull ResourceManager resourceManager, @NotNull ProfilerFiller profilerFiller) {
    //?} else {
    /*protected void apply(@NotNull Map<ResourceLocation, JsonElement> map, @NotNull ResourceManager resourceManager, @NotNull ProfilerFiller profilerFiller) {
    *///?}
        ResourceId key = new ResourceId(AlfinoLib.MODID, "test_datapack");
        data = parseOrDefault(map.get(key.mc()), new TestData("This string is the default if no data has loaded - datapack is not loaded for %s"));
    }

    //? if >=26.1 {
    public static void register(AddServerReloadListenersEvent event) {
    //?} else {
    /*public static void register(AddReloadListenerEvent event) {
    *///?}
        //? if >=26.3 {
        /*ServerDatapackRegistry.register(event, () -> new TestDatapack(event.getServerResources().getRegistryLookup()));
        *///?} else {
        ServerDatapackRegistry.register(event, () -> new TestDatapack(event.getRegistryAccess()));
        //?}
    }
}
