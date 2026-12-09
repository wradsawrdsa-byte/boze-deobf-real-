/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.caffeinemc.mods.sodium.client.render.chunk.compile.ChunkBuildBuffers
 *  net.caffeinemc.mods.sodium.client.render.chunk.translucent_sorting.TranslucentGeometryCollector
 *  net.caffeinemc.mods.sodium.client.world.LevelSlice
 *  net.caffeinemc.mods.sodium.fabric.render.FluidRendererImpl
 */
package dev.boze.client.mixin.sodium;

import dev.boze.client.StringDecryptor;
import dev.boze.client.nX;
import dev.boze.client.n_;
import net.caffeinemc.mods.sodium.client.render.chunk.compile.ChunkBuildBuffers;
import net.caffeinemc.mods.sodium.client.render.chunk.translucent_sorting.TranslucentGeometryCollector;
import net.caffeinemc.mods.sodium.client.world.LevelSlice;
import net.caffeinemc.mods.sodium.fabric.render.FluidRendererImpl;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={FluidRendererImpl.class}, remap=false)
public class FluidRendererImplMixin {
    private static final long a = 12631365481802L;

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"render"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRender(LevelSlice levelSlice, BlockState blockState, FluidState fluidState, BlockPos blockPos, BlockPos blockPos2, TranslucentGeometryCollector translucentGeometryCollector, ChunkBuildBuffers chunkBuildBuffers, CallbackInfo callbackInfo) {
        boolean bl;
        block16: {
            block15: {
                long l;
                block14: {
                    long l10 = a ^ 0x6A2A9D81E9EDL;
                    l = l10 ^ 0x1F48E6A04D8FL;
                    nX nX2 = nX.x;
                    if (nX2.m(new Object[0]) && StringDecryptor.a("\u00fd", (Object)nX2, (Object)new Object[]{fluidState.createLegacyBlock().getBlock()}, (long)-7217347065030306819L, (long)l10) != false) {
                        Vec3 vec3 = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5);
                        if (Minecraft.getInstance().player != null) {
                            if (!(Minecraft.getInstance().player.getEyePosition().distanceToSqr(vec3) <= (double)(nX2.C.a(new Object[0]) * nX2.C.a(new Object[0])))) break block14;
                            nX2.J.add(new BlockPos(blockPos));
                            break block14;
                            if (true) { // pseudo catch (MatchException matchException)
                                throw matchException;
                            }
                        }
                    }
                }
                if (!n_.x.m(new Object[0])) break block15;
                Object[] objectArray = new Object[2];
                objectArray[1] = fluidState.createLegacyBlock().getBlock();
                objectArray[0] = l;
                if (n_.x.b(objectArray)) break block15;
                bl = true;
                break block16;
                if (true) { // pseudo catch (MatchException matchException)
                    throw matchException;
                }
            }
            bl = false;
        }
        boolean bl2 = bl;
        if (!bl2) return;
        callbackInfo.cancel();
    }
}

