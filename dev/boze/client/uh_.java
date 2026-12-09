/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.s_;
import dev.boze.client.tm_;
import dev.boze.client.ui_;
import dev.boze.client.uj_;
import dev.boze.client.uk_;
import java.lang.invoke.CallSite;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ServerboundPlayerInputPacket;
import net.minecraft.world.entity.player.Input;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class uh_
implements MinecraftAccess {
    private static final ui_ a;
    private static final long b;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ui_ a(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l10;
        block24: {
            block22: {
                BlockPos blockPos = (BlockPos)objectArray[0];
                long l11 = (Long)objectArray[1];
                long l12 = l11 = b ^ l11;
                l10 = l12 ^ 0x7C1A6374C2B4L;
                l = l12 ^ 0x6256D2A68D5CL;
                long l13 = l12 ^ 0x6EB4D7E53C6BL;
                callSite = StringDecryptor.a("r", (long)-1579438779035849862L, (long)l11);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = blockPos;
                objectArray2[0] = l13;
                boolean bl = s_.e(objectArray2);
                if (callSite == false) {
                    try {
                        if (!bl) break block22;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Input input = uh_.l.player.input.keyPresses;
                    bl = input.shift();
                }
                if (!bl) break block24;
            }
            return a;
        }
        Input input = uh_.l.player.input.keyPresses;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l10;
        objectArray3[0] = uh_.l.player.getId();
        uk_ uk_2 = uj_.a(objectArray3);
        if (callSite == false) {
            block23: {
                try {
                    if (uk_2 == null) break block23;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l;
                if (!uk_2.a(objectArray4)) break block23;
                uh_.l.player.setShiftKeyDown(true);
                return new ui_(input, uk_2, true);
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = true;
            objectArray5[0] = input;
            uh_.b(objectArray5);
            uh_.l.player.setShiftKeyDown(true);
        }
        return new ui_(input, null, true);
    }

    /*
     * Unable to fully structure code
     */
    // removed duplicate method

    private static void b(Object[] objectArray) {
        Input input = (Input)objectArray[0];
        boolean bl = (Boolean)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = bl;
        objectArray2[0] = input;
        uh_.l.player.connection.send(new ServerboundPlayerInputPacket(tm_.b(objectArray2)));
    }

    static {
        b = 78658172553142L;
        a = new ui_(null, null, false);
    }
}

