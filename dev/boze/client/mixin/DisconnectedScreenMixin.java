/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import dev.boze.client.Boze;
import dev.boze.client.h__;
import dev.boze.client.lc_;
import dev.boze.client.mixin.ScreenMixin;
import dev.boze.client.mn_;
import dev.boze.client.wo;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={DisconnectedScreen.class})
public abstract class DisconnectedScreenMixin
extends ScreenMixin {
    @Shadow
    @Final
    private LinearLayout layout;
    private static final long a = 34923895451626L;
    private static final Map h = new HashMap(13);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"init"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/layouts/LinearLayout;arrangeElements()V", shift=At.Shift.BEFORE)})
    private void onInitPre(CallbackInfo callbackInfo) {
        block10: {
            String string;
            Button.Builder builder;
            Button.Builder builder2;
            LinearLayout linearLayout;
            block12: {
                block11: {
                    long l = a ^ 0x79ED38E20DF3L;
                    long l10 = l ^ 0x7B3B380B81ABL;
                    try {
                        if (!mn_.x.m(new Object[0])) break block10;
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
                        Button.Builder builder3;
                        if (Boze.a((Object[])new Object[0]).e.a == null) break block10;
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        mn_.z = this.layout.addChild(new Button.Builder(Component.literal(mn_.c(objectArray)), button -> {
                            long l = a ^ 0x6BE7469D5D77L;
                            long l10 = l ^ 0x629B3A993701L;
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l10;
                            mn_.a(objectArray);
                        }).build());
                        linearLayout = this.layout;
                        builder2 = builder3;
                        builder = builder3;
                        if (!mn_.x.m(new Object[0])) break block11;
                    }
                    string = "Disable ";
                    break block12;
                }
                string = "Enable ";
            }
            builder2(Component.literal(string + "AutoReconnect"), button -> {
                boolean bl;
                mn_ mn_2;
                long l;
                long l10 = l = a ^ 0x123F1A34182L;
                long l11 = l10 ^ 0x12F1B0C8AC42L;
                long l12 = l10 ^ 0x3F5F14ACDDAL;
                try {
                    mn_2 = mn_.x;
                    bl = !mn_.x.m(new Object[0]);
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l11;
                objectArray[0] = bl;
                mn_2.n(objectArray);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l12;
                mn_.z.setMessage(Component.literal(mn_.c(objectArray2)));
                mn_.A = mn_.x.y.a(new Object[0]);
            });
            linearLayout.addChild(builder.build());
        }
        try {
            if (lc_.x.E.a() == false) return;
            this.addRenderableWidget(new Button.Builder(Component.literal("Accounts"), button -> {
                wo.j.a = h__.AltManager;
                wo.j.p = (Screen)((Object)this);
                this.minecraft.gui.setScreen(wo.j);
            }).pos(this.width - 106, 6).size(100, 20).build());
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }
}

