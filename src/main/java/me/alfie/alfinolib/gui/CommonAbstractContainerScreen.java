package me.alfie.alfinolib.gui;

import me.alfie.alfinolib.gui.util.MousePos;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
//? if >=26.1 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.MouseButtonInfo;
*///?} else {
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import org.lwjgl.glfw.GLFW;
//?}
//? if >=26.1.2 {
/*import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.common.NeoForge;
*///?}

/**
 * A cross-platform, cross-version AbstractContainerScreen with stable method names/signatures.
 */
public abstract class CommonAbstractContainerScreen<T extends AbstractContainerMenu>
        extends AbstractContainerScreen<T> implements ScreenEventListener{

    /**
     * Common constructor
     * @param menu AbstractContainerMenu
     * @param inventory Inventory
     * @param title Title of GUI
     * @param imageWidth Background sprite width
     * @param imageHeight Background sprite height
     */
    public CommonAbstractContainerScreen(T menu, Inventory inventory, Component title, int imageWidth, int imageHeight) {
        //? if >=26.1 {
        /*super(menu, inventory, title, imageWidth, imageHeight);
        *///?} else {
        super(menu, inventory, title);
        this.imageWidth = imageWidth;
        this.imageHeight = imageHeight;
        //?}
    }

    //? if >=26.3 {
    /*//26.3 old methods point to new method names because we love renaming things for no reason
    public int getGuiLeft() {
        return getLeftPos();
    }

    public int getGuiTop() {
        return getTopPos();
    }
    *///?}

    //Common render calls

    /*
    < 26.1 = renderBg
    > 26.1 = extractBackground
     */
    //? if >=26.1 {
    /*@Override
    public final void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(new GuiGraphicsX(graphics), new MousePos(mouseX, mouseY), partialTick);
    }

    /^*
     * Common renderBackground method.
     ^/
    public void renderBackground(GuiGraphicsX gx, MousePos mousePos, float partialTick) {
        super.extractBackground(gx.graphics(), mousePos.x(), mousePos.y(), partialTick);
    }
    *///?} else {
    @Override
    protected final void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        renderBackground(new GuiGraphicsX(graphics), new MousePos(mouseX, mouseY), partialTick);
    }

    /**
     * Common renderBackground method.
     */
    public void renderBackground(GuiGraphicsX gx, MousePos mousePos, float partialTick) {
    }
    //?}

    /*
    < 26.1 = render
    > 26.1 = extractRenderState
     */
    //? if >=26.1 {
    /*@Override
    public final void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        render(new GuiGraphicsX(graphics), new MousePos(mouseX, mouseY), partialTick);
    }

    /^*
     * Common render method.
     ^/
    public void render(GuiGraphicsX gx, MousePos mousePos, float partialTick) {
        super.extractRenderState(gx.graphics(), mousePos.x(), mousePos.y(), partialTick);
    }
    *///?} elif 1.21.1 {
    /*@Override
    public final void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        render(new GuiGraphicsX(graphics), new MousePos(mouseX, mouseY), partialTick);
    }

    /^*
     * Common render method.
     ^/
    public void render(GuiGraphicsX gx, MousePos mousePos, float partialTick) {
        super.render(gx.graphics(), mousePos.x(), mousePos.y(), partialTick);
    }
    *///?} else {
    @Override
    public final void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        // Darkens the world behind the screen, which Minecraft only does by itself from 1.20.2
        renderBackground(graphics);
        render(new GuiGraphicsX(graphics), new MousePos(mouseX, mouseY), partialTick);
    }

    /**
     * Common render method.
     */
    public void render(GuiGraphicsX gx, MousePos mousePos, float partialTick) {
        super.render(gx.graphics(), mousePos.x(), mousePos.y(), partialTick);
    }
    //?}

    /*
    < 26.1 = renderLabels
    > 26.1 = extractLabels
     */
    //? if >=26.1 {
    /*@Override
    protected final void extractLabels(GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
        renderLabels(new GuiGraphicsX(graphics), new MousePos(mouseX, mouseY));
    }

    /^*
     * Common renderLabels method.
     ^/
    public void renderLabels(GuiGraphicsX gx, MousePos mousePos) {
        super.extractLabels(gx.graphics(), mousePos.x(), mousePos.y());
    }
    *///?} else {
    @Override
    protected final void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        renderLabels(new GuiGraphicsX(graphics), new MousePos(mouseX, mouseY));
    }

    /**
     * Common renderLabels method.
     */
    public void renderLabels(GuiGraphicsX gx, MousePos mousePos) {
        super.renderLabels(gx.graphics(), mousePos.x(), mousePos.y());
    }
    //?}

    /*
    Mouse events:
    Abstracted to fit < 26.1 - Redirects events to ScreenEventListener methods.
    Users can override the ScreenEventListener methods i.e onMouseClick().
    Users can also implement ScreenEventListener into other GUI helper classes for common mouse event handling.
     */
    //? if >=26.1 {
    /*@Override
    public final boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        return onMouseClick(new MousePos((int) event.x(), (int) event.y()), event.button(), event.modifiers());
    }

    @Override
    public boolean onMouseClick(MousePos mousePos, int button, int modifiers) {
        return super.mouseClicked(new MouseButtonEvent(mousePos.x(), mousePos.y(),
                new MouseButtonInfo(button, modifiers)), false);
    }

    @Override
    public final boolean mouseDragged(MouseButtonEvent event, double dx, double dy) {
        return onMouseDrag(new MousePos((int) event.x(), (int) event.y()), event.button(), dx, dy);
    }

    @Override
    public boolean onMouseDrag(MousePos mousePos, int button, double dx, double dy) {
        return super.mouseDragged(new MouseButtonEvent(mousePos.x(), mousePos.y(),
                new MouseButtonInfo(button, 0)), dx, dy);
    }

    @Override
    public final boolean mouseReleased(MouseButtonEvent event) {
        return onMouseRelease(new MousePos((int) event.x(), (int) event.y()), event.button());
    }

    @Override
    public boolean onMouseRelease(MousePos mousePos, int button) {
        return super.mouseReleased(new MouseButtonEvent(mousePos.x(), mousePos.y(),
                new MouseButtonInfo(button, 0)));
    }
    *///?} else {
    @Override
    public final boolean mouseClicked(double mouseX, double mouseY, int button) {
        return onMouseClick(new MousePos((int) mouseX, (int) mouseY), button, heldModifiers());
    }

    @Override
    public boolean onMouseClick(MousePos mousePos, int button, int modifiers) {
        return super.mouseClicked(mousePos.x(), mousePos.y(), button);
    }

    /** The GLFW modifier flags held right now, as older versions don't pass them to mouseClicked. */
    private static int heldModifiers() {
        return (Screen.hasShiftDown() ? GLFW.GLFW_MOD_SHIFT : 0)
                | (Screen.hasControlDown() ? GLFW.GLFW_MOD_CONTROL : 0)
                | (Screen.hasAltDown() ? GLFW.GLFW_MOD_ALT : 0);
    }

    @Override
    public final boolean mouseDragged(double mouseX, double mouseY, int button, double dx, double dy) {
        return onMouseDrag(new MousePos((int) mouseX, (int) mouseY), button, dx, dy);
    }

    @Override
    public boolean onMouseDrag(MousePos mousePos, int button, double dx, double dy) {
        return super.mouseDragged(mousePos.x(), mousePos.y(), button, dx, dy);
    }

    @Override
    public final boolean mouseReleased(double mouseX, double mouseY, int button) {
        return onMouseRelease(new MousePos((int) mouseX, (int) mouseY), button);
    }

    @Override
    public boolean onMouseRelease(MousePos mousePos, int button) {
        return super.mouseReleased(mousePos.x(), mousePos.y(), button);
    }
    //?}


    //? if >=1.21.1 {
    /*@Override
    public final boolean mouseScrolled(double x, double y, double scrollX, double scrollY) {
        return onMouseScrolled(new MousePos((int) x, (int) y), scrollY);
    }

    @Override
    public boolean onMouseScrolled(MousePos mousePos, double scrollY) {
        return super.mouseScrolled(mousePos.x(), mousePos.y(), 0, scrollY);
    }
    *///?} else {
    @Override
    public final boolean mouseScrolled(double x, double y, double scrollY) {
        return onMouseScrolled(new MousePos((int) x, (int) y), scrollY);
    }

    @Override
    public boolean onMouseScrolled(MousePos mousePos, double scrollY) {
        return super.mouseScrolled(mousePos.x(), mousePos.y(), scrollY);
    }
    //?}

    //Keyboard events

    //? if >=26.3 {
    /*@Override
    public final boolean keyPressed(KeyEvent event) {
        return onKeyPress(event.key(), event.keycode(), event.modifiers());
    }
    *///?} elif >=26.1 {
    /*@Override
    public final boolean keyPressed(KeyEvent event) {
        return onKeyPress(event.key(), event.scancode(), event.modifiers());
    }
    *///?}

    //? if >=26.1 {

    /*@Override
    public boolean onKeyPress(int keyCode, int scanCode, int modifiers) {
        return super.keyPressed(new KeyEvent(keyCode, scanCode, modifiers));
    }

    @Override
    public final boolean charTyped(CharacterEvent event) {
        return onCharTyped((char) event.codepoint(), 0);
    }

    /^*
     * Note: NeoForge 26.1 does not use modifiers - modifiers is ignored in this version.
     * @param codePoint Character typed
     * @param modifiers Modifiers i.e shift
     * @return true if press captured
     ^/
    @Override
    public boolean onCharTyped(char codePoint, int modifiers) {
        return super.charTyped(new CharacterEvent(codePoint));
    }
    *///?} else {
    @Override
    public final boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        return onKeyPress(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean onKeyPress(int keyCode, int scanCode, int modifiers) {
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public final boolean charTyped(char codePoint, int modifiers) {
        return onCharTyped(codePoint, modifiers);
    }

    /**
     * @param codePoint Character typed
     * @param modifiers Modifiers i.e shift
     * @return true if press captured
     */
    @Override
    public boolean onCharTyped(char codePoint, int modifiers) {
        return super.charTyped(codePoint, modifiers);
    }
    //?}

    //? if >=26.3 {
    /*@Override
    public final boolean keyReleased(KeyEvent event) {
        return onKeyRelease(event.key(), event.keycode(), event.modifiers());
    }

    @Override
    public boolean onKeyRelease(int keyCode, int scanCode, int modifiers) {
        return super.keyReleased(new KeyEvent(keyCode, scanCode, modifiers));
    }
    *///?} elif >=26.1 {
    /*@Override
    public final boolean keyReleased(KeyEvent event) {
        return onKeyRelease(event.key(), event.scancode(), event.modifiers());
    }

    @Override
    public boolean onKeyRelease(int keyCode, int scanCode, int modifiers) {
        return super.keyReleased(new KeyEvent(keyCode, scanCode, modifiers));
    }
    *///?} else {
    @Override
    public final boolean keyReleased(int keyCode, int scanCode, int modifiers) {
        return onKeyRelease(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean onKeyRelease(int keyCode, int scanCode, int modifiers) {
        return super.keyReleased(keyCode, scanCode, modifiers);
    }
    //?}

    //Vanilla rendering, for screens that draw their own background

    /**
     * Renders the slots and the carried item. Before 26.1 this also renders the background and labels,
     * as Minecraft renders them all in one method there.
     */
    protected void renderContents(GuiGraphicsX gx, MousePos mousePos, float partialTick) {
        // Matches AbstractContainerScreen.extractRenderState, without the tooltip. From 26.1.2 NeoForge posts
        // ScreenEvent.Render.Foreground in it, which JEI draws its overlay in, so that is posted here too.
        //? if >=26.3 {
        /*extractContents(gx.graphics(), mousePos.x(), mousePos.y(), partialTick);
        NeoForge.EVENT_BUS.post(new ScreenEvent.Render.Foreground(this, gx.graphics(), mousePos.x(), mousePos.y(), partialTick));
        extractCarriedItem(gx.graphics(), mousePos.x(), mousePos.y());
        *///?} elif >=26.1.2 {
        /*extractContents(gx.graphics(), mousePos.x(), mousePos.y(), partialTick);
        NeoForge.EVENT_BUS.post(new ScreenEvent.Render.Foreground(this, gx.graphics(), mousePos.x(), mousePos.y(), partialTick));
        extractCarriedItem(gx.graphics(), mousePos.x(), mousePos.y());
        extractSnapbackItem(gx.graphics());
        *///?} elif 26.1 {
        /*extractContents(gx.graphics(), mousePos.x(), mousePos.y(), partialTick);
        extractCarriedItem(gx.graphics(), mousePos.x(), mousePos.y());
        extractSnapbackItem(gx.graphics());
        *///?} else {
        super.render(gx.graphics(), mousePos.x(), mousePos.y(), partialTick);
        //?}
    }

    /**
     * Renders the tooltip of the hovered slot.
     */
    protected void renderSlotTooltip(GuiGraphicsX gx, MousePos mousePos) {
        //? if >=26.1 {
        /*extractTooltip(gx.graphics(), mousePos.x(), mousePos.y());
        *///?} else {
        renderTooltip(gx.graphics(), mousePos.x(), mousePos.y());
        //?}
    }

    //? if <26.1 {
    public Font getFont() {
        return font;
    }
    //?}
}
