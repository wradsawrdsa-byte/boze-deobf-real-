/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class d7
extends Enum {
    public static final d7 North;
    public static final d7 South;
    public static final d7 East;
    public static final d7 West;
    public final String name;
    public final String axis;
    private static final /* synthetic */ d7[] a;
    private static final long b;

    public static d7[] values() {
        return (d7[])a.clone();
    }

    public static d7 valueOf(String string) {
        return Enum.valueOf(d7.class, string);
    }

    /*
     * WARNING - void declaration
     */
    private d7() {
        Object var3_2 = null;
        Object var4_1 = null;
        // pseudo: void var4_1;
        // pseudo: void var3_2;
        // pseudo: void var2_-1;
        // pseudo: void var1_-1;
        this.name = var3_2;
        this.axis = var4_1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static d7 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        l = b ^ l;
        float f5 = f % 360.0f;
        CallSite callSite = StringDecryptor.a("r", (long)-7212500681421254168L, (long)l);
        float f10 = f5 - 0.0f;
        float f11 = f10 == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1);
        if (callSite == null) {
            float f12;
            if (f11 < 0) {
                f5 += 360.0f;
            }
            f11 = (f12 = f5 - 315.0f) == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1);
        }
        if (callSite == null) {
            try {
                if (f11 >= 0) return South;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            float f13 = f5 - 45.0f;
            f11 = f13 == 0.0f ? 0 : (f13 < 0.0f ? -1 : 1);
        }
        if (callSite == null) {
            try {
                if (f11 < 0) {
                    return South;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            float f14 = f5 - 135.0f;
            f11 = f14 == 0.0f ? 0 : (f14 < 0.0f ? -1 : 1);
        }
        if (callSite == null) {
            try {
                if (f11 < 0) {
                    return West;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            float f15 = f5 - 225.0f;
            f11 = f15 == 0.0f ? 0 : (f15 < 0.0f ? -1 : 1);
        }
        if (f11 >= 0) return East;
        return North;
    }

    // removed duplicate method

    static {
        b = 113606664303426L;
        North = new d7("North", 0, "North", "Z-");
        South = new d7("South", 1, "South", "Z+");
        East = new d7("East", 2, "East", "X+");
        West = new d7("West", 3, "West", "X-");
        a = d7.a(new Object[0]);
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

