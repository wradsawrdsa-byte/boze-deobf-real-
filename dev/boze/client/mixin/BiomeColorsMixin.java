/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import dev.boze.client.n9;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={BiomeColors.class})
public class BiomeColorsMixin {
    private static final long a = 47027153637209L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getAverageWaterColor"}, at={@At(value="HEAD")}, cancellable=true)
    private static void onGetWaterColor(BlockAndTintGetter blockAndTintGetter, BlockPos blockPos, CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l10 = l = a ^ 0x4A4B018115F2L;
        long l11 = l10 ^ 0x5E56DA532680L;
        long l12 = l10 ^ 0x15E39770EA7BL;
        try {
            if (!n9.x.m(new Object[0])) return;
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
            if (n9.x.aa.a() == false) return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = Float.valueOf(n9.x.ab.a((Object[])new Object[0]).c);
        objectArray2[0] = l12;
        callbackInfoReturnable.setReturnValue(n9.x.ab.a((Object[])new Object[0]).b.a(objectArray).f(objectArray2));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getAverageGrassColor"}, at={@At(value="HEAD")}, cancellable=true)
    private static void onGetGrassColor(BlockAndTintGetter blockAndTintGetter, BlockPos blockPos, CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l10 = l = a ^ 0x5D726F343569L;
        long l11 = l10 ^ 0x496FB4E6061BL;
        long l12 = l10 ^ 0x2DAF9C5CAE0L;
        try {
            if (!n9.x.m(new Object[0])) return;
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
            if (n9.x.ae.a() == false) return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = Float.valueOf(n9.x.af.a((Object[])new Object[0]).c);
        objectArray2[0] = l12;
        callbackInfoReturnable.setReturnValue(n9.x.af.a((Object[])new Object[0]).b.a(objectArray).f(objectArray2));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getAverageFoliageColor"}, at={@At(value="HEAD")}, cancellable=true)
    private static void onGetFoliageColor(BlockAndTintGetter blockAndTintGetter, BlockPos blockPos, CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l10 = l = a ^ 0x5769E7247C50L;
        long l11 = l10 ^ 0x43743CF64F22L;
        long l12 = l10 ^ 0x8C171D583D9L;
        try {
            if (!n9.x.m(new Object[0])) return;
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
            if (n9.x.ag.a() == false) return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = Float.valueOf(n9.x.ah.a((Object[])new Object[0]).c);
        objectArray2[0] = l12;
        callbackInfoReturnable.setReturnValue(n9.x.ah.a((Object[])new Object[0]).b.a(objectArray).f(objectArray2));
    }
}

