/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.IntOption;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dI;
import dev.boze.client.hS;
import dev.boze.client.iE;
import dev.boze.client.iw_;
import dev.boze.client.ji_;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class iJ
extends iw_ {
    private static final String[] g;
    private final IntOption h;
    private String i;
    private static final long j;
    private static final Map n;

    public iJ(long l, IntOption intOption) {
        long l10 = (l = j ^ l) ^ 0x5D89E4039759L;
        super(l10, intOption.a, 0.16, 0.1);
        this.h = intOption;
        Object[] objectArray = new Object[1];
        objectArray[0] = (double)intOption.a(new Object[0]).intValue();
        this.i = ji_.a(objectArray);
    }

    private double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x37F03E87C355L;
        long l12 = l10 ^ 0x67832CA84CD2L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        return q6.a(objectArray2).h(objectArray3) + hS.a * 6.0;
    }

    private double b(Object[] objectArray) {
        double d;
        block2: {
            long l = (Long)objectArray[0];
            long l10 = l = j ^ l;
            long l11 = l10 ^ 0x49BE48DB7534L;
            long l12 = l10 ^ 0x4F6E8360548BL;
            double d9 = 0.0;
            String[] stringArray = g;
            CallSite callSite = StringDecryptor.a("r", (long)1659945389220611966L, (long)l);
            for (String string : stringArray) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l12;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = string;
                objectArray3[0] = l11;
                d = d9 + (q6.a(objectArray2).f(objectArray3) + hS.a * 6.0);
                if (callSite == false) {
                    d9 = d;
                    continue;
                }
                break block2;
            }
            d = d9 + hS.a * 4.0 * (double)(g.length - 1);
        }
        return d;
    }

    private double c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = j ^ l) ^ 0x11933D726C54L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return this.b + this.d * 0.5 - this.b(objectArray2) * 0.5;
    }

    private double d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x1097A08B4980L;
        long l12 = l10 ^ 0x40E4B2A4C607L;
        long l13 = l10 ^ 0x67B77093483EL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        double d = q6.a(objectArray2).h(objectArray3);
        double d9 = d + hS.a * 6.0;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l13;
        return d + hS.a * 5.0 + d9 + hS.a * 5.0 + this.a(objectArray4);
    }

    private double e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = j ^ l) ^ 0x38E08D2B43A7L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return this.c + (this.e - this.d(objectArray2)) * 0.5;
    }

    private double f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x50FC071ACF6DL;
        long l12 = l10 ^ 0x788B2ABAC54AL;
        long l13 = l10 ^ 0x8F153540EAL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l13;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        double d = q6.a(objectArray2).h(objectArray3);
        double d9 = d + hS.a * 6.0;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l12;
        return this.e(objectArray4) + d + hS.a * 5.0 + d9 + hS.a * 5.0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] objectArray) {
        long l;
        long l10;
        block13: {
            double d;
            long l11 = (Long)objectArray[0];
            long l12 = l11 = j ^ l11;
            l10 = l12 ^ 0x3A9D912B63C7L;
            long l13 = l12 ^ 0x721F49D4FDD2L;
            l = l12 ^ 0x75AE3A733B03L;
            CallSite callSite = StringDecryptor.a("r", (long)-1155778970035253963L, (long)l11);
            if (this.i.isEmpty()) {
                return;
            }
            try {
                d = Double.parseDouble(this.i);
            }
            catch (Exception exception) {
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = new Object[0];
                objectArray2[1] = l13;
                objectArray2[0] = "Error setting value";
                ChatUtility.h(objectArray2);
                return;
            }
            try {
                if (d < (double)this.h.p) break block13;
            }
            catch (Exception exception) {
                throw exception;
            }
            catch (Exception exception) {
                throw exception;
            }
            if (!(d > (double)this.h.q)) {
                this.h();
                return;
            }
        }
        String[] stringArray = new String[3];
        stringArray[0] = "Value is outside the safe range.";
        stringArray[1] = "This may cause instability or crashes.";
        stringArray[2] = "Allowed: " + this.h.p + " - " + this.h.q;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = new iE("Warning", l10, stringArray, this::h);
        wo.j.a(objectArray3);
    }

    private void h() {
        long l;
        long l10 = l = j ^ 0x71DFAE3CA744L;
        long l11 = l10 ^ 0x1342B784B954L;
        long l12 = l10 ^ 0x444DFEB47268L;
        long l13 = l10 ^ 0x43FC8D13B4B9L;
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = l11;
            objectArray[0] = Integer.parseInt(this.i);
            this.h.c(objectArray);
            iJ.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
        }
        catch (Exception exception) {
            Object[] objectArray = new Object[3];
            objectArray[2] = new Object[0];
            objectArray[1] = l12;
            objectArray[0] = "Error setting value";
            ChatUtility.h(objectArray);
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l13;
        objectArray[0] = null;
        wo.j.a(objectArray);
    }

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    // removed duplicate method

    private /* synthetic */ void lambda$keyPressed$0(int n) {
        long l = j ^ 0x45D67E57A3F3L;
        long l10 = l ^ 0x5F4C520E9C1DL;
        Object[] objectArray = new Object[2];
        objectArray[1] = (int)((char)n);
        objectArray[0] = l10;
        this.d(objectArray);
    }

    static {
        j = 71266100822763L;
        n = new HashMap(13);
        g = new String[]{"Cancel", "Reset", "Set"};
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

