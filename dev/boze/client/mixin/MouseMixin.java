/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import dev.boze.client.Boze;
import dev.boze.client.dJ;
import dev.boze.client.f1;
import dev.boze.client.f2;
import dev.boze.client.f4;
import dev.boze.client.kd_;
import dev.boze.client.nI;
import dev.boze.client.nJ;
import dev.boze.client.nz_;
import dev.boze.client.th_;
import dev.boze.client.wo;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={MouseHandler.class})
public class MouseMixin {
    @Shadow
    private double accumulatedDX;
    @Shadow
    private double accumulatedDY;
    @Shadow
    @Final
    private Minecraft minecraft;
    private static final long a = 25654944566357L;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Inject(method={"onButton"}, at={@At(value="HEAD")}, cancellable=true)
    private void onMouseButton(long l, MouseButtonInfo mouseButtonInfo, int n, CallbackInfo callbackInfo) {
        long l10;
        block9: {
            boolean bl;
            int n10;
            long l11;
            long l12 = l11 = a ^ 0x204881FA72A6L;
            long l13 = l12 ^ 0x3C1F3879C5B6L;
            l10 = l12 ^ 0x5EACC4AA941EL;
            try {
                n10 = mouseButtonInfo.button();
                bl = n != 0;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = bl;
                objectArray[1] = n10;
                objectArray[0] = l13;
                th_.b(objectArray);
                if (Minecraft.getInstance().gui.screen() instanceof wo) return;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (!(Minecraft.getInstance().gui.screen() instanceof ChatScreen)) break block9;
            return;
        }
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = n;
            objectArray[0] = l10;
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = dJ.a(objectArray);
            objectArray2[1] = mouseButtonInfo;
            objectArray2[0] = mouseButtonInfo.button();
            if (!Boze.d.post(f1.a(objectArray2)).a(new Object[0])) return;
            callbackInfo.cancel();
            return;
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
    @Redirect(method={"turnPlayer"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/player/LocalPlayer;turn(DD)V"))
    private void updateMouseChangeLookDirection(LocalPlayer localPlayer, double d, double d9) {
        long l;
        long l10;
        block17: {
            long l11;
            long l12;
            block16: {
                long l13;
                long l14 = l13 = a ^ 0x37DC7072A103L;
                l12 = l14 ^ 0x65ACF12B3044L;
                l11 = l14 ^ 0x17FA42876B28L;
                long l15 = l14 ^ 0x37B283F5B931L;
                l10 = l14 ^ 0x5057DB9993B4L;
                l = l14 ^ 0x7ECCB91C8081L;
                try {
                    if (nI.x.m(new Object[0])) {
                        Object[] objectArray = new Object[2];
                        objectArray[1] = d9 * 0.15;
                        objectArray[0] = d * 0.15;
                        nI.x.a(objectArray);
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    if (kd_.x.O == null) break block16;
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
                    objectArray[0] = l15;
                    if (!kd_.x.a(objectArray)) return;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = d9 * 0.15;
                objectArray[0] = d * 0.15;
                kd_.x.e(objectArray);
                return;
            }
            try {
                if (!nJ.x.m(new Object[0])) break block17;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException3) {
                    throw new RuntimeException(matchException3);
                }
            }
            {
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                if (!nJ.x.a(objectArray)) break block17;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = d9 * 0.15;
            objectArray[1] = l11;
            objectArray[0] = d * 0.15;
            nJ.x.a(objectArray);
            return;
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (nz_.g(objectArray)) {
                localPlayer.turn(0.0, d9);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = d * 0.15;
                objectArray2[0] = l;
                nz_.d(objectArray2);
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = d9;
        objectArray[0] = d;
        f4 f42 = f4.a(objectArray);
        Boze.d.post(f42);
        d = f42.d;
        d9 = f42.e;
        localPlayer.turn(d, d9);
    }

    @Inject(method={"onScroll"}, at={@At(value="HEAD")}, cancellable=true)
    private void onMouseScroll(long l, double d, double d9, CallbackInfo callbackInfo) {
        Object[] objectArray = new Object[1];
        objectArray[0] = d9;
        if (Boze.d.post(f2.a(objectArray)).a(new Object[0])) {
            callbackInfo.cancel();
        }
    }
}

