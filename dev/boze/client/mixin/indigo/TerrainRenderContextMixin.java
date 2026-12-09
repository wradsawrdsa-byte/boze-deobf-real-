/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.fabric.api.client.renderer.v1.mesh.QuadEmitter
 *  net.fabricmc.fabric.impl.client.indigo.renderer.render.AltModelBlockRendererImpl
 */
package dev.boze.client.mixin.indigo;

import dev.boze.client.StringDecryptor;
import dev.boze.client.nX;
import dev.boze.client.n_;
import net.fabricmc.fabric.api.client.renderer.v1.mesh.QuadEmitter;
import net.fabricmc.fabric.impl.client.indigo.renderer.render.AltModelBlockRendererImpl;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={AltModelBlockRendererImpl.class}, remap=false)
public class TerrainRenderContextMixin {
    private static final long a = 137603387421793L;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"tesselateBlock"}, at={@At(value="HEAD")}, cancellable=true)
    private void onBufferModel(QuadEmitter quadEmitter, float f, float f5, float f10, BlockAndTintGetter blockAndTintGetter, BlockPos blockPos, BlockState blockState, BlockStateModel blockStateModel, long l, CallbackInfo callbackInfo) {
        long l10;
        block13: {
            long l11 = a ^ 0x12C1884BC966L;
            l10 = l11 ^ 0x11F94261EC2FL;
            nX nX2 = nX.x;
            if (nX2.m(new Object[0]) && StringDecryptor.a("\u00fd", (Object)nX2, (Object)new Object[]{blockState.getBlock()}, (long)4212796002176381533L, (long)l11) != false) {
                Vec3 vec3 = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5);
                if (Minecraft.getInstance().player != null) {
                    try {
                        if (!(Minecraft.getInstance().player.getEyePosition().distanceToSqr(vec3) <= (double)(nX2.C.a(new Object[0]) * nX2.C.a(new Object[0])))) break block13;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    nX2.J.add(new BlockPos(blockPos));
                }
            }
        }
        if (!n_.x.m(new Object[0])) return;
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = blockState.getBlock();
            objectArray[0] = l10;
            if (n_.x.b(objectArray)) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        callbackInfo.cancel();
    }
}

