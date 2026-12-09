/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import dev.boze.api.internal.Instances;
import dev.boze.client.Boze;
import dev.boze.client.ChatUtility;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.cV;
import dev.boze.client.fD;
import dev.boze.client.g1;
import dev.boze.client.gw_;
import dev.boze.client.jx_;
import dev.boze.client.k4;
import dev.boze.client.k9;
import dev.boze.client.mixininterfaces.IExplosionS2CPacket;
import dev.boze.client.mv_;
import dev.boze.client.nx_;
import dev.boze.client.ny_;
import dev.boze.client.ob_;
import dev.boze.client.tF;
import it.unimi.dsi.fastutil.ints.IntListIterator;
import java.security.Key;
import java.util.Optional;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.social.PlayerSocialManager;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ClientPacketListener.class})
public abstract class ClientPlayNetworkHandlerMixin {
    private static final long a = 27139883699720L;
    private static final long b;

    @Redirect(method={"handlePlayerInfoUpdate"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/social/PlayerSocialManager;addPlayer(Lnet/minecraft/client/multiplayer/PlayerInfo;)V"))
    private void onSetPlayerOnline(PlayerSocialManager playerSocialManager, PlayerInfo playerInfo) {
        if (tF.a() && !((jx_)Instances.getCapes()).a.isEmpty()) {
            tF.f.add(playerInfo.getProfile());
        }
        playerSocialManager.addPlayer(playerInfo);
    }

    @Inject(method={"applyPlayerInfoUpdate"}, at={@At(value="INVOKE", target="Ljava/util/Set;remove(Ljava/lang/Object;)Z")})
    private void onHandlePlayerListActionRemove(ClientboundPlayerInfoUpdatePacket.Action action, ClientboundPlayerInfoUpdatePacket.Entry entry, PlayerInfo playerInfo, CallbackInfo callbackInfo) {
        tF.g(new Object[]{playerInfo.getProfile().id().toString()});
    }

    @Redirect(method={"handlePlayerInfoRemove"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/social/PlayerSocialManager;removePlayer(Ljava/util/UUID;)V"))
    private void onOnPlayerRemove(PlayerSocialManager playerSocialManager, UUID uUID) {
        tF.g(new Object[]{uUID.toString()});
        playerSocialManager.removePlayer(uUID);
    }

    @Inject(at={@At(value="TAIL")}, method={"handleLogin"})
    private void onGameJoinTail(ClientboundLoginPacket clientboundLoginPacket, CallbackInfo callbackInfo) {
        Boze.d.post(g1.a(new Object[0]));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"handleExplosion"}, at={@At(value="INVOKE", target="Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/network/PacketProcessor;)V", shift=At.Shift.AFTER)})
    private void onExplosion$HEAD(ClientboundExplodePacket clientboundExplodePacket, CallbackInfo callbackInfo) {
        block8: {
            long l;
            block9: {
                l = a ^ 0xB62C9613E62L;
                long l10 = l ^ 0x148BB5D59E9AL;
                try {
                    if (!nx_.x.m(new Object[0])) break block8;
                }
                catch (MatchException matchException) {
                    try {
                        throw ClientPlayNetworkHandlerMixin.a((Exception)matchException);
                    }
                    catch (MatchException matchException2) {
                        try {
                            throw ClientPlayNetworkHandlerMixin.a((Exception)matchException2);
                        }
                        catch (MatchException matchException3) {
                            throw ClientPlayNetworkHandlerMixin.a((Exception)matchException3);
                        }
                    }
                }
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    if (!((cV)nx_.x.C.a()).a(objectArray)) break block8;
                    if (nx_.x.y.a() != RotationMode.Grim) break block9;
                }
                nx_.x.L = true;
            }
            IExplosionS2CPacket iExplosionS2CPacket = (IExplosionS2CPacket)((Object)clientboundExplodePacket);
            Vec3 vec3 = ((Optional)((Object)StringDecryptor.a("\u00fd", (Object)clientboundExplodePacket, (long)-5233515457703220132L, (long)l))).orElse(new Vec3(0.0, 0.0, 0.0));
            double d = 1.0 - nx_.x.D.a(new Object[0]);
            iExplosionS2CPacket.boze$setVelocity(vec3.scale(d));
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @WrapWithCondition(method={"handleExplosion"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/ClientLevel;playLocalSound(DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V")})
    private boolean onExplosion$playSound(ClientLevel clientLevel, double d, double d9, double d10, SoundEvent soundEvent, SoundSource soundSource, float f, float f5, boolean bl) {
        long l = a ^ 0x5AA3F194039BL;
        try {
            if (!ob_.x.m(new Object[0])) return true;
        }
        catch (MatchException matchException) {
            try {
                throw ClientPlayNetworkHandlerMixin.a((Exception)matchException);
            }
            catch (MatchException matchException2) {
                throw ClientPlayNetworkHandlerMixin.a((Exception)matchException2);
            }
        }
        if (!ob_.x.F.d.a().booleanValue()) return true;
        return false;
    }

    @Inject(method={"handleRemoveEntities"}, at={@At(value="INVOKE", target="Lnet/minecraft/network/protocol/game/ClientboundRemoveEntitiesPacket;getEntityIds()Lit/unimi/dsi/fastutil/ints/IntList;")})
    private void onEntitiesDestroy(ClientboundRemoveEntitiesPacket clientboundRemoveEntitiesPacket, CallbackInfo callbackInfo) {
        long l = a ^ 0x4F68E3AD095DL;
        IntListIterator intListIterator = clientboundRemoveEntitiesPacket.getEntityIds().iterator();
        while (intListIterator.hasNext()) {
            int n = (Integer)intListIterator.next();
            Boze.d.post(gw_.a(new Object[]{Minecraft.getInstance().level.getEntity(n)}));
        }
    }

    @Redirect(method={"handleLogin"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/ClientPacketListener;enforcesSecureChat()Z"))
    private boolean redirectNoChatWarning(ClientPacketListener clientPacketListener) {
        long l = a ^ 0x13DE4F3C58D4L;
        long l10 = l ^ 0x18446C1281C6L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (ob_.N(objectArray)) {
                return true;
            }
        }
        catch (MatchException matchException) {
            throw ClientPlayNetworkHandlerMixin.a((Exception)matchException);
        }
        return clientPacketListener.enforcesSecureChat();
    }

    @Inject(method={"sendChat"}, at={@At(value="HEAD")}, cancellable=true)
    private void onSendChatMessage(String string, CallbackInfo callbackInfo) {
        block13: {
            long l;
            long l10 = l = a ^ 0x511BFE851BCFL;
            long l11 = l10 ^ 0x3CF7BFB28200L;
            long l12 = l10 ^ 0x51A67B88703AL;
            long l13 = l10 ^ 0x5DF0C457EB8DL;
            long l14 = l10 ^ 0x4F113E45DF7FL;
            try {
                String[] stringArray;
                block12: {
                    try {
                        if (!string.startsWith("--debug-mode")) break block12;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l12;
                        objectArray[0] = string;
                        fD.a(objectArray);
                        callbackInfo.cancel();
                        break block13;
                    }
                    catch (CommandSyntaxException commandSyntaxException) {
                        throw ClientPlayNetworkHandlerMixin.a((Exception)commandSyntaxException);
                    }
                }
                if (string.startsWith(k4.c(new Object[0]))) {
                    callbackInfo.cancel();
                    String string2 = string.substring(k4.c(new Object[0]).length());
                    try {
                        Boze.a(new Object[0]).b(new Object[]{string.substring(k4.c(new Object[0]).length())});
                    }
                    catch (CommandSyntaxException commandSyntaxException) {
                        Object[] objectArray = new Object[3];
                        objectArray[2] = new Object[0];
                        objectArray[1] = l11;
                        objectArray[0] = commandSyntaxException.getMessage();
                        ChatUtility.h(objectArray);
                    }
                    Minecraft.getInstance().gui.hud.getChat().addRecentChat(string);
                    break block13;
                }
                try {
                    if (!mv_.x.m(new Object[0]) || !mv_.x.L.a().booleanValue()) break block13;
                }
                catch (CommandSyntaxException commandSyntaxException) {
                    throw ClientPlayNetworkHandlerMixin.a((Exception)commandSyntaxException);
                }
                for (String string3 : stringArray = string.split(" ")) {
                    try {
                        if (string3.length() < mv_.x.M.a(new Object[0])) continue;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l13;
                        objectArray[0] = string3;
                        if (!mv_.d(objectArray)) continue;
                    }
                    catch (CommandSyntaxException commandSyntaxException) {
                        throw ClientPlayNetworkHandlerMixin.a((Exception)commandSyntaxException);
                    }
                    Object[] objectArray = new Object[4];
                    objectArray[3] = new Object[0];
                    objectArray[2] = "Coordinates protected";
                    objectArray[1] = mv_.x.a();
                    objectArray[0] = l14;
                    ChatUtility.g(objectArray);
                    callbackInfo.cancel();
                    return;
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    @ModifyArg(method={"sendChat"}, at=@At(value="INVOKE", target="Lnet/minecraft/network/protocol/game/ServerboundChatPacket;<init>(Ljava/lang/String;Ljava/time/Instant;JLnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/network/chat/LastSeenMessages$Update;)V"), index=0)
    private String modifyChatMessage(String string) {
        return this.getModifiedMessage(string);
    }

    @ModifyArg(method={"sendChat"}, at=@At(value="INVOKE", target="Lnet/minecraft/network/chat/SignedMessageBody;<init>(Ljava/lang/String;Ljava/time/Instant;JLnet/minecraft/network/chat/LastSeenMessages;)V"), index=0)
    private String modifyChatMessageBody(String string) {
        return this.getModifiedMessage(string);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Unique
    private String getModifiedMessage(String object) {
        block12: {
            long l = a ^ 0x5A23C21C1A5FL;
            try {
                if (!mv_.x.m(new Object[0])) return object;
            }
            catch (MatchException matchException) {
                try {
                    throw ClientPlayNetworkHandlerMixin.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw ClientPlayNetworkHandlerMixin.a((Exception)matchException2);
                    }
                    catch (MatchException matchException3) {
                        try {
                            throw ClientPlayNetworkHandlerMixin.a((Exception)matchException3);
                        }
                        catch (MatchException matchException4) {
                            throw ClientPlayNetworkHandlerMixin.a((Exception)matchException4);
                        }
                    }
                }
            }
            {
                if (!mv_.x.b()) return object;
                if (!k9.x.m(new Object[0])) break block12;
            }
            if (((String)object).startsWith(k9.x.y.b(new Object[0]))) return object;
        }
        if (mv_.x.z.a().booleanValue()) {
            object = (String)object + mv_.x.A.b(new Object[0]);
        }
        if (mv_.x.B.a() == false) return object;
        return "> " + (String)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @ModifyVariable(method={"sendCommand"}, at=@At(value="HEAD"), argsOnly=true)
    private String modifyChatCommand(String string) {
        block17: {
            long l = a ^ 0x3119D540A00L;
            try {
                if (!mv_.x.m(new Object[0])) return string;
            }
            catch (MatchException matchException) {
                try {
                    throw ClientPlayNetworkHandlerMixin.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw ClientPlayNetworkHandlerMixin.a((Exception)matchException2);
                    }
                    catch (MatchException matchException3) {
                        throw ClientPlayNetworkHandlerMixin.a((Exception)matchException3);
                    }
                }
            }
            {
                if (!mv_.x.b()) return string;
                if (mv_.x.z.a().booleanValue()) break block17;
                return string;
            }
        }
        String string2 = string.toLowerCase();
        String string3 = null;
        for (String string4 : new String[]{"msg ", "whisper "}) {
            if (!string2.startsWith(string4)) continue;
            string3 = string4;
            break;
        }
        try {
            if (string3 == null) {
                return string;
            }
        }
        catch (MatchException matchException) {
            throw ClientPlayNetworkHandlerMixin.a((Exception)matchException);
        }
        int n = string.indexOf((int)b, string3.length());
        try {
            if (n < 0) return string;
        }
        catch (MatchException matchException) {
            try {
                throw ClientPlayNetworkHandlerMixin.a((Exception)matchException);
            }
            catch (MatchException matchException4) {
                throw ClientPlayNetworkHandlerMixin.a((Exception)matchException4);
            }
        }
        {
            if (n < string.length() - 1) return string + mv_.x.A.b(new Object[0]);
            return string;
        }
    }

    @Inject(method={"handleMoveVehicle"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/Entity;absSnapTo(DDDFF)V")}, cancellable=true)
    private void onVehicleMove(ClientboundMoveVehiclePacket clientboundMoveVehiclePacket, CallbackInfo callbackInfo) {
        long l = a ^ 0x6757FC95977EL;
        long l10 = l ^ 0x389A8B0B862CL;
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = clientboundMoveVehiclePacket;
            objectArray[0] = l10;
            if (ny_.x.c(objectArray)) {
                callbackInfo.cancel();
            }
        }
        catch (MatchException matchException) {
            throw ClientPlayNetworkHandlerMixin.a((Exception)matchException);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x5080B4F94C9AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 2140855908264465188L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

