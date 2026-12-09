/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package dev.boze.client.mixin;

import dev.boze.client.Boze;
import dev.boze.client.k9;
import dev.boze.client.lc_;
import dev.boze.client.mn_;
import dev.boze.client.ob_;
import dev.boze.client.r2;
import dev.boze.client.tG;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Screen.class})
public abstract class ScreenMixin {
    @Shadow
    @Nullable
    public Minecraft minecraft;
    @Shadow
    public int width;
    @Shadow
    public Font font;
    @Shadow
    public int height;
    private static final long c = 4531271248280L;
    private static final Map f = new HashMap(13);

    @Shadow
    public abstract GuiEventListener addRenderableWidget(GuiEventListener var1);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"tick"}, at={@At(value="HEAD")})
    private void onTick(CallbackInfo callbackInfo) {
        long l;
        long l10;
        block13: {
            long l11;
            long l12 = l11 = c ^ 0x6745602003A0L;
            l10 = l12 ^ 0x75E54295AFA4L;
            l = l12 ^ 0x7E4F3E78498AL;
            try {
                if (!(this instanceof DisconnectedScreen)) return;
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
                        throw new RuntimeException(matchException3);
                    }
                }
            }
            {
                if (!mn_.x.m(new Object[0])) return;
                if (Boze.a((Object[])new Object[0]).e.a != null) break block13;
                return;
            }
        }
        try {
            if (mn_.A <= 0.0) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                mn_.a(objectArray);
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            mn_.A -= 0.05;
            if (mn_.z == null) return;
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            mn_.z.setMessage(Component.literal(mn_.c(objectArray)));
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Inject(method={"extractBackground"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderBackground(CallbackInfo callbackInfo) {
        long l = c ^ 0x3C682F514541L;
        long l10 = l ^ 0x612FEECBC1AEL;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (ob_.x(objectArray)) {
                callbackInfo.cancel();
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"extractRenderStateWithTooltipAndSubtitles"}, at={@At(value="HEAD")}, cancellable=true)
    private void onExtractRenderStateWithTooltip(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n10, float f, CallbackInfo callbackInfo) {
        block5: {
            block6: {
                long l = c ^ 0x34B0A5A59870L;
                long l10 = l ^ 0x4DCE432434CBL;
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l10;
                    objectArray[0] = this;
                    if (!r2.a(objectArray)) break block5;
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
                    if (this.minecraft == null) break block6;
                }
                this.minecraft.gui.hud.extractDeferredSubtitles();
            }
            callbackInfo.cancel();
        }
    }

    @Inject(method={"removed"}, at={@At(value="HEAD")})
    private void onRemoved(CallbackInfo callbackInfo) {
        long l = c ^ 0x1DBB48AC8E08L;
        long l10 = l ^ 0x64C5AE2D22B3L;
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = this;
            if (r2.a(objectArray)) {
                r2.r = null;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"clickCommandAction"}, at={@At(value="HEAD")}, cancellable=true)
    private static void onClickCommandAction(LocalPlayer localPlayer, String string, Screen screen, CallbackInfo callbackInfo) {
        long l = c ^ 0x2189DCE5C50DL;
        long l10 = l ^ 0x4853A0666E7DL;
        String string2 = k9.x.y.b(new Object[0]) + "/";
        try {
            if (string == null) return;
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
            if (!string.startsWith(string2)) return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = string.substring(string2.length());
        objectArray[0] = l10;
        tG.a.g(objectArray);
        callbackInfo.cancel();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"extractRenderState"}, at={@At(value="TAIL")})
    public void onRender(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n10, float f, CallbackInfo callbackInfo) {
        long l = c ^ 0x1F519F83D6FEL;
        try {
            if (lc_.x.E.a() == false) return;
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
            if (!(this instanceof JoinMultiplayerScreen)) return;
        }
        guiGraphicsExtractor.text(this.minecraft.font, Component.translatable("Logged in as " + this.minecraft.getUser().getName()), 6, 11, -1, true);
    }
}

