/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.mixininterfaces.IEntityRenderState;
import dev.boze.client.nF;
import dev.boze.client.ob_;
import dev.boze.client.qM;
import dev.boze.client.qy_;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.ItemFrameRenderer;
import net.minecraft.client.renderer.entity.state.ItemFrameRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ItemFrameRenderer.class})
public class ItemFrameEntityRendererMixin {
    private static final long a = 391578594024L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"submit(Lnet/minecraft/client/renderer/entity/state/ItemFrameRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void render$HEAD(ItemFrameRenderState itemFrameRenderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState, CallbackInfo callbackInfo) {
        block20: {
            long l;
            block19: {
                long l10;
                long l11 = l10 = a ^ 0x6577F54643DFL;
                long l12 = l11 ^ 0x559C96A3A62AL;
                l = l11 ^ 0x5E8FA36970ECL;
                try {
                    if (((IEntityRenderState)((Object)itemFrameRenderState)).boze$getEntity() == null) {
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
                    objectArray[1] = l12;
                    objectArray[0] = ((IEntityRenderState)((Object)itemFrameRenderState)).boze$getEntity();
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
                objectArray[1] = ((IEntityRenderState)((Object)itemFrameRenderState)).boze$getEntity();
                objectArray[0] = l;
                if (!nF.x.j(objectArray)) break block20;
            }
            callbackInfo.cancel();
            return;
        }
    }
}

