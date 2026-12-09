/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package dev.boze.client.mixin;

import com.mojang.authlib.GameProfile;
import dev.boze.client.ChatUtility;
import dev.boze.client.mixininterfaces.IChatHudLine;
import dev.boze.client.ob_;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.client.multiplayer.chat.GuiMessageTag;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={GuiMessage.class})
public abstract class ChatHudLineMixin
implements IChatHudLine {
    @Shadow
    @Final
    private Component content;
    @Shadow
    @Final
    @Mutable
    @Nullable
    private GuiMessageTag tag;
    @Unique
    private GameProfile sender;
    @Unique
    private int iD;
    private static final long a = 81798485045473L;

    @Override
    public int boze$getID() {
        return this.iD;
    }

    @Override
    public void boze$setID(int n) {
        this.iD = n;
    }

    @Override
    public String boze$getText() {
        long l = a ^ 0x4A5535862561L;
        return this.content.getString();
    }

    @Override
    public GameProfile boze$getSenderProfile() {
        return this.sender;
    }

    @Override
    public void boze$setSenderProfile(GameProfile gameProfile) {
        this.sender = gameProfile;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"<init>"}, at={@At(value="TAIL")})
    private void init(CallbackInfo callbackInfo) {
        long l;
        block7: {
            long l10;
            long l11 = l10 = a ^ 0x5A4228E3B970L;
            long l12 = l11 ^ 0x174C95FC5107L;
            l = l11 ^ 0x32DF7E35763FL;
            try {
                if (!ChatUtility.b.equals(this.tag)) break block7;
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
                objectArray[0] = l12;
                if (!ob_.c(objectArray)) return;
            }
            this.tag = null;
            return;
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            if (!ob_.b(objectArray)) return;
            this.tag = null;
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }
}

