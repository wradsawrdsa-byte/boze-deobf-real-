/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class s9
implements MinecraftAccess {
    private static final AtomicInteger a;
    private static final long b;

    public static int a(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        l = b ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-3944244069957522204L, (long)l);
        block0: while (true) {
            int n10;
            n = n10 = a.getAndDecrement();
            do {
                if (n == 0) continue block0;
                n = n10;
            } while (callSite == null);
            break;
        }
        return n;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int b(Object[] objectArray) {
        PlayerInfo playerInfo;
        PlayerInfo playerInfo2;
        block12: {
            ClientPacketListener clientPacketListener;
            CallSite callSite;
            Player player;
            block10: {
                block11: {
                    player = (Player)objectArray[0];
                    long l = (Long)objectArray[1];
                    l = b ^ l;
                    callSite = StringDecryptor.a("r", (long)747347260668014584L, (long)l);
                    clientPacketListener = s9.l.getConnection();
                    if (callSite == null) break block10;
                    if (clientPacketListener != null) break block11;
                    return 0;
                }
                clientPacketListener = l.getConnection();
            }
            playerInfo2 = clientPacketListener.getPlayerInfo(player.getUUID());
            playerInfo = playerInfo2;
            if (callSite == null) return playerInfo.getLatency();
            if (playerInfo != null) break block12;
            return 0;
        }
        playerInfo = playerInfo2;
        return playerInfo.getLatency();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    static {
        b = 107921018010433L;
        a = new AtomicInteger(-1);
    }
}

