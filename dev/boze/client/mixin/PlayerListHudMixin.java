/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import dev.boze.client.ms_;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.Scoreboard;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={PlayerTabOverlay.class})
public abstract class PlayerListHudMixin {
    @Shadow
    @Final
    private Minecraft minecraft;
    private static final long a = 110911586258366L;
    private static final Map d = new HashMap(13);

    @ModifyConstant(constant={@Constant(longValue=80L)}, method={"getPlayerInfos"})
    private long modifyCount(long l) {
        long l10;
        long l11 = a ^ 0x52B9ABC35643L;
        try {
            l10 = ms_.x.m(new Object[0]) ? (long)ms_.x.y.a(new Object[0]).intValue() : l;
        }
        catch (MatchException matchException) {
            throw PlayerListHudMixin.a((Exception)matchException);
        }
        return l10;
    }

    @Inject(method={"getNameForDisplay"}, at={@At(value="HEAD")}, cancellable=true)
    public void getPlayerName(PlayerInfo playerInfo, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x78E8575C0FA6L;
        long l10 = l ^ 0x2AD12CF288BL;
        try {
            if (ms_.x.m(new Object[0])) {
                Object[] objectArray = new Object[2];
                objectArray[1] = l10;
                objectArray[0] = playerInfo;
                callbackInfoReturnable.setReturnValue(ms_.x.a(objectArray));
            }
        }
        catch (MatchException matchException) {
            throw PlayerListHudMixin.a((Exception)matchException);
        }
    }

    @Inject(method={"extractRenderState"}, at={@At(value="HEAD")})
    private void render$HEAD(GuiGraphicsExtractor guiGraphicsExtractor, int n, Scoreboard scoreboard, Objective objective, CallbackInfo callbackInfo) {
        long l = a ^ 0x56FAC647DE37L;
        try {
            if (ms_.x.m(new Object[0])) {
                guiGraphicsExtractor.pose().pushMatrix();
                guiGraphicsExtractor.pose().scale(ms_.x.A.a(new Object[0]).floatValue(), ms_.x.A.a(new Object[0]).floatValue());
            }
        }
        catch (MatchException matchException) {
            throw PlayerListHudMixin.a((Exception)matchException);
        }
    }

    @Inject(method={"extractRenderState"}, at={@At(value="TAIL")})
    private void render$TAIL(GuiGraphicsExtractor guiGraphicsExtractor, int n, Scoreboard scoreboard, Objective objective, CallbackInfo callbackInfo) {
        long l = a ^ 0x5F48FCF5905DL;
        try {
            if (ms_.x.m(new Object[0])) {
                guiGraphicsExtractor.pose().popMatrix();
            }
        }
        catch (MatchException matchException) {
            throw PlayerListHudMixin.a((Exception)matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @ModifyArg(method={"extractRenderState"}, at=@At(value="INVOKE", target="Ljava/lang/Math;min(II)I"), index=0)
    private int modifyWidth(int n) {
        int n10;
        block5: {
            long l = a ^ 0x16D8BA8B2BD4L;
            try {
                if (!ms_.x.m(new Object[0])) break block5;
            }
            catch (MatchException matchException) {
                try {
                    throw PlayerListHudMixin.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    throw PlayerListHudMixin.a((Exception)matchException2);
                }
            }
            {
                if (!ms_.x.B.a().booleanValue()) break block5;
            }
            n10 = n + 30;
            return n10;
        }
        n10 = n;
        return n10;
    }

    @ModifyConstant(constant={@Constant(intValue=20)}, method={"extractRenderState"})
    private int modifyHeight(int n) {
        int n10;
        long l = a ^ 0x73DEFB5A2C56L;
        try {
            n10 = ms_.x.m(new Object[0]) ? ms_.x.z.a(new Object[0]) : n;
        }
        catch (MatchException matchException) {
            throw PlayerListHudMixin.a((Exception)matchException);
        }
        return n10;
    }

    @Inject(method={"extractPingIcon"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderLatencyIcon(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n10, int n11, PlayerInfo playerInfo, CallbackInfo callbackInfo) {
        block6: {
            int n12;
            int n13;
            Font font;
            block8: {
                block7: {
                    long l = a ^ 0x468C2392E726L;
                    try {
                        if (!ms_.x.m(new Object[0]) || !ms_.x.B.a().booleanValue()) break block6;
                    }
                    catch (MatchException matchException) {
                        throw PlayerListHudMixin.a((Exception)matchException);
                    }
                    Minecraft minecraft = Minecraft.getInstance();
                    font = minecraft.font;
                    n13 = Mth.clamp(playerInfo.getLatency(), 0, 9999);
                    try {
                        if (n13 >= 150) break block7;
                        n12 = 59760;
                        break block8;
                    }
                    catch (MatchException matchException) {
                        throw PlayerListHudMixin.a((Exception)matchException);
                    }
                }
                try {
                    n12 = n13 < 300 ? 15192096 : 14107192;
                }
                catch (MatchException matchException) {
                    throw PlayerListHudMixin.a((Exception)matchException);
                }
            }
            int n14 = n12;
            String string = n13 + "ms";
            guiGraphicsExtractor.text(font, string, n10 + n - font.width(string), n11, n14);
            callbackInfo.cancel();
        }
    }

    /*
     * Exception decompiling
     */
    @Redirect(method={"extractRenderState"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/PlayerInfo;getSkin()Lnet/minecraft/world/entity/player/PlayerSkin;"))
    private PlayerSkin onGetSkinTexture(PlayerInfo var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }
}

