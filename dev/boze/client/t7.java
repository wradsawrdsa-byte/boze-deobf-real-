/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import java.math.BigDecimal;
import java.math.RoundingMode;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class t7 {
    private static final long a = 102898744771462L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static double a(Object[] objectArray) {
        double d;
        double d9;
        long l = (Long)objectArray[0];
        double d10 = (Double)objectArray[1];
        double d11 = (Double)objectArray[2];
        l = a ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-7733798359629803586L, (long)l);
        double d12 = d11 - 0.5;
        double d13 = d12 == 0.0 ? 0 : (d12 < 0.0 ? -1 : 1);
        if (callSite != null) {
            double d14;
            block24: {
                try {
                    if (d13 >= 0) break block24;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d15 = d10 + d11 - Math.ceil(d10);
                double d16 = d15 == 0.0 ? 0 : (d15 > 0.0 ? 1 : -1);
                if (d16 >= 0) {
                    return Math.ceil(d10);
                }
            }
            d13 = (d14 = d11 - 0.5) == 0.0 ? 0 : (d14 < 0.0 ? -1 : 1);
        }
        if (d13 < 0) {
            try {
                d9 = d10 - d11;
                d = Math.floor(d10);
                if (callSite == null) return d9 * d;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (d9 <= d) {
                return Math.floor(d10);
            }
        }
        d9 = d11;
        d = Math.round(d10 * (1.0 / d11));
        return d9 * d;
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static float b(Object[] objectArray) {
        float f;
        float f5 = ((Float)objectArray[0]).floatValue();
        float f10 = ((Float)objectArray[1]).floatValue();
        long l = (Long)objectArray[2];
        l = a ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)8849296522680967645L, (long)l);
        double d = (double)f10 - 0.5;
        double d9 = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
        if (callSite != null) {
            double d10;
            block24: {
                try {
                    if (d9 >= 0) break block24;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d11 = (double)(f5 + f10) - Math.ceil(f5);
                double d12 = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
                if (d12 >= 0) {
                    return (float)Math.ceil(f5);
                }
            }
            d9 = (d10 = (double)f10 - 0.5) == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
        }
        if (d9 < 0) {
            try {
                f = f5 - f10;
                if (callSite == null) return f;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if ((double)f <= Math.floor(f5)) {
                return (float)Math.floor(f5);
            }
        }
        f = f10 * (float)Math.round(f5 * (1.0f / f10));
        return f;
    }
}

