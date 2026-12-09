/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package dev.boze.client.mixin;

import dev.boze.client.la_;
import dev.boze.client.mixin.PlayerEntityMixin;
import java.util.Locale;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.resources.DefaultPlayerSkin;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={AbstractClientPlayer.class})
public abstract class AbstractClientPlayerEntityMixin
extends PlayerEntityMixin {
    private static final long a = 24232711467184L;

    @Shadow
    @Nullable
    public abstract PlayerInfo getPlayerInfo();

    @Shadow
    public abstract void tick();

    @Shadow
    public abstract void addWalkedDistance(float var1);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getSkin"}, at={@At(value="HEAD")}, cancellable=true)
    public void onGetSkinTextures(CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x4E189D42A551L;
        try {
            if (this.getPlayerInfo() == null) return;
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
                        throw new RuntimeException(matchException4);
                    }
                }
            }
        }
        {
            if (!la_.x.m(new Object[0])) return;
            if (la_.x.z.a() == false) return;
        }
        if (!la_.x.A.a(new Object[0]).containsKey(this.getPlayerInfo().getProfile().name().toLowerCase(Locale.ROOT))) return;
        callbackInfoReturnable.setReturnValue(DefaultPlayerSkin.getDefaultSkin());
    }
}

