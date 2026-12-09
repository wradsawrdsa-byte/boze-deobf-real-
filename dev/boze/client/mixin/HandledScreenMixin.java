/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package dev.boze.client.mixin;

import dev.boze.client.b0;
import dev.boze.client.lc_;
import dev.boze.client.mA;
import dev.boze.client.mixin.ScreenMixin;
import dev.boze.client.mz_;
import dev.boze.client.r2;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.ShulkerBoxMenu;
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={AbstractContainerScreen.class})
public abstract class HandledScreenMixin
extends ScreenMixin {
    @Shadow
    public int leftPos;
    @Shadow
    public int topPos;
    @Shadow
    public int imageWidth;
    @Shadow
    private boolean doubleclick;
    private static final long b = 20274273890999L;
    private static final Map i = new HashMap(13);

    @Shadow
    public abstract AbstractContainerMenu getMenu();

    @Shadow
    public abstract void slotClicked(Slot var1, int var2, int var3, ContainerInput var4);

    @Shadow
    @Nullable
    public abstract Slot getHoveredSlot(double var1, double var3);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"slotClicked(Lnet/minecraft/world/inventory/Slot;IILnet/minecraft/world/inventory/ContainerInput;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void onOnMouseClick(Slot slot, int n, int n10, ContainerInput containerInput, CallbackInfo callbackInfo) {
        long l = b ^ 0x5393C7F83D12L;
        try {
            if (containerInput != ContainerInput.SWAP) return;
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
            if (n10 == 40) return;
            if (lc_.x.K.a() == false) return;
        }
        callbackInfo.cancel();
    }

    @Inject(method={"slotClicked(Lnet/minecraft/world/inventory/Slot;IILnet/minecraft/world/inventory/ContainerInput;)V"}, at={@At(value="TAIL")})
    private void afterSlotClicked(Slot slot, int n, int n10, ContainerInput containerInput, CallbackInfo callbackInfo) {
        int n11;
        AbstractContainerMenu abstractContainerMenu;
        mA mA2;
        long l = b ^ 0x6E5AD4CBF382L;
        long l10 = l ^ 0x105743459754L;
        try {
            mA2 = mA.x;
            abstractContainerMenu = this.getMenu();
            n11 = slot != null ? slot.index : n;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = n11;
        objectArray[1] = abstractContainerMenu;
        objectArray[0] = l10;
        mA2.b(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"init"}, at={@At(value="TAIL")})
    private void onInit(CallbackInfo callbackInfo) {
        boolean bl;
        long l = b ^ 0x28006352EA71L;
        try {
            if (r2.q) {
                r2.q = false;
                r2.r = (Screen)((Object)this);
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (!mA.x.m(new Object[0])) return;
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
            if (mA.x.C.a() == false) return;
        }
        boolean bl2 = this.getMenu() instanceof ChestMenu || this.getMenu() instanceof ShulkerBoxMenu;
        try {
            bl = mA.x.F.a() != b0.Off;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        boolean bl3 = bl;
        int n = this.topPos - 24;
        int n10 = this.leftPos + this.imageWidth;
        try {
            if (bl3) {
                this.addRenderableWidget(new Button.Builder(Component.literal("Drop"), button -> {
                    long l = b ^ 0x36E39ED97109L;
                    long l10 = l ^ 0x37AD9690402CL;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = this.getMenu();
                    objectArray[0] = l10;
                    mA.x.y(objectArray);
                }).pos(n10 -= 52, n).size(50, 20).build());
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (!bl2) return;
            this.addRenderableWidget(new Button.Builder(Component.literal("Dump"), button -> {
                long l = b ^ 0x5CDD552834A6L;
                long l10 = l ^ 0x117F3BC5C0B1L;
                Object[] objectArray = new Object[2];
                objectArray[1] = this.getMenu();
                objectArray[0] = l10;
                mA.x.x(objectArray);
            }).pos(n10 -= 52, n).size(50, 20).build());
            this.addRenderableWidget(new Button.Builder(Component.literal("Steal"), button -> {
                long l = b ^ 0x51FFFC07C23CL;
                long l10 = l ^ 0x439EB255FD82L;
                Object[] objectArray = new Object[2];
                objectArray[1] = l10;
                objectArray[0] = this.getMenu();
                mA.x.g(objectArray);
            }).pos(n10 -= 52, n).size(50, 20).build());
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Unique
    private boolean isSilent() {
        long l = b ^ 0x34273688E8FDL;
        long l10 = l ^ 0x5B36AC3DDF69L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = this;
        return r2.a(objectArray);
    }

    @Inject(method={"mouseClicked"}, at={@At(value="HEAD")}, cancellable=true)
    private void mouseClicked$HEAD(MouseButtonEvent mouseButtonEvent, boolean bl, CallbackInfoReturnable callbackInfoReturnable) {
        long l = b ^ 0x6F7F25F24B92L;
        long l10 = l ^ 0x1CB2B364CA37L;
        try {
            if (this.isSilent()) {
                callbackInfoReturnable.setReturnValue(false);
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            Object[] objectArray = new Object[5];
            objectArray[4] = mouseButtonEvent.button();
            objectArray[3] = l10;
            objectArray[2] = mouseButtonEvent.y();
            objectArray[1] = mouseButtonEvent.x();
            objectArray[0] = (AbstractContainerScreen)((Object)this);
            if (mA.x.d(objectArray)) {
                callbackInfoReturnable.setReturnValue(true);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Inject(method={"extractContents"}, at={@At(value="TAIL")})
    private void renderShulkerSidebar(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n10, float f, CallbackInfo callbackInfo) {
        long l = b ^ 0x1419649DBBABL;
        long l10 = l ^ 0x58D8D95979E2L;
        Object[] objectArray = new Object[5];
        objectArray[4] = l10;
        objectArray[3] = n10;
        objectArray[2] = n;
        objectArray[1] = guiGraphicsExtractor;
        objectArray[0] = (AbstractContainerScreen)((Object)this);
        mA.x.a(objectArray);
    }

    @Inject(method={"extractSlot(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/inventory/Slot;II)V"}, at={@At(value="RETURN")})
    private void renderSavedSlot(GuiGraphicsExtractor guiGraphicsExtractor, Slot slot, int n, int n10, CallbackInfo callbackInfo) {
        long l = b ^ 0x200211CE2C5BL;
        long l10 = l ^ 0x411952CCE7DAL;
        Object[] objectArray = new Object[3];
        objectArray[2] = l10;
        objectArray[1] = slot;
        objectArray[0] = guiGraphicsExtractor;
        mz_.x.c(objectArray);
    }

    @Inject(method={"mouseReleased"}, at={@At(value="HEAD")}, cancellable=true)
    private void mouseReleased$HEAD(MouseButtonEvent mouseButtonEvent, CallbackInfoReturnable callbackInfoReturnable) {
        long l = b ^ 0x63AFD29D4952L;
        long l10 = l ^ 0xD79898B8A16L;
        try {
            if (this.isSilent()) {
                callbackInfoReturnable.setReturnValue(false);
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            Object[] objectArray = new Object[3];
            objectArray[2] = mouseButtonEvent.button();
            objectArray[1] = l10;
            objectArray[0] = (AbstractContainerScreen)((Object)this);
            if (mA.x.f(objectArray)) {
                callbackInfoReturnable.setReturnValue(true);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Inject(method={"mouseDragged"}, at={@At(value="HEAD")}, cancellable=true)
    private void mouseDragged$HEAD(MouseButtonEvent mouseButtonEvent, double d, double d9, CallbackInfoReturnable callbackInfoReturnable) {
        if (this.isSilent()) {
            callbackInfoReturnable.setReturnValue(false);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"keyPressed"}, at={@At(value="HEAD")}, cancellable=true)
    private void keyPressed$HEAD(KeyEvent keyEvent, CallbackInfoReturnable callbackInfoReturnable) {
        long l = b ^ 0x1C9F6E442C68L;
        try {
            if (!this.isSilent()) return;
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
            if (keyEvent.key() == 256) return;
        }
        callbackInfoReturnable.setReturnValue(false);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"mouseDragged"}, at={@At(value="TAIL")}, cancellable=true)
    private void mouseDragged$TAIL(MouseButtonEvent mouseButtonEvent, double d, double d9, CallbackInfoReturnable callbackInfoReturnable) {
        block19: {
            long l = b ^ 0x191591908E22L;
            long l10 = l ^ 0x700581C4EE22L;
            try {
                if (this.isSilent()) {
                    callbackInfoReturnable.setReturnValue(false);
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (mouseButtonEvent.button() != 0) return;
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
                if (this.doubleclick) return;
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (mA.x.b(objectArray)) break block19;
                return;
            }
        }
        Slot slot = this.getHoveredSlot(mouseButtonEvent.x(), mouseButtonEvent.y());
        try {
            if (slot == null) return;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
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
        {
            if (!slot.hasItem()) return;
            if (!Minecraft.getInstance().hasShiftDown()) return;
        }
        this.slotClicked(slot, slot.index, mouseButtonEvent.button(), ContainerInput.QUICK_MOVE);
    }
}

