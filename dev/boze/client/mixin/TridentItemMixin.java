/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import dev.boze.client.nw_;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.TridentItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(value={TridentItem.class})
public class TridentItemMixin {
    private static final long a = 79361943277192L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @ModifyArgs(method={"releaseUsing"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/entity/player/Player;push(DDD)V"))
    private void modifyVelocity(Args args) {
        boolean bl;
        double d;
        block11: {
            block10: {
                double d9;
                long l = a ^ 0x73D9A2A44363L;
                long l10 = l ^ 0x16311B353D52L;
                try {
                    d9 = nw_.x.m(new Object[0]) ? nw_.x.y.a(new Object[0]) : 1.0;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                d = d9;
                try {
                    if (!nw_.x.m(new Object[0])) break block10;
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
                    if (!nw_.x.C.a(new Object[0]).d(objectArray)) break block10;
                }
                bl = true;
                break block11;
            }
            bl = false;
        }
        boolean bl2 = bl;
        try {
            if (bl2) {
                args.set(0, -Minecraft.getInstance().player.getDeltaMovement().x);
                args.set(1, -Minecraft.getInstance().player.getDeltaMovement().y);
                args.set(2, -Minecraft.getInstance().player.getDeltaMovement().z);
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        args.set(0, (Double)args.get(0) * d);
        args.set(1, (Double)args.get(1) * d);
        args.set(2, (Double)args.get(2) * d);
    }

    @ModifyConstant(method={"releaseUsing"}, constant={@Constant(intValue=10)})
    public int modifyDelay(int n) {
        int n10;
        long l = a ^ 0x784C99588E2DL;
        try {
            n10 = nw_.x.m(new Object[0]) ? 0 : n;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return n10;
    }

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"use"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/entity/player/Player;isInWaterOrRain()Z"))
    private boolean isInWaterUse(Player player) {
        block8: {
            long l = a ^ 0x4278BF59C71CL;
            if (!nw_.x.m(new Object[0])) break block8;
            try {
                if (nw_.x.z.a() != false) return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        if (!player.isInWaterOrRain()) return false;
        return true;
        {
            if (true) { // pseudo catch (MatchException matchException)
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
        }
    }

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"releaseUsing"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/entity/player/Player;isInWaterOrRain()Z"))
    private boolean isInWaterPostUse(Player player) {
        block8: {
            long l = a ^ 0x38DC827B036FL;
            if (!nw_.x.m(new Object[0])) break block8;
            try {
                if (nw_.x.z.a() != false) return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        if (!player.isInWaterOrRain()) return false;
        return true;
        {
            if (true) { // pseudo catch (MatchException matchException)
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
        }
    }
}

