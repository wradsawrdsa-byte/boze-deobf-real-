/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import net.minecraft.world.entity.Entity;

public class gx_ {
    private static final gx_ a;
    public Entity b;
    public Entity.RemovalReason c;
    public boolean d;
    private static final long e;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static gx_ a(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    Entity entity = (Entity)objectArray[0];
                    Entity.RemovalReason removalReason = (Entity.RemovalReason)((Object)objectArray[1]);
                    boolean bl2 = (Boolean)objectArray[2];
                    l = (Long)objectArray[3];
                    l = e ^ l;
                    gx_.a.b = entity;
                    gx_.a.c = removalReason;
                    CallSite callSite = StringDecryptor.a("r", (long)-7265357985529310402L, (long)l);
                    gx_.a.d = bl2;
                    if (callSite != null) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)-7468232682041808145L, (long)l) == false) break block5;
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
            StringDecryptor.a("r", (boolean)bl, (long)-7369125131065189574L, (long)l);
        }
        return a;
    }

    static {
        e = 126015417591174L;
        a = new gx_();
    }
}

