/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.mojang.blaze3d.platform.FramerateLimitTracker;
import dev.boze.client.ob_;
import java.util.HashMap;
import java.util.Map;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={FramerateLimitTracker.class})
public class InactivityFpsLimiterMixin {
    private static final long a = 134751294029621L;
    private static final Map d = new HashMap(13);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getFramerateLimit"}, at={@At(value="TAIL")}, cancellable=true)
    private void update$TAIL(CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x4C818708C18L;
        long l10 = l ^ 0x1A81AE4C51ACL;
        try {
            if ((Integer)callbackInfoReturnable.getReturnValue() == 10) return;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                try {
                    throw new RuntimeException(matchException2);
                }
                catch (MatchException matchException3) {
                    throw new RuntimeException(matchException3);
                }
            }
        }
        {
            if ((Integer)callbackInfoReturnable.getReturnValue() == 30) return;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (ob_.a(objectArray) == -1) return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        callbackInfoReturnable.setReturnValue(ob_.a(objectArray));
    }
}

