/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.mixin.PlayerPositionLookS2CPacketAccessor;
import java.lang.invoke.CallSite;
import java.util.HashSet;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.entity.PositionMoveRotation;
import net.minecraft.world.entity.Relative;

public class uL {
    private static final Minecraft a;
    private static final long c;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    ClientboundPlayerPositionPacket clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)objectArray[0];
                    l = (Long)objectArray[1];
                    l = c ^ l;
                    PositionMoveRotation positionMoveRotation = new PositionMoveRotation(((PositionMoveRotation)((Object)StringDecryptor.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-8984355886043492612L, (long)l))).position(), ((PositionMoveRotation)((Object)StringDecryptor.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-8984355886043492612L, (long)l))).deltaMovement(), uL.a.player.getYRot(), uL.a.player.getXRot());
                    HashSet hashSet = new HashSet(StringDecryptor.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-9113140977114018792L, (long)l));
                    hashSet.remove((Object)Relative.X_ROT);
                    CallSite callSite = StringDecryptor.a("r", (long)-9084288313703660971L, (long)l);
                    hashSet.remove((Object)Relative.Y_ROT);
                    ((PlayerPositionLookS2CPacketAccessor)((Object)clientboundPlayerPositionPacket)).boze$setChange(positionMoveRotation);
                    CallSite callSite2 = callSite;
                    ((PlayerPositionLookS2CPacketAccessor)((Object)clientboundPlayerPositionPacket)).boze$setRelatives(hashSet);
                    if (callSite2 != false) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)-9162666028101569949L, (long)l) == false) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)-9135638129327438922L, (long)l);
        }
    }

    static {
        c = 99441062048838L;
        long l = c ^ 0x34A2CB47FD90L;
        a = Minecraft.getInstance();
        uL.b((int)0);
    }
}

