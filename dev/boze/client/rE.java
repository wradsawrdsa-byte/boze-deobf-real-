/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class rE
extends Option {
    private final int[] n;
    private final int[] o;
    private int p;
    public final int q;
    public final int r;
    public final int s;
    public final boolean t;
    private static final long u = 109927820130360L;
    private static final Map B = new HashMap(13);

    public rE(String string, int[] nArray, int n, int n10, int n11, String string2) {
        super(string, string2);
        this.n = nArray;
        this.o = (int[])nArray.clone();
        this.q = n;
        this.r = n10;
        this.s = n11;
        this.t = false;
        this.g(new Object[0]);
    }

    public rE(String string, int[] nArray, int n, int n10, int n11, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
        this.n = nArray;
        this.o = (int[])nArray.clone();
        this.q = n;
        this.r = n10;
        this.s = n11;
        this.t = false;
        this.g(new Object[0]);
    }

    public rE(int n, String string, long l, int[] nArray, int n10, int n11, int n12, String string2, Option option) {
        long l10 = ((long)n << 32 | l << 32 >>> 32) ^ u;
        long l11 = l10 ^ 0x556186904A84L;
        super(string, string2, option, l11);
        this.n = nArray;
        this.o = (int[])nArray.clone();
        this.q = n10;
        this.r = n11;
        this.s = n12;
        this.t = false;
        this.g(new Object[0]);
    }

    public rE(String string, int[] nArray, int n, int n10, int n11, long l, String string2, BooleanSupplier booleanSupplier, Option option) {
        long l10 = (l = u ^ l) ^ 0x2A6569FA0E25L;
        super(string, string2, l10, booleanSupplier, option);
        this.n = nArray;
        this.o = (int[])nArray.clone();
        this.q = n;
        this.r = n10;
        this.s = n11;
        this.t = false;
        this.g(new Object[0]);
    }

    public int[] a(Object[] objectArray) {
        return this.n;
    }

    // removed duplicate method

    public int b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = u ^ l) ^ 0x6EC11FB5C5D4L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return this.n[this.e(objectArray2)];
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int c(Object[] objectArray) {
        int n;
        block16: {
            int n10 = (Integer)objectArray[0];
            long l = (Long)objectArray[1];
            n = (Integer)objectArray[2];
            l = u ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)1582949409089310762L, (long)l);
            try {
                if (this.t) break block16;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            int n11 = n;
            int n12 = this.r;
            if (n11 > n12) {
                n = this.r;
            } else {
                int n13;
                try {
                    n13 = n;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (n13 < this.q) {
                    n = this.q;
                }
            }
        }
        this.n[n10] = n;
        return this.n[n10];
    }

    public int d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = u ^ l;
        int n = this.n[0] < this.n[1] ? 0 : 1;
        return n;
    }

    public int e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = u ^ l;
        int n = this.n[0] > this.n[1] ? 0 : 1;
        return n;
    }

    public int f(Object[] objectArray) {
        return this.p;
    }

    public int g(Object[] objectArray) {
        int n = this.p;
        int n10 = Math.min(this.n[0], this.n[1]);
        int n11 = Math.max(this.n[0], this.n[1]);
        this.p = (int)(Math.random() * (double)(n11 - n10 + 1) + (double)n10);
        return n;
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    @Override
    // removed duplicate method

    private static String b(byte[] byArray) {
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

