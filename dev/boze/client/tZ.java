/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;

public class tZ {
    private static final long a = 117472905674590L;

    private static double a(Object[] objectArray) {
        double d;
        double d9;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                d9 = (Double)objectArray[1];
                l = a ^ l;
                double d10 = d9;
                d9 %= Math.PI * 2;
                CallSite callSite = StringDecryptor.a("r", (long)-745028183295840581L, (long)l);
                double d11 = Math.abs(d9) - Math.PI;
                d = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
                if (callSite == null) break block5;
                if (d <= 0) break block6;
                d9 -= Math.PI * 2;
            }
            double d12 = Math.abs(d9) - 1.5707963267948966;
            d = d12 == 0.0 ? 0 : (d12 > 0.0 ? 1 : -1);
        }
        if (d > 0) {
            d9 = Math.PI - d9;
        }
        return d9;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static double b(Object[] objectArray) {
        double d;
        double d9;
        double d10;
        block5: {
            long l = (Long)objectArray[0];
            d10 = (Double)objectArray[1];
            long l10 = (l = a ^ l) ^ 0x51EC25EFDDE2L;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = d10;
            objectArray2[0] = l10;
            d10 = tZ.a(objectArray2);
            CallSite callSite = StringDecryptor.a("r", (long)1663266337369148423L, (long)l);
            d9 = Math.abs(d10);
            d = 0.7853981633974483;
            if (callSite == null) return Math.cos(d9 - d);
            if (!(d9 <= d)) break block5;
            return Math.sin(d10);
        }
        d9 = 1.5707963267948966;
        d = d10;
        return Math.cos(d9 - d);
    }

    public static double c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        long l10 = (l = a ^ l) ^ 0x5239145493B0L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = d + 1.5707963267948966;
        objectArray2[0] = l10;
        return tZ.b(objectArray2);
    }
}

