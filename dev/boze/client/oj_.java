/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.fV;
import dev.boze.client.lK;
import dev.boze.client.mx_;
import dev.boze.client.oz_;
import dev.boze.client.s7;
import dev.boze.client.ug_;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.world.entity.EntityTypes;

public class oj_
implements MinecraftAccess {
    public double a;
    private static final long b = 79495792606265L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=2000)
    public void a(fV fV2) {
        boolean bl;
        ClientboundAddEntityPacket clientboundAddEntityPacket;
        Object object;
        block17: {
            ClientboundAddEntityPacket clientboundAddEntityPacket2;
            Packet packet;
            long l = b ^ 0x84AFE6DDBC4L;
            object = fV2.c;
            int n = oz_.c();
            try {
                packet = object;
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
                if (!(packet instanceof ClientboundAddEntityPacket)) return;
            }
            clientboundAddEntityPacket = (ClientboundAddEntityPacket)object;
            try {
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                clientboundAddEntityPacket2 = clientboundAddEntityPacket;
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
                if (StringDecryptor.a("\u00fd", (Object)clientboundAddEntityPacket2, (long)6969333185913751455L, (long)l) == EntityTypes.END_CRYSTAL) break block17;
                return;
            }
        }
        object = BlockPos.containing(clientboundAddEntityPacket.getX(), clientboundAddEntityPacket.getY(), clientboundAddEntityPacket.getZ()).below();
        try {
            bl = lK.x.ah.a(new Object[]{object});
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException4) {
                throw new RuntimeException(matchException4);
            }
        }
        {
            if (!bl) return;
        }
        s7.a(new Object[]{clientboundAddEntityPacket.getId()});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=51)
    public void a(RotationEvent rotationEvent) {
        block16: {
            double d;
            block15: {
                float f;
                oj_ oj_2;
                int n;
                long l;
                block17: {
                    int n10;
                    block13: {
                        block14: {
                            long l10 = b ^ 0x788BDFBA93F1L;
                            l = l10 ^ 0x3A3536C2B718L;
                            n = oz_.b();
                            try {
                                if (rotationEvent.a(new Object[0]) == RotationMode.Grim) {
                                    return;
                                }
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            try {
                                oj_2 = this;
                                n10 = mx_.x.m(new Object[0]);
                                if (n != 0) break block13;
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
                                if (n10 == 0) break block14;
                            }
                            f = (float)ug_.a.b + 100.0f * lK.x.ah.b;
                            break block17;
                        }
                        n10 = ug_.a.b;
                    }
                    f = (float)n10 + 220.0f * lK.x.ah.b;
                }
                try {
                    d = f;
                    if (n != 0) break block15;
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
                    oj_2.a = d;
                    if (!lK.x.m(new Object[0])) break block16;
                }
                oj_2 = this;
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                d = lK.x.ah.b(objectArray) + 50.0f;
            }
            oj_2.a = d;
        }
    }
}

