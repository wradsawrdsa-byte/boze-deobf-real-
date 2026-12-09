/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.mixininterfaces.IEntityRenderState;
import dev.boze.client.n9;
import dev.boze.client.nF;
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
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EndCrystalRenderer;
import net.minecraft.client.renderer.entity.state.EndCrystalRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={EndCrystalRenderer.class})
public class EndCrystalEntityRendererMixin {
    private static final long a = 130713928587657L;
    private static final long b;

    @Inject(method={"submit(Lnet/minecraft/client/renderer/entity/state/EndCrystalRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"}, at={@At(value="INVOKE", target="Lcom/mojang/blaze3d/vertex/PoseStack;scale(FFF)V")})
    private void render$scale(EndCrystalRenderState endCrystalRenderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState, CallbackInfo callbackInfo) {
        block2: {
            long l = a ^ 0x5BCAECE76D7EL;
            try {
                if (!n9.x.m(new Object[0]) || !n9.x.G.a().booleanValue()) break block2;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            float f = n9.x.I.a(new Object[0]).floatValue();
            poseStack.scale(f, f, f);
        }
    }

    @WrapWithCondition(method={"submit(Lnet/minecraft/client/renderer/entity/state/EndCrystalRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/resources/Identifier;IIILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V")})
    private boolean render$render(SubmitNodeCollector submitNodeCollector, Model model, Object object, PoseStack poseStack, Identifier identifier, int n, int n10, int n11, ModelFeatureRenderer.CrumblingOverlay crumblingOverlay) {
        block2: {
            long l;
            long l10 = l = a ^ 0xD55426E2F8DL;
            long l11 = l10 ^ 0x456FF0324A2FL;
            long l12 = l10 ^ 0x1CF2881C0DCEL;
            try {
                if (!n9.x.m(new Object[0]) || !n9.x.G.a().booleanValue()) break block2;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            qv_ qv_2 = n9.x.H.a(new Object[0]);
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l12;
            objectArray2[0] = (int)b;
            submitNodeCollector.submitModel(model, object, poseStack, model.renderType(identifier), n, n10, qv_2.b.a(objectArray).g(objectArray2), null, n11, crumblingOverlay);
            return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"submit(Lnet/minecraft/client/renderer/entity/state/EndCrystalRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void render$HEAD(EndCrystalRenderState endCrystalRenderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState, CallbackInfo callbackInfo) {
        long l;
        block20: {
            long l10;
            block19: {
                long l11;
                long l12 = l11 = a ^ 0x395F5D845C58L;
                long l13 = l12 ^ 0x7F0D20C14ACCL;
                l = l12 ^ 0x2F2ACA8442CFL;
                l10 = l12 ^ 0x741E150B9C0AL;
                try {
                    if (((IEntityRenderState)((Object)endCrystalRenderState)).boze$getEntity() == null) {
                        callbackInfo.cancel();
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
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
                    objectArray[1] = l13;
                    objectArray[0] = ((IEntityRenderState)((Object)endCrystalRenderState)).boze$getEntity();
                    if (!ob_.R(objectArray)) break block19;
                }
                callbackInfo.cancel();
                return;
            }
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
                objectArray[1] = ((IEntityRenderState)((Object)endCrystalRenderState)).boze$getEntity();
                objectArray[0] = l10;
                if (!nF.x.j(objectArray)) break block20;
            }
            callbackInfo.cancel();
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = ((IEntityRenderState)((Object)endCrystalRenderState)).boze$getEntity();
        objectArray[0] = l;
        r2.e = nF.x.i(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x3BA7E8F1359L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 3539126449777455910L;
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

