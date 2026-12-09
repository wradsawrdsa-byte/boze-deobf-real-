/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import dev.boze.client.StringDecryptor;
import dev.boze.client.nX;
import dev.boze.client.n_;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.BlockQuadOutput;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ModelBlockRenderer.class})
public abstract class BlockModelRendererMixin {
    private static final long a = 57029669717711L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"tesselateBlock"}, at={@At(value="HEAD")})
    private void onRender(BlockQuadOutput blockQuadOutput, float f, float f5, float f10, BlockAndTintGetter blockAndTintGetter, BlockPos blockPos, BlockState blockState, BlockStateModel blockStateModel, long l, CallbackInfo callbackInfo) {
        long l10 = a ^ 0x5FDDFEC50E38L;
        nX nX2 = nX.x;
        try {
            if (!nX2.m(new Object[0])) return;
            if (StringDecryptor.a("\u00fd", (Object)nX2, (Object)new Object[]{blockState.getBlock()}, (long)-8104552706891053139L, (long)l10) == false) return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Vec3 vec3 = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5);
        try {
            if (Minecraft.getInstance().player == null) return;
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
            if (!(Minecraft.getInstance().player.getEyePosition().distanceToSqr(vec3) <= (double)(nX2.C.a(new Object[0]) * nX2.C.a(new Object[0])))) return;
        }
        nX2.J.add(new BlockPos(blockPos));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"tesselateAmbientOcclusion", "tesselateFlat"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderSmooth(BlockQuadOutput blockQuadOutput, float f, float f5, float f10, List list, BlockAndTintGetter blockAndTintGetter, BlockState blockState, BlockPos blockPos, CallbackInfo callbackInfo) {
        boolean bl;
        block8: {
            block7: {
                long l = a ^ 0x2BB2DF563B35L;
                long l10 = l ^ 0x66721D4E6CD2L;
                try {
                    if (!n_.x.m(new Object[0])) break block7;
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
                    objectArray[0] = l10;
                    if (n_.x.b(objectArray)) break block7;
                }
                bl = true;
                break block8;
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
}

