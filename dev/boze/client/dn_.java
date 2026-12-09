/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.nY;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class dn_
extends Enum {
    public static final dn_ Low;
    public static final dn_ Medium;
    public static final dn_ High;
    public static final dn_ Ultra;
    private final int a;
    public final int minRadius;
    private static final dn_[] b;
    private static final long c;

    public static dn_[] values() {
        return (dn_[])b.clone();
    }

    public static dn_ valueOf(String string) {
        return Enum.valueOf(dn_.class, string);
    }

    /*
     * WARNING - void declaration
     */
    private dn_() {
        Object var3_2 = null;
        Object var4_1 = null;
        // pseudo: void var4_1;
        // pseudo: void var3_2;
        // pseudo: void var2_-1;
        // pseudo: void var1_-1;
        this.a = var3_2;
        this.minRadius = var4_1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int a(Object[] objectArray) {
        block5: {
            long l = (Long)objectArray[0];
            l = c ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-984166371388051957L, (long)l);
            int n = nY.x.A.a(new Object[0]);
            if (callSite != false) return n;
            try {
                if (n > 0) break block5;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            n = this.a;
            return n;
        }
        double d = 10.0 / (double)this.a;
        double d9 = (double)nY.x.A.a(new Object[0]).intValue() / d;
        return (int)d9;
    }

    // removed duplicate method

    static {
        c = 131568148000990L;
        long l = c ^ 0x1CD58361FA3EL;
        Low = new dn_("Low", 0, 1, 3);
        Medium = new dn_("Medium", 1, 2, 4);
        High = new dn_("High", 2, 3, 6);
        Ultra = new dn_("Ultra", 3, 0, 0);
        b = dn_.a(new Object[0]);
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

