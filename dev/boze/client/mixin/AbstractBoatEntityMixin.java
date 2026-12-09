/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import dev.boze.client.m6;
import dev.boze.client.ny_;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={AbstractBoat.class})
public abstract class AbstractBoatEntityMixin {
    @Unique
    private boolean ignore = false;
    private static final long a = 116366374606935L;

    @Shadow
    public abstract void setInput(boolean var1, boolean var2, boolean var3, boolean var4);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"setInput"}, at={@At(value="HEAD")}, cancellable=true)
    private void onSetInput(boolean bl, boolean bl2, boolean bl3, boolean bl4, CallbackInfo callbackInfo) {
        block16: {
            boolean bl5;
            boolean bl6;
            boolean bl7;
            boolean bl8;
            AbstractBoatEntityMixin abstractBoatEntityMixin;
            block19: {
                block18: {
                    block17: {
                        long l = a ^ 0xA87E8C05359L;
                        try {
                            if (this.ignore) {
                                return;
                            }
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        try {
                            if (!m6.x.m(new Object[0])) break block16;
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
                            this.ignore = true;
                            abstractBoatEntityMixin = this;
                            bl8 = bl;
                            bl7 = bl2;
                            bl6 = bl3 || m6.x.y.a() == false;
                        }
                        try {
                            if (bl4) break block17;
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException4) {
                                throw new RuntimeException(matchException4);
                            }
                        }
                        {
                            if (!m6.x.y.a().booleanValue()) break block18;
                        }
                    }
                    bl5 = true;
                    break block19;
                }
                bl5 = false;
            }
            abstractBoatEntityMixin.setInput(bl8, bl7, bl6, bl5);
            callbackInfo.cancel();
            this.ignore = false;
        }
    }

    @Inject(method={"tick"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/vehicle/boat/AbstractBoat;move(Lnet/minecraft/world/entity/MoverType;Lnet/minecraft/world/phys/Vec3;)V")}, cancellable=true)
    private void onTickInvokeMove(CallbackInfo callbackInfo) {
        long l = a ^ 0x66378CDEC99BL;
        long l10 = l ^ 0x43D57332E1EBL;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (ny_.x.b(objectArray)) {
                callbackInfo.cancel();
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Inject(method={"controlBoat"}, at={@At(value="HEAD")}, cancellable=true)
    private void onUpdatePaddles(CallbackInfo callbackInfo) {
        long l = a ^ 0x76F963797A5CL;
        long l10 = l ^ 0x4FF2F30D6C71L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (ny_.x.a(objectArray)) {
                callbackInfo.cancel();
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }
}

