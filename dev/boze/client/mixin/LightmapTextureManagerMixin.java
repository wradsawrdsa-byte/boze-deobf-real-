/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import dev.boze.client.nK;
import net.minecraft.client.renderer.Lightmap;
import net.minecraft.client.renderer.state.LightmapRenderState;
import net.minecraft.util.profiling.ProfilerFiller;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Lightmap.class})
public class LightmapTextureManagerMixin {
    @Shadow
    @Final
    private GpuTexture texture;
    private static final long a = 3038086873811L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"render"}, at={@At(value="INVOKE", target="Lnet/minecraft/util/profiling/ProfilerFiller;push(Ljava/lang/String;)V", shift=At.Shift.AFTER)}, cancellable=true)
    private void render$push(LightmapRenderState lightmapRenderState, CallbackInfo callbackInfo, @Local ProfilerFiller profilerFiller) {
        long l = a ^ 0x60B6325ED1EL;
        try {
            if (!nK.x.m(new Object[0])) return;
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
            if (nK.x.y.a() == false) return;
        }
        RenderSystem.getDevice().createCommandEncoder().clearColorTexture(this.texture, new Vector4f(1.0f, 1.0f, 1.0f, 1.0f));
        profilerFiller.pop();
        callbackInfo.cancel();
    }
}

