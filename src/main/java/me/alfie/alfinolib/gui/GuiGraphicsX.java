package me.alfie.alfinolib.gui;

import me.alfie.alfinolib.gui.util.GuiGraphicsApi;
//? if >=26.1 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor;
*///?} else {
import net.minecraft.client.gui.GuiGraphics;
//?}

/**
 * Stands for GuiGraphicsX-Platform: A cross-platform, cross-version, stable call to {@code GuiGraphics} on older versions
 * and {@code GuiGraphicsExtractor} on new versions. This is used in CommonAbstractContainerScreen
 * for method params.
 *
 * @see GuiGraphicsApi
 */
//? if >=26.1 {
/*public record GuiGraphicsX(GuiGraphicsExtractor graphics) {
*///?} else {
public record GuiGraphicsX(GuiGraphics graphics) {
//?}

}
