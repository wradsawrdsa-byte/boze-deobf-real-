/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import dev.boze.client.jY;
import dev.boze.client.lg_;
import dev.boze.client.tB;
import net.minecraft.world.entity.player.Inventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Inventory.class})
public class PlayerInventoryMixin {
    private static final long a = 32228249857716L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getSelectedItem"}, at={@At(value="HEAD")}, cancellable=true)
    private void onGetSelectedStack(CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l10 = l = a ^ 0x3F36F7C631A3L;
        long l11 = l10 ^ 0x407F549F95C6L;
        long l12 = l10 ^ 0x1EDC510D925FL;
        long l13 = l10 ^ 0xBBECE002C2EL;
        try {
            if (!jY.m) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (tB.m != -1) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l13;
                callbackInfoReturnable.setReturnValue(((Inventory)((Object)this)).getItem(tB.b(objectArray)));
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            if (!tB.c(objectArray)) return;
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
            if (lg_.x.O.a() == false) return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        callbackInfoReturnable.setReturnValue(tB.c(objectArray));
    }
}

