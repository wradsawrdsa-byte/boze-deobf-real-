/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.boze.client.Boze;
import dev.boze.client.RotationManager;
import dev.boze.client.StringDecryptor;
import dev.boze.client.TravelEvent;
import dev.boze.client.cX;
import dev.boze.client.f9;
import dev.boze.client.gg_;
import dev.boze.client.lg_;
import dev.boze.client.m2;
import dev.boze.client.mixin.EntityMixin;
import dev.boze.client.mixininterfaces.ILivingEntity;
import dev.boze.client.mixininterfaces.ILivingEntityClientAttack;
import dev.boze.client.nN;
import dev.boze.client.nl_;
import dev.boze.client.nt_;
import dev.boze.client.ny_;
import dev.boze.client.nz_;
import dev.boze.client.py_;
import dev.boze.client.r2;
import dev.boze.client.s_;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={LivingEntity.class})
public abstract class LivingEntityMixin
extends EntityMixin
implements ILivingEntityClientAttack,
ILivingEntity {
    @Unique
    private long damageSyncTime = 0L;
    @Shadow
    public int noJumpDelay;
    private static final long d = 127232652148019L;

    @Shadow
    public abstract float getHealth();

    @Shadow
    public abstract boolean hasEffect(Holder var1);

    @Shadow
    @Nullable
    public abstract MobEffectInstance getEffect(Holder var1);

    @Shadow
    public abstract void remove(Entity.RemovalReason var1);

    @Shadow
    public abstract ItemStack getItemBySlot(EquipmentSlot var1);

    @Shadow
    public abstract ItemStack getUseItem();

    @Override
    public long boze$getDamageSyncTime() {
        return this.damageSyncTime;
    }

    @Override
    public void boze$setDamageSyncTime(long l) {
        this.damageSyncTime = l;
    }

    @WrapOperation(method={"updatingUsingItem"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;isUsingItem()Z")})
    private boolean tickActiveItemStack$physicsTimer(LivingEntity livingEntity, Operation operation) {
        if (r2.s && livingEntity == Minecraft.getInstance().player) {
            return false;
        }
        return (Boolean)operation.call(livingEntity);
    }

    @Inject(method={"completeUsingItem"}, at={@At(value="HEAD")})
    private void onConsumeItem(CallbackInfo callbackInfo) {
        long l = d ^ 0x5137DAA5CF26L;
        long l10 = l ^ 0x6B2E2B37800EL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        nl_.x.b(objectArray);
    }

    @Inject(method={"travel"}, at={@At(value="HEAD")}, cancellable=true)
    private void onTravel(Vec3 vec3, CallbackInfo callbackInfo) {
        if (this instanceof LocalPlayer) {
            gg_ gg_2 = gg_.a(new Object[0]);
            Boze.d.post(gg_2);
            if (gg_2.a(new Object[0])) {
                callbackInfo.cancel();
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"isFallFlying"}, at={@At(value="TAIL")}, cancellable=true)
    public void recast2b2tSticky(CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l10;
        long l11;
        block10: {
            long l12;
            long l13 = l12 = d ^ 0x10D5041DC90DL;
            l11 = l13 ^ 0x441301FE0528L;
            l10 = l13 ^ 0x7EBC9C86DE2BL;
            l = l13 ^ 0x46C1DD85773AL;
            try {
                if (Minecraft.getInstance().player == null) return;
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
                if (this == Minecraft.getInstance().player) break block10;
                return;
            }
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (!nz_.f(objectArray)) return;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException3) {
                throw new RuntimeException(matchException3);
            }
        }
        {
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l11;
            if (!((py_)nz_.x.a(objectArray)).k(objectArray2)) return;
        }
        callbackInfoReturnable.setReturnValue(true);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"aiStep"}, at={@At(value="HEAD")}, cancellable=true)
    public void tickMovement$HEAD(CallbackInfo callbackInfo) {
        long l;
        block20: {
            long l10;
            long l11 = l10 = d ^ 0x5AE904210E53L;
            long l12 = l11 ^ 0x41EF72ADEFDL;
            l = l11 ^ 0x6569FAA9C347L;
            try {
                if (this.noJumpDelay <= 0) break block20;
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
                if (this != Minecraft.getInstance().player) break block20;
                if (!nz_.x.m(new Object[0])) break block20;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            if (nz_.x.a(objectArray) == cX.Recast) {
                this.noJumpDelay = 0;
            }
        }
        try {
            if (Minecraft.getInstance().player == null) return;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException5) {
                try {
                    throw new RuntimeException(matchException5);
                }
                catch (MatchException matchException6) {
                    throw new RuntimeException(matchException6);
                }
            }
        }
        {
            if (!this.equals(Minecraft.getInstance().player.getVehicle())) return;
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            if (!ny_.x.b(objectArray)) return;
        }
        callbackInfo.cancel();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @WrapOperation(method={"travelInAir"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;getEffect(Lnet/minecraft/core/Holder;)Lnet/minecraft/world/effect/MobEffectInstance;")})
    @Nullable
    public MobEffectInstance travelMidAir$getStatusEffect(LivingEntity livingEntity, Holder holder, Operation operation) {
        block8: {
            long l = d ^ 0xA9C9EE54266L;
            try {
                if (!m2.x.m(new Object[0])) break block8;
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
                if (livingEntity != Minecraft.getInstance().player || holder != MobEffects.LEVITATION) break block8;
                return null;
            }
        }
        return (MobEffectInstance)operation.call(livingEntity, holder);
    }

    @WrapOperation(method={"handleRelativeFrictionAndCalculateMovement"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;getFrictionInfluencedSpeed(F)F")})
    private float applyMovementInput$instantAcceleration(LivingEntity livingEntity, float f, Operation operation) {
        long l;
        long l10 = l = d ^ 0x15447F392755L;
        long l11 = l10 ^ 0xA71B0DD1E61L;
        long l12 = l10 ^ 0xFFF02E2B66DL;
        float f5 = ((Float)operation.call(livingEntity, Float.valueOf(f))).floatValue();
        try {
            if (livingEntity != Minecraft.getInstance().player) {
                return f5;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            if (!nt_.x.d(objectArray)) {
                return f5;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        double d = Math.sqrt(livingEntity.zza * livingEntity.zza + livingEntity.xxa * livingEntity.xxa);
        if (d > 1.0) {
            d = 1.0;
        }
        try {
            if (d < 1.0E-7) {
                return f5;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Vec3 vec3 = livingEntity.getDeltaMovement();
        double d9 = Math.sqrt(vec3.x * vec3.x + vec3.z * vec3.z);
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        double d10 = s_.a(objectArray);
        try {
            if (d9 >= d10) {
                return f5;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        float f10 = (float)((d10 - d9) / d);
        return Math.max(f5, f10);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"jumpFromGround"}, at={@At(value="HEAD")})
    private void onJumpPre(CallbackInfo callbackInfo) {
        block13: {
            long l;
            long l10 = l = d ^ 0x30623B0970F1L;
            long l11 = l10 ^ 0x6547B054DC68L;
            long l12 = l10 ^ 0x7437D8B93424L;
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
                if (!RotationManager.a.a(new Object[0])) break block13;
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
                objectArray[0] = l11;
                if (StringDecryptor.a("\u00fd", (Object)lg_.x, (Object)objectArray, (long)-8591116520075918291L, (long)l) != false) break block13;
            }
            r2.b = Minecraft.getInstance().player.getYRot();
            r2.c = Minecraft.getInstance().player.getXRot();
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            Minecraft.getInstance().player.setYRot(RotationManager.a.a(objectArray));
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
            if (!travelEvent.a(new Object[0])) return;
            Minecraft.getInstance().player.setYRot(travelEvent.d);
            Minecraft.getInstance().player.setXRot(travelEvent.e);
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Inject(method={"jumpFromGround"}, at={@At(value="RETURN")})
    private void onJumpPost(CallbackInfo callbackInfo) {
        if (Minecraft.getInstance().player == null) {
            return;
        }
        if (this != Minecraft.getInstance().player) {
            return;
        }
        Minecraft.getInstance().player.setYRot(r2.b);
        Minecraft.getInstance().player.setXRot(r2.c);
    }

    @Inject(method={"canStandOnFluid"}, at={@At(value="HEAD")}, cancellable=true)
    private void onCanWalkOnFluid(FluidState fluidState, CallbackInfoReturnable callbackInfoReturnable) {
        if (this != Minecraft.getInstance().player) {
            return;
        }
        f9 f92 = Boze.d.post(f9.a(new Object[]{fluidState}));
        callbackInfoReturnable.setReturnValue(f92.a(new Object[0]));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getCurrentSwingDuration"}, at={@At(value="HEAD")}, cancellable=true)
    private void onGetHandSwingDuration(CallbackInfoReturnable callbackInfoReturnable) {
        block8: {
            block9: {
                long l = d ^ 0x2F2231DA54D8L;
                try {
                    if (!nN.x.m(new Object[0])) break block8;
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
                    if (!this.hasEffect(MobEffects.HASTE)) break block9;
                }
                callbackInfoReturnable.setReturnValue(nN.x.z.a(new Object[0]) - (1 + this.getEffect(MobEffects.HASTE).getAmplifier()));
                return;
            }
            try {
                if (this.hasEffect(MobEffects.MINING_FATIGUE)) {
                    callbackInfoReturnable.setReturnValue(nN.x.z.a(new Object[0]) + (1 + this.getEffect(MobEffects.MINING_FATIGUE).getAmplifier()) * 2);
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            callbackInfoReturnable.setReturnValue(nN.x.z.a(new Object[0]));
        }
    }
}

