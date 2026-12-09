/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package dev.boze.client.mixin;

import com.google.gson.JsonPrimitive;
import dev.boze.client.Boze;
import dev.boze.client.RotationManager;
import dev.boze.client.fY;
import dev.boze.client.jl_;
import dev.boze.client.nl_;
import dev.boze.client.r2;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Overlay;
import net.minecraft.client.gui.screens.Screen;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Gui.class})
public abstract class GuiMixin {
    @Shadow
    @Nullable
    private Screen screen;
    @Shadow
    @Nullable
    private Overlay overlay;
    private static final long a = 88599863008094L;

    @Inject(method={"setScreen"}, at={@At(value="HEAD")}, cancellable=true)
    private void onSetScreen(Screen screen, CallbackInfo callbackInfo) {
        if (Boze.d.post(fY.a(new Object[]{screen})).a(new Object[0])) {
            callbackInfo.cancel();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"setScreen"}, at={@At(value="TAIL")})
    private void onSetScreenTail(Screen screen, CallbackInfo callbackInfo) {
        long l;
        block10: {
            JsonPrimitive jsonPrimitive;
            String string;
            long l10;
            long l11 = l10 = a ^ 0x433FEB2A611CL;
            l = l11 ^ 0x2D8CD5D559C3L;
            long l12 = l11 ^ 0x76B426DD6B9FL;
            try {
                if (!jl_.a(new Object[0])) break block10;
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
                JsonPrimitive jsonPrimitive2;
                string = "screen";
                jsonPrimitive = jsonPrimitive2;
                jsonPrimitive2(screen == null ? "none" : screen.getClass().getSimpleName());
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l12;
            objectArray[1] = jsonPrimitive;
            objectArray[0] = string;
            jl_.d(objectArray);
        }
        try {
            if (screen == null) return;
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
            if (!nl_.x.m(new Object[0])) return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        nl_.x.g(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"tick"}, at={@At(value="FIELD", target="Lnet/minecraft/client/gui/Gui;overlay:Lnet/minecraft/client/gui/screens/Overlay;")})
    public void onHandleInputEventsGui(CallbackInfo callbackInfo) {
        long l;
        block8: {
            long l10 = a ^ 0x5146969FE2A6L;
            l = l10 ^ 0x503E77BEC372L;
            try {
                if (r2.s) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (this.overlay != null) break block8;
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
                if (this.screen == null) return;
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        RotationManager.a.b(objectArray);
    }
}

