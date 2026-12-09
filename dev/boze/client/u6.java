/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.u7;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.Direction;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class u6 {
    private static final long a = 4521170211362L;
    private static final Map d = new HashMap(13);

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static byte a(Object[] objectArray) {
        Direction direction = (Direction)objectArray[0];
        long l = (Long)objectArray[1];
        l = a ^ l;
        switch (u7.a[direction.ordinal()]) {
            default: {
                throw new MatchException(null, null);
            }
            case 1: {
                return 2;
            }
            case 2: {
                return 4;
            }
            case 3: {
                return 8;
            }
            case 4: {
                return 16;
            }
            case 5: {
                return 32;
            }
            case 6: 
        }
        return 64;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method
}

