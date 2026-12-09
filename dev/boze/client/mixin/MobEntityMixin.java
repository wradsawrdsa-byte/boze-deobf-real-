/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.boze.client.nq_;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={Mob.class})
public abstract class MobEntityMixin {
    private static final long a = 20081638435034L;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @ModifyReturnValue(method={"isSaddled"}, at={@At(value="RETURN")})
    public boolean hasSaddleEquipped$RETURN(boolean bl) {
        long l = a ^ 0x3D33E32F2652L;
        long l10 = l ^ 0x5B2169E2B76BL;
        try {
            if (bl) return true;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        if (!nq_.x.a(objectArray)) return false;
        return true;
    }
}

