package me.alfie.alfinolib.debug.datapack;

import me.alfie.alfinolib.AlfinoLib;
import me.alfie.alfinolib.datapacks.DatapackDefinition;
import me.alfie.alfinolib.datapacks.DatapackKey;
import me.alfie.alfinolib.datapacks.ModDatapack;
import me.alfie.alfinolib.util.ResourceId;
import net.minecraft.core.HolderLookup;

import java.util.Map;

public class TestDatapack extends ModDatapack<TestData, TestData> {

    public static final DatapackKey<TestData> KEY = new DatapackKey<>(AlfinoLib.MODID, "test_datapack");
    public static final DatapackDefinition<TestData> DEFINITION = new DatapackDefinition<>(KEY, TestData.STREAM_CODEC);

    private TestData data;

    public TestDatapack(HolderLookup.Provider registries) {
        super(TestData.CODEC, DEFINITION, registries);
    }

    @Override
    public TestData getData() {
        return data;
    }

    @Override
    protected void load(Map<ResourceId, TestData> files) {
        ResourceId key = new ResourceId(AlfinoLib.MODID, "test_datapack");
        data = parseOrDefault(files.get(key), new TestData("This string is the default if no data has loaded - datapack is not loaded for %s"));
    }
}
