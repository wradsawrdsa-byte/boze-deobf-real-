/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.caffeinemc.mods.sodium.api.util.ColorABGR
 *  net.caffeinemc.mods.sodium.api.util.ColorARGB
 *  net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderer
 */
package dev.boze.client.mixin.sodium;

import dev.boze.client.StringDecryptor;
import dev.boze.client.n9;
import dev.boze.client.nX;
import dev.boze.client.n_;
import dev.boze.client.qt_;
import net.caffeinemc.mods.sodium.api.util.ColorABGR;
import net.caffeinemc.mods.sodium.api.util.ColorARGB;
import net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={BlockRenderer.class}, remap=false)
public class BlockRendererMixin {
    private static final long a = 118725743346282L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"renderModel"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderModel(BlockStateModel blockStateModel, BlockState blockState, BlockPos blockPos, BlockPos blockPos2, CallbackInfo callbackInfo) {
        boolean bl;
        block14: {
            block13: {
                long l;
                block12: {
                    long l10 = a ^ 0x6A517D611C45L;
                    l = l10 ^ 0x7FB5038FCF07L;
                    nX nX2 = nX.x;
                    try {
                        if (!nX2.m(new Object[0]) || StringDecryptor.a("\u00fd", (Object)nX2, (Object)new Object[]{blockState.getBlock()}, (long)1828098509027840373L, (long)l10) == false) break block12;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    Vec3 vec3 = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5);
                    try {
                        if (Minecraft.getInstance().player.getEyePosition().distanceToSqr(vec3) <= (double)(nX2.C.a(new Object[0]) * nX2.C.a(new Object[0]))) {
                            nX2.J.add(new BlockPos(blockPos));
                        }
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
                try {
                    if (!n_.x.m(new Object[0])) break block13;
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
                    Object[] objectArray = new Object[2];
                    objectArray[1] = blockState.getBlock();
                    objectArray[0] = l;
                    if (n_.x.b(objectArray)) break block13;
                }
                bl = true;
                break block14;
            }
            bl = false;
        }
        boolean bl2 = bl;
        try {
            if (!bl2) return;
            callbackInfo.cancel();
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Redirect(method={"bufferQuad"}, at=@At(value="INVOKE", target="Lnet/caffeinemc/mods/sodium/api/util/ColorARGB;toABGR(I)I"))
    private int setColor(int n) {
        boolean bl;
        long l;
        block7: {
            boolean bl2;
            block6: {
                long l10 = a ^ 0x294B34FD1935L;
                l = l10 ^ 0x7C694E24A774L;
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
                    if (!n9.x.Y.a().booleanValue()) break block6;
                }
                bl2 = true;
                break block7;
            }
            bl2 = bl = false;
        }
        if (bl) {
            int n10 = ColorARGB.unpackAlpha((int)n);
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            qt_ qt_2 = n9.x.Z.a((Object[])new Object[0]).b.a(objectArray);
            return ColorABGR.pack((int)qt_2.d, (int)qt_2.e, (int)qt_2.f, (int)n10);
        }
        return ColorARGB.toABGR((int)n);
    }
}

