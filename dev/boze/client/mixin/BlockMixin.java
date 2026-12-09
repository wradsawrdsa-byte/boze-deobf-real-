/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.boze.client.mixin.AbstractBlockMixin;
import dev.boze.client.n_;
import dev.boze.client.nh_;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Block.class})
public abstract class BlockMixin
extends AbstractBlockMixin {
    private static final long a = 48771912984699L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getFriction"}, at={@At(value="RETURN")}, cancellable=true)
    public void onGetSlipperiness(CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x7DD6679CA6A8L;
        Block block = (Block)((Object)this);
        try {
            if (!nh_.x.m(new Object[0])) return;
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
                        try {
                            throw new RuntimeException(matchException4);
                        }
                        catch (MatchException matchException5) {
                            throw new RuntimeException(matchException5);
                        }
                    }
                }
            }
        }
        if (block != Blocks.ICE && block != Blocks.BLUE_ICE && block != Blocks.FROSTED_ICE) {
            if (block != Blocks.PACKED_ICE) return;
        }
        callbackInfoReturnable.setReturnValue(Float.valueOf(this.friction * nh_.x.y.a(new Object[0]).floatValue()));
    }

    @ModifyReturnValue(method={"shouldRenderFace"}, at={@At(value="RETURN")})
    private static boolean onShouldDrawSide(boolean bl, BlockState blockState, BlockState blockState2, Direction direction) {
        long l = a ^ 0x32A8F70E355BL;
        long l10 = l ^ 0x167FD75BF25CL;
        try {
            if (n_.x.m(new Object[0])) {
                Object[] objectArray = new Object[5];
                objectArray[4] = bl;
                objectArray[3] = l10;
                objectArray[2] = direction;
                objectArray[1] = blockState2;
                objectArray[0] = blockState;
                return n_.x.a(objectArray);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }
}

