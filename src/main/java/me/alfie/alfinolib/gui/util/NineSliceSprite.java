package me.alfie.alfinolib.gui.util;

import me.alfie.alfinolib.util.ResourceId;

/**
 * A GUI sprite drawn with nine-slice scaling, see {@link GuiGraphicsApi#blitNineSlice}.
 * <br>From 1.21.1 the sprite's .mcmeta sets the slicing. 1.20.1 has no GUI sprites, so it draws a region of a texture instead,
 * described by the legacy values.
 *
 * @param sprite the sprite's id, e.g. {@code mymod:tooltip/background} for {@code textures/gui/sprites/tooltip/background.png}
 * @param legacyTexture 1.20.1: the texture holding the sprite, e.g. {@code mymod:textures/gui/widgets.png}
 * @param legacyU 1.20.1: x of the region's top-left corner in the texture
 * @param legacyV 1.20.1: y of the region's top-left corner in the texture
 * @param legacyWidth 1.20.1: width of the region
 * @param legacyHeight 1.20.1: height of the region
 * @param legacyBorder 1.20.1: width of the border around the region that doesn't stretch
 */
public record NineSliceSprite(ResourceId sprite, ResourceId legacyTexture, int legacyU, int legacyV,
                              int legacyWidth, int legacyHeight, int legacyBorder) {

    /**
     * For mods that don't support 1.20.1.
     */
    public NineSliceSprite(ResourceId sprite) {
        this(sprite, sprite, 0, 0, 0, 0, 0);
    }
}
