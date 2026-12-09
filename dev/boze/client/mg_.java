/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.b8;
import dev.boze.client.fW;
import dev.boze.client.mixin.PlayerMoveC2SPacketAccessor;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;

public class mg_
extends Module {
    public static final mg_ x;
    public final BooleanOption y;
    private final BooleanOption z;
    private static final long A;
    private static final Map D;

    public mg_() {
        long l = A ^ 0x64622A8FBBC3L;
        long l10 = l ^ 0x733C85D1EFDBL;
        super("AntiHunger", "Reduces hunger from actions", ModuleCategory.Misc, l10);
        this.y = new BooleanOption("Sprint", true, "Prevent sprinting server-side");
        this.z = new BooleanOption("Ground", true, "Avoid being on ground server-side");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fW fW2) {
        block14: {
            boolean bl;
            boolean bl2;
            Packet packet;
            long l = A ^ 0x194D4F34349AL;
            Packet packet2 = fW2.c;
            String string = b8.b();
            try {
                packet = packet2;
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
                if (!(packet instanceof ServerboundMovePlayerPacket)) break block14;
            }
            ServerboundMovePlayerPacket serverboundMovePlayerPacket = (ServerboundMovePlayerPacket)packet2;
            try {
                bl2 = this.z.a();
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
                        throw new RuntimeException(matchException4);
                    }
                }
            }
            {
                if (!bl2) break block14;
                bl = serverboundMovePlayerPacket.isOnGround();
            }
            if (bl) {
                ((PlayerMoveC2SPacketAccessor)((Object)serverboundMovePlayerPacket)).setOnGround(false);
            }
        }
    }

    static {
        A = 106214505944532L;
        D = new HashMap(13);
        x = new mg_();
    }

    private static String b(byte[] byArray) {
        int n = 0;
        int n10 = byArray.length;
        char[] cArray = new char[n10];
        for (int i = 0; i < n10; ++i) {
            char c;
            int n11 = 0xFF & byArray[i];
            if (n11 < 192) {
                cArray[n++] = (char)n11;
                continue;
            }
            if (n11 < 224) {
                c = (char)((char)(n11 & 0x1F) << 6);
                n11 = byArray[++i];
                c = (char)(c | (char)(n11 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n10 - 2) continue;
            c = (char)((char)(n11 & 0xF) << 12);
            n11 = byArray[++i];
            c = (char)(c | (char)(n11 & 0x3F) << 6);
            n11 = byArray[++i];
            c = (char)(c | (char)(n11 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

