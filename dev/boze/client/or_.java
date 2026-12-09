/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.lK;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.os_;
import dev.boze.client.sv_;
import dev.boze.client.sz_;
import dev.boze.client.t_;
import java.lang.invoke.CallSite;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class or_
implements os_,
MinecraftAccess {
    private static final long a = 71047437722475L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public BlockHitResult a(Object[] var1_1) {
        Object v0 = null;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v2 = null;
        Object[] v3 = new Object[0];
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object[] v7 = new Object[0];
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        Object var11_8 = null;
        Object var11_9 = null;
        Object var12_10 = null;
        Object var13_11 = null;
        Object var14_12 = null;
        Object var15_13 = null;
        Object var16_14 = null;
        Object var2_2 = null;
        long var3_3 = 0L;
        long var5_4 = 0L;
        long var7_5 = 0L;
        Object var9_7 = null;
        block28: {
            block29: {
                block27: {
                    var2_2 = (BlockPos)var1_1[0];
                    var3_3 = (Long)var1_1[1];
                    v0 = var3_3;
                    var5_4 = v0 ^ 3811550631251L;
                    var7_5 = v0 ^ 19262844325231L;
                    v1 = new Object[2];
                    v1[1] = var5_4;
                    v1[0] = var2_2;
                    var10_6 = StringDecryptor.a("\u00fd", (Object)this, (Object)v1, (long)-4540650529161029276L, (long)var3_3);
                    var9_7 = StringDecryptor.a("r", (long)-4490726976763811100L, (long)var3_3);
                    v2 = var10_6.isEmpty();
                    if (var9_7 == false) {
                        if (v2 == 0) {
                            v3 = new Object[3];
                            v3[2] = var7_5;
                            v3[1] = var10_6;
                            v3[0] = var2_2;
                            var11_8 = StringDecryptor.a("\u00fd", (Object)this, (Object)v3, (long)-4541629035641206054L, (long)var3_3);
                            if (var11_8 != null) {
                                return var11_8;
                            }
                        }
                        v2 = var2_2.getY();
                    }
                    v4 /* !! */  = var9_7;
                    if (var3_3 < 0L) { /* pseudo: GOTO lbl31 */ }
                    if (v4 /* !! */  != false) break block29;
                    try {
                        v4 /* !! */  = (CallSite)(or_.l.level.getMaxY() - 1);
lbl31:
                        // 2 sources

                        if (v2 != v4 /* !! */ ) break block27;
                    }
                    catch (MatchException v5) {
                        throw v5;
                    }
                    catch (MatchException v6) {
                        throw v6;
                    }
                    v2 = 1;
                    break block29;
                }
                v2 = 0;
            }
            var11_9 = v2;
            var12_10 = new AABB((double)var2_2.getX() + 0.01, (double)var2_2.getY() + 0.01, (double)var2_2.getZ() + 0.01, (double)var2_2.getX() + 0.99, (double)var2_2.getY() + 0.99, (double)var2_2.getZ() + 0.99);
            var13_11 = or_.l.player.position();
            var14_12 = var13_11.add(0.0, or_.l.player.getEyeHeight(or_.l.player.getPose()), 0.0);
            v7 = new Object[2];
            v7[1] = var14_12;
            v7[0] = var12_10;
            var15_13 = StringDecryptor.a("\u00fd", (Object)this, (Object)v7, (long)-4436785429272227177L, (long)var3_3);
            v8 = var14_12.distanceTo((Vec3)var15_13);
            v9 = lK.x.G.b.a(new Object[0]).floatValue();
            if (var9_7 == false) {
                try {
                    if (v8 > v9) {
                        return null;
                    }
                }
                catch (MatchException v10) {
                    throw v10;
                }
                catch (MatchException v11) {
                    throw v11;
                }
                v8 = var14_12.x - var15_13.x;
                v9 = var14_12.y - var15_13.y;
            }
            var16_14 = Direction.getApproximateNearest(v8, v9, var14_12.z - var15_13.z);
            if (var11_9 == 0) return new BlockHitResult((Vec3)var15_13, var16_14, var2_2, var12_10.contains(var14_12));
            try {
                v12 = var16_14;
                if (var9_7 != false) break block28;
            }
            catch (MatchException v13) {
                throw v13;
            }
            catch (MatchException v14) {
                throw v14;
            }
            if (v12 != Direction.UP) return new BlockHitResult((Vec3)var15_13, var16_14, var2_2, var12_10.contains(var14_12));
            v12 = Direction.DOWN;
        }
        var16_14 = v12;
        return new BlockHitResult((Vec3)var15_13, var16_14, var2_2, var12_10.contains(var14_12));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public BlockHitResult b(Object[] objectArray) {
        BlockHitResult blockHitResult;
        BlockPos blockPos = (BlockPos)objectArray[0];
        Set set = (Set)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = l = a ^ l;
        long l11 = l10 ^ 0x3326901D79CDL;
        long l12 = l10 ^ 0x671C88056D4CL;
        Vec3 vec3 = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 1.0, (double)blockPos.getZ() + 0.5);
        AABB aABB = EntityTypes.END_CRYSTAL.getDimensions().makeBoundingBox(vec3);
        CallSite callSite = StringDecryptor.a("r", (long)3440454153645943272L, (long)l);
        BlockHitResult blockHitResult2 = null;
        double d = Double.MAX_VALUE;
        AABB aABB2 = new AABB(blockPos);
        Vec3 vec32 = or_.l.player.position();
        Vec3 vec33 = vec32.add(0.0, or_.l.player.getEyeHeight(or_.l.player.getPose()), 0.0);
        Iterator iterator = set.iterator();
        block18: while (true) {
            int n = iterator.hasNext();
            block19: while (n != 0) {
                blockHitResult = (BlockHitResult)iterator.next();
                do {
                    int n10;
                    Vec3[] vec3Array;
                    Direction direction = (Direction)((Object)blockHitResult);
                    Object[] objectArray2 = new Object[4];
                    objectArray2[3] = 0.01;
                    objectArray2[2] = direction;
                    objectArray2[1] = l11;
                    objectArray2[0] = blockPos;
                    Vec3[] vec3Array2 = vec3Array = sz_.a(objectArray2);
                    int n11 = vec3Array2.length;
                    int n12 = n10 = 0;
                    while (n10 < n11) {
                        CallSite callSite2;
                        block25: {
                            block26: {
                                block24: {
                                    Object f;
                                    Vec3 vec34 = vec3Array2[n10];
                                    double d9 = vec33.distanceTo(vec34) - (double)lK.x.G.b.a(new Object[0]).floatValue();
                                    n = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
                                    if (callSite == false) continue block19;
                                    if (l <= 0L) continue;
                                    if (n > 0) break block24;
                                    Object[] objectArray3 = new Object[4];
                                    objectArray3[3] = vec34;
                                    objectArray3[2] = vec32;
                                    objectArray3[1] = aABB;
                                    objectArray3[0] = l12;
                                    CallSite callSite3 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)3234745791483672595L, (long)l);
                                    if (callSite3 == null) break block24;
                                    try {
                                        f = ((Pair)((Object)callSite3)).getFirst();
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    if (f == null) break block24;
                                    if (((Pair)((Object)callSite3)).getSecond() == null) break block24;
                                    double d10 = vec33.distanceTo((Vec3)((Pair)((Object)callSite3)).getFirst());
                                    callSite2 = callSite;
                                    if (l <= 0L) break block25;
                                    if (callSite2 == false) break block26;
                                    try {
                                        if (!(d10 < d)) break block24;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    double d11 = d10;
                                    if (d11 <= 3.0) {
                                        blockHitResult2 = new BlockHitResult(vec34, direction, blockPos, aABB2.contains(vec33));
                                        d = d10;
                                    }
                                }
                                ++n10;
                            }
                            callSite2 = callSite;
                        }
                        if (callSite2 != false) continue;
                    }
                    n = callSite;
                    if (l <= 0L) continue block19;
                    if (n != 0) continue block18;
                    blockHitResult = blockHitResult2;
                } while (l <= 0L);
            }
            break;
        }
        return blockHitResult;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean c(Object[] objectArray) {
        Object var12_9 = null;
        Object object;
        block5: {
            Vec3 vec3 = (Vec3)objectArray[0];
            long l = (Long)objectArray[1];
            long l10 = l ^ 0x5A3C77D8FE19L;
            ClientPlayerEntityAccessor clientPlayerEntityAccessor = (ClientPlayerEntityAccessor)((Object)or_.l.player);
            Vec3 vec32 = new Vec3(clientPlayerEntityAccessor.getLastXClient(), clientPlayerEntityAccessor.getLastYClient(), clientPlayerEntityAccessor.getLastZClient());
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = Float.valueOf(clientPlayerEntityAccessor.getLastYawClient());
            objectArray2[0] = Float.valueOf(clientPlayerEntityAccessor.getLastPitchClient());
            CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)5911185409456844423L, (long)l);
            AABB aABB = EntityTypes.END_CRYSTAL.getDimensions().makeBoundingBox(vec3);
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = callSite;
            objectArray3[2] = vec32;
            objectArray3[1] = aABB;
            objectArray3[0] = l10;
            reference var12_9 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)5932866406865075652L, (long)l);
            CallSite callSite2 = StringDecryptor.a("r", (long)5874055596511729618L, (long)l);
            reference cfr_temp_0 = var12_9 - 3.0;
            object = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
            if (callSite2 == false) return (boolean)object;
            if (object <= 0) break block5;
            return false;
        }
        object = true;
        return (boolean)object;
    }

    @Override
    public boolean e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        float[] fArray = (float[])objectArray[2];
        long l10 = l ^ 0x252A0C1DA209L;
        Vec3 vec32 = or_.l.player.position();
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = fArray;
        objectArray2[2] = vec32;
        objectArray2[1] = vec3;
        objectArray2[0] = l10;
        return (boolean)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-826908142224624242L, (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean f(Object[] objectArray) {
        Object var12_10 = null;
        Object object;
        block5: {
            long l = (Long)objectArray[0];
            Vec3 vec3 = (Vec3)objectArray[1];
            Vec3 vec32 = (Vec3)objectArray[2];
            float[] fArray = (float[])objectArray[3];
            long l10 = l ^ 0x7C921F7CF819L;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = Float.valueOf(fArray[0]);
            objectArray2[0] = Float.valueOf(fArray[1]);
            CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)6055258344321558663L, (long)l);
            CallSite callSite2 = StringDecryptor.a("r", (long)6306430219001401810L, (long)l);
            AABB aABB = EntityTypes.END_CRYSTAL.getDimensions().makeBoundingBox(vec3);
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = callSite;
            objectArray3[2] = vec32;
            objectArray3[1] = aABB;
            objectArray3[0] = l10;
            reference var12_10 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)6077009830469336004L, (long)l);
            reference cfr_temp_0 = var12_10 - 3.0;
            object = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
            if (callSite2 == false) return (boolean)object;
            if (object <= 0) break block5;
            return false;
        }
        object = true;
        return (boolean)object;
    }

    @Override
    public boolean d(Object[] objectArray) {
        double d;
        block2: {
            block3: {
                Vec3 vec3 = (Vec3)objectArray[0];
                long l = (Long)objectArray[1];
                Vec3 vec32 = (Vec3)objectArray[2];
                AABB aABB = EntityTypes.END_CRYSTAL.getDimensions().makeBoundingBox(vec3);
                Vec3 vec33 = vec32.add(0.0, or_.l.player.getEyeHeight(or_.l.player.getPose()), 0.0);
                CallSite callSite = StringDecryptor.a("r", (long)2660709805925360314L, (long)l);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = vec33;
                objectArray2[0] = aABB;
                CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)2826925320763832257L, (long)l);
                double d9 = vec33.distanceTo((Vec3)((Object)callSite2)) - 3.0;
                d = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
                if (callSite == false) break block2;
                if (d > 0) break block3;
                d = 1.0;
                break block2;
            }
            d = 0.0;
        }
        return (boolean)d;
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] objectArray) {
        double d;
        block36: {
            long l = (Long)objectArray[0];
            AABB aABB = (AABB)objectArray[1];
            Vec3 vec3 = (Vec3)objectArray[2];
            l = a ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-1301903451500991560L, (long)l);
            double d9 = vec3.x() - aABB.minX;
            d = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
            if (callSite != false) {
                try {
                    if (d <= 0) break block36;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d10 = vec3.x() - aABB.maxX;
                d = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
            }
            CallSite callSite2 = callSite;
            if (l >= 0L) {
                if (callSite2 != false) {
                    try {
                        if (d >= 0) break block36;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    double d11 = vec3.y() - aABB.minY;
                    d = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
                }
                callSite2 = callSite;
            }
            if (l > 0L) {
                if (callSite2 != false) {
                    try {
                        if (d <= 0) break block36;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    double d12 = vec3.y() - aABB.maxY;
                    d = d12 == 0.0 ? 0 : (d12 < 0.0 ? -1 : 1);
                }
                callSite2 = callSite;
            }
            if (l >= 0L) {
                if (callSite2 != false) {
                    try {
                        if (d >= 0) break block36;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    double d13 = vec3.z() - aABB.minZ;
                    d = d13 == 0.0 ? 0 : (d13 > 0.0 ? 1 : -1);
                }
                callSite2 = callSite;
            }
            if (l >= 0L) {
                if (callSite2 != false) {
                    try {
                        if (d <= 0) break block36;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    double d14 = vec3.z() - aABB.maxZ;
                    d = d14 == 0.0 ? 0 : (d14 < 0.0 ? -1 : 1);
                }
                callSite2 = callSite;
            }
            if (callSite2 == false) return (boolean)d;
            if (d < 0) {
                d = 1.0;
                return (boolean)d;
            }
        }
        d = 0.0;
        return (boolean)d;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] objectArray) {
        double d;
        AABB aABB = (AABB)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        long l = (Long)objectArray[2];
        l = a ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-2359913488293448586L, (long)l);
        Vec3 vec32 = vec3;
        if (callSite == false) {
            if (vec32 == null) return 0 != 0;
            vec32 = vec3;
        }
        int n = (d = vec32.y() - aABB.minY) == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        CallSite callSite2 = callSite;
        if (l >= 0L) {
            if (callSite2 == false) {
                try {
                    if (n < 0) return 0 != 0;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d9 = vec3.y() - aABB.maxY;
                n = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
            }
            callSite2 = callSite;
        }
        if (l >= 0L) {
            if (callSite2 == false) {
                try {
                    if (n > 0) return 0 != 0;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d10 = vec3.z() - aABB.minZ;
                n = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
            }
            callSite2 = callSite;
        }
        if (l > 0L) {
            if (callSite2 == false) {
                try {
                    if (n < 0) return 0 != 0;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d11 = vec3.z() - aABB.maxZ;
                n = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
            }
            callSite2 = callSite;
        }
        if (callSite2 != false) return n != 0;
        if (n > 0) return 0 != 0;
        return 1 != 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean i(Object[] objectArray) {
        double d;
        AABB aABB = (AABB)objectArray[0];
        long l = (Long)objectArray[1];
        Vec3 vec3 = (Vec3)objectArray[2];
        l = a ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)5892073815286233741L, (long)l);
        Vec3 vec32 = vec3;
        if (callSite == false) {
            if (vec32 == null) return 0 != 0;
            vec32 = vec3;
        }
        int n = (d = vec32.x() - aABB.minX) == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        CallSite callSite2 = callSite;
        if (l >= 0L) {
            if (callSite2 == false) {
                try {
                    if (n < 0) return 0 != 0;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d9 = vec3.x() - aABB.maxX;
                n = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
            }
            callSite2 = callSite;
        }
        if (l >= 0L) {
            if (callSite2 == false) {
                try {
                    if (n > 0) return 0 != 0;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d10 = vec3.z() - aABB.minZ;
                n = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
            }
            callSite2 = callSite;
        }
        if (l > 0L) {
            if (callSite2 == false) {
                try {
                    if (n < 0) return 0 != 0;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d11 = vec3.z() - aABB.maxZ;
                n = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
            }
            callSite2 = callSite;
        }
        if (callSite2 != false) return n != 0;
        if (n > 0) return 0 != 0;
        return 1 != 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean j(Object[] objectArray) {
        double d;
        AABB aABB = (AABB)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        long l = (Long)objectArray[2];
        l = a ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)6240012806587366865L, (long)l);
        Vec3 vec32 = vec3;
        if (callSite == false) {
            if (vec32 == null) return 0 != 0;
            vec32 = vec3;
        }
        int n = (d = vec32.x() - aABB.minX) == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        CallSite callSite2 = callSite;
        if (l >= 0L) {
            if (callSite2 == false) {
                try {
                    if (n < 0) return 0 != 0;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d9 = vec3.x() - aABB.maxX;
                n = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
            }
            callSite2 = callSite;
        }
        if (l > 0L) {
            if (callSite2 == false) {
                try {
                    if (n > 0) return 0 != 0;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d10 = vec3.y() - aABB.minY;
                n = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
            }
            callSite2 = callSite;
        }
        if (l > 0L) {
            if (callSite2 == false) {
                try {
                    if (n < 0) return 0 != 0;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d11 = vec3.y() - aABB.maxY;
                n = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
            }
            callSite2 = callSite;
        }
        if (callSite2 != false) return n != 0;
        if (n > 0) return 0 != 0;
        return 1 != 0;
    }

    // removed duplicate method
}

