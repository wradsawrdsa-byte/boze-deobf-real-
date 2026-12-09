/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.RotationEvent;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.v__;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.phys.Vec3;

public class lw_
extends Module {
    public static final lw_ x;
    private Vec3 y;
    private ServerboundAcceptTeleportationPacket z;
    private static final long A;
    private static final Map D;

    private lw_() {
        long l = A ^ 0xAB6984A4763L;
        long l10 = l ^ 0x615CC9C8DAA1L;
        super("GodMode", "2b2t GodMode\nActivate then /kill to use\n", ModuleCategory.Combat, l10);
        this.y = null;
        this.z = null;
    }

    @EventHandler
    public void a(RotationEvent rotationEvent) {
        long l = A ^ 0x1A217FE64870L;
        try {
            if (this.y != null) {
                lw_.l.player.setPos(this.y);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Override
    @EventHandler
    public void l() {
        this.y = null;
        int[] nArray = v__.b();
        try {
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
    }

    @EventHandler
    public void a(fW fW2) {
        Packet packet;
        long l = A ^ 0x6C424D78B85BL;
        Packet packet2 = fW2.c;
        int[] nArray = v__.b();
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
        ServerboundAcceptTeleportationPacket serverboundAcceptTeleportationPacket = (ServerboundAcceptTeleportationPacket)packet;
        fW2.a(new Object[0]);
        this.z = serverboundAcceptTeleportationPacket;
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
        long l = A ^ 0x7AE80698D1CFL;
        Packet packet2 = fV2.c;
        int[] nArray = v__.b();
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
        ClientboundPlayerPositionPacket clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
        try {
            if (this.y != null) return;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException3) {
                throw new RuntimeException(matchException3);
            }
        }
        {
            if (!clientboundPlayerPositionPacket.relatives().contains((Object)Relative.X)) return;
        }
        this.y = clientboundPlayerPositionPacket.change().position();
    }

    static {
        A = 30979653196814L;
        D = new HashMap(13);
        x = new lw_();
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

