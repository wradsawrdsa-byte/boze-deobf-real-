/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class j__
extends Enum {
    public static final j__ NONE;
    public static final j__ SINGLE_SAFE;
    public static final j__ SINGLE_UNSAFE;
    public static final j__ DOUBLE_SAFE;
    public static final j__ DOUBLE_UNSAFE;
    private static final j__[] a;
    private static final long b;

    public static j__[] values() {
        return (j__[])a.clone();
    }

    public static j__ valueOf(String string) {
        return Enum.valueOf(j__.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private j__() {
        // pseudo: void var2_-1;
        // pseudo: void var1_-1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-4740275184086819935L, (long)l);
        j__ j__2 = this;
        j__ j__3 = SINGLE_SAFE;
        if (callSite != null) {
            try {
                if (j__2 == j__3) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            j__2 = this;
            j__3 = DOUBLE_SAFE;
        }
        if (j__2 == j__3) return true;
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)5862328796886545613L, (long)l);
        j__ j__2 = this;
        j__ j__3 = DOUBLE_SAFE;
        if (callSite != null) {
            try {
                if (j__2 == j__3) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            j__2 = this;
            j__3 = DOUBLE_UNSAFE;
        }
        if (j__2 == j__3) return true;
        return false;
    }

    // removed duplicate method

    static {
        b = 46280233455561L;
        NONE = new j__("NONE", 0);
        SINGLE_SAFE = new j__("SINGLE_SAFE", 1);
        SINGLE_UNSAFE = new j__("SINGLE_UNSAFE", 2);
        DOUBLE_SAFE = new j__("DOUBLE_SAFE", 3);
        DOUBLE_UNSAFE = new j__("DOUBLE_UNSAFE", 4);
        a = j__.a(new Object[0]);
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

