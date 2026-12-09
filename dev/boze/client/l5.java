/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.DoubleOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.fV;
import dev.boze.client.nL;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;

public class l5
extends Module {
    public static final l5 x;
    private final DoubleOption y;
    private static final long z;
    private static final Map C;

    private l5() {
        long l = z ^ 0x6B0281284202L;
        long l10 = l ^ 0x406D5B08FA8DL;
        super("ReachDetector", "Detects if enemies are using reach hacks", ModuleCategory.Legit, l10);
        this.y = new DoubleOption("Threshold", 3.0, 3.0, 4.0, 0.01, "The distance threshold to consider reach hacks");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fV fV2) {
        block25: {
            Packet packet;
            int n;
            long l;
            block24: {
                long l10 = z ^ 0x66B3979BF42DL;
                l = l10 ^ 0x1BA44F169ACL;
                Packet packet2 = fV2.c;
                n = nL.m();
                try {
                    packet = packet2;
                    if (n == 0) break block24;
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
                    if (!(packet instanceof ClientboundDamageEventPacket)) break block25;
                }
                packet = packet2;
            }
            ClientboundDamageEventPacket clientboundDamageEventPacket = (ClientboundDamageEventPacket)packet;
            if (l5.l.level != null) {
                double d;
                Entity entity;
                Entity entity2;
                Entity entity3;
                Entity entity4;
                block31: {
                    block30: {
                        block29: {
                            int n10;
                            int n11;
                            block28: {
                                block27: {
                                    Object object;
                                    block26: {
                                        n11 = clientboundDamageEventPacket.sourceCauseId();
                                        n10 = clientboundDamageEventPacket.entityId();
                                        Optional<ResourceKey<DamageType>> optional = clientboundDamageEventPacket.sourceType().unwrapKey();
                                        try {
                                            object = optional;
                                            if (n == 0) break block26;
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
                                            if (!((Optional)object).isPresent()) break block27;
                                        }
                                        object = optional.get();
                                    }
                                    try {
                                        if (object != DamageTypes.PLAYER_ATTACK) {
                                            return;
                                        }
                                        break block28;
                                    }
                                    catch (MatchException matchException) {
                                        throw new RuntimeException(matchException);
                                    }
                                }
                                return;
                            }
                            entity4 = l5.l.level.getEntity(n11);
                            entity3 = l5.l.level.getEntity(n10);
                            try {
                                entity2 = entity4;
                                if (n == 0) break block29;
                                if (entity2 == null) break block25;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            entity2 = entity3;
                        }
                        try {
                            if (n == 0) break block30;
                            if (entity2 == null) break block25;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        entity2 = entity4;
                    }
                    try {
                        entity = l5.l.player;
                        if (n == 0) break block31;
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
                        if (entity2 == entity) break block25;
                    }
                    entity2 = entity4;
                    entity = entity3;
                }
                if ((d = Math.sqrt(entity2.distanceToSqr(entity))) > this.y.a(new Object[0])) {
                    String string = String.format("%.2f", d);
                    Object[] objectArray = new Object[4];
                    objectArray[3] = new Object[0];
                    objectArray[2] = string + " - " + entity4.getName().getString() + " -> " + entity3.getName().getString();
                    objectArray[1] = this.a();
                    objectArray[0] = l;
                    ChatUtility.d(objectArray);
                }
            }
        }
    }

    static {
        z = 101878916151619L;
        C = new HashMap(13);
        x = new l5();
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

