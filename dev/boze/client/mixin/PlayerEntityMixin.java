/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import dev.boze.client.Boze;
import dev.boze.client.RotationManager;
import dev.boze.client.StringDecryptor;
import dev.boze.client.TravelEvent;
import dev.boze.client.b8;
import dev.boze.client.f_;
import dev.boze.client.lD;
import dev.boze.client.lg_;
import dev.boze.client.lz_;
import dev.boze.client.mD;
import dev.boze.client.mixin.LivingEntityMixin;
import dev.boze.client.nd_;
import dev.boze.client.r2;
import dev.boze.client.uY;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Player.class})
public abstract class PlayerEntityMixin
extends LivingEntityMixin {
    private static final long e = 111364653754424L;

    @Override
    @Shadow
    public abstract void remove(Entity.RemovalReason var1);

    @Shadow
    public abstract Inventory getInventory();

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"tick"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/player/Player;isSpectator()Z", ordinal=1, shift=At.Shift.BEFORE)})
    private void noClipHook(CallbackInfo callbackInfo) {
        long l = e ^ 0x2C346176CCF2L;
        long l10 = l ^ 0x620473BFBEFL;
        try {
            if (this.noPhysics) return;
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
                    try {
                        throw new RuntimeException(matchException3);
                    }
                    catch (MatchException matchException4) {
                        throw new RuntimeException(matchException4);
                    }
                }
            }
        }
        {
            if (!nd_.x.m(new Object[0])) return;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (!nd_.x.a(objectArray)) return;
        }
        if (nd_.x.H.a() == false) return;
        this.noPhysics = true;
    }

    @Inject(method={"isStayingOnGroundSurface"}, at={@At(value="HEAD")}, cancellable=true)
    public void clipAtLedge(CallbackInfoReturnable callbackInfoReturnable) {
        if (this != Minecraft.getInstance().player) {
            return;
        }
        f_ f_2 = Boze.d.post(f_.a(new Object[0]));
        if (f_2.a(new Object[0])) {
            callbackInfoReturnable.setReturnValue(true);
        }
    }

    @Inject(method={"travel"}, at={@At(value="HEAD")}, cancellable=true)
    private void onTravelPre(Vec3 vec3, CallbackInfo callbackInfo) {
        block11: {
            long l;
            long l10 = l = e ^ 0x440EE8414AC5L;
            long l11 = l10 ^ 0x7D5D0B4B357L;
            long l12 = l10 ^ 0x16A5B8595B1BL;
            long l13 = l10 ^ 0x46478165206L;
            try {
                if (Minecraft.getInstance().player == null) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (this != Minecraft.getInstance().player) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (!RotationManager.a.a(new Object[0])) break block11;
                Object[] objectArray = new Object[1];
                objectArray[0] = l11;
                if (StringDecryptor.a("\u00fd", (Object)lg_.x, (Object)objectArray, (long)-1731251871005086958L, (long)l) != false) break block11;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            r2.b = Minecraft.getInstance().player.getYRot();
            r2.c = Minecraft.getInstance().player.getXRot();
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            Minecraft.getInstance().player.setYRot(RotationManager.a.a(objectArray));
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l13;
            Minecraft.getInstance().player.setXRot(RotationManager.a.b(objectArray2));
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l12;
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = Float.valueOf(Minecraft.getInstance().player.getXRot());
            objectArray4[0] = Float.valueOf(RotationManager.a.a(objectArray3));
            TravelEvent travelEvent = TravelEvent.a(objectArray4);
            travelEvent.a(new Object[0]);
            Boze.d.post(travelEvent);
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = Float.valueOf(Minecraft.getInstance().player.getXRot());
        objectArray[0] = Float.valueOf(Minecraft.getInstance().player.getYRot());
        TravelEvent travelEvent = TravelEvent.a(objectArray);
        try {
            Boze.d.post(travelEvent);
            r2.b = Minecraft.getInstance().player.getYRot();
            r2.c = Minecraft.getInstance().player.getXRot();
            if (travelEvent.a(new Object[0])) {
                Minecraft.getInstance().player.setYRot(travelEvent.d);
                Minecraft.getInstance().player.setXRot(travelEvent.e);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Inject(method={"getDestroySpeed"}, at={@At(value="RETURN")}, cancellable=true)
    private void getBlockBreakingSpeed$RETURN(CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l10 = l = e ^ 0x468DE3789869L;
        long l11 = l10 ^ 0x7D7236F70613L;
        long l12 = l10 ^ 0x7C48814C792EL;
        if (mD.x.m(new Object[0])) {
            float f = 20.0f;
            if (mD.x.B.a() == b8.Avg) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l11;
                f = uY.a(objectArray);
            } else if (mD.x.B.a() == b8.Min) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                f = uY.b(objectArray);
            } else if (mD.x.B.a() == b8.Last) {
                f = uY.d(new Object[0]);
            }
            callbackInfoReturnable.setReturnValue(Float.valueOf(((Float)callbackInfoReturnable.getReturnValue()).floatValue() * mD.x.A.a(new Object[0]).floatValue() * (f /= 20.0f)));
        }
    }

    @Inject(method={"travel"}, at={@At(value="RETURN")}, cancellable=true)
    private void onTravelPost(Vec3 vec3, CallbackInfo callbackInfo) {
        if (Minecraft.getInstance().player == null) {
            return;
        }
        if (this != Minecraft.getInstance().player) {
            return;
        }
        Minecraft.getInstance().player.setYRot(r2.b);
        Minecraft.getInstance().player.setXRot(r2.c);
    }

    @ModifyReturnValue(method={"blockInteractionRange"}, at={@At(value="RETURN")})
    private double modifyReturnBlockInteractionRange(double d) {
        long l = e ^ 0x1D2AB93ED817L;
        long l10 = l ^ 0x1A49CAAE6144L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        return lD.b(objectArray);
    }

    @ModifyReturnValue(method={"entityInteractionRange"}, at={@At(value="RETURN")})
    private double modifyReturnEntityInteractionRange(double d) {
        long l = e ^ 0x595C48402E7DL;
        long l10 = l ^ 0x71DE06E72C44L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        return lD.a(objectArray);
    }

    @WrapWithCondition(method={"causeExtraKnockback"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/player/Player;setDeltaMovement(Lnet/minecraft/world/phys/Vec3;)V")})
    private boolean attack$setVelocity(Player player, Vec3 vec3) {
        boolean bl;
        long l = e ^ 0x2A55AD771C60L;
        try {
            if (Minecraft.getInstance().player == null) {
                return true;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (this != Minecraft.getInstance().player) {
                return true;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            bl = !lz_.x.m(new Object[0]);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    @WrapWithCondition(method={"causeExtraKnockback"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/player/Player;setSprinting(Z)V")})
    private boolean attack$setSprinting(Player player, boolean bl) {
        boolean bl2;
        long l = e ^ 0x3F078062E417L;
        try {
            if (Minecraft.getInstance().player == null) {
                return true;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (this != Minecraft.getInstance().player) {
                return true;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            bl2 = !lz_.x.m(new Object[0]);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl2;
    }
}

