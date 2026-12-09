/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;

public interface uP {
    public static final long c = 18604730452508L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    default public boolean m(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = c ^ l;
        long l11 = l10 ^ 0x6A1D388C2BADL;
        long l12 = l10 ^ 0x50BDAA9A9013L;
        CallSite callSite = StringDecryptor.a("r", (long)6209024238496046769L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        boolean bl = this.o(objectArray2);
        if (callSite == false) return bl;
        try {
            if (bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        boolean bl2 = this.p(objectArray3);
        if (bl2) return true;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    default public boolean n(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = c ^ l;
        long l11 = l10 ^ 0x1D3C07AAA53EL;
        long l12 = l10 ^ 0x1A112EEEABDAL;
        CallSite callSite = StringDecryptor.a("r", (long)8696984694146870763L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        boolean bl = this.m(objectArray2);
        if (callSite != false) return bl;
        try {
            if (bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l12;
        boolean bl2 = this.q(objectArray3);
        if (bl2) return true;
        return false;
    }

    public boolean o(Object[] var1);

    public boolean p(Object[] var1);

    public boolean q(Object[] var1);
}

