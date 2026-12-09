/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.StringDecryptor;
import dev.boze.client.lc_;
import dev.boze.client.t__;
import java.lang.invoke.CallSite;
import java.util.Objects;

public class rs_
extends BooleanOption {
    public final lc_ q;

    public rs_(lc_ lc_2, String string, boolean bl, String string2) {
        lc_ lc_3 = lc_2;
        Objects.requireNonNull(lc_3);
        this.q = lc_3;
        super(string, bl, string2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Boolean bl = (Boolean)objectArray[1];
        long l10 = l;
        long l11 = l10 ^ 0L;
        long l12 = l10 ^ 0x6B8B151D83C5L;
        CallSite callSite = StringDecryptor.a("r", (long)-5242058451895017500L, (long)l);
        Boolean bl2 = bl;
        if (callSite == false) {
            block6: {
                try {
                    if (!bl2.booleanValue()) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l12;
                objectArray2[0] = t__.Ghost;
                this.q.z.a(objectArray2);
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = false;
            objectArray3[0] = l11;
            bl2 = super.a(objectArray3);
        }
        return bl2;
    }
}

