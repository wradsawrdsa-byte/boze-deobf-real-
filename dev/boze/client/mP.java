/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.b8;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.r1;
import dev.boze.client.uL;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;

public class mP
extends Module {
    public static final mP x;
    private ServerboundAcceptTeleportationPacket y;
    private static final long z;
    private static final Map C;

    public mP() {
        long l = z ^ 0x682F81EFF6D3L;
        long l10 = l ^ 0x5B8CE3B00AFAL;
        super("PortalGodMode", "Makes you invincible after going through a portal", ModuleCategory.Misc, l10);
        this.y = null;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.y = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        Object v0 = null;
        Object v1 = null;
        long var1_1 = 0L;
        Object var3_2 = null;
        var1_1 = mP.z ^ 53760467680357L;
        var3_2 = b8.b();
        try {
            if (this.y == null) return;
        }
        catch (MatchException v0) {
            try {
                throw new RuntimeException(v0);
            }
            catch (MatchException v1) {
                throw new RuntimeException(v1);
            }
        }
        {
            // pseudo: if (mP.l.getConnection() != null) goto lbl13
        }
lbl12:
        // 1 sources

        return;
lbl13:
        // 1 sources

        mP.l.getConnection().send(this.y);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(fW fW2) {
        block5: {
            fW fW3;
            long l = z ^ 0x6902FF8C1C40L;
            String string = b8.b();
            try {
                fW3 = fW2;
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
                if (!(fW3.c instanceof ServerboundAcceptTeleportationPacket)) break block5;
            }
            fW2.b(new Object[]{true});
            this.y = (ServerboundAcceptTeleportationPacket)fW2.c;
        }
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
        long l10 = l = z ^ 0x12781C00DB3DL;
        long l11 = l10 ^ 0xA512C6A2AC0L;
        long l12 = l10 ^ 0x4D59CC4C9775L;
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
        z = 75197107682789L;
        C = new HashMap(13);
        x = new mP();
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

