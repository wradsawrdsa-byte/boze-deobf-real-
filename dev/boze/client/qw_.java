/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class qw_ {
    private static final long a = 72159226358402L;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static float[] a(Object[] objectArray) {
        double d;
        double d9;
        double d10;
        int n;
        int n10;
        float[] fArray;
        int n11;
        int n12;
        int n13;
        block28: {
            block26: {
                int n14;
                block27: {
                    block25: {
                        n13 = (Integer)objectArray[0];
                        n12 = (Integer)objectArray[1];
                        long l = (Long)objectArray[2];
                        n11 = (Integer)objectArray[3];
                        l = a ^ l;
                        fArray = new float[3];
                        CallSite callSite = StringDecryptor.a("r", (long)-4201875850341926271L, (long)l);
                        try {
                            if (n13 <= n12) break block25;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        n14 = n13;
                        break block27;
                    }
                    n14 = n12;
                }
                if (n11 > (n10 = n14)) {
                    n10 = n11;
                }
                int n15 = n = n13 < n12 ? n13 : n12;
                if (n11 < n) {
                    n = n11;
                }
                d10 = (double)n10 / 255.0;
                try {
                    if (n10 == 0) break block26;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                d9 = (double)(n10 - n) / (double)n10;
                break block28;
            }
            d9 = 0.0;
        }
        if (d9 == 0.0) {
            d = 0.0;
        } else {
            double d11 = (double)(n10 - n13) / (double)(n10 - n);
            double d12 = (double)(n10 - n12) / (double)(n10 - n);
            double d13 = (double)(n10 - n11) / (double)(n10 - n);
            d = n13 == n10 ? d13 - d12 : (n12 == n10 ? 2.0 + d11 - d13 : 4.0 + d12 - d11);
            if ((d /= 6.0) < 0.0) {
                d += 1.0;
            }
        }
        fArray[0] = (float)d;
        fArray[1] = (float)d9;
        fArray[2] = (float)d10;
        return fArray;
    }

    // removed duplicate method
}

