/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.b8;
import dev.boze.client.fV;
import dev.boze.client.r1;
import dev.boze.client.uL;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;

public class mI
extends Module {
    public static final mI x;
    private static final long y;
    private static final Map B;

    public mI() {
        long l = y ^ 0x38DE8CB677C3L;
        long l10 = l ^ 0x705226D0F434L;
        super("NoRotate", "Prevent server packets from rotating you", ModuleCategory.Misc, l10);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fV fV2) {
        Packet packet;
        long l;
        long l10 = l = y ^ 0x3371F360D52FL;
        long l11 = l10 ^ 0x50770B335B0CL;
        long l12 = l10 ^ 0x177FEB15E6B9L;
        Packet packet2 = fV2.c;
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
            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
        }
        ClientboundPlayerPositionPacket clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet2;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            if (!r1.a(objectArray)) return;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l12;
            objectArray2[0] = clientboundPlayerPositionPacket;
            uL.a(objectArray2);
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    static {
        y = 69595530347067L;
        B = new HashMap(13);
        x = new mI();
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

