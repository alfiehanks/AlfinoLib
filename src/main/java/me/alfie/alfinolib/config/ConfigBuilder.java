package me.alfie.alfinolib.config;

//? if >=1.21.1 {
/*import net.neoforged.neoforge.common.ModConfigSpec;
*///?} else {
import net.minecraftforge.common.ForgeConfigSpec;
//?}

import java.util.function.Supplier;

/**
 * Builds a config file. Define the values, then register what {@link #build()} returns with your mod's config.
 */
public final class ConfigBuilder {

    //? if >=1.21.1 {
    /*private final ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
    *///?} else {
    private final ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
    //?}

    public void push(String section) {
        builder.push(section);
    }

    public void pop() {
        builder.pop();
    }

    public Supplier<Boolean> define(String name, boolean defaultValue, String translation, String comment) {
        return builder.comment(comment).translation(translation).define(name, defaultValue);
    }

    public Supplier<Integer> define(String name, Integer defaultValue, String translation, String comment) {
        return builder.comment(comment).translation(translation).define(name, defaultValue);
    }

    public Supplier<Integer> defineInRange(String name, int defaultValue, int min, int max, String translation, String comment) {
        return builder.comment(comment).translation(translation).defineInRange(name, defaultValue, min, max);
    }

    public <T extends Enum<T>> Supplier<T> defineEnum(String name, T defaultValue, String translation, String comment) {
        return builder.comment(comment).translation(translation).defineEnum(name, defaultValue);
    }

    /**
     * Call this once, after all values are defined.
     */
    //? if >=1.21.1 {
    /*public ModConfigSpec build() {
    *///?} else {
    public ForgeConfigSpec build() {
    //?}
        return builder.build();
    }
}
