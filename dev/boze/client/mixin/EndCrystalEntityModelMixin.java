/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.boze.client.n9;
import net.minecraft.client.model.object.crystal.EndCrystalModel;
import net.minecraft.client.renderer.entity.state.EndCrystalRenderState;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={EndCrystalModel.class})
public class EndCrystalEntityModelMixin {
    private static final long a = 33446120247681L;

    @ModifyExpressionValue(method={"setupAnim(Lnet/minecraft/client/renderer/entity/state/EndCrystalRenderState;)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/entity/EndCrystalRenderer;getY(F)F")})
    private float setAngles$getYOffset(float f, EndCrystalRenderState endCrystalRenderState) {
        block2: {
            long l = a ^ 0x4C0CC46299D1L;
            try {
                if (!n9.x.m(new Object[0]) || !n9.x.G.a().booleanValue()) break block2;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            float f5 = Mth.sin(endCrystalRenderState.ageInTicks * 0.2f) / 2.0f + 0.5f;
            f5 = (f5 * f5 + f5) * 0.4f * n9.x.K.a(new Object[0]).floatValue();
            return f5 - 1.4f;
        }
        return f;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @ModifyExpressionValue(method={"setupAnim(Lnet/minecraft/client/renderer/entity/state/EndCrystalRenderState;)V"}, at={@At(value="FIELD", target="Lnet/minecraft/client/renderer/entity/state/EndCrystalRenderState;ageInTicks:F", ordinal=0)})
    private float setAngles$age(float f) {
        long l = a ^ 0x6854AA531911L;
        try {
            if (!n9.x.m(new Object[0])) return f;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        if (!n9.x.G.a().booleanValue()) return f;
        return f * n9.x.J.a(new Object[0]).floatValue();
    }
}

