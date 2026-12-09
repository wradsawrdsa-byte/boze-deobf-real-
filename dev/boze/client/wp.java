/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.nL;
import dev.boze.client.q6;
import dev.boze.client.tl_;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class wp
extends Screen
implements MinecraftAccess {
    private final Module a;
    private static final long c = 50626628854284L;
    private static final Map f;
    private static final long g;

    public wp(Module module, long l) {
        super(Component.literal("Bind Selector"));
        this.a = module;
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n10, float f) {
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void extractRenderState(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n10, float f) {
        block5: {
            boolean bl;
            block7: {
                block6: {
                    long l;
                    long l10 = l = c ^ 0x3821B0B43241L;
                    long l11 = l10 ^ 0x1C9E8602596CL;
                    long l12 = l10 ^ 0x4A3D5F96F754L;
                    long l13 = l10 ^ 0x8E41AA00B54L;
                    long l14 = l10 ^ 0x4CED942DD6EBL;
                    long l15 = l10 ^ 0x3E355BF237AL;
                    long l16 = l10 ^ 0x752D3BDA0080L;
                    String[] stringArray = wp.b();
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l14;
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l16;
                    objectArray2[0] = 1.5;
                    q6.a(objectArray).k(objectArray2);
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l14;
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l14;
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = "Please press a key or mouse button to bind";
                    objectArray5[0] = l12;
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l14;
                    Object[] objectArray7 = new Object[1];
                    objectArray7[0] = l11;
                    Object[] objectArray8 = new Object[5];
                    objectArray8[4] = l15;
                    objectArray8[3] = nL.b(new Object[0]);
                    objectArray8[2] = (double)wp.l.getWindow().getGuiScaledHeight() * 0.5 - q6.a(objectArray6).h(objectArray7) * 0.5;
                    objectArray8[1] = (double)wp.l.getWindow().getGuiScaledWidth() * 0.5 - q6.a(objectArray4).f(objectArray5) * 0.5;
                    objectArray8[0] = "Please press a key or mouse button to bind";
                    q6.a(objectArray3).j(objectArray8);
                    String[] stringArray2 = stringArray;
                    try {
                        Object[] objectArray9 = new Object[1];
                        objectArray9[0] = l14;
                        Object[] objectArray10 = new Object[2];
                        objectArray10[1] = l13;
                        objectArray10[0] = guiGraphicsExtractor;
                        q6.a(objectArray9).o(objectArray10);
                        if (stringArray2 == null) break block5;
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean keyPressed(KeyEvent var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object[] v2 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        block11: {
            block10: {
                var2_2 = wp.c ^ 7715758847017L;
                var4_3 = wp.b();
                try {
                    if (var4_3 != null) break block10;
                }
                catch (MatchException v0) {
                    try {
                        throw new RuntimeException(v0);
                    }
                    catch (MatchException v1) {
                        throw new RuntimeException(v1);
                    }
                }
                {
                    if (var1_1.input() != (int)wp.g) { /* pseudo: GOTO lbl23 */ }
                }
                this.a.i.c(new Object[]{tl_.a(new Object[0])});
            }
            try {
                if (var4_3 == null) break block11;
lbl23:
                // 2 sources

                v2 = new Object[2];
                v2[1] = var1_1.input();
                v2[0] = true;
                this.a.i.b(v2);
            }
            catch (MatchException v3) {
                throw new RuntimeException(v3);
            }
        }
        try {
            this.onClose();
            if (Module.t() == false) return v4;
            wp.b((String[])new String[4]);
            return true;
        }
        catch (MatchException v5) {
            throw new RuntimeException(v5);
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent mouseButtonEvent, boolean bl) {
        Object[] objectArray = new Object[2];
        objectArray[1] = mouseButtonEvent.button();
        objectArray[0] = false;
        this.a.i.b(objectArray);
        this.onClose();
        return true;
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return true;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = c ^ 0x5E98825474DAL;
        f = new HashMap(13);
        wp.b(null);
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -972238913272771802L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                g = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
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

