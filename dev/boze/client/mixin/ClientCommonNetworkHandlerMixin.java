/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.boze.client.mt_;
import dev.boze.client.my_;
import java.net.URL;
import java.util.UUID;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.client.resources.server.DownloadedPackSource;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ClientCommonPacketListenerImpl.class})
public class ClientCommonNetworkHandlerMixin {
    private static final long a = 122625057063685L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"send"}, at={@At(value="HEAD")}, cancellable=true)
    public void onSendPacket(Packet packet, CallbackInfo callbackInfo) {
        long l = a ^ 0x48094814D3BBL;
        try {
            if (!(packet instanceof ServerboundMovePlayerPacket)) return;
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
                        try {
                            throw new RuntimeException(matchException4);
                        }
                        catch (MatchException matchException5) {
                            throw new RuntimeException(matchException5);
                        }
                    }
                }
            }
        }
        {
            if (!my_.y) return;
            if (!my_.x.m(new Object[0])) return;
        }
        if (!my_.x.a()) return;
        if (my_.x.A.a() == false) return;
        callbackInfo.cancel();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @WrapOperation(method={"handleResourcePackPush"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/resources/server/DownloadedPackSource;pushPack(Ljava/util/UUID;Ljava/net/URL;Ljava/lang/String;)V")})
    private void onResourcePackSend$addResourcePack(DownloadedPackSource downloadedPackSource, UUID uUID, URL uRL, String string, Operation operation) {
        block5: {
            long l = a ^ 0x4BA0F7C7E97L;
            try {
                if (!mt_.x.m(new Object[0])) break block5;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (!mt_.x.A.a().booleanValue()) break block5;
            return;
        }
        operation.call(downloadedPackSource, uUID, uRL, string);
    }
}

