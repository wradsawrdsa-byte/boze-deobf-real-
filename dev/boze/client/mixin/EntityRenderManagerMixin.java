/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.dq_;
import dev.boze.client.lc_;
import dev.boze.client.mixininterfaces.IEntityRenderState;
import dev.boze.client.ob_;
import dev.boze.client.qM;
import dev.boze.client.r2;
import dev.boze.client.ww;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={EntityRenderDispatcher.class})
public class EntityRenderManagerMixin {
    private static final long a = 99345224726862L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"shouldRender"}, at={@At(value="HEAD")}, cancellable=true)
    private void shouldRender(Entity entity, Frustum frustum, double d, double d9, double d10, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x392D92872D7BL;
        long l10 = l ^ 0x33270DFE96E8L;
        try {
            if (!(entity instanceof LivingEntity)) return;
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
            objectArray[0] = l10;
            if (!ob_.I(objectArray)) return;
            if (!(((LivingEntity)entity).getHealth() <= 0.0f)) return;
        }
        callbackInfoReturnable.setReturnValue(false);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"submit"}, at={@At(value="HEAD")}, cancellable=true)
    private void render(EntityRenderState var1_1, CameraRenderState var2_2, double var3_3, double var5_4, double var7_5, PoseStack var9_6, SubmitNodeCollector var10_7, CallbackInfo var11_8) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object[] v2 = new Object[0];
        Object v3 = null;
        Object[] v4 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var12_9 = 0L;
        long var14_10 = 0L;
        long var16_11 = 0L;
        Object var18_12 = null;
        Object var19_13 = null;
        boolean var20_14 = false;
        Object var21_15 = null;
        block24: {
            block25: {
                v0 = var12_9 = EntityRenderManagerMixin.a ^ 121456094885467L;
                var14_10 = v0 ^ 58878918750569L;
                var16_11 = v0 ^ 95373812370983L;
                var18_12 = ((IEntityRenderState)var1_1).boze$getEntity();
                try {
                    if (var18_12 == null) {
                        var11_8.cancel();
                        return;
                    }
                }
                catch (MatchException v1) {
                    throw new RuntimeException(v1);
                }
                try {
                    v2 = new Object[2];
                    v2[1] = var18_12;
                    v2[0] = var14_10;
                    if (ob_.Q(v2)) {
                        var11_8.cancel();
                        return;
                    }
                }
                catch (MatchException v3) {
                    throw new RuntimeException(v3);
                }
                v4 = new Object[1];
                v4[0] = var16_11;
                var19_13 = ob_.a(v4);
                var20_14 = false;
                if (!(var18_12 instanceof ww)) { /* pseudo: GOTO lbl_1000 */ }
                var21_15 = (ww)var18_12;
                if (var21_15.a) {
                    var20_14 = true;
                } else lbl_1000:
                // 2 sources

                {
                    try {
                        if (var19_13 == dq_.Off) break block24;
                    }
                    catch (MatchException v5) {
                        try {
                            throw new RuntimeException(v5);
                        }
                        catch (MatchException v6) {
                            throw new RuntimeException(v6);
                        }
                    }
                    {
                        if (var18_12 == Minecraft.getInstance().player) break block24;
                    }
                    if (var19_13 == dq_.All) {
                        var20_14 = true;
                    } else {
                        try {
                            if (var19_13 != dq_.Living || !(var18_12 instanceof LivingEntity)) break block25;
                        }
                        catch (MatchException v7) {
                            throw new RuntimeException(v7);
                        }
                        var20_14 = true;
                    }
                }
                break block24;
            }
            try {
                if (var19_13 != dq_.Players || !(var18_12 instanceof Player)) break block24;
            }
            catch (MatchException v8) {
                throw new RuntimeException(v8);
            }
            var20_14 = true;
        }
        try {
            if (var20_14 == false) return;
        }
        catch (MatchException v9) {
            try {
                throw new RuntimeException(v9);
            }
            catch (MatchException v10) {
                throw new RuntimeException(v10);
            }
        }
        {
            if (var18_12.getBoundingBox().contains(Minecraft.getInstance().getCameraEntity().position()) == false) return;
        }
        var11_8.cancel();
    }

    @WrapWithCondition(method={"submit"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/SubmitNodeCollector;submitShadow(Lcom/mojang/blaze3d/vertex/PoseStack;FLjava/util/List;)V")})
    private boolean render$submitShadowPieces(SubmitNodeCollector submitNodeCollector, PoseStack poseStack, float f, List list) {
        return !qM.m;
    }

    @Inject(method={"extractEntity"}, at={@At(value="RETURN")})
    private void boze$onRenderUpdateRenderState(Entity entity, float f, CallbackInfoReturnable callbackInfoReturnable) {
        Object r;
        if (entity != null && entity == Minecraft.getInstance().player && (r = callbackInfoReturnable.getReturnValue()) instanceof LivingEntityRenderState) {
            LivingEntityRenderState livingEntityRenderState = (LivingEntityRenderState)r;
            if (!r2.f && !lc_.L) {
                float f5 = Mth.rotLerp(f, r2.o, r2.n);
                float f10 = Mth.rotLerp(f, r2.k, r2.i);
                livingEntityRenderState.bodyRot = f5;
                livingEntityRenderState.yRot = Mth.wrapDegrees(f10 - f5);
                livingEntityRenderState.xRot = Mth.lerp(f, r2.m, r2.j);
            }
        }
    }
}

