/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package dev.boze.client.mixin;

import com.mojang.realmsclient.gui.screens.RealmsNotificationsScreen;
import dev.boze.client.Boze;
import dev.boze.client.ei_;
import dev.boze.client.h__;
import dev.boze.client.lc_;
import dev.boze.client.mixin.ScreenMixin;
import dev.boze.client.sQ;
import dev.boze.client.wo;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CommonButtons;
import net.minecraft.client.gui.components.PlainTextButton;
import net.minecraft.client.gui.components.SplashRenderer;
import net.minecraft.client.gui.components.SpriteIconButton;
import net.minecraft.client.gui.screens.CreditsAndAttributionScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.options.AccessibilityOptionsScreen;
import net.minecraft.client.gui.screens.options.LanguageSelectScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={TitleScreen.class})
public abstract class TitleScreenMixin
extends ScreenMixin {
    @Shadow
    private RealmsNotificationsScreen realmsNotificationsScreen;
    @Shadow
    private boolean fading;
    @Shadow
    private long fadeInStart;
    @Shadow
    @Final
    public static Component COPYRIGHT_TEXT;
    @Shadow
    @Nullable
    private SplashRenderer splash;
    private static int aTX;
    private static int aTY;
    private static final long a;
    private static final Map h;

    @Shadow
    public abstract boolean realmsNotificationsEnabled();

    @Shadow
    public abstract int createNormalMenuOptions(int var1, int var2);

    @Shadow
    public abstract int createDemoMenuOptions(int var1, int var2);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"init"}, at={@At(value="HEAD")}, cancellable=true)
    public void onInit(CallbackInfo callbackInfo) {
        block15: {
            int n;
            int n10;
            int n11;
            block18: {
                block17: {
                    block16: {
                        long l = a ^ 0x464DEE0E4C4L;
                        try {
                            if (!lc_.x.D.a().booleanValue()) break block15;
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
                            callbackInfo.cancel();
                            if (this.splash != null) break block16;
                        }
                        this.splash = this.minecraft.gui.splashManager().getSplash();
                    }
                    n11 = this.font.width(COPYRIGHT_TEXT);
                    n10 = this.width - n11 - 2;
                    n = this.height / 4 + 48;
                    try {
                        if (!this.minecraft.isDemo()) break block17;
                        this.createDemoMenuOptions(n, 24);
                        break block18;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
                this.createNormalMenuOptions(n, 24);
            }
            this.addRenderableWidget(Button.builder(Component.literal("Boze"), button -> {
                wo.j.a = h__.Normal;
                this.minecraft.gui.setScreen(wo.j);
                wo.j.k = false;
            }).pos(this.width / 2 - 100, this.height / 4 + 48 + 72).size(200, 20).build());
            SpriteIconButton spriteIconButton = (SpriteIconButton)this.addRenderableWidget(CommonButtons.language(20, button -> this.minecraft.gui.setScreen(new LanguageSelectScreen((Screen)((TitleScreen)((Object)this)), this.minecraft.options, this.minecraft.getLanguageManager())), true));
            spriteIconButton.setPosition(this.width / 2 - 124, n + 72 + 12 + 24);
            this.addRenderableWidget(Button.builder(Component.translatable("menu.options"), button -> this.minecraft.gui.setScreen(new OptionsScreen((TitleScreen)((Object)this), this.minecraft.options, false))).bounds(this.width / 2 - 100, n + 72 + 12 + 24, 98, 20).build());
            this.addRenderableWidget(Button.builder(Component.translatable("menu.quit"), button -> this.minecraft.stop()).bounds(this.width / 2 + 2, n + 72 + 12 + 24, 98, 20).build());
            SpriteIconButton spriteIconButton2 = (SpriteIconButton)this.addRenderableWidget(CommonButtons.accessibility(20, button -> this.minecraft.gui.setScreen(new AccessibilityOptionsScreen((TitleScreen)((Object)this), this.minecraft.options)), true));
            try {
                spriteIconButton2.setPosition(this.width / 2 + 104, n + 72 + 12 + 24);
                this.addRenderableWidget(new PlainTextButton(n10, this.height - 10, n11, 10, COPYRIGHT_TEXT, button -> this.minecraft.gui.setScreen(new CreditsAndAttributionScreen((TitleScreen)((Object)this))), this.font));
                if (this.realmsNotificationsScreen == null) {
                    this.realmsNotificationsScreen = new RealmsNotificationsScreen();
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (this.realmsNotificationsEnabled()) {
                    this.realmsNotificationsScreen.init(this.width, this.height);
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        try {
            aTX = this.width / 2;
            aTY = this.height / 4 + 186;
            if (System.getenv("BOZE_SMOKETEST") == null) return;
            Boze.a.info("BOZE_SMOKETEST_TITLE_SCREEN");
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Override
    @Inject(method={"extractRenderState"}, at={@At(value="TAIL")})
    public void onRender(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n10, float f, CallbackInfo callbackInfo) {
        long l = a ^ 0x557A25C7CC44L;
        if (lc_.x.D.a().booleanValue()) {
            float f5 = 1.0f;
            if (this.fading) {
                float f10 = (float)(Util.getMillis() - this.fadeInStart) / 2000.0f;
                f10 = Mth.clamp(f10, 0.0f, 1.0f);
                f5 = Mth.clampedMap(f10, 0.5f, 1.0f, 0.0f, 1.0f);
            }
            int n11 = ARGB.white(f5);
            try {
                guiGraphicsExtractor.text(this.minecraft.font, Component.literal("Boze " + ei_.a), 2, this.height - 20, n11, true);
                if (!Boze.b.isEmpty()) {
                    guiGraphicsExtractor.text(this.minecraft.font, Component.literal("Build " + Boze.b), 2, this.height - 30, n11, true);
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            if (this.minecraft.getUser() != null) {
                MutableComponent mutableComponent = Component.literal("Logged in as " + this.minecraft.getUser().getName());
                guiGraphicsExtractor.text(this.minecraft.font, mutableComponent, this.width - 2 - this.font.width(mutableComponent), this.height - 20, n11, true);
            }
            try {
                if (!sQ.k) {
                    guiGraphicsExtractor.centeredText(this.minecraft.font, Component.literal("Please link your Discord at boze.dev/settings"), aTX, aTY, ARGB.color(f5, -65536));
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
    }

    static {
        a = 85988442649378L;
        h = new HashMap(13);
    }
}

