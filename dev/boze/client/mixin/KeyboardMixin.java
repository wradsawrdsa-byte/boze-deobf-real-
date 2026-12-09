/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import dev.boze.client.Boze;
import dev.boze.client.dJ;
import dev.boze.client.f0;
import dev.boze.client.th_;
import dev.boze.client.ti_;
import dev.boze.client.wo;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={KeyboardHandler.class})
public abstract class KeyboardMixin {
    private static final long a = 91570114450360L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"keyPress"}, at={@At(value="HEAD")}, cancellable=true)
    public void onKey(long l, int n, KeyEvent keyEvent, CallbackInfo callbackInfo) {
        boolean bl;
        int n10;
        long l10;
        long l11 = l10 = a ^ 0x193556534B43L;
        long l12 = l11 ^ 0x23CC06FCF216L;
        long l13 = l11 ^ 0x2476A93292FDL;
        try {
            if (keyEvent.key() == -1) return;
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
            n10 = keyEvent.key();
            bl = n != 0;
        }
        try {
            Object[] objectArray = new Object[3];
            objectArray[2] = bl;
            objectArray[1] = n10;
            objectArray[0] = l13;
            th_.a(objectArray);
            if (ti_.a) return;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException3) {
                try {
                    throw new RuntimeException(matchException3);
                }
                catch (MatchException matchException4) {
                    try {
                        throw new RuntimeException(matchException4);
                    }
                    catch (MatchException matchException5) {
                        throw new RuntimeException(matchException5);
                    }
                }
            }
        }
        {
            if (Minecraft.getInstance().gui.screen() instanceof wo) return;
            if (Minecraft.getInstance().gui.screen() instanceof ChatScreen) return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = n;
        objectArray[0] = l12;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = dJ.a(objectArray);
        objectArray2[2] = keyEvent;
        objectArray2[1] = keyEvent.modifiers();
        objectArray2[0] = keyEvent.key();
        if (!Boze.d.post(f0.a(objectArray2)).a(new Object[0])) return;
        callbackInfo.cancel();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"charTyped"}, at={@At(value="HEAD")}, cancellable=true)
    private void onChar(long l, CharacterEvent characterEvent, CallbackInfo callbackInfo) {
        long l10 = a ^ 0x453E41FBE7E4L;
        long l11 = l10 ^ 0x2922E412523DL;
        try {
            if (Minecraft.getInstance().gui.screen() == null) return;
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
            if (!(Minecraft.getInstance().gui.screen() instanceof wo)) return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l11;
        objectArray[0] = (int)((char)characterEvent.codepoint());
        wo.j.k(objectArray);
        callbackInfo.cancel();
    }
}

