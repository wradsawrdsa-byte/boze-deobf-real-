/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.qW;
import java.lang.invoke.CallSite;
import java.util.ArrayDeque;
import java.util.Queue;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class qV {
    private final Queue a = new ArrayDeque();
    private final qW b;
    private static final long d = 86995132532240L;

    public qV(qW qW2) {
        this.b = qW2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public synchronized Object a(Object[] objectArray) {
        boolean bl;
        Object object;
        long l;
        block13: {
            block12: {
                l = (Long)objectArray[0];
                l = d ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)-7919407694190987433L, (long)l);
                object = this.a;
                if (callSite == null) {
                    try {
                        if (object.size() > 0) {
                            return this.a.poll();
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    object = this.b.a();
                }
                if (callSite == null) return object;
                try {
                    if (StringDecryptor.a("r", (long)-7862855856986038187L, (long)l) == false) break block12;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = false;
                break block13;
            }
            bl = true;
        }
        StringDecryptor.a("r", (boolean)bl, (long)-7853824695984680576L, (long)l);
        return object;
    }

    // removed duplicate method

    static {
        long l = d ^ 0x72D41D22FA8DL;
        if (qV.b() != null) {
            int[] cfr_ignored_0 = new int[2];
        }
    }
}

