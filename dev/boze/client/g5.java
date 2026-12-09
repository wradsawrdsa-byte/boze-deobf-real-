/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.ModeOption;
import dev.boze.client.StringDecryptor;
import dev.boze.client.e__;
import dev.boze.client.f__;
import dev.boze.client.g7;
import dev.boze.client.g8;
import dev.boze.client.g9;
import dev.boze.client.g_;
import dev.boze.client.rE;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class g5 {
    private final ModeOption a;
    private final rE b;
    private final BooleanOption c;
    private double d;
    private int e;
    private f__ f;
    private int g;
    private int h;
    private static final double[][] i;
    private double j;
    private double k;
    private final g7[] l;
    private static final long m;
    private static final Map p;

    public g5(ModeOption modeOption, rE rE2, BooleanOption booleanOption, FloatOption floatOption, long l) {
        long l10 = l = m ^ l;
        long l11 = l10 ^ 0x776BC421DAD8L;
        long l12 = l10 ^ 0x5D1A81542EC2L;
        this.e = 0;
        this.f = f__.FOCUSED;
        this.g = 0;
        this.h = 0;
        this.j = Math.random() * 1000.0;
        this.k = 0.0;
        this.a = modeOption;
        this.b = rE2;
        this.c = booleanOption;
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        double d = Math.min(rE2.a(objectArray), rE2.b(objectArray2));
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l12;
        double d9 = Math.max(rE2.a(objectArray3), rE2.b(objectArray4));
        this.d = d + (d9 - d) * Math.random();
        this.l = new g7[]{new g8(), new g9(floatOption), new g_()};
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int a(Object[] objectArray) {
        int n;
        block8: {
            boolean bl;
            long l;
            block9: {
                block7: {
                    l = (Long)objectArray[0];
                    long l10 = l = m ^ l;
                    long l11 = l10 ^ 0x39B36C973ABDL;
                    long l12 = l10 ^ 0x1DB8BE13DE11L;
                    CallSite callSite = StringDecryptor.a("r", (long)-1880165197095525878L, (long)l);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l11;
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l12;
                    objectArray3[0] = this.a(objectArray2);
                    int n10 = this.l[((e__)this.a.a()).ordinal()].a(objectArray3);
                    int n11 = this.c.a().booleanValue();
                    if (callSite == null) {
                        n11 = n11 != 0 ? 1 : 2;
                    }
                    n = Mth.clamp(n10, 0, n11);
                    if (callSite == null) break block8;
                    try {
                        if (StringDecryptor.a("r", (long)-1846005070840654635L, (long)l) == false) break block7;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    bl = false;
                    break block9;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)-1764929029390801664L, (long)l);
        }
        return n;
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double b(Object[] objectArray) {
        double d;
        e__ e__2 = (e__)((Object)objectArray[0]);
        double d9 = (Double)objectArray[1];
        double d10 = (Double)objectArray[2];
        long l = (Long)objectArray[3];
        long l10 = l = m ^ l;
        long l11 = l10 ^ 0x524D6EAE5A29L;
        long l12 = l10 ^ 0x22CB8BEACL;
        long l13 = l10 ^ 0x46FC097C05D3L;
        long l14 = l10 ^ 0x69376EE25D9FL;
        double d11 = d10 - d9;
        double d12 = (d9 + d10) / 2.0;
        ++this.e;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        this.b(objectArray2);
        ++this.g;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l12;
        objectArray3[1] = d12;
        objectArray3[0] = d11;
        double d13 = this.c(objectArray3);
        switch (e__2) {
            case Normal: 
            case Dynamic: {
                Object[] objectArray4 = new Object[6];
                objectArray4[5] = d12;
                objectArray4[4] = d11;
                objectArray4[3] = d10;
                objectArray4[2] = l13;
                objectArray4[1] = d9;
                objectArray4[0] = d13;
                d = this.e(objectArray4);
                return d;
            }
        }
        Object[] objectArray5 = new Object[5];
        objectArray5[4] = l14;
        objectArray5[3] = d11;
        objectArray5[2] = d10;
        objectArray5[1] = d9;
        objectArray5[0] = d13;
        d = this.d(objectArray5);
        return d;
    }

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
    private void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = m ^ l;
        int n = this.f.ordinal();
        double d = Math.random();
        CallSite callSite = StringDecryptor.a("r", (long)5694375010163296484L, (long)l);
        double d9 = 0.0;
        int n10 = 0;
        do {
            block7: {
                if (n10 >= i[n].length) return;
                d9 += i[n][n10];
                if (callSite != null) continue;
                try {
                    if (!(d <= d9)) break block7;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                this.f = f__.values()[n10];
                this.g = 0;
                this.h = 5 + (int)(Math.random() * 10.0);
                return;
            }
            ++n10;
        } while (callSite == null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private double d(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        double d10 = (Double)objectArray[2];
        double d11 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        long l10 = l = m ^ l;
        long l11 = l10 ^ 0x7D0D5A993B0CL;
        long l12 = l10 ^ 0x6DD28D82CC27L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l12;
        objectArray2[1] = (double)this.e * 0.05;
        objectArray2[0] = d11 * 0.03;
        double d12 = d + this.k(objectArray2);
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = d10;
        objectArray3[2] = d9;
        objectArray3[1] = l11;
        objectArray3[0] = d12;
        return this.j(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double e(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        double d10 = (Double)objectArray[3];
        double d11 = (Double)objectArray[4];
        double d12 = (Double)objectArray[5];
        long l10 = l = m ^ l;
        long l11 = l10 ^ 0x52C63D076340L;
        long l12 = l10 ^ 0x4219EA1C946BL;
        double d13 = d;
        CallSite callSite = StringDecryptor.a("r", (long)-7061605357999957534L, (long)l);
        g5 g52 = this;
        if (callSite == null) {
            block10: {
                try {
                    if (g52.f != f__.ERRATIC) break block10;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                double d14 = Math.random();
                double d15 = 0.25;
                if (d14 < d15) {
                    d13 *= 1.2 + Math.random() * 0.15;
                }
            }
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l12;
            objectArray2[1] = (double)this.e * 0.08;
            objectArray2[0] = d11 * 0.04;
            d13 += this.k(objectArray2);
            g52 = this;
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = d10;
        objectArray3[2] = d9;
        objectArray3[1] = l11;
        objectArray3[0] = d13;
        return g52.j(objectArray3);
    }

    /*
     * Unable to fully structure code
     */
    private double f(Object[] var1_1) {
        Object v0 = null;
        Object v2 = null;
        Object var11_8 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        Object var5_4 = null;
        Object var5_5 = null;
        Object var7_6 = null;
        Object var9_7 = null;
        block5: {
            var2_2 = (Long)var1_1[0];
            var2_2 = g5.m ^ var2_2;
            var4_3 = StringDecryptor.a("r", (long)5700446647121807614L, (long)var2_2);
            v0 = this.k;
            if (var4_3 == null) {
                if (v0 == 0.0) break block5;
            }
            // pseudo: GOTO lbl19
            var5_4 = this.k;
            this.k = 0.0;
            return var5_4;
        }
        block2: while (true) {
            v0 = Math.random();
lbl19:
            // 2 sources

            var5_5 = v0;
            var7_6 = Math.random();
            v2 = var5_5;
            do {
                if (v2 <= 4.9E-324) continue block2;
                var9_7 = Math.sqrt(-2.0 * Math.log(var5_5)) * Math.cos(6.283185307179586 * var7_6);
                this.k = var11_8 = Math.sqrt(-2.0 * Math.log(var5_5)) * Math.sin(6.283185307179586 * var7_6);
                v2 = var9_7;
            } while (var4_3 != null);
            break;
        }
        return v2;
    }

    private double g(Object[] objectArray) {
        double d = (Double)objectArray[0];
        int n = (int)Math.floor(d);
        double d9 = d - (double)n;
        double d10 = d9 * d9 * (3.0 - 2.0 * d9);
        double d11 = Math.sin((double)n * 0.5 + this.j) * 2.0 - 1.0;
        double d12 = Math.sin((double)(n + 1) * 0.5 + this.j) * 2.0 - 1.0;
        return d11 + d10 * (d12 - d11);
    }

    private double h(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = m ^ l) ^ 0x56F381C6B195L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        double d9 = this.f(objectArray2) * 0.3;
        double d10 = (Math.random() - 0.5) * 0.7;
        return (d9 + d10) * d;
    }

    private double i(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        double d9 = (Double)objectArray[2];
        long l10 = l = m ^ l;
        long l11 = l10 ^ 0x24BC7F2FD261L;
        long l12 = l10 ^ 0xDDB7147D1A8L;
        double d10 = d9 - d;
        double d11 = (d + d9) / 2.0;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = d10 * 0.3;
        double d12 = this.h(objectArray2);
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = d9;
        objectArray3[2] = d;
        objectArray3[1] = l12;
        objectArray3[0] = d11 + d12;
        return this.j(objectArray3);
    }

    private double j(Object[] objectArray) {
        double d;
        CallSite callSite;
        double d9;
        long l;
        double d10;
        double d11;
        block9: {
            block10: {
                double d12;
                double d13;
                block11: {
                    d11 = (Double)objectArray[0];
                    long l10 = (Long)objectArray[1];
                    d13 = (Double)objectArray[2];
                    d10 = (Double)objectArray[3];
                    l = (l10 = m ^ l10) ^ 0xDDB7147D1A8L;
                    d9 = d10 - d13;
                    callSite = StringDecryptor.a("r", (long)3341796429542287746L, (long)l10);
                    d = d11 == d13 ? 0 : (d11 < d13 ? -1 : 1);
                    if (callSite != null) break block9;
                    if (d >= 0) break block10;
                    d12 = d13 - d11;
                    if (!(d12 > d9)) break block11;
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = 0.5;
                    objectArray2[1] = 0.1;
                    objectArray2[0] = l;
                    d12 = d9 * this.i(objectArray2);
                }
                return d13 + d12;
            }
            d = d11 == d10 ? 0 : (d11 > d10 ? 1 : -1);
        }
        if (d > 0) {
            double d14;
            double d15;
            block12: {
                double d16;
                block13: {
                    d16 = d11 - d10;
                    d15 = d16;
                    d14 = d9;
                    if (callSite != null) break block12;
                    if (!(d15 > d14)) break block13;
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = 0.5;
                    objectArray3[1] = 0.1;
                    objectArray3[0] = l;
                    d16 = d9 * this.i(objectArray3);
                }
                d15 = d10;
                d14 = d16;
            }
            return d15 - d14;
        }
        return d11;
    }

    private double k(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = (l = m ^ l) ^ 0x6F4B58B54577L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = d9 + this.j;
        double d10 = this.g(objectArray2) * 0.4;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l10;
        double d11 = this.f(objectArray3) * 0.3;
        double d12 = (Math.random() - 0.5) * 0.3;
        return (d10 + d11 + d12) * d;
    }

    static {
        m = 4075385312032L;
        p = new HashMap(13);
        i = new double[][]{{0.65, 0.08, 0.08, 0.1, 0.09}, {0.12, 0.6, 0.08, 0.12, 0.08}, {0.1, 0.08, 0.6, 0.12, 0.1}, {0.15, 0.1, 0.08, 0.6, 0.07}, {0.08, 0.08, 0.08, 0.08, 0.68}};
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

