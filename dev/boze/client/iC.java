/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.option.SliderOption;
import dev.boze.client.ChatUtility;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dI;
import dev.boze.client.hS;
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
public class iC
extends iw_ {
    private static final String[] g;
    private final SliderOption h;
    private String i;
    private static final long j;
    private static final Map n;

    public iC(long l, SliderOption sliderOption) {
        long l10 = (l = j ^ l) ^ 0x7F33EFE9F33AL;
        super(l10, sliderOption.name, 0.16, 0.1);
        this.h = sliderOption;
        Object[] objectArray = new Object[1];
        objectArray[0] = (double)sliderOption.getValue();
        this.i = ji_.a(objectArray);
    }

    private double a(Object[] objectArray) {
        long l;
        int n = (Integer)objectArray[0];
        int n10 = (Integer)objectArray[1];
        int n11 = (Integer)objectArray[2];
        long l10 = l = ((long)n << 32 | (long)n10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ j;
        long l11 = l10 ^ 0x500481D0C5A5L;
        long l12 = l10 ^ 0x7793FF4A22L;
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
            long l11 = l10 ^ 0x49F996458B1L;
            long l12 = l10 ^ 0x24F52DF790EL;
            double d9 = 0.0;
            String[] stringArray = g;
            CallSite callSite = StringDecryptor.a("r", (long)4218749874582448891L, (long)l);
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
        long l10 = (l = j ^ l) ^ 0x48B87E2D46E4L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return this.b + this.d * 0.5 - this.b(objectArray2) * 0.5;
    }

    private double d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x505560843075L;
        long l12 = l10 ^ 0x2672ABBFF2L;
        long l13 = l10 ^ 0x423105EC2DEL;
        int n = (int)(l13 >>> 32);
        int n10 = (int)(l13 << 32 >>> 48);
        int n11 = (int)(l13 << 48 >>> 48);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        double d = q6.a(objectArray2).h(objectArray3);
        double d9 = d + hS.a * 6.0;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = (int)((short)n11);
        objectArray4[1] = (int)((short)n10);
        objectArray4[0] = n;
        return d + hS.a * 5.0 + d9 + hS.a * 5.0 + this.a(objectArray4);
    }

    private double e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = j ^ l) ^ 0x28C3F14F1795L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return this.c + (this.e - this.d(objectArray2)) * 0.5;
    }

    private double f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x2E29DB77FD5FL;
        long l12 = l10 ^ 0x56BF4ABCDABFL;
        long l13 = l10 ^ 0x7E5AC95872D8L;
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void g(Object[] objectArray) {
        iC iC2;
        long l;
        block5: {
            block6: {
                long l10 = (Long)objectArray[0];
                l = (l10 = j ^ l10) ^ 0x64457B4BFFE8L;
                CallSite callSite = StringDecryptor.a("r", (long)-8577009069722871665L, (long)l10);
                iC2 = this;
                if (callSite != false) break block5;
                if (!iC2.i.isEmpty()) break block6;
                return;
            }
            iC2 = this;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        iC2.h(objectArray2);
    }

    private void h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x18E4314252FDL;
        long l12 = l10 ^ 0x1F5542E5942CL;
        try {
            this.h.setValue(Double.parseDouble(this.i));
            iC.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
        }
        catch (Exception exception) {
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = new Object[0];
            objectArray2[1] = l11;
            objectArray2[0] = "Error setting value";
            ChatUtility.h(objectArray2);
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l12;
        objectArray3[0] = null;
        wo.j.a(objectArray3);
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
        long l = j ^ 0x27C89BF73621L;
        long l10 = l ^ 0x79F0A83BFC2AL;
        Object[] objectArray = new Object[2];
        objectArray[1] = (int)((char)n);
        objectArray[0] = l10;
        this.d(objectArray);
    }

    static {
        j = 4891716761358L;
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

