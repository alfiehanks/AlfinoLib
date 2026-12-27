package me.alfie.alfinolib.gui.util;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.DynamicTexture;

/**
 * Textures drawn by code, which differ between versions.
 */
public final class TextureApi {

    /**
     * @param label shown in debug tools from 26.1, unused before
     */
    public static DynamicTexture createTexture(String label, int width, int height) {
        //? if >=26.1 {
        /*return new DynamicTexture(label, width, height, true);
        *///?} else {
        return new DynamicTexture(width, height, true);
        //?}
    }

    /**
     * @param color ABGR color, which older versions also use despite naming it RGBA
     */
    public static void setPixel(NativeImage image, int x, int y, int color) {
        //? if >=26.1 {
        /*image.setPixelABGR(x, y, color);
        *///?} else {
        image.setPixelRGBA(x, y, color);
        //?}
    }
}
