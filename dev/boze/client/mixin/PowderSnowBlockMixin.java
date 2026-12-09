/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import dev.boze.client.ni_;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.PowderSnowBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={PowderSnowBlock.class})
public class PowderSnowBlockMixin {
    private static final long a = 100441669987935L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"canEntityWalkOnPowderSnow"}, at={@At(value="RETURN")}, cancellable=true)
    private static void onCanWalkOnPowderSnow(Entity entity, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x7ED18FB7CF6L;
        try {
            if (!ni_.x.m(new Object[0])) return;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        {
            if (ni_.x.G.a() == false) return;
        }
        callbackInfoReturnable.setReturnValue(true);
    }
}

