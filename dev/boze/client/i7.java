/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dv_;
import java.lang.invoke.CallSite;

public class i7 {
    public dv_ a;
    public Runnable b;
    public BooleanOption c;
    public double d;
    public double e;
    public double f;
    private static final long g = 61260162768753L;

    public i7(dv_ dv_2, Runnable runnable, BooleanOption booleanOption) {
        this.a = dv_2;
        this.b = runnable;
        this.c = booleanOption;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = g ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-5136130535994151128L, (long)l);
        BooleanOption booleanOption = this.c;
        if (callSite != null) {
            try {
                if (booleanOption == null) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            booleanOption = this.c;
        }
        boolean bl = booleanOption.a();
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    }
}

