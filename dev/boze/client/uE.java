/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.d3;
import dev.boze.client.lr_;
import dev.boze.client.uC;
import dev.boze.client.ug_;
import java.lang.invoke.CallSite;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class uE
implements MinecraftAccess {
    public static ConcurrentHashMap a;
    private static final long b;

    public static void a(Object[] objectArray) {
        a.entrySet().removeIf(entry -> {
            boolean bl;
            block7: {
                double d;
                long l = b ^ 0x3AA2147521D4L;
                boolean bl2 = uC.f();
                try {
                    double d9 = (double)(System.currentTimeMillis() - (Long)entry.getValue()) - ((double)ug_.a.b * 5.0 + 50.0);
                    d = d9 == 0.0 ? (int)0 : (d9 > 0.0 ? (int)1 : (int)-1);
                    if (bl2) return (boolean)d;
                    if (d <= 0) break block7;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                d = 1.0;
                return (boolean)d;
            }
            BlockState blockState = uE.l.level.getBlockState((BlockPos)entry.getKey());
            try {
                bl = blockState.canBeReplaced();
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (bl) return false;
            return true;
        });
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        b = 24902903763148L;
        a = new ConcurrentHashMap();
    }
}

