/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.g7;
import java.lang.invoke.CallSite;
import java.util.concurrent.ThreadLocalRandom;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class g_
extends g7 {
    private int a = 0;
    private long c = System.currentTimeMillis();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public int a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        CallSite callSite = StringDecryptor.a("r", (long)4146794320339428223L, (long)l);
        double d9 = ThreadLocalRandom.current().nextDouble(1.0) - Math.sqrt((double)this.a + 4.0) / 3.0;
        int n = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
        if (callSite == null) {
            block6: {
                try {
                    if (n <= 0) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                ++this.a;
                return 0;
            }
            n = (int)Math.round((double)(System.currentTimeMillis() - this.c) / (1000.0 / (d + (double)this.a)));
        }
        double d10 = n;
        this.c += (long)((double)d10 * (1000.0 / (d + (double)this.a)));
        this.a = 0;
        return (int)d10;
    }

    // removed duplicate method
}

