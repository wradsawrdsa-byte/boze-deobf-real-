/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.go_;
import java.lang.invoke.CallSite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

public class gq_
extends go_ {
    private static final gq_ h;
    public boolean i = false;
    public boolean j = false;
    private static final long k;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static gq_ a(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    BlockPos blockPos = (BlockPos)objectArray[0];
                    Direction direction = (Direction)objectArray[1];
                    int n = (Integer)objectArray[2];
                    l = (Long)objectArray[3];
                    float f = ((Float)objectArray[4]).floatValue();
                    boolean bl2 = (Boolean)objectArray[5];
                    l = k ^ l;
                    gq_.h.c = blockPos;
                    gq_.h.d = direction;
                    gq_.h.e = n;
                    CallSite callSite = StringDecryptor.a("r", (long)4858571762288114020L, (long)l);
                    gq_.h.f = f;
                    gq_.h.i = false;
                    gq_.h.j = bl2;
                    h.b(new Object[]{false});
                    if (callSite != false) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)4691677808134429332L, (long)l) == false) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)4738786963362300738L, (long)l);
        }
        return h;
    }

    static {
        k = 71145103711805L;
        h = new gq_();
    }
}

