/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Event;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.phys.Vec3;

public class gc_
extends Event {
    private static final gc_ c;
    public MoverType d;
    public Vec3 e;
    public boolean f;
    private static final long g;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static gc_ a(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    l = (Long)objectArray[0];
                    MoverType moverType = (MoverType)((Object)objectArray[1]);
                    Vec3 vec3 = (Vec3)objectArray[2];
                    l = g ^ l;
                    gc_.c.d = moverType;
                    gc_.c.e = vec3;
                    gc_.c.f = false;
                    CallSite callSite = StringDecryptor.a("r", (long)-2309762486576629376L, (long)l);
                    c.b(new Object[]{false});
                    if (StringDecryptor.a("r", (long)-2555781617885575424L, (long)l) == false) break block6;
                    try {
                        if (callSite == false) break block5;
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
            StringDecryptor.a("r", (boolean)bl, (long)-2446311402965240319L, (long)l);
        }
        return c;
    }

    static {
        g = 39031816536584L;
        c = new gc_();
    }
}

