/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client;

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
import dev.boze.client.rv_;
import dev.boze.client.th_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;
import java.util.function.IntConsumer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;
import org.lwjgl.glfw.GLFW;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class iF
extends iw_ {
    private static final String[] g;
    private final rv_ h;
    private String i;
    private String j;
    private int k;
    private static final long m;
    private static final Map p;

    public iF(long l, rv_ rv_2) {
        long l10 = l = m ^ l;
        long l11 = l10 ^ 0x43967ED2121L;
        long l12 = l10 ^ 0x35CC98016580L;
        long l13 = l10 ^ 0xB28590DD4D0L;
        super(l13, rv_2.a, 0.18, 0.14);
        this.k = 0;
        this.h = rv_2;
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = rv_2.a()[rv_2.a(objectArray)];
        this.i = ji_.a(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l12;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = rv_2.a()[rv_2.b(objectArray3)];
        this.j = ji_.a(objectArray4);
    }

    private double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = m ^ l;
        long l11 = l10 ^ 0x418575167FEEL;
        long l12 = l10 ^ 0x11F66739F069L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        return q6.a(objectArray2).h(objectArray3) + hS.a * 6.0;
    }

    private double b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = m ^ l;
        long l11 = l10 ^ 0x41729B68B34BL;
        long l12 = l10 ^ 0x110189473CCCL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        return q6.a(objectArray2).h(objectArray3) + hS.a * 6.0;
    }

    private double c(Object[] objectArray) {
        double d;
        block2: {
            long l = (Long)objectArray[0];
            long l10 = l = m ^ l;
            long l11 = l10 ^ 0x1249E24E5DD0L;
            long l12 = l10 ^ 0x149929F57C6FL;
            double d9 = 0.0;
            CallSite callSite = StringDecryptor.a("r", (long)4551327390927379945L, (long)l);
            for (String string : g) {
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

    private double d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = m ^ l) ^ 0x529EE28335D7L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return this.b + this.d * 0.5 - this.c(objectArray2) * 0.5;
    }

    private double e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = m ^ l;
        long l11 = l10 ^ 0x2571973CF0BL;
        long l12 = l10 ^ 0x487D2C8EEB4L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = "Min";
        objectArray3[0] = l11;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l12;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = "Max";
        objectArray5[0] = l11;
        return Math.max(q6.a(objectArray2).f(objectArray3), q6.a(objectArray4).f(objectArray5));
    }

    private double f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = m ^ l;
        long l11 = l10 ^ 0x3D396AF792CAL;
        long l12 = l10 ^ 0x5548599970D5L;
        long l13 = l10 ^ 0x4556A2A4E20EL;
        long l14 = l10 ^ 0x3BE9A14CB375L;
        String string = "Set range for " + this.a;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l13;
        double d = this.c(objectArray2) + 2.0 * (this.e(objectArray3) + hS.a * 4.0);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l14;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = string;
        objectArray5[0] = l11;
        return Math.max(q6.a(objectArray4).f(objectArray5), d);
    }

    private double g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = m ^ l;
        long l11 = l10 ^ 0x5C5EE5935033L;
        long l12 = l10 ^ 0x6714AFDB5CB7L;
        long l13 = l10 ^ 0xC2DF7BCDFB4L;
        long l14 = l10 ^ 0x67E341A59012L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l13;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        double d = q6.a(objectArray2).h(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l14;
        double d9 = this.a(objectArray4);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l12;
        return d + hS.a * 5.0 + (2.0 * d9 + hS.a * 4.0) + hS.a * 5.0 + this.b(objectArray5);
    }

    private double h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = m ^ l) ^ 0x4C55C6B4F337L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return this.c + (this.e - this.g(objectArray2)) * 0.5;
    }

    private double i(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = m ^ l;
        long l11 = l10 ^ 0x31334F6C3020L;
        long l12 = l10 ^ 0x61405D43BFA7L;
        long l13 = l10 ^ 0x21386C4B9324L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l13;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l12;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l11;
        return this.h(objectArray2) + q6.a(objectArray3).h(objectArray4) + hS.a * 5.0;
    }

    private double j(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = m ^ l;
        long l11 = l10 ^ 0x5C37FF7A1D11L;
        long l12 = l10 ^ 0x2C81C50052DFL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        return this.i(objectArray2) + this.a(objectArray3) + hS.a * 4.0;
    }

    private double k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = m ^ l;
        long l11 = l10 ^ 0x73F2D5DDA620L;
        long l12 = l10 ^ 0x344EFA7E9EEL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        return this.i(objectArray2) + 2.0 * this.a(objectArray3) + hS.a * 4.0 + hS.a * 5.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Unable to fully structure code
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    // removed duplicate method

    private /* synthetic */ void lambda$keyPressed$0(int n) {
        long l = m ^ 0x1337223FCB36L;
        long l10 = l ^ 0x334531D989FCL;
        Object[] objectArray = new Object[2];
        objectArray[1] = (int)((char)n);
        objectArray[0] = l10;
        this.d(objectArray);
    }

    static {
        m = 134384445341647L;
        p = new HashMap(13);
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

