/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package dev.boze.client.mixin;

import dev.boze.client.Boze;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.fX;
import dev.boze.client.gs_;
import dev.boze.client.uG;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.proxy.Socks5ProxyHandler;
import java.net.InetSocketAddress;
import java.util.Iterator;
import net.minecraft.network.BandwidthDebugMonitor;
import net.minecraft.network.ClientboundPacketListener;
import net.minecraft.network.Connection;
import net.minecraft.network.PacketListener;
import net.minecraft.network.ProtocolInfo;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.game.ClientboundBundlePacket;
import net.minecraft.network.protocol.handshake.ClientIntent;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Connection.class})
public abstract class ClientConnectionMixin {
    private static final long a = 1946903205814L;

    @Inject(method={"initiateServerboundConnection(Ljava/lang/String;ILnet/minecraft/network/ProtocolInfo;Lnet/minecraft/network/ProtocolInfo;Lnet/minecraft/network/ClientboundPacketListener;Lnet/minecraft/network/protocol/handshake/ClientIntent;)V"}, at={@At(value="HEAD")})
    private void onConnect(String string, int n, ProtocolInfo protocolInfo, ProtocolInfo protocolInfo2, ClientboundPacketListener clientboundPacketListener, ClientIntent clientIntent, CallbackInfo callbackInfo) {
        Boze.d.post(gs_.a(new Object[0]));
    }

    @Inject(method={"send(Lnet/minecraft/network/protocol/Packet;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void onSendPacketHead(Packet packet, CallbackInfo callbackInfo) {
        long l = a ^ 0x24236DB08D6CL;
        long l10 = l ^ 0x43D0F51E630EL;
        fW fW2 = Boze.d.post(new fW(packet, l10));
        try {
            if (fW2.a(new Object[0])) {
                callbackInfo.cancel();
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Inject(method={"send(Lnet/minecraft/network/protocol/Packet;)V"}, at={@At(value="TAIL")}, cancellable=true)
    private void onSendPacketTail(Packet packet, CallbackInfo callbackInfo) {
        long l = a ^ 0x47C2AB8786C3L;
        long l10 = l ^ 0x1541DDC7F027L;
        int n = (int)(l10 >>> 32);
        int n10 = (int)(l10 << 32 >>> 48);
        int n11 = (int)(l10 << 48 >>> 48);
        fX fX2 = Boze.d.post(new fX(packet, n, (short)n10, (short)n11));
        try {
            if (fX2.a(new Object[0])) {
                callbackInfo.cancel();
            }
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
    @Inject(method={"configureSerialization"}, at={@At(value="RETURN")})
    private static void onAddHandlers(ChannelPipeline channelPipeline, PacketFlow packetFlow, boolean bl, @Nullable BandwidthDebugMonitor bandwidthDebugMonitor, CallbackInfo callbackInfo) {
        String string;
        String string2;
        InetSocketAddress inetSocketAddress;
        Socks5ProxyHandler socks5ProxyHandler;
        Socks5ProxyHandler socks5ProxyHandler2;
        ChannelHandler[] channelHandlerArray;
        ChannelPipeline channelPipeline2;
        InetSocketAddress inetSocketAddress2;
        uG uG2;
        block26: {
            block25: {
                long l;
                block24: {
                    long l10 = a ^ 0x18A7BFC20CAAL;
                    l = l10 ^ 0x3EEDF3726CADL;
                    try {
                        if (packetFlow != PacketFlow.CLIENTBOUND) return;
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
                        if (!bl) break block24;
                        return;
                    }
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                uG2 = Boze.a(new Object[0]).a(objectArray);
                try {
                    if (uG2 == null) return;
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
                    if (uG2.a == null) return;
                    if (uG2.a.isBlank()) return;
                }
                if (uG2.b <= 0) {
                    return;
                }
                inetSocketAddress2 = new InetSocketAddress(uG2.a, uG2.b);
                try {
                    if (uG2.d == null) break block25;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException6) {
                        throw new RuntimeException(matchException6);
                    }
                }
                {
                    if (!uG2.d.isBlank()) break block26;
                }
            }
            channelPipeline.addFirst(new Socks5ProxyHandler(inetSocketAddress2));
            return;
        }
        try {
            Socks5ProxyHandler socks5ProxyHandler3;
            channelPipeline2 = channelPipeline;
            ChannelHandler[] channelHandlerArray2 = new ChannelHandler[1];
            ChannelHandler[] channelHandlerArray3 = channelHandlerArray2;
            channelHandlerArray = channelHandlerArray2;
            int n = 0;
            socks5ProxyHandler2 = socks5ProxyHandler3;
            socks5ProxyHandler = socks5ProxyHandler3;
            inetSocketAddress = inetSocketAddress2;
            string2 = uG2.d;
            string = uG2.e == null ? "" : uG2.e;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        socks5ProxyHandler2(inetSocketAddress, string2, string);
        channelHandlerArray3[n] = socks5ProxyHandler;
        channelPipeline2.addFirst(channelHandlerArray);
    }

    @Inject(method={"genericsFtw"}, at={@At(value="HEAD")}, cancellable=true)
    private static void onHandlePacket(Packet packet, PacketListener packetListener, CallbackInfo callbackInfo) {
        long l = a ^ 0xE5494445AF9L;
        if (packet instanceof ClientboundBundlePacket) {
            ClientboundBundlePacket clientboundBundlePacket = (ClientboundBundlePacket)packet;
            Iterator iterator = clientboundBundlePacket.subPackets().iterator();
            while (true) {
                block8: {
                    try {
                        while (iterator.hasNext()) {
                            if (!Boze.d.post(new fV(iterator.next())).a(new Object[0])) continue;
                            break block8;
                        }
                        break;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
                iterator.remove();
            }
            return;
        }
        fV fV2 = Boze.d.post(new fV(packet));
        try {
            if (fV2.a(new Object[0])) {
                callbackInfo.cancel();
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }
}

