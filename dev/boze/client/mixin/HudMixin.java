/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import dev.boze.client.Boze;
import dev.boze.client.c__;
import dev.boze.client.gm_;
import dev.boze.client.lt_;
import dev.boze.client.ms_;
import dev.boze.client.nG;
import dev.boze.client.ob_;
import dev.boze.client.oc_;
import dev.boze.client.qh_;
import dev.boze.client.qj_;
import dev.boze.client.tB;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.scores.Objective;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Hud.class})
public abstract class HudMixin {
    private static final long a = 16685657779865L;
    private static final Map d = new HashMap(13);

    @Inject(method={"extractSelectedItemName"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderHeldItemTooltip(GuiGraphicsExtractor guiGraphicsExtractor, CallbackInfo callbackInfo) {
        long l = a ^ 0x113603F9AF3AL;
        long l10 = l ^ 0x3E681D7B4B7CL;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (ob_.f(objectArray)) {
                callbackInfo.cancel();
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Inject(method={"extractPortalOverlay"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderPortalOverlay(GuiGraphicsExtractor guiGraphicsExtractor, float f, CallbackInfo callbackInfo) {
        long l = a ^ 0x624B2863E193L;
        long l10 = l ^ 0x56FDD545B327L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (ob_.g(objectArray)) {
                callbackInfo.cancel();
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Inject(method={"extractSpyglassOverlay"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderSpyglassOverlay(GuiGraphicsExtractor guiGraphicsExtractor, float f, CallbackInfo callbackInfo) {
        long l = a ^ 0x17D7415DD417L;
        long l10 = l ^ 0x1B96DB47E9B5L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (ob_.h(objectArray)) {
                callbackInfo.cancel();
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @WrapWithCondition(method={"extractCameraOverlays"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/Hud;extractTextureOverlay(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/resources/Identifier;F)V")})
    private boolean onExtractCameraOverlay(Hud hud, GuiGraphicsExtractor guiGraphicsExtractor, Identifier identifier, float f) {
        String string;
        block10: {
            long l = a ^ 0x4C31A5064ED6L;
            long l10 = l ^ 0x4E184192474L;
            string = identifier.toString();
            try {
                if (!string.contains("powder_snow")) break block10;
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
            if (!ob_.i(objectArray)) break block10;
            return false;
        }
        try {
            if (!string.contains("pumpkin")) return true;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException3) {
                throw new RuntimeException(matchException3);
            }
        }
        if (!Boze.d.post(gm_.a(new Object[]{c__.Pumpkin})).a(new Object[0])) return true;
        return false;
    }

    @ModifyArg(method={"extractTabList"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/gui/components/PlayerTabOverlay;extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;ILnet/minecraft/world/scores/Scoreboard;Lnet/minecraft/world/scores/Objective;)V"), index=1)
    private int renderPlayerList$render(int n) {
        long l = a ^ 0x741F3526EADBL;
        try {
            if (ms_.x.m(new Object[0])) {
                return (int)((float)n / ms_.x.A.a(new Object[0]).floatValue());
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return n;
    }

    @WrapOperation(method={"extractPlayerHealth"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/Hud;getVehicleMaxHearts(Lnet/minecraft/world/entity/LivingEntity;)I")})
    private int renderStatusBars$getHeartCount(Hud hud, LivingEntity livingEntity, Operation operation) {
        long l = a ^ 0x9151CEA207AL;
        long l10 = l ^ 0x6F3019DB0DADL;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (ob_.j(objectArray)) {
                return 1;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return (Integer)operation.call(hud, livingEntity);
    }

    @WrapWithCondition(method={"extractPlayerHealth"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/Hud;extractHearts(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/entity/player/Player;IIIIFIIIZ)V")})
    private boolean renderStatusBars$renderHealthBar(Hud hud, GuiGraphicsExtractor guiGraphicsExtractor, Player player, int n, int n10, int n11, int n12, float f, int n13, int n14, int n15, boolean bl) {
        boolean bl2;
        long l = a ^ 0x6FAB7F093792L;
        long l10 = l ^ 0x30587EE9FEDBL;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            bl2 = !ob_.v(objectArray);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @WrapOperation(method={"extractHearts"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/Hud$HeartType;forPlayer(Lnet/minecraft/world/entity/player/Player;)Lnet/minecraft/client/gui/Hud$HeartType;")})
    private Hud.HeartType renderHealthBar$fromPlayerState(Player player, Operation operation) {
        long l = a ^ 0x335433B7526L;
        long l10 = l ^ 0x1E0B3153B9CAL;
        int n = (int)(l10 >>> 48);
        int n10 = (int)(l10 << 16 >>> 32);
        int n11 = (int)(l10 << 48 >>> 48);
        Hud.HeartType heartType = (Hud.HeartType)((Object)operation.call(player));
        try {
            Object[] objectArray = new Object[3];
            objectArray[2] = (int)((char)n11);
            objectArray[1] = n10;
            objectArray[0] = (int)((char)n);
            if (!ob_.w(objectArray)) return heartType;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        if (heartType != Hud.HeartType.WITHERED) return heartType;
        return Hud.HeartType.NORMAL;
    }

    @WrapWithCondition(method={"extractPlayerHealth"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/Hud;extractFood(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/entity/player/Player;II)V")})
    private boolean renderStatusBars$renderFood(Hud hud, GuiGraphicsExtractor guiGraphicsExtractor, Player player, int n, int n10) {
        boolean bl;
        long l = a ^ 0x79CF2DE347B4L;
        long l10 = l ^ 0x1FEA28D26A63L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            bl = !ob_.j(objectArray);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    @WrapWithCondition(method={"extractPlayerHealth"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/Hud;extractAirBubbles(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/entity/player/Player;III)V")})
    private boolean renderStatusBars$renderAirBubbles(Hud hud, GuiGraphicsExtractor guiGraphicsExtractor, Player player, int n, int n10, int n11) {
        boolean bl;
        long l = a ^ 0x4D7D91F42DEFL;
        long l10 = l ^ 0x2E78ED9F65A1L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            bl = !ob_.k(objectArray);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    @WrapOperation(method={"extractItemHotbar"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal=0)})
    private void renderHotbar$drawGuiTexture$1(GuiGraphicsExtractor guiGraphicsExtractor, RenderPipeline renderPipeline, Identifier identifier, int n, int n10, int n11, int n12, Operation operation) {
        block2: {
            long l;
            long l10 = l = a ^ 0x15DBDB6D5CA4L;
            long l11 = l10 ^ 0x3DD3E2BE825FL;
            long l12 = l10 ^ 0x3330B57D4104L;
            try {
                operation.call(guiGraphicsExtractor, renderPipeline, identifier, n, n10, n11, n12);
                if (!lt_.x.m(new Object[0])) break block2;
                Object[] objectArray = new Object[1];
                objectArray[0] = l11;
                if (tB.a(objectArray) != lt_.x) break block2;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            int n13 = tB.b(objectArray);
            int n14 = guiGraphicsExtractor.guiWidth() / 2 - 91 + n13 * 20 + 3;
            int n15 = guiGraphicsExtractor.guiHeight() - 22 + 3;
            int n16 = 16;
            int n17 = 16;
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = Float.valueOf(n17);
            objectArray2[2] = Float.valueOf(n16);
            objectArray2[1] = Float.valueOf(n15);
            objectArray2[0] = Float.valueOf(n14);
            lt_.x.d(objectArray2);
        }
    }

    /*
     * Unable to fully structure code
     */
    @WrapOperation(method={"extractSlot"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/GuiGraphicsExtractor;item(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;III)V")})
    private void tooltips$renderMapInHotbarSlot(GuiGraphicsExtractor var1_1, LivingEntity var2_2, ItemStack var3_3, int var4_4, int var5_5, int var6_6, Operation var7_7) {
        block3: {
            var8_8 = HudMixin.a ^ 32047474650458L;
            var10_9 = var8_8 ^ 104609487071718L;
            if (!(var2_2 instanceof Player)) { /* pseudo: GOTO lbl18 */ }
            var12_10 = (Player)var2_2;
            try {
                v0 = new Object[6];
                v0[5] = var10_9;
                v0[4] = var5_5;
                v0[3] = var4_4;
                v0[2] = var3_3;
                v0[1] = var12_10;
                v0[0] = var1_1;
                if (oc_.x.a(v0)) break block3;
lbl18:
                // 2 sources

                var7_7.call(new Object[]{var1_1, var2_2, var3_3, var4_4, var5_5, var6_6});
            }
            catch (MatchException v1) {
                throw new RuntimeException(v1);
            }
        }
    }

    @Inject(method={"extractRenderState"}, at={@At(value="TAIL")})
    private void onRenderPost(GuiGraphicsExtractor guiGraphicsExtractor, DeltaTracker deltaTracker, CallbackInfo callbackInfo) {
        guiGraphicsExtractor.nextStratum();
        if (!qj_.k) {
            qj_.a(new Object[0]);
        }
        qh_.a(new Object[0]);
        guiGraphicsExtractor.nextStratum();
        qh_.a(new Object[0]);
    }

    @Inject(method={"displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/scores/Objective;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderScoreboard(GuiGraphicsExtractor guiGraphicsExtractor, Objective objective, CallbackInfo callbackInfo) {
        long l = a ^ 0x4919936340C2L;
        long l10 = l ^ 0x4028CDE4528L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (ob_.d(objectArray)) {
                callbackInfo.cancel();
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Inject(method={"extractVignette"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderVignetteOverlay(GuiGraphicsExtractor guiGraphicsExtractor, Entity entity, CallbackInfo callbackInfo) {
        callbackInfo.cancel();
    }

    @Inject(method={"extractEffects"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderStatusEffectOverlay(GuiGraphicsExtractor guiGraphicsExtractor, DeltaTracker deltaTracker, CallbackInfo callbackInfo) {
        long l = a ^ 0x1562ACBD0832L;
        long l10 = l ^ 0x339D8200C9CDL;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (ob_.y(objectArray)) {
                callbackInfo.cancel();
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Inject(method={"extractCrosshair"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderCrosshair(GuiGraphicsExtractor guiGraphicsExtractor, DeltaTracker deltaTracker, CallbackInfo callbackInfo) {
        long l = a ^ 0x40C78447FABAL;
        try {
            if (nG.x.m(new Object[0])) {
                callbackInfo.cancel();
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }
}

