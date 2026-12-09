/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package dev.boze.client.mixin;

import com.google.gson.JsonPrimitive;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.boze.client.Boze;
import dev.boze.client.ChatUtility;
import dev.boze.client.fT;
import dev.boze.client.j7;
import dev.boze.client.jl_;
import dev.boze.client.lb_;
import dev.boze.client.mixininterfaces.IChatHud;
import dev.boze.client.mixininterfaces.IChatHudLine;
import dev.boze.client.mixininterfaces.IChatHudLineVisible;
import dev.boze.client.mv_;
import dev.boze.client.t2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.client.multiplayer.chat.GuiMessageSource;
import net.minecraft.client.multiplayer.chat.GuiMessageTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MessageSignature;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ChatComponent.class})
public abstract class ChatHudMixin
implements IChatHud {
    @Shadow
    @Final
    private Minecraft minecraft;
    @Shadow
    @Final
    private List allMessages;
    @Shadow
    @Final
    private List trimmedMessages;
    @Unique
    private boolean internalAdd;
    @Unique
    private int addId;
    private static final long a = 42998764757463L;
    private static final Map d = new HashMap(13);

    @Shadow
    public abstract boolean isChatFocused();

    @Shadow
    public abstract int getWidth();

    @Shadow
    private void addMessage(Component component, @Nullable MessageSignature messageSignature, GuiMessageSource guiMessageSource, @Nullable GuiMessageTag guiMessageTag) {
    }

    @Override
    public void boze$addMessage(Component component, int n) {
        this.addId = n;
        this.addMessage(component, null, GuiMessageSource.SYSTEM_CLIENT, lb_.x.ad.a() != false ? ChatUtility.b : null);
        this.addId = 0;
    }

    @Inject(method={"addMessageToDisplayQueue"}, at={@At(value="INVOKE", target="Ljava/util/List;addFirst(Ljava/lang/Object;)V", shift=At.Shift.AFTER)})
    private void addVisibleMessage$addFirst(GuiMessage guiMessage, CallbackInfo callbackInfo) {
        if (this.trimmedMessages.isEmpty()) {
            return;
        }
        ((IChatHudLine)this.trimmedMessages.get(0)).boze$setID(this.addId);
    }

    @Inject(method={"addMessageToQueue(Lnet/minecraft/client/multiplayer/chat/GuiMessage;)V"}, at={@At(value="INVOKE", target="Ljava/util/List;addFirst(Ljava/lang/Object;)V", shift=At.Shift.AFTER)})
    private void addMessage$addFirst(GuiMessage guiMessage, CallbackInfo callbackInfo) {
        long l = a ^ 0x3621FCFC7560L;
        long l10 = l ^ 0x74259C4E856AL;
        if (jl_.a(new Object[0])) {
            String string = guiMessage.content().getString();
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new JsonPrimitive(string.substring(0, Math.min(4096, string.length())));
            objectArray[0] = "chat";
            jl_.d(objectArray);
        }
        try {
            if (this.allMessages.isEmpty()) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        ((IChatHudLine)this.allMessages.get(0)).boze$setID(this.addId);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(at={@At(value="HEAD")}, method={"addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/multiplayer/chat/GuiMessageSource;Lnet/minecraft/client/multiplayer/chat/GuiMessageTag;)V"}, cancellable=true)
    private void onAddMessage(Component component, MessageSignature messageSignature, GuiMessageSource guiMessageSource, GuiMessageTag guiMessageTag, CallbackInfo callbackInfo) {
        long l = a ^ 0xA18E6D9F6BL;
        long l10 = l ^ 0x91B3E37BC99L;
        try {
            if (this.internalAdd) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = guiMessageTag;
        objectArray[1] = l10;
        objectArray[0] = component;
        fT fT2 = Boze.d.post(fT.a(objectArray));
        try {
            if (fT2.a(new Object[0])) {
                callbackInfo.cancel();
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        this.trimmedMessages.removeIf(line -> ((IChatHudLine)((Object)line)).boze$getID() == this.addId && this.addId != 0);
        int n = this.allMessages.size() - 1;
        while (true) {
            block17: {
                try {
                    if (n <= -1) break;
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
                    if (((IChatHudLine)this.allMessages.get(n)).boze$getID() != this.addId || this.addId == 0) break block17;
                }
                this.allMessages.remove(n);
            }
            --n;
        }
        try {
            if (!fT2.b(new Object[0])) return;
            callbackInfo.cancel();
            this.internalAdd = true;
            this.addMessage(fT2.a(new Object[0]), messageSignature, guiMessageSource, fT2.a(new Object[0]));
            this.internalAdd = false;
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
    @WrapOperation(method={"forEachLine"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/components/ChatComponent$AlphaCalculator;calculate(Lnet/minecraft/client/multiplayer/chat/GuiMessage$Line;)F")})
    private float onGetMessageOpacityMultiplier(ChatComponent.AlphaCalculator alphaCalculator, GuiMessage.Line line, Operation operation) {
        block6: {
            long l = a ^ 0x7A11BFCBEE59L;
            int n = this.minecraft.gui.hud.getGuiTicks() - line.addedTime();
            try {
                if (!mv_.x.m(new Object[0])) break block6;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (mv_.x.D.a().booleanValue() && n < mv_.x.E.a(new Object[0])) {
                Object[] objectArray = new Object[3];
                objectArray[2] = (double)n / (double)mv_.x.E.a(new Object[0]).intValue();
                objectArray[1] = 1.0;
                objectArray[0] = 0.0;
                double d = t2.a(objectArray);
                d = Mth.clamp(d, 0.0, 1.0);
                d *= d;
                return (float)d;
            }
        }
        return ((Float)operation.call(alphaCalculator, line)).floatValue();
    }

    @ModifyConstant(method={"addMessageToDisplayQueue"}, constant={@Constant(intValue=100)})
    private int modifyMaxVisibleMessages(int n) {
        int n10;
        long l = a ^ 0x37C1468E2A42L;
        long l10 = l ^ 0x67A778F7C838L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            n10 = mv_.c(objectArray) ? Integer.MAX_VALUE : n;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return n10;
    }

    @ModifyConstant(method={"addMessageToQueue(Lnet/minecraft/client/multiplayer/chat/GuiMessage;)V"}, constant={@Constant(intValue=100)})
    private int modifyMaxMessages(int n) {
        int n10;
        long l = a ^ 0x77E60F5AAAE1L;
        long l10 = l ^ 0x27803123489BL;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            n10 = mv_.c(objectArray) ? Integer.MAX_VALUE : n;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return n10;
    }

    @ModifyExpressionValue(method={"addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/multiplayer/chat/GuiMessageSource;Lnet/minecraft/client/multiplayer/chat/GuiMessageTag;)V"}, at={@At(value="NEW", target="(ILnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/multiplayer/chat/GuiMessageSource;Lnet/minecraft/client/multiplayer/chat/GuiMessageTag;)Lnet/minecraft/client/multiplayer/chat/GuiMessage;")})
    private GuiMessage getSenderProfileFromLine(GuiMessage guiMessage) {
        j7 j72 = (j7)((Object)this.minecraft.gui.chatListener());
        if (j72 == null) {
            return guiMessage;
        }
        ((IChatHudLine)((Object)guiMessage)).boze$setSenderProfile(j72.getSenderProfile());
        return guiMessage;
    }

    @ModifyExpressionValue(method={"addMessageToDisplayQueue"}, at={@At(value="NEW", target="(Lnet/minecraft/client/multiplayer/chat/GuiMessage;Lnet/minecraft/util/FormattedCharSequence;Z)Lnet/minecraft/client/multiplayer/chat/GuiMessage$Line;")})
    private GuiMessage.Line getSenderProfileFromVisible(GuiMessage.Line line, @Local(name={"i"}) int n) {
        j7 j72 = (j7)((Object)this.minecraft.gui.chatListener());
        if (j72 == null) {
            return line;
        }
        IChatHudLineVisible iChatHudLineVisible = (IChatHudLineVisible)((Object)line);
        iChatHudLineVisible.boze$setSenderProfile(j72.getSenderProfile());
        iChatHudLineVisible.setFirst(n == 0);
        return line;
    }
}

