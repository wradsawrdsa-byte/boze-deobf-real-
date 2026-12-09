/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderPassDescriptor;
import dev.boze.client.ql_;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={CommandEncoder.class})
public abstract class CommandEncoderMixin {
    private static final long a = 126930562443179L;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Inject(method={"createRenderPass(Lcom/mojang/blaze3d/systems/RenderPassDescriptor;)Lcom/mojang/blaze3d/systems/RenderPass;"}, at={@At(value="RETURN")})
    private void createRenderPass$RETURN(RenderPassDescriptor renderPassDescriptor, CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l10 = l = a ^ 0x6C44F9F5FB61L;
        long l11 = l10 ^ 0x7CBF33E54D8BL;
        long l12 = l10 ^ 0x650A7B45006AL;
        RenderPass.RenderArea renderArea = renderPassDescriptor.renderArea;
        Object[] objectArray = new Object[2];
        objectArray[1] = renderArea;
        objectArray[0] = l11;
        int[] nArray = ql_.a(objectArray);
        try {
            if (nArray == null) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l12;
        objectArray2[0] = nArray;
        if (ql_.a(objectArray2)) {
            int n;
            block9: {
                n = Math.min(renderArea.y(), renderArea.height() - 1);
                try {
                    if (renderArea.width() <= 0) return;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        throw new RuntimeException(matchException2);
                    }
                }
                if (n >= 0) break block9;
                return;
            }
            ((RenderPass)callbackInfoReturnable.getReturnValue()).enableScissor(renderArea.x(), n, 1, 1);
            return;
        }
        ((RenderPass)callbackInfoReturnable.getReturnValue()).enableScissor(nArray[0], nArray[1], nArray[2], nArray[3]);
    }
}

