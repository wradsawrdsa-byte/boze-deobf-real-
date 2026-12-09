/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.boze.client.mixininterfaces.IEntityRenderState;
import dev.boze.client.nK;
import dev.boze.client.nR;
import dev.boze.client.ob_;
import dev.boze.client.qM;
import dev.boze.client.qy_;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={EntityRenderer.class})
public abstract class EntityRendererMixin {
    private static final long a = 5000218426681L;

    @Inject(method={"extractRenderState"}, at={@At(value="HEAD")})
    private void getAndUpdateRenderState$HEAD(Entity entity, EntityRenderState entityRenderState, float f, CallbackInfo callbackInfo) {
        ((IEntityRenderState)((Object)entityRenderState)).boze$setEntity(entity);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"extractRenderState"}, at={@At(value="TAIL")})
    private void updateRenderState$TAIL(Entity entity, EntityRenderState entityRenderState, float f, CallbackInfo callbackInfo) {
        long l = a ^ 0x7D06D2EBFA9FL;
        long l10 = l ^ 0x3761B1262F42L;
        try {
            if (!entityRenderState.isInvisible) return;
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
            if (entity == Minecraft.getInstance().player) return;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (!ob_.J(objectArray)) return;
        }
        entityRenderState.isInvisible = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getNameTag"}, at={@At(value="HEAD")}, cancellable=true)
    private void getDisplayName$HEAD(Entity entity, CallbackInfoReturnable callbackInfoReturnable) {
        block11: {
            long l = a ^ 0x46482BBE56A9L;
            try {
                if (qy_.b) break block11;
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
                if (qM.m) break block11;
                if (!(entity instanceof Player)) return;
            }
            if (!nR.x.m(new Object[0])) return;
        }
        callbackInfoReturnable.setReturnValue(null);
    }

    @Inject(method={"getSkyLightLevel"}, at={@At(value="RETURN")}, cancellable=true)
    private void onGetSkyLight(CallbackInfoReturnable callbackInfoReturnable) {
        callbackInfoReturnable.setReturnValue(Math.max(nK.C, callbackInfoReturnable.getReturnValueI()));
    }

    @ModifyReturnValue(method={"getBlockLightLevel"}, at={@At(value="RETURN")})
    private int onGetBlockLight(int n) {
        return Math.max(nK.C, n);
    }

    @ModifyExpressionValue(method={"extractRenderState"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/level/Level;getBrightness(Lnet/minecraft/world/level/LightLayer;Lnet/minecraft/core/BlockPos;)I")})
    private int onGetLightLevel(int n) {
        return Math.max(nK.C, n);
    }
}

