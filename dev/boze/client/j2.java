/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.RotationManager;
import dev.boze.client.StringDecryptor;
import dev.boze.client.gF;
import dev.boze.client.mZ;
import java.lang.invoke.CallSite;
import net.minecraft.world.entity.Pose;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class j2
implements MinecraftAccess {
    private static final long a = 54665353108403L;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static float a(Object[] objectArray) {
        boolean bl;
        block7: {
            boolean bl2;
            block8: {
                long l = (Long)objectArray[0];
                bl2 = (Boolean)objectArray[1];
                boolean bl3 = (Boolean)objectArray[2];
                l = a ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)97160378802086416L, (long)l);
                bl = bl2;
                if (callSite == null) break block7;
                if (bl != bl3) break block8;
                return 0.0f;
            }
            bl = bl2;
        }
        if (!bl) return -1.0f;
        return 1.0f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method
}

