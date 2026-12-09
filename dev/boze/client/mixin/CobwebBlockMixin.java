/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import dev.boze.client.cI;
import dev.boze.client.nl_;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.WebBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={WebBlock.class})
public abstract class CobwebBlockMixin {
    private static final long a = 125608833317019L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"entityInside"}, at={@At(value="HEAD")}, cancellable=true)
    private void onOnEntityCollision(BlockState blockState, Level level, BlockPos blockPos, Entity entity, InsideBlockEffectApplier insideBlockEffectApplier, boolean bl, CallbackInfo callbackInfo) {
        long l = a ^ 0x5E7A96AF4E58L;
        try {
            if (entity != Minecraft.getInstance().player) return;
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
                            try {
                                throw new RuntimeException(matchException5);
                            }
                            catch (MatchException matchException6) {
                                throw new RuntimeException(matchException6);
                            }
                        }
                    }
                }
            }
        }
        {
            if (!nl_.x.m(new Object[0])) return;
            if (nl_.x.B.a() == cI.Off) return;
        }
        if (nl_.x.B.a() == cI.WebTP) return;
        if (nl_.x.B.a() == cI.Grim) return;
        callbackInfo.cancel();
        if (nl_.x.B.a() != cI.GrimOld) return;
        Minecraft.getInstance().player.connection.send(new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.STOP_DESTROY_BLOCK, blockPos, Direction.UP, 0));
        Minecraft.getInstance().player.connection.send(new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.ABORT_DESTROY_BLOCK, blockPos, Direction.UP, 0));
    }
}

