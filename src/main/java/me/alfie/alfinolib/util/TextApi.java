package me.alfie.alfinolib.util;

import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Style;
//? if >=26.1 {
/*import net.minecraft.network.chat.FontDescription;
*///?}

/**
 * Text styles and click events that differ between versions.
 */
public final class TextApi {

    /**
     * @param font the font's id, e.g. {@code minecraft:alt}
     */
    public static Style withFont(Style style, ResourceId font) {
        //? if >=26.1 {
        /*return style.withFont(new FontDescription.Resource(font.mc()));
        *///?} else {
        return style.withFont(font.mc());
        //?}
    }

    /**
     * Style that uses the galactic alphabet font of the enchanting table.
     */
    public static Style altFont() {
        return withFont(Style.EMPTY, new ResourceId("minecraft", "alt"));
    }

    /**
     * Click event that copies the text to the clipboard.
     */
    public static ClickEvent copyToClipboard(String text) {
        //? if >=26.1 {
        /*return new ClickEvent.CopyToClipboard(text);
        *///?} else {
        return new ClickEvent(ClickEvent.Action.COPY_TO_CLIPBOARD, text);
        //?}
    }
}
