/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.boze.client.Boze;
import dev.boze.client.gQ;
import dev.boze.client.hc_;
import dev.boze.client.hd_;
import dev.boze.client.kd_;
import dev.boze.client.n3;
import dev.boze.client.n6;
import dev.boze.client.nE;
import dev.boze.client.nI;
import dev.boze.client.nJ;
import dev.boze.client.nQ;
import dev.boze.client.nz_;
import dev.boze.client.oa_;
import dev.boze.client.ob_;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(value={Camera.class})
public abstract class CameraMixin {
    @Shadow
    private boolean detached;
    @Shadow
    private float depthFar;
    @Unique
    private float tickDelta;
    private static final long a = 105190935460277L;

    @Shadow
    public abstract float getMaxZoom(float var1);

    @ModifyArgs(method={"alignWithEntity"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/Camera;move(FFF)V", ordinal=0))
    private void onUpdateMoveBy(Args args) {
        float f;
        CameraMixin cameraMixin;
        int n;
        Args args2;
        long l = a ^ 0x78F66621A054L;
        try {
            args2 = args;
            n = 0;
            cameraMixin = this;
            f = nE.x.m(new Object[0]) ? nE.x.z.a(new Object[0]).floatValue() : 4.0f;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        args2.set(n, Float.valueOf(-cameraMixin.getMaxZoom(f)));
    }

    @ModifyReturnValue(method={"calculateFov"}, at={@At(value="RETURN")})
    private float boze$modifyFov(float f) {
        gQ gQ2 = Boze.d.post(gQ.a(new Object[]{Float.valueOf(f)}));
        return gQ2.b;
    }

    @ModifyReturnValue(method={"createProjectionMatrixForCulling"}, at={@At(value="RETURN")})
    private Matrix4f boze$widenCullingProjection(Matrix4f matrix4f) {
        long l = a ^ 0x49FF84DC2242L;
        long l10 = l ^ 0xC94DD9DEB19L;
        Object[] objectArray = new Object[3];
        objectArray[2] = l10;
        objectArray[1] = Float.valueOf(this.depthFar);
        objectArray[0] = matrix4f;
        return n6.x.c(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @ModifyReturnValue(method={"getFluidInCamera"}, at={@At(value="RETURN")})
    private FogType boze$underwaterFluid(FogType fogType) {
        FogType fogType2;
        block5: {
            long l = a ^ 0x8DE526F8D03L;
            long l10 = l ^ 0x3E131CA9FEE3L;
            try {
                if (fogType != FogType.WATER) break block5;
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
                objectArray[0] = l10;
                if (!ob_.H(objectArray)) break block5;
            }
            fogType2 = FogType.NONE;
            return fogType2;
        }
        fogType2 = fogType;
        return fogType2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getMaxZoom"}, at={@At(value="HEAD")}, cancellable=true)
    private void onClipToSpace(float f, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x3A60BFC14B93L;
        try {
            if (!nE.x.m(new Object[0])) return;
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
            if (nE.x.y.a() == false) return;
        }
        callbackInfoReturnable.setReturnValue(Float.valueOf(f));
    }

    @Inject(method={"alignWithEntity"}, at={@At(value="HEAD")})
    private void onUpdateHead(float f, CallbackInfo callbackInfo) {
        this.tickDelta = f;
    }

    @Inject(method={"alignWithEntity"}, at={@At(value="TAIL")})
    private void onUpdateTail(float f, CallbackInfo callbackInfo) {
        long l = a ^ 0x30FF03A1FE05L;
        try {
            if (nJ.x.m(new Object[0])) {
                this.detached = true;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @ModifyArgs(method={"alignWithEntity"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/Camera;setPosition(DDD)V"))
    private void onUpdateSetPosArgs(Args args) {
        block6: {
            long l;
            block5: {
                long l10 = a ^ 0x626BF45F7AF9L;
                l = l10 ^ 0x5A5FBA24F30CL;
                try {
                    if (!nJ.x.m(new Object[0])) break block5;
                    args.set(0, nJ.x.a(new Object[]{Float.valueOf(this.tickDelta)}));
                    args.set(1, nJ.x.b(new Object[]{Float.valueOf(this.tickDelta)}));
                    args.set(2, nJ.x.c(new Object[]{Float.valueOf(this.tickDelta)}));
                    break block6;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                if (nQ.x.a(objectArray)) {
                    args.set(0, nQ.x.b(new Object[]{Float.valueOf(this.tickDelta)}));
                    args.set(1, nQ.x.c(new Object[]{Float.valueOf(this.tickDelta)}));
                    args.set(2, nQ.x.d(new Object[]{Float.valueOf(this.tickDelta)}));
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @ModifyArgs(method={"alignWithEntity"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/Camera;setRotation(FF)V"))
    private void onUpdateSetRotationArgs(Args args) {
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        long l16;
        long l17;
        block20: {
            LocalPlayer localPlayer;
            long l18;
            long l19 = l18 = a ^ 0x720DB6CC3C72L;
            l17 = l19 ^ 0x3A9DA8C7D1A0L;
            l16 = l19 ^ 0x421A7A7750B4L;
            l15 = l19 ^ 0x6CC48511CD0AL;
            l14 = l19 ^ 0x2B6915DC2D80L;
            l13 = l19 ^ 0x4540C434F427L;
            l12 = l19 ^ 0x450AD87E306AL;
            l11 = l19 ^ 0x7CBF145F40AEL;
            l10 = l19 ^ 0x5D78F0ABFB25L;
            l = l19 ^ 0x7F831032BFA3L;
            try {
                if (!n3.x.m(new Object[0])) break block20;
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
                if (!n3.x.H.a().booleanValue()) break block20;
                if (!oa_.x.m(new Object[0])) break block20;
            }
            if (n3.x.a(new Object[0]) != null && (localPlayer = Minecraft.getInstance().player) != null) {
                double d = Mth.lerp((double)this.tickDelta, localPlayer.xo, localPlayer.getX());
                double d9 = Mth.lerp((double)this.tickDelta, localPlayer.yo, localPlayer.getY()) + (double)localPlayer.getEyeHeight(localPlayer.getPose());
                double d10 = Mth.lerp((double)this.tickDelta, localPlayer.zo, localPlayer.getZ());
                Vec3 vec3 = new Vec3(d, d9, d10);
                Vec3 vec32 = n3.x.a(new Object[0]);
                Object[] objectArray = new Object[2];
                objectArray[1] = vec32;
                objectArray[0] = vec3;
                hc_ hc_2 = hd_.a(objectArray);
                args.set(0, Float.valueOf(hc_2.a(new Object[0])));
                args.set(1, Float.valueOf(hc_2.b(new Object[0])));
                return;
            }
        }
        try {
            if (nI.x.m(new Object[0])) {
                Object[] objectArray = new Object[2];
                objectArray[1] = Float.valueOf(this.tickDelta);
                objectArray[0] = l14;
                args.set(0, Float.valueOf(nI.x.b(objectArray)));
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l;
                objectArray2[0] = Float.valueOf(this.tickDelta);
                args.set(1, Float.valueOf(nI.x.a(objectArray2)));
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l17;
            if (kd_.x.a(objectArray)) {
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l13;
                objectArray3[0] = Float.valueOf(this.tickDelta);
                args.set(0, Float.valueOf(kd_.x.b(objectArray3)));
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = l12;
                objectArray4[0] = Float.valueOf(this.tickDelta);
                args.set(1, Float.valueOf(kd_.x.a(objectArray4)));
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (nJ.x.m(new Object[0])) {
                Object[] objectArray = new Object[2];
                objectArray[1] = Float.valueOf(this.tickDelta);
                objectArray[0] = l15;
                args.set(0, Float.valueOf(nJ.x.b(objectArray)));
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = Float.valueOf(this.tickDelta);
                objectArray5[0] = l16;
                args.set(1, Float.valueOf(nJ.x.a(objectArray5)));
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (!nz_.g(objectArray)) return;
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = Float.valueOf(this.tickDelta);
            objectArray6[0] = l11;
            args.set(0, Float.valueOf(nz_.a(objectArray6)));
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"extractRenderState"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;hasEffect(Lnet/minecraft/core/Holder;)Z"))
    private boolean hasBlindnessOrDarkness$hasStatusEffect(LivingEntity livingEntity, Holder holder) {
        long l;
        block10: {
            long l10;
            long l11 = l10 = a ^ 0x5B3EDF09442CL;
            long l12 = l11 ^ 0x6B4F57DED83CL;
            l = l11 ^ 0x70785461D768L;
            try {
                if (holder != MobEffects.BLINDNESS) break block10;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            if (!ob_.F(objectArray)) break block10;
            return false;
        }
        try {
            if (holder != MobEffects.DARKNESS) return livingEntity.hasEffect(holder);
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException3) {
                throw new RuntimeException(matchException3);
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        if (!ob_.G(objectArray)) return livingEntity.hasEffect(holder);
        return false;
    }
}

