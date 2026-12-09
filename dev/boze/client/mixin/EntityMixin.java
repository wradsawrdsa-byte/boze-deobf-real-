/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import dev.boze.client.Boze;
import dev.boze.client.gO;
import dev.boze.client.gd_;
import dev.boze.client.gu_;
import dev.boze.client.gz_;
import dev.boze.client.hc_;
import dev.boze.client.kd_;
import dev.boze.client.lc_;
import dev.boze.client.lg_;
import dev.boze.client.lx_;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixininterfaces.IEntity;
import dev.boze.client.nm_;
import dev.boze.client.nz_;
import dev.boze.client.py_;
import dev.boze.client.wu;
import dev.boze.client.ww;
import net.minecraft.client.Minecraft;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Entity.class})
public abstract class EntityMixin
implements IEntity {
    @Shadow
    public boolean noPhysics;
    @Shadow
    public boolean firstTick;
    @Shadow
    public int tickCount;
    @Shadow
    public boolean horizontalCollision;
    @Shadow
    public double xo;
    @Shadow
    public double yo;
    @Shadow
    public double zo;
    private static final long c = 11648519052633L;

    @Shadow
    public abstract AABB getBoundingBox();

    @Shadow
    public abstract double getFluidHeight(TagKey var1);

    @Shadow
    public abstract Vec3 calculateViewVector(float var1, float var2);

    @Shadow
    public abstract boolean isUnderWater();

    @Shadow
    @Nullable
    public abstract Entity getVehicle();

    @Shadow
    public abstract boolean isPassenger();

    @Shadow
    public abstract Vec3 getDeltaMovement();

    @Shadow
    public abstract boolean onGround();

    @Shadow
    public abstract boolean isSprinting();

    @Shadow
    public abstract double getX();

    @Shadow
    public abstract double getY();

    @Shadow
    public abstract double getZ();

    @Shadow
    public abstract float getYRot();

    @Shadow
    public abstract float getXRot();

    @Shadow
    public abstract Vec3 position();

    @Shadow
    public abstract Vec3 getLookAngle();

    @Shadow
    public void move(MoverType moverType, Vec3 vec3) {
    }

    @Shadow
    public abstract boolean isVisuallyCrawling();

    @Override
    public boolean isInWater() {
        return !this.firstTick && this.getFluidHeight(FluidTags.WATER) > 0.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"isSprinting"}, at={@At(value="HEAD")}, cancellable=true)
    private void isSprinting$HEAD(CallbackInfoReturnable callbackInfoReturnable) {
        block13: {
            long l;
            long l10 = l = c ^ 0x61ACF9025B30L;
            long l11 = l10 ^ 0x76EAE946AC7CL;
            long l12 = l10 ^ 0x4E97A845056DL;
            long l13 = l10 ^ 0x5E468308EC19L;
            try {
                if (this != Minecraft.getInstance().player) return;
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
                Object[] objectArray = new Object[1];
                objectArray[0] = l11;
                if (!nz_.f(objectArray)) break block13;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l12;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l13;
                if (!((py_)nz_.x.a(objectArray2)).n(objectArray3)) break block13;
            }
            callbackInfoReturnable.setReturnValue(true);
        }
        try {
            if (!nm_.x.m(new Object[0])) return;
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
            if (!this.isUnderWater()) return;
        }
        callbackInfoReturnable.setReturnValue(false);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getViewVector"}, at={@At(value="HEAD")}, cancellable=true)
    public void injectRotationFix(float f, CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l10 = l = c ^ 0x13D2609278BL;
        long l11 = l10 ^ 0x147594416CB7L;
        long l12 = l10 ^ 0x517518B3DCD3L;
        if (this != Minecraft.getInstance().player) return;
        hc_ hc_2 = kd_.x.O;
        try {
            if (hc_2 != null) {
                callbackInfoReturnable.setReturnValue(this.calculateViewVector(hc_2.b(new Object[0]), hc_2.a(new Object[0])));
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            if (lc_.x.b(objectArray)) return;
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
            if (lg_.x.D.a() == false) return;
            Object[] objectArray = new Object[2];
            objectArray[1] = 100.0;
            objectArray[0] = l11;
            if (lc_.M.a(objectArray)) return;
        }
        callbackInfoReturnable.setReturnValue(this.calculateViewVector(((ClientPlayerEntityAccessor)((Object)this)).getLastPitchClient(), ((ClientPlayerEntityAccessor)((Object)this)).getLastYawClient()));
    }

    @Inject(method={"push(Lnet/minecraft/world/entity/Entity;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void onPushAwayFrom(Entity entity, CallbackInfo callbackInfo) {
        if (this == Minecraft.getInstance().player) {
            gd_ gd_2 = Boze.d.post(gd_.a(new Object[0]));
            if (gd_2.a(new Object[0])) {
                callbackInfo.cancel();
            }
        } else if (entity instanceof ww || entity instanceof wu) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"move"}, at={@At(value="HEAD")})
    private void onMove(MoverType moverType, Vec3 vec3, CallbackInfo callbackInfo) {
        if (this instanceof LivingEntity) {
            Object[] objectArray = new Object[2];
            objectArray[1] = vec3;
            objectArray[0] = (LivingEntity)((Object)this);
            Boze.d.post(gz_.a(objectArray));
        } else if (this instanceof Boat) {
            Object[] objectArray = new Object[2];
            objectArray[1] = vec3;
            objectArray[0] = (Boat)((Object)this);
            Boze.d.post(gu_.a(objectArray));
        }
    }

    @Inject(method={"getPickRadius"}, at={@At(value="HEAD")}, cancellable=true)
    private void onGetTargetingMargin(CallbackInfoReturnable callbackInfoReturnable) {
        long l = c ^ 0x6B98E9611D64L;
        long l10 = l ^ 0x200FB1F315BBL;
        Object[] objectArray = new Object[2];
        objectArray[1] = (Entity)((Object)this);
        objectArray[0] = l10;
        float f = (float)lx_.x.a(objectArray);
        try {
            if (f != 0.0f) {
                callbackInfoReturnable.setReturnValue(Float.valueOf(f));
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Inject(method={"move"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/Entity;setPos(Lnet/minecraft/world/phys/Vec3;)V")})
    private void inject$stepEvent(MoverType moverType, Vec3 vec3, CallbackInfo callbackInfo, @Local(name={"movement"}) Vec3 vec32) {
        if (this == Minecraft.getInstance().player) {
            Object[] objectArray = new Object[1];
            objectArray[0] = vec32.y;
            Boze.d.post(gO.a(objectArray));
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getPose"}, at={@At(value="RETURN")}, cancellable=true)
    private void getPose$RETURN(CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l10 = l = c ^ 0x4A1307F49658L;
        long l11 = l10 ^ 0x5D5517B06114L;
        long l12 = l10 ^ 0x652856B3C805L;
        long l13 = l10 ^ 0x29D76BC3E85CL;
        try {
            if (this != Minecraft.getInstance().player) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            if (!nz_.f(objectArray)) return;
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
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l13;
            if (!((py_)nz_.x.a(objectArray)).m(objectArray2)) return;
        }
        callbackInfoReturnable.setReturnValue(Pose.FALL_FLYING);
    }
}

