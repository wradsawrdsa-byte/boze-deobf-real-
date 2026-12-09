/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package dev.boze.client.mixin;

import dev.boze.client.ob_;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Level.class})
public abstract class WorldMixin {
    @Shadow
    public float rainLevel;
    private static final long b = 136656674274294L;

    @Shadow
    @Nullable
    public abstract Entity getEntity(int var1);

    @Shadow
    public abstract ResourceKey dimension();

    @Shadow
    public abstract boolean canHaveWeather();

    @Inject(method={"getRainLevel"}, at={@At(value="HEAD")}, cancellable=true)
    private void getRainGradient(CallbackInfoReturnable callbackInfoReturnable) {
        long l = b ^ 0x3479E5A86DC0L;
        long l10 = l ^ 0x6964688CFACFL;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (ob_.B(objectArray)) {
                callbackInfoReturnable.setReturnValue(Float.valueOf(0.0f));
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"isRaining"}, at={@At(value="HEAD")}, cancellable=true)
    private void isRaining(CallbackInfoReturnable callbackInfoReturnable) {
        block8: {
            long l = b ^ 0x4EBA6F10AAB5L;
            long l10 = l ^ 0x13A7E2343DBAL;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (!ob_.B(objectArray)) break block8;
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
                callbackInfoReturnable.setReturnValue(this.canHaveWeather() && this.rainLevel > 0.2f);
            }
        }
    }

    @Inject(method={"getThunderLevel"}, at={@At(value="HEAD")}, cancellable=true)
    private void getThunderGradient(CallbackInfoReturnable callbackInfoReturnable) {
        long l = b ^ 0x6383A8A88487L;
        long l10 = l ^ 0x3E9E258C1388L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (ob_.B(objectArray)) {
                callbackInfoReturnable.setReturnValue(Float.valueOf(0.0f));
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }
}

