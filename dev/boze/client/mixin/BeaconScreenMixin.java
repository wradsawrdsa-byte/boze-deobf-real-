/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.boze.client.mA;
import dev.boze.client.mixin.HandledScreenMixin;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.inventory.BeaconScreen;
import net.minecraft.core.Holder;
import net.minecraft.world.inventory.BeaconMenu;
import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={BeaconScreen.class})
public abstract class BeaconScreenMixin
extends HandledScreenMixin {
    private static final long a = 18025075463715L;
    private static final Map l = new HashMap(13);

    @Shadow
    public abstract void addBeaconButton(AbstractWidget var1);

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @WrapOperation(method={"init"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/inventory/BeaconScreen;addBeaconButton(Lnet/minecraft/client/gui/components/AbstractWidget;)V")})
    private void skipVanillaEffectButtons(BeaconScreen beaconScreen, AbstractWidget abstractWidget, Operation operation) {
        block5: {
            long l = a ^ 0x541D14986233L;
            long l10 = l ^ 0x673AC2BC51A9L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (!mA.x.c(objectArray)) break block5;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (!(abstractWidget instanceof BeaconScreen.BeaconPowerButton)) break block5;
            return;
        }
        operation.call(beaconScreen, abstractWidget);
    }

    @Inject(method={"init"}, at={@At(value="TAIL")})
    private void onInitAddButtons(CallbackInfo callbackInfo) {
        boolean bl;
        long l = a ^ 0x708259CD67A3L;
        long l10 = l ^ 0x43A58FE95439L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (!mA.x.c(objectArray)) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        BeaconScreen beaconScreen = (BeaconScreen)((Object)this);
        List list = BeaconBlockEntity.BEACON_EFFECTS.stream().flatMap(Collection::stream).toList();
        try {
            bl = ((BeaconMenu)this.getMenu()).getLevels() == 4;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        boolean bl2 = bl;
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 2; ++j) {
                Holder holder = (Holder)list.get(i * 2 + j);
                int n = this.leftPos + i * 25;
                int n10 = this.topPos + j * 25;
                BeaconScreen beaconScreen2 = beaconScreen;
                Objects.requireNonNull(beaconScreen2);
                this.addBeaconButton(new BeaconScreen.BeaconPowerButton(beaconScreen2, n + 27, n10 + 32, holder, true, -1));
                BeaconScreen beaconScreen3 = beaconScreen;
                Objects.requireNonNull(beaconScreen3);
                BeaconScreen.BeaconPowerButton beaconPowerButton = new BeaconScreen.BeaconPowerButton(beaconScreen3, n + 133, n10 + 32, holder, false, 3);
                beaconPowerButton.active = bl2;
                this.addBeaconButton(beaconPowerButton);
            }
        }
    }

    @Inject(method={"extractBackground"}, at={@At(value="TAIL")})
    private void onDrawBackground(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n10, float f, CallbackInfo callbackInfo) {
        long l = a ^ 0x11E8801A51FCL;
        long l10 = l ^ 0x22CF563E6266L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (!mA.x.c(objectArray)) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        guiGraphicsExtractor.fill(this.leftPos + 10, this.topPos + 7, this.leftPos + 220, this.topPos + 98, -14606047);
    }
}

