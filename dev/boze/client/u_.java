/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.u1;
import java.lang.invoke.CallSite;
import java.util.Iterator;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class u_
implements MinecraftAccess {
    private static final long a = 125195443471160L;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = a ^ l) ^ 0x262BAD0DD4CL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = u_.l.player.blockPosition();
        objectArray2[1] = l10;
        objectArray2[0] = u_.l.player.getBoundingBox();
        Iterator iterator = u1.a(objectArray2).iterator();
        CallSite callSite = StringDecryptor.a("r", (long)-8411147956920467800L, (long)l);
        while (true) {
            if (!iterator.hasNext()) {
                return false;
            }
            BlockPos blockPos = (BlockPos)iterator.next();
            BlockState blockState = u_.l.level.getBlockState(blockPos);
            BlockState blockState2 = u_.l.level.getBlockState(blockPos.above());
            try {
                if (!blockState.blocksMotion()) continue;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (blockState2.blocksMotion()) break;
        }
        return true;
    }

    public static boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = a ^ l) ^ 0x2A02B1976C2AL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = u_.l.player.getBoundingBox();
        Iterator iterator = u1.b(objectArray2).iterator();
        CallSite callSite = StringDecryptor.a("r", (long)7359362556882342860L, (long)l);
        while (iterator.hasNext()) {
            BlockPos blockPos = (BlockPos)iterator.next();
            boolean bl = u_.l.level.getBlockState(blockPos).blocksMotion();
            if (!bl) continue;
            return true;
        }
        return false;
    }
}

