/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import dev.boze.client.ob_;
import net.minecraft.client.renderer.fog.environment.MobEffectFogEnvironment;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value={MobEffectFogEnvironment.class})
public abstract class StatusEffectFogModifierMixin {
    private static final long a = 66983672343281L;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"isApplicable"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;hasEffect(Lnet/minecraft/core/Holder;)Z"))
    private boolean hasStatusEffect(LivingEntity livingEntity, Holder holder) {
        long l;
        block10: {
            long l10;
            long l11 = l10 = a ^ 0x2A10168D1A3DL;
            long l12 = l11 ^ 0x7921EBF31569L;
            l = l11 ^ 0x6216E84C1A3DL;
            try {
                if (holder != MobEffects.BLINDNESS) break block10;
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
            objectArray[0] = l12;
            if (!ob_.F(objectArray)) break block10;
            return false;
        }
        try {
            if (holder != MobEffects.DARKNESS) return livingEntity.hasEffect(holder);
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException3) {
                throw new RuntimeException(matchException3);
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        if (!ob_.G(objectArray)) return livingEntity.hasEffect(holder);
        return false;
    }
}

