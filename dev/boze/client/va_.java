/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.hc_;
import dev.boze.client.s8;
import java.lang.invoke.CallSite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class va_
implements MinecraftAccess {
    public static ClipContext.Block a;
    public static BlockPos b;
    public static BlockPos c;
    private static final long e;

    public static boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Entity entity = (Entity)objectArray[1];
        long l10 = (l = e ^ l) ^ 0x4BC788149F39L;
        Vec3 vec3 = s8.b(new Object[]{entity});
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = vec3;
        return va_.b(objectArray2);
    }

    public static boolean b(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = e ^ l) ^ 0xFB2476DD5A5L;
        Vec3 vec32 = s8.a(new Object[0]);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = vec3;
        objectArray2[1] = vec32;
        objectArray2[0] = l10;
        return va_.c(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean c(Object[] objectArray) {
        BlockHitResult blockHitResult;
        BlockHitResult blockHitResult2;
        block5: {
            long l = (Long)objectArray[0];
            Vec3 vec3 = (Vec3)objectArray[1];
            Vec3 vec32 = (Vec3)objectArray[2];
            l = e ^ l;
            blockHitResult2 = va_.l.level.clip(new ClipContext(vec3, vec32, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, va_.l.player));
            CallSite callSite = StringDecryptor.a("r", (long)1374157414865970940L, (long)l);
            blockHitResult = blockHitResult2;
            if (callSite == null) return blockHitResult.getBlockPos().equals(BlockPos.containing(va_.l.player.getEyePosition()));
            if (blockHitResult.getType() != HitResult.Type.MISS) break block5;
            return true;
        }
        blockHitResult = blockHitResult2;
        return blockHitResult.getBlockPos().equals(BlockPos.containing(va_.l.player.getEyePosition()));
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private static /* synthetic */ BlockHitResult lambda$raycast$1(ClipContext clipContext) {
        Vec3 vec3 = clipContext.getFrom().subtract(clipContext.getTo());
        return BlockHitResult.miss(clipContext.getTo(), Direction.getApproximateNearest(vec3.x, vec3.y, vec3.z), BlockPos.containing(clipContext.getTo()));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ BlockHitResult lambda$raycast$0(BlockPos var0, boolean var1_1, ClipContext var2_2, BlockPos var3_3) {
        block25: {
            block26: {
                block27: {
                    var4_4 = va_.e ^ 136733006599100L;
                    var6_5 = va_.b();
                    if (!var3_3.equals(var0)) break block27;
                    var7_6 = Blocks.OBSIDIAN.defaultBlockState();
                    break block25;
                }
                var7_6 = va_.l.level.getBlockState(var3_3);
                try {
                    cfr_temp_0 = var7_6.getBlock().getExplosionResistance() - 600.0f;
                    v0 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                }
                catch (MatchException v1) {
                    try {
                        throw new RuntimeException(v1);
                    }
                    catch (MatchException v2) {
                        try {
                            throw new RuntimeException(v2);
                        }
                        catch (MatchException v3) {
                            throw new RuntimeException(v3);
                        }
                    }
                }
                {
                    if (v0 >= 0 || !var1_1) { /* pseudo: GOTO lbl32 */ }
                }
                var7_6 = Blocks.AIR.defaultBlockState();
                try {
                    break block25;
lbl32:
                    // 1 sources

                    v4 = var3_3.equals(va_.b);
                }
                catch (MatchException v5) {
                    throw new RuntimeException(v5);
                }
                try {
                    try {
                        if (v4) break block26;
                    }
                    catch (MatchException v6) {
                        throw new RuntimeException(v6);
                    }
                    v7 = var3_3.equals(va_.c);
                }
                catch (MatchException v8) {
                    throw new RuntimeException(v8);
                }
                if (!v7) break block25;
            }
            var7_6 = Blocks.AIR.defaultBlockState();
        }
        var8_7 = var2_2.getFrom();
        var9_8 = var2_2.getTo();
        var10_9 = var2_2.getBlockShape(var7_6, va_.l.level, var3_3);
        var11_10 = va_.l.level.clipWithInteractionOverride(var8_7, var9_8, var3_3, var10_9, var7_6);
        var12_11 = Shapes.empty();
        var13_12 = var12_11.clip(var8_7, var9_8, var3_3);
        try {
            v9 = var11_10 == null ? 1.7976931348623157E308 : var2_2.getFrom().distanceToSqr(var11_10.getLocation());
        }
        catch (MatchException v10) {
            throw new RuntimeException(v10);
        }
        var14_13 = v9;
        try {
            v11 = var13_12 == null ? 1.7976931348623157E308 : var2_2.getFrom().distanceToSqr(var13_12.getLocation());
        }
        catch (MatchException v12) {
            throw new RuntimeException(v12);
        }
        var16_14 = v11;
        try {
            if (var14_13 <= var16_14) {
                v13 = var11_10;
                return v13;
            }
        }
        catch (MatchException v14) {
            throw new RuntimeException(v14);
        }
        v13 = var13_12;
        return v13;
    }

    static {
        e = 52447370017262L;
        long l = e ^ 0x464450FB84EFL;
        a = ClipContext.Block.COLLIDER;
        b = null;
        va_.b((Module[])new Module[3]);
        c = null;
    }
}

