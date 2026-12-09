/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.hS;
import dev.boze.client.iw_;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class iE
extends iw_ {
    private static final String[] g;
    private final String[] h;
    private final Runnable i;
    private static final long j;

    public iE(String string, long l, String[] stringArray, Runnable runnable) {
        long l10 = (l = j ^ l) ^ 0x3CE537879FAFL;
        super(l10, string, 0.18, 0.13);
        this.h = stringArray;
        this.i = runnable;
    }

    private double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0xEDC699E7156L;
        long l12 = l10 ^ 0x5EAF7BB1FED1L;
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
            long l11 = l10 ^ 0x5BB68C97A510L;
            long l12 = l10 ^ 0x5D66472C84AFL;
            double d9 = 0.0;
            String[] stringArray = g;
            int n = stringArray.length;
            CallSite callSite = StringDecryptor.a("r", (long)-4041459658007599831L, (long)l);
            for (int i = 0; i < n; ++i) {
                String string = stringArray[i];
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l12;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = string;
                objectArray3[0] = l11;
                d = d9 + (q6.a(objectArray2).f(objectArray3) + hS.a * 6.0);
                if (callSite != false) {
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
        long l10 = (l = j ^ l) ^ 0x80CDEA6E662L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return this.b + this.d * 0.5 - this.b(objectArray2) * 0.5;
    }

    private double d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x8AA0EF73B10L;
        long l12 = l10 ^ 0x58D91CD8B497L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        return q6.a(objectArray2).h(objectArray3) + hS.a * 2.0;
    }

    private double e(Object[] objectArray) {
        double d;
        block4: {
            long l = (Long)objectArray[0];
            long l10 = l = j ^ l;
            long l11 = l10 ^ 0x3853CB6E48C6L;
            long l12 = l10 ^ 0x5B4DC0937406L;
            long l13 = l10 ^ 0x5D9D0B2855B9L;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l11;
            d = this.b(objectArray2);
            String[] stringArray = this.h;
            int n = stringArray.length;
            CallSite callSite = StringDecryptor.a("r", (long)1657281927048492095L, (long)l);
            for (int i = 0; i < n; ++i) {
                String string = stringArray[i];
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l13;
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = string;
                objectArray4[0] = l12;
                d = Math.max(d, q6.a(objectArray3).f(objectArray4));
                if (callSite != false) {
                    continue;
                }
                break block4;
            }
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l13;
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = this.a;
            objectArray6[0] = l12;
            d = Math.max(d, q6.a(objectArray5).f(objectArray6));
        }
        return d;
    }

    private double f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x108BA49D35BFL;
        long l12 = l10 ^ 0x40F8B6B2BA38L;
        long l13 = l10 ^ 0x26FF4A69DD39L;
        long l14 = l10 ^ 0x20892D00977FL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        double d = q6.a(objectArray2).h(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l14;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l13;
        return d + hS.a * 5.0 + (double)this.h.length * this.d(objectArray4) + hS.a * 5.0 + this.a(objectArray5);
    }

    private double g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = j ^ l) ^ 0x4C1E004C5A4CL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return this.c + (this.e - this.f(objectArray2)) * 0.5;
    }

    private double h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0xCAF3598382EL;
        long l12 = l10 ^ 0x503A914957DDL;
        long l13 = l10 ^ 0x5CDC27B7B7A9L;
        long l14 = l10 ^ 0x3CADBC059AEEL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l13;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        double d = q6.a(objectArray2).h(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l12;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l14;
        return this.g(objectArray4) + d + hS.a * 5.0 + (double)this.h.length * this.d(objectArray5) + hS.a * 5.0;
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
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        j = 62296477571536L;
        g = new String[]{"Cancel", "Confirm"};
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

