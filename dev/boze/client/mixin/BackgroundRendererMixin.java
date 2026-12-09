/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.mojang.blaze3d.buffers.GpuBuffer;
import dev.boze.client.n9;
import dev.boze.client.n_;
import dev.boze.client.ob_;
import dev.boze.client.qt_;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.LivingEntity;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={FogRenderer.class})
public class BackgroundRendererMixin {
    @Shadow
    @Final
    private GpuBuffer emptyBuffer;
    @Shadow
    @Final
    public static int FOG_UBO_SIZE;
    private static final long a;

    @Redirect(method={"computeFogColor"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;hasEffect(Lnet/minecraft/core/Holder;)Z"))
    private boolean hasStatusEffect(LivingEntity livingEntity, Holder holder) {
        long l = a ^ 0x155ACEDBDB64L;
        long l10 = l ^ 0x3A4918917D32L;
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = holder;
            objectArray[0] = l10;
            if (ob_.q(objectArray)) {
                return false;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return livingEntity.hasEffect(holder);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getBuffer"}, at={@At(value="HEAD")}, cancellable=true)
    private void getFogBuffer$HEAD(FogRenderer.FogMode fogMode, CallbackInfoReturnable callbackInfoReturnable) {
        block5: {
            long l = a ^ 0x33217494442AL;
            long l10 = l ^ 0x49C4CF483975L;
            try {
                if (n_.x.m(new Object[0])) break block5;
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
                if (!ob_.A(objectArray)) return;
            }
        }
        callbackInfoReturnable.setReturnValue(this.emptyBuffer.slice(0L, FOG_UBO_SIZE));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"computeFogColor"}, at={@At(value="HEAD")}, cancellable=true)
    private void getFogColor$HEAD(Camera camera, float f, ClientLevel clientLevel, int n, float f5, Vector4f vector4f, CallbackInfo callbackInfo) {
        block6: {
            long l;
            long l10 = l = a ^ 0x40EAFFD3E533L;
            long l11 = l10 ^ 0x75D94A4DD2EL;
            long l12 = l10 ^ 0x3A0F440F986CL;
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
                if (!n9.x.N.a().booleanValue()) break block6;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            if (!ob_.A(objectArray)) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l11;
                qt_ qt_2 = n9.x.O.a((Object[])new Object[0]).b.a(objectArray2);
                vector4f.set((float)qt_2.d / 255.0f, (float)qt_2.e / 255.0f, (float)qt_2.f / 255.0f, n9.x.O.a((Object[])new Object[0]).c);
                callbackInfo.cancel();
            }
        }
    }

    static {
        a = 133521614865462L;
    }
}

