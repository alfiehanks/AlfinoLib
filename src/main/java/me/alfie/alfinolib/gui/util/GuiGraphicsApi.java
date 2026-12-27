package me.alfie.alfinolib.gui.util;

import me.alfie.alfinolib.gui.CommonAbstractContainerScreen;
import me.alfie.alfinolib.gui.GuiGraphicsX;
import me.alfie.alfinolib.util.ResourceId;
import net.minecraft.client.gui.Font;
//? if >=26.1 {
/*import com.mojang.blaze3d.platform.cursor.CursorTypes;
import net.minecraft.client.renderer.RenderPipelines;
*///?} else {
import com.mojang.blaze3d.systems.RenderSystem;
//?}
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import java.awt.*;
import java.util.List;

/**
 * Calls to GuiGraphics/GuiGraphicsExtractor that aim to stay the same between all versions, uses GuiGraphicsX.
 * <br> Note: You can still use the GuiGraphicsX instance directly if there are no matching use-cases here.
 */
public final class GuiGraphicsApi {

    /**
     * Calls .blit() internally, renders the ResourceLocation/Identifier.
     * <br> Removes requirement to pass in UV offset, RenderPipeline or repeat width/height.
     * @param gx GuiGraphicsX from CommonAbstractContainerScreen
     * @param resourceId Common ResourceLocation/Identifier for texture
     * @param x X-Pos on screen
     * @param y Y-Pos on screen
     * @param width Image width
     * @param height Image height
     */
    public static void blit(GuiGraphicsX gx, ResourceId resourceId, int x, int y, int width, int height) {
        //? if >=26.1 {
        /*gx.graphics().blit(RenderPipelines.GUI_TEXTURED,
                resourceId.mc(),
                x, y,
        *///?} else {
        gx.graphics().blit(resourceId.mc(),
                x, y,
        //?}
                0f, 0f,
                width, height,
                width, height);
    }

    /**
     * Special blit method that automatically places the sprite at 0, 0 relative to getGuiLeft() and getGuiTop().
     * @param gx GuiGraphicsX from CommonAbstractContainerScreen
     * @param resourceId Common ResourceLocation/Identifier for texture
     * @param screen CommonAbstractContainerScreen - used to getGuiLeft/Top()
     * @param x X relative to top-left (0, 0)
     * @param y Y relative to top-left (0, 0)
     * @param width Image width
     * @param height Image height
     */
    public static void blitRelative(GuiGraphicsX gx, ResourceId resourceId,
                                      CommonAbstractContainerScreen<?> screen,
                                      int x, int y, int width, int height) {
        blit(gx, resourceId, screen.getGuiLeft() + x, screen.getGuiTop() + y, width, height);
    }

    /**
     * Renders a text component - default color white, but this can be changed using Component.withStyle/withColor().
     * @param gx GuiGraphicsX from CommonAbstractContainerScreen
     * @param font Font from Screen
     * @param component Component (usually .translatable())
     * @param x X position
     * @param y Y position
     * @param dropShadow Whether or not to render the shadow behind the text (usually false in GUI screens)
     */
    public static void text(GuiGraphicsX gx, Font font, Component component, int x, int y, boolean dropShadow) {
        //? if >=26.1 {
        /*gx.graphics().text(font, component, x, y, Color.WHITE.getRGB(), dropShadow);
        *///?} else {
        gx.graphics().drawString(font, component, x, y, Color.WHITE.getRGB(), dropShadow);
        //?}
    }

    /**
     * Renders an ItemStack item with its number. For ItemStack's with tooltip on hover, use itemStackWithTooltip() instead.
     * @param gx GuiGraphicsX from CommonAbstractContainerScreen
     * @param stack ItemStack to render
     * @param font Font from Screen
     * @param x X position
     * @param y Y position
     */
    public static void itemStack(GuiGraphicsX gx, ItemStack stack, Font font, int x, int y) {
        //? if >=26.1 {
        /*gx.graphics().item(stack, x, y);
        gx.graphics().itemDecorations(font, stack, x, y);
        *///?} else {
        gx.graphics().renderItem(stack, x, y);
        gx.graphics().renderItemDecorations(font, stack, x, y);
        //?}
    }

    /**
     * Renders an ItemStack item with its number, and shows the item tooltip when hovered over.
     * @param gx GuiGraphicsX from CommonAbstractContainerScreen
     * @param stack ItemStack to render
     * @param font Font from Screen
     * @param x X position
     * @param y Y position
     * @param mousePos Mouse position
     */
    public static void itemStackWithTooltip(GuiGraphicsX gx, ItemStack stack, Font font, int x, int y, MousePos mousePos) {
        itemStack(gx, stack, font, x, y);
        if (mousePos.isOver(x, y, 16, 16)) {
            //? if >=26.1 {
            /*gx.graphics().setTooltipForNextFrame(font, stack, mousePos.x(), mousePos.y());
            *///?} else {
            gx.graphics().renderTooltip(font, stack, mousePos.x(), mousePos.y());
            //?}
        }
    }


