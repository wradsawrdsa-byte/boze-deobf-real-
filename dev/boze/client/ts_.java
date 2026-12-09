/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.r1;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;

public class ts_
implements MinecraftAccess {
    private static final long a = 131992190569534L;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean a(Object[] objectArray) {
        boolean bl;
        block5: {
            long l = (Long)objectArray[0];
            long l10 = (l = a ^ l) ^ 0x7C65D4F7B528L;
            CallSite callSite = StringDecryptor.a("r", (long)9100335601568610218L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            bl = r1.a(objectArray2);
            if (callSite == null) return bl;
            if (bl) break block5;
            return false;
        }
        bl = ts_.l.gui.screen() instanceof AbstractContainerScreen;
        return bl;
    }
}

