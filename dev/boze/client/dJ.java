/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class dJ
extends Enum {
    public static final dJ Press;
    public static final dJ Repeat;
    public static final dJ Release;
    private static final /* synthetic */ dJ[] a;
    private static final long b;

    public static dJ[] values() {
        return (dJ[])a.clone();
    }

    public static dJ valueOf(String string) {
        return Enum.valueOf(dJ.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private dJ() {
        // pseudo: void var2_-1;
        // pseudo: void var1_-1;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static dJ a(Object[] objectArray) {
        int n;
        block7: {
            int n10;
            block8: {
                long l = (Long)objectArray[0];
                n10 = (Integer)objectArray[1];
                l = b ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)6476180720436129056L, (long)l);
                n = n10;
                if (callSite == null) break block7;
                if (n != 1) break block8;
                return Press;
            }
            n = n10;
        }
        if (n != 0) return Repeat;
        return Release;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    static {
        b = 19592258008734L;
        Press = new dJ("Press", 0);
        Repeat = new dJ("Repeat", 1);
        Release = new dJ("Release", 2);
        a = dJ.a(new Object[0]);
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

