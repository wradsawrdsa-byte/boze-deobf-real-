/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.lc_;
import dev.boze.client.mixininterfaces.IEntityRenderState;
import dev.boze.client.n9;
import dev.boze.client.nF;
import dev.boze.client.nJ;
import dev.boze.client.ob_;
import dev.boze.client.qM;
import dev.boze.client.qv_;
import dev.boze.client.qy_;
import dev.boze.client.r2;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={LivingEntityRenderer.class})
public abstract class LivingEntityRendererMixin {
    @Unique
    private LivingEntity current = null;
    private static final long a = 85844207589021L;
    private static final long b;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"shouldShowName(Lnet/minecraft/world/entity/LivingEntity;D)Z"}, at={@At(value="HEAD")}, cancellable=true)
    private void onHasLabel(LivingEntity livingEntity, double d, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x2058D5051EDAL;
        try {
            if (!nJ.x.m(new Object[0])) return;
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
            if (Minecraft.getInstance().gui.hud.isHidden()) return;
        }
        callbackInfoReturnable.setReturnValue(true);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @WrapWithCondition(method={"submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V")})
    private boolean render$render(SubmitNodeCollector submitNodeCollector, Model model, Object object, PoseStack poseStack, RenderType renderType, int n, int n10, int n11, TextureAtlasSprite textureAtlasSprite, int n12, ModelFeatureRenderer.CrumblingOverlay crumblingOverlay) {
        block6: {
            long l;
            long l10 = l = a ^ 0x5D8C5B2D8356L;
            long l11 = l10 ^ 0x760F2394A00DL;
            long l12 = l10 ^ 0x2D47F549E9E0L;
            long l13 = l10 ^ 0x74DA8D67AE01L;
            long l14 = l10 ^ 0x107D62411E35L;
            try {
                if (!n9.x.m(new Object[0])) break block6;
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
                if (this.current == null) break block6;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l11;
            objectArray[0] = this.current;
            if (n9.x.a(objectArray)) {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l14;
                objectArray2[0] = this.current;
                qv_ qv_2 = n9.x.a(objectArray2);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l12;
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = l13;
                objectArray4[0] = (int)b;
                submitNodeCollector.submitModel(model, object, poseStack, renderType, n, n10, qv_2.b.a(objectArray3).g(objectArray4), textureAtlasSprite, n12, null);
                return false;
            }
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @ModifyReturnValue(method={"isBodyVisible"}, at={@At(value="RETURN")})
    private boolean isVisible$chams(boolean bl, LivingEntityRenderState livingEntityRenderState) {
        long l = a ^ 0x3078EF242B3FL;
        long l10 = l ^ 0x1EFC641C3ABCL;
        try {
            if (bl) {
                return true;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (!qM.m) {
                return false;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Entity entity = ((IEntityRenderState)((Object)livingEntityRenderState)).boze$getEntity();
        try {
            if (entity == null) return false;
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
            if (!nF.x.m(new Object[0])) return false;
            if (nF.x.R.a() == false) return false;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = entity;
        objectArray[0] = l10;
        if (!nF.x.i(objectArray)) return false;
        return true;
    }

    @Inject(method={"shouldRenderLayers"}, at={@At(value="HEAD")}, cancellable=true)
    private void shouldRenderFeatures$HEAD(LivingEntityRenderState livingEntityRenderState, CallbackInfoReturnable callbackInfoReturnable) {
        if (qy_.b || nF.y) {
            callbackInfoReturnable.setReturnValue(false);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void render$HEAD(LivingEntityRenderState livingEntityRenderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState, CallbackInfo callbackInfo) {
        block20: {
            long l;
            block19: {
                long l10;
                long l11 = l10 = a ^ 0x3EA3DF04A14CL;
                long l12 = l11 ^ 0x4000BE79B8CCL;
                l = l11 ^ 0x4B138BB36E0AL;
                try {
                    if (((IEntityRenderState)((Object)livingEntityRenderState)).boze$getEntity() == null) {
                        callbackInfo.cancel();
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    this.current = (LivingEntity)((IEntityRenderState)((Object)livingEntityRenderState)).boze$getEntity();
                    if (qy_.b) break block19;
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
                    if (qM.m) break block19;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l12;
                    objectArray[0] = ((IEntityRenderState)((Object)livingEntityRenderState)).boze$getEntity();
                    if (!ob_.R(objectArray)) break block19;
                }
                callbackInfo.cancel();
                return;
            }
            Entity entity = ((IEntityRenderState)((Object)livingEntityRenderState)).boze$getEntity();
            try {
                if (qy_.b) break block20;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException4) {
                    try {
                        throw new RuntimeException(matchException4);
                    }
                    catch (MatchException matchException5) {
                        throw new RuntimeException(matchException5);
                    }
                }
            }
            {
                if (qM.m) break block20;
                Object[] objectArray = new Object[2];
                objectArray[1] = entity;
                objectArray[0] = l;
                if (!nF.x.j(objectArray)) break block20;
            }
            callbackInfo.cancel();
            return;
        }
    }

    @Inject(method={"extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V"}, at={@At(value="TAIL")})
    private void updateRenderState$TAIL(LivingEntity livingEntity, LivingEntityRenderState livingEntityRenderState, float f, CallbackInfo callbackInfo) {
        if (livingEntity != null && livingEntity == Minecraft.getInstance().player && !r2.f && !lc_.L) {
            float f5 = Mth.rotLerp(f, r2.o, r2.n);
            float f10 = Mth.rotLerp(f, r2.k, r2.i);
            livingEntityRenderState.bodyRot = f5;
            livingEntityRenderState.yRot = Mth.wrapDegrees(f10 - f5);
            livingEntityRenderState.xRot = Mth.lerp(f, r2.m, r2.j);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x48ED1A164476L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 9175530970141385724L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

