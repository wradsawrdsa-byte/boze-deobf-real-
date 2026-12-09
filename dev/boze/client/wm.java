/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Boze;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.qt_;
import dev.boze.client.tN;
import dev.boze.client.tR;
import java.lang.invoke.CallSite;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.ShulkerBoxScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.inventory.ShulkerBoxMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class wm
extends ShulkerBoxScreen
implements MinecraftAccess {
    private static wm a;
    private final Identifier b;
    private final ItemStack[] c;
    private final ItemStack d;
    private static final long f;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public static void a(RotationEvent rotationEvent) {
        block14: {
            Gui gui;
            Screen screen;
            block13: {
                long l = f ^ 0x64E55C9753C1L;
                int n = wm.c();
                try {
                    if (rotationEvent.a(new Object[0]) == RotationMode.Grim) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    screen = a;
                    if (n == 0) break block13;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        try {
                            throw new RuntimeException(matchException2);
                        }
                        catch (MatchException matchException3) {
                            throw new RuntimeException(matchException3);
                        }
                    }
                }
                {
                    if (screen == null) break block14;
                    screen = wm.l.gui.screen();
                }
            }
            try {
                if (screen != null) break block14;
                gui = wm.l.gui;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            gui.setScreen(a);
            a = null;
            Boze.d.unsubscribe(wm.class);
        }
    }

    /*
     * WARNING - void declaration
     */
    public wm(char c, long l, ItemStack itemStack, ItemStack[] itemStackArray) {
        Object var8_7 = null;
        long l10 = ((long)c << 48 | l << 16 >>> 16) ^ f;
        CallSite callSite = StringDecryptor.a("r", (long)7467679763686335025L, (long)l10);
        super(new ShulkerBoxMenu(0, wm.l.player.getInventory(), new SimpleContainer(itemStackArray)), wm.l.player.getInventory(), itemStack.getHoverName());
        this.b = Identifier.parse("textures/gui/container/shulker_box.png");
        CallSite callSite2 = callSite;
        this.c = itemStackArray;
        this.d = itemStack;
        if (StringDecryptor.a("r", (long)6938773550158101443L, (long)l10) != false) {
            // pseudo: void var8_7;
            StringDecryptor.a("r", (int)(++var8_7), (long)7146642000658331984L, (long)l10);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean mouseClicked(MouseButtonEvent mouseButtonEvent, boolean bl) {
        boolean bl2;
        int n;
        long l = f ^ 0x1E232F58E3AFL;
        long l10 = l ^ 0x3F46591F849FL;
        int n10 = wm.b();
        try {
            n = mouseButtonEvent.button();
            if (n10 != 0) return n != 0;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                try {
                    throw new RuntimeException(matchException2);
                }
                catch (MatchException matchException3) {
                    try {
                        throw new RuntimeException(matchException3);
                    }
                    catch (MatchException matchException4) {
                        throw new RuntimeException(matchException4);
                    }
                }
            }
        }
        {
            if (n != 2) return 0 != 0;
            if (this.hoveredSlot == null) return 0 != 0;
        }
        try {
            bl2 = this.hoveredSlot.getItem().isEmpty();
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException5) {
                try {
                    throw new RuntimeException(matchException5);
                }
                catch (MatchException matchException6) {
                    try {
                        throw new RuntimeException(matchException6);
                    }
                    catch (MatchException matchException7) {
                        throw new RuntimeException(matchException7);
                    }
                }
            }
        }
        {
            if (bl2) return 0 != 0;
            if (!wm.l.player.containerMenu.getCarried().isEmpty()) return 0 != 0;
        }
        Object[] objectArray = new Object[4];
        objectArray[3] = false;
        objectArray[2] = l10;
        objectArray[1] = this.c;
        objectArray[0] = this.hoveredSlot.getItem();
        return wm.a(objectArray);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent mouseButtonEvent) {
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean keyPressed(KeyEvent keyEvent) {
        int n;
        long l = f ^ 0x298B131916C0L;
        int n10 = wm.c();
        try {
            n = keyEvent.input();
            if (n10 == 0) return n != 0;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        {
            if (n != 256) return 0 != 0;
        }
        this.onClose();
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean keyReleased(KeyEvent keyEvent) {
        int n;
        long l = f ^ 0x1A87A5657D63L;
        int n10 = wm.b();
        try {
            n = keyEvent.input();
            if (n10 != 0) return n != 0;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        {
            if (n != 256) return 0 != 0;
        }
        this.onClose();
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void extractBackground(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n10, float f) {
        block5: {
            boolean bl;
            block7: {
                block6: {
                    long l = wm.f ^ 0x1B14A872B9A1L;
                    long l10 = l ^ 0x6E946C6D4336L;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l10;
                    objectArray[0] = this.d;
                    qt_ qt_2 = tR.a(objectArray);
                    int n11 = (this.width - this.imageWidth) / 2;
                    int n12 = (this.height - this.imageHeight) / 2;
                    int n13 = wm.b();
                    try {
                        guiGraphicsExtractor.blit(RenderPipelines.GUI_TEXTURED, this.b, n11, n12, 0.0f, 0.0f, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight, 256, 256, ARGB.colorFromFloat(1.0f, qt_2.a(new Object[0]), qt_2.b(new Object[0]), qt_2.c(new Object[0])));
                        if (n13 == 0) break block5;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException2) {
                            throw new RuntimeException(matchException2);
                        }
                    }
                    {
                        if (!Module.t()) break block6;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            Module.r((boolean)bl);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        long l;
        long l10;
        int n;
        boolean bl;
        ItemStack[] itemStackArray;
        ItemStack itemStack;
        block15: {
            itemStack = (ItemStack)objectArray[0];
            itemStackArray = (ItemStack[])objectArray[1];
            long l11 = (Long)objectArray[2];
            bl = (Boolean)objectArray[3];
            long l12 = l11 = f ^ l11;
            long l13 = l12 ^ 0x7540D3558D7L;
            n = (int)(l13 >>> 48);
            l10 = l13 << 16 >>> 16;
            long l14 = l12 ^ 0x7FEE68374629L;
            l = l12 ^ 0x6DF732B6E453L;
            CallSite callSite = StringDecryptor.a("r", (long)7267282049732354377L, (long)l11);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = itemStack;
            objectArray2[0] = l14;
            try {
                if (tN.a(objectArray2)) break block15;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            ItemStack itemStack2 = itemStack;
            if (itemStack2.getItem() != Items.ENDER_CHEST) return false;
        }
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = itemStackArray;
        objectArray3[1] = itemStack;
        objectArray3[0] = l;
        tN.a(objectArray3);
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = itemStackArray;
        objectArray4[1] = itemStack;
        objectArray4[0] = l;
        tN.a(objectArray4);
        if (!bl) {
            wm.l.gui.setScreen(new wm((char)n, l10, itemStack, itemStackArray));
            return true;
        }
        a = new wm((char)n, l10, itemStack, itemStackArray);
        Boze.d.subscribe(wm.class);
        return true;
    }

    static {
        f = 20876612230063L;
        long l = f ^ 0x6BBFBE9AE72AL;
        if (wm.b() != 0) {
            wm.b((int)18);
        }
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n10 = byArray.length;
        char[] cArray = new char[n10];
        for (int i = 0; i < n10; ++i) {
            char c;
            int n11 = 0xFF & byArray[i];
            if (n11 < 192) {
                cArray[n++] = (char)n11;
                continue;
            }
            if (n11 < 224) {
                c = (char)((char)(n11 & 0x1F) << 6);
                n11 = byArray[++i];
                c = (char)(c | (char)(n11 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n10 - 2) continue;
            c = (char)((char)(n11 & 0xF) << 12);
            n11 = byArray[++i];
            c = (char)(c | (char)(n11 & 0x3F) << 6);
            n11 = byArray[++i];
            c = (char)(c | (char)(n11 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