    /**
     * Renders an ItemStack item with its number, and shows the item tooltip when hovered over.
     * This method cycles through a list of item stack, changing the stack displayed based on cycleSpeed.
     * @param gx GuiGraphicsX from CommonAbstractContainerScreen
     * @param stack List of ItemStacks to render
     * @param font Font from Screen
     * @param x X position
     * @param y Y position
     * @param mousePos Mouse position
     * @param cycleSpeed How fast the stack cycles
     */
    public static void itemStackWithTooltipCycled(GuiGraphicsX gx, List<ItemStack> stack, Font font, int x, int y, MousePos mousePos, int cycleSpeed) {
        itemStackWithTooltip(gx, getCycledElement(stack, cycleSpeed), font, x, y, mousePos);
    }

    /**
     * Returns an element within the list.
     * @param list List to cycle through
     * @param speed Speed of cycling through list in ms.
     * @return Element from list, determined by speed.
     */
    public static <T> T getCycledElement(List<T> list, int speed) {
        if (list == null || list.isEmpty()) return null;
        if (speed <= 0) return list.get(0);

        long currentTime = System.currentTimeMillis();
        int index = (int) ((currentTime / speed) % list.size());

        return list.get(index);
    }

    // ---- Pose ----

    public static void pushPose(GuiGraphicsX gx) {
        //? if >=26.1 {
        /*gx.graphics().pose().pushMatrix();
        *///?} else {
        gx.graphics().pose().pushPose();
        //?}
    }

    public static void popPose(GuiGraphicsX gx) {
        //? if >=26.1 {
        /*gx.graphics().pose().popMatrix();
        *///?} else {
        gx.graphics().pose().popPose();
        //?}
    }

    /**
     * The pose is 2D from 26.1, so z is ignored there.
     */
    public static void translate(GuiGraphicsX gx, float x, float y, float z) {
        //? if >=26.1 {
        /*gx.graphics().pose().translate(x, y);
        *///?} else {
        gx.graphics().pose().translate(x, y, z);
        //?}
    }

    public static void scale(GuiGraphicsX gx, float scale) {
        //? if >=26.1 {
        /*gx.graphics().pose().scale(scale);
        *///?} else {
        gx.graphics().pose().scale(scale, scale, 1);
        //?}
    }

    // ---- Drawing ----

    /**
     * Draws a texture multiplied by a color.
     * @param color ARGB color. Before 26.1 the alpha is ignored.
     */
    public static void blitTinted(GuiGraphicsX gx, ResourceId texture, int x, int y, int width, int height, int color) {
        //? if >=26.1 {
        /*gx.graphics().blit(RenderPipelines.GUI_TEXTURED, texture.mc(), x, y, 0, 0, width, height, width, height, color);
        *///?} else {
        float r = ((color >> 16) & 0xFF) / 255f;
        float g = ((color >> 8) & 0xFF) / 255f;
        float b = (color & 0xFF) / 255f;
        gx.graphics().setColor(r, g, b, 1f);
        blit(gx, texture, x, y, width, height);
        gx.graphics().setColor(1f, 1f, 1f, 1f);
        //?}
    }

    /**
     * Draws a texture that has see-through parts.
     */
    public static void blitBlended(GuiGraphicsX gx, ResourceId texture, int x, int y, int width, int height) {
        //? if >=26.1 {
        /*blit(gx, texture, x, y, width, height);
        *///?} else {
        RenderSystem.enableBlend();
        blit(gx, texture, x, y, width, height);
        RenderSystem.disableBlend();
        //?}
    }

    /**
     * Draws a sprite stretched to the size with nine-slice scaling.
     */
    public static void blitNineSlice(GuiGraphicsX gx, NineSliceSprite sprite, int x, int y, int width, int height) {
        //? if >=26.1 {
        /*gx.graphics().blitSprite(RenderPipelines.GUI_TEXTURED, sprite.sprite().mc(), x, y, width, height);
        *///?} elif 1.21.1 {
        /*gx.graphics().blitSprite(sprite.sprite().mc(), x, y, width, height);
        *///?} elif 1.20.1 {
        gx.graphics().blitNineSliced(sprite.legacyTexture().mc(), x, y, width, height,
                sprite.legacyBorder(), sprite.legacyWidth(), sprite.legacyHeight(), sprite.legacyU(), sprite.legacyV());
        //?}
    }

    /**
     * Draws an item tooltip that ignores the current pose and scissor area.
     */
    public static void renderItemTooltip(GuiGraphicsX gx, Font font, ItemStack stack, MousePos mousePos) {
        //? if >=26.1 {
        /*gx.graphics().setTooltipForNextFrame(font, stack, mousePos.x(), mousePos.y());
        *///?} else {
        gx.graphics().pose().pushPose();
        gx.graphics().pose().setIdentity();
        RenderSystem.disableScissor();
        gx.graphics().renderTooltip(font, stack, mousePos.x(), mousePos.y());
        gx.graphics().pose().popPose();
        //?}
    }

    /**
     * Shows the pointing hand cursor this frame. Does nothing before 26.1, which can't change the cursor.
     */
    public static void usePointerCursor(GuiGraphicsX gx) {
        //? if >=26.1 {
        /*gx.graphics().requestCursor(CursorTypes.POINTING_HAND);
        *///?}
    }
}
