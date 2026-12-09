/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.t7;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class tg_
implements MinecraftAccess {
    private final float[] a = new float[20];
    private final int[] b = new int[20];
    private int c = 0;
    private long d = -1L;
    private int e = 0;
    private static final long f = 55736778504782L;
    private static final Map i = new HashMap(13);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        long l;
        block22: {
            tg_ tg_2;
            block21: {
                long l10;
                int n;
                block20: {
                    n = (Integer)objectArray[0];
                    l10 = (Long)objectArray[1];
                    long l11 = (l10 = f ^ l10) ^ 0x5A4D69DD6A78L;
                    l = System.currentTimeMillis();
                    CallSite callSite = StringDecryptor.a("r", (long)-2260491336853646239L, (long)l10);
                    try {
                        if (this.d == 0L) break block20;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    long l12 = l - this.d - 0L;
                    long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
                    if (l13 <= 0) break block20;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l11;
                    this.b(objectArray2);
                }
                if (this.d == 0L) break block21;
                float f = l - this.d;
                int n10 = this.c % this.a.length;
                this.a[n10] = f;
                this.b[n10] = n;
                tg_2 = this;
                if (l10 < 0L) break block22;
                try {
                    if (tg_2.e >= this.a.length) break block21;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                ++this.e;
            }
            ++this.c;
            tg_2 = this;
        }
        tg_2.d = l;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    public void b(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            l = f ^ l;
            int n = 0;
            CallSite callSite = StringDecryptor.a("r", (long)-5721972966392937385L, (long)l);
            block2: while (n < this.a.length) {
                this.a[n] = 0.0f;
                this.b[n] = 0;
                ++n;
                do {
                    CallSite callSite2 = callSite;
                    if (l >= 0L) {
                        if (callSite2 == null) break block6;
                        callSite2 = callSite;
                    }
                    if (callSite2 != null) continue block2;
                } while (l <= 0L);
                break;
            }
            this.c = 0;
            this.d = 0L;
            this.e = 0;
        }
    }
}

