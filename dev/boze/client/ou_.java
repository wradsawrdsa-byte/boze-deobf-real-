/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.lK;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.oh_;
import dev.boze.client.os_;
import dev.boze.client.sC;
import dev.boze.client.sz_;
import dev.boze.client.t_;
import dev.boze.client.va_;
import java.lang.invoke.CallSite;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ou_
implements os_,
MinecraftAccess {
    private final lK a;
    private final oh_ b;
    private static final long c = 44866174461340L;

    public ou_(lK lK2, oh_ oh_2) {
        this.a = lK2;
        this.b = oh_2;
    }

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
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v2 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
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
        Object var18_15 = null;
        long var2_3 = 0L;
        Object var4_2 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        Object var9_7 = null;
        block54: {
            block52: {
                block58: {
                    block56: {
                        block57: {
                            block55: {
                                block51: {
                                    var4_2 = (BlockPos)var1_1[0];
                                    var2_3 = (Long)var1_1[1];
                                    v0 = var2_3;
                                    var5_4 = v0 ^ 26135668548126L;
                                    var7_5 = v0 ^ 47254287234207L;
                                    v1 = new Object[2];
                                    v1[1] = var7_5;
                                    v1[0] = var4_2;
                                    var10_6 = StringDecryptor.a("\u00fd", (Object)this, (Object)v1, (long)-4514761418036786818L, (long)var2_3);
                                    var9_7 = StringDecryptor.a("r", (long)-4487093990983563284L, (long)var2_3);
                                    v2 = var10_6.isEmpty();
                                    if (var9_7 != false) {
                                        if (v2 == 0) {
                                            v3 = new Object[3];
                                            v3[2] = var5_4;
                                            v3[1] = var10_6;
                                            v3[0] = var4_2;
                                            var11_8 = StringDecryptor.a("\u00fd", (Object)this, (Object)v3, (long)-4432394051894438323L, (long)var2_3);
                                            if (var11_8 != null) {
                                                return var11_8;
                                            }
                                        }
                                        v2 = var4_2.getY();
                                    }
                                    v4 /* !! */  = var9_7;
                                    if (var2_3 <= 0L) { /* pseudo: GOTO lbl31 */ }
                                    if (v4 /* !! */  == false) break block55;
                                    try {
                                        v4 /* !! */  = (CallSite)(ou_.l.level.getMaxY() - 1);
lbl31:
                                        // 2 sources

                                        if (v2 != v4 /* !! */ ) break block51;
                                    }
                                    catch (MatchException v5) {
                                        throw v5;
                                    }
                                    catch (MatchException v6) {
                                        throw v6;
                                    }
                                    v2 = 1;
                                    break block55;
                                }
                                v2 = 0;
                            }
                            var11_9 = v2;
                            var12_10 = new AABB(var4_2);
                            var13_11 = ou_.l.player.position();
                            var14_12 = var13_11.add(0.0, ou_.l.player.getEyeHeight(ou_.l.player.getPose()), 0.0);
                            v7 = new Object[2];
                            v7[1] = var14_12;
                            v7[0] = var12_10;
                            var15_13 = StringDecryptor.a("\u00fd", (Object)this, (Object)v7, (long)-4417596896156033658L, (long)var2_3);
                            var16_14 = var14_12.distanceTo((Vec3)var15_13);
                            cfr_temp_0 = var16_14 - (double)this.a.G.b.a(new Object[0]).floatValue();
                            v8 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                            if (var9_7 != false) {
                                try {
                                    if (v8 > 0) {
                                        return null;
                                    }
                                }
                                catch (MatchException v9) {
                                    throw v9;
                                }
                                catch (MatchException v10) {
                                    throw v10;
                                }
                                cfr_temp_1 = var16_14 - (double)this.a.G.c.a(new Object[0]).floatValue();
                                v8 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                            }
                            if (v8 <= 0) break block52;
                            v11 = var18_15 = ou_.l.level.clip(new ClipContext(var14_12, (Vec3)var15_13, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, ou_.l.player));
                            v12 = var9_7;
                            if (var2_3 < 0L) break block56;
                            if (v12 == false) break block57;
                            if (v11 == null) break block52;
                            v11 = var18_15;
                        }
                        if (var2_3 < 0L) break block58;
                        v12 = var9_7;
                    }
                    if (v12 != false) {
                        try {
                            if (v11.getType() != HitResult.Type.BLOCK) break block52;
                        }
                        catch (MatchException v13) {
                            throw v13;
                        }
                        catch (MatchException v14) {
                            throw v14;
                        }
                        v11 = var18_15;
                    }
                }
                if (!v11.getBlockPos().equals(var4_2)) {
                    return null;
                }
            }
            var18_15 = Direction.getApproximateNearest(var14_12.x - var15_13.x, var14_12.y - var15_13.y, var14_12.z - var15_13.z);
            v15 = var11_9;
            if (var2_3 > 0L && var9_7 != false) {
                block53: {
                    try {
                        if (v15 == 0) break block53;
                    }
                    catch (MatchException v16) {
                        throw v16;
                    }
                    catch (MatchException v17) {
                        throw v17;
                    }
                    v18 = var18_15;
                    if (v18 != Direction.UP) break block53;
                    var18_15 = Direction.DOWN;
                }
                v15 = (int)this.b.f.a().booleanValue();
            }
            if (v15 == 0) return new BlockHitResult((Vec3)var15_13, (Direction)var18_15, var4_2, var12_10.contains(var14_12));
            try {
                v21 = var18_15;
                if (var9_7 == false) break block54;
            }
            catch (MatchException v22) {
                throw v22;
            }
            catch (MatchException v23) {
                throw v23;
            }
            if (v21 == Direction.DOWN) return new BlockHitResult((Vec3)var15_13, (Direction)var18_15, var4_2, var12_10.contains(var14_12));
            v21 = Direction.UP;
        }
        var18_15 = v21;
        return new BlockHitResult((Vec3)var15_13, (Direction)var18_15, var4_2, var12_10.contains(var14_12));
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
        long l10 = l = c ^ l;
        long l11 = l10 ^ 0x23F4EA8170BCL;
        long l12 = l10 ^ 0x5D3778F3D04BL;
        long l13 = l10 ^ 0x56199D956C47L;
        Vec3 vec3 = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 1.0, (double)blockPos.getZ() + 0.5);
        AABB aABB = EntityTypes.END_CRYSTAL.getDimensions().makeBoundingBox(vec3);
        CallSite callSite = StringDecryptor.a("r", (long)-8775091513018564498L, (long)l);
        BlockHitResult blockHitResult2 = null;
        double d = Double.MAX_VALUE;
        AABB aABB2 = new AABB(blockPos);
        Vec3 vec32 = ou_.l.player.position();
        Vec3 vec33 = vec32.add(0.0, ou_.l.player.getEyeHeight(ou_.l.player.getPose()), 0.0);
        Iterator iterator = set.iterator();
        block42: while (true) {
            int n = iterator.hasNext();
            block43: while (n != 0) {
                blockHitResult = (BlockHitResult)iterator.next();
                do {
                    Vec3[] vec3Array;
                    Direction direction = (Direction)((Object)blockHitResult);
                    Object[] objectArray2 = new Object[4];
                    objectArray2[3] = 0.05;
                    objectArray2[2] = direction;
                    objectArray2[1] = l12;
                    objectArray2[0] = blockPos;
                    Vec3[] vec3Array2 = vec3Array = sz_.a(objectArray2);
                    int n10 = vec3Array2.length;
                    int n11 = 0;
                    block45: while (true) {
                        int n12 = n11;
                        Object object = n10;
                        while (n12 < object) {
                            CallSite callSite2;
                            block65: {
                                block57: {
                                    double d9;
                                    Vec3 vec34;
                                    block67: {
                                        double d10;
                                        block66: {
                                            Object object2;
                                            block60: {
                                                Object f;
                                                block59: {
                                                    Object object3;
                                                    block64: {
                                                        BlockHitResult blockHitResult3;
                                                        block63: {
                                                            CallSite callSite3;
                                                            block61: {
                                                                block62: {
                                                                    block58: {
                                                                        CallSite callSite4;
                                                                        boolean bl;
                                                                        vec34 = vec3Array2[n11];
                                                                        double d11 = vec33.distanceTo(vec34);
                                                                        double d12 = d11 - (double)this.a.G.b.a(new Object[0]).floatValue();
                                                                        n = d12 == 0.0 ? 0 : (d12 > 0.0 ? 1 : -1);
                                                                        if (callSite == false) continue block43;
                                                                        object = callSite;
                                                                        if (l <= 0L) continue;
                                                                        if (l > 0L) {
                                                                            if (object != 0) {
                                                                                block56: {
                                                                                    try {
                                                                                        if (n <= 0) break block56;
                                                                                        break block57;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw matchException;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw matchException;
                                                                                    }
                                                                                }
                                                                                bl = this.b.f.a();
                                                                            }
                                                                            callSite4 = callSite;
                                                                        }
                                                                        if (callSite4 != false) {
                                                                            try {
                                                                                if (bl) break block58;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw matchException;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw matchException;
                                                                            }
                                                                            double d13 = d11 - (double)this.a.G.c.a(new Object[0]).floatValue();
                                                                            bl = d13 == 0.0 ? 0 : (d13 > 0.0 ? 1 : -1);
                                                                        }
                                                                        if (bl <= 0) break block59;
                                                                    }
                                                                    object2 = ou_.l.level.clip(new ClipContext(vec33, vec34, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, ou_.l.player));
                                                                    blockHitResult3 = object2;
                                                                    callSite3 = callSite;
                                                                    if (l < 0L) break block61;
                                                                    if (callSite3 == false) break block62;
                                                                    if (blockHitResult3 == null) break block59;
                                                                    blockHitResult3 = object2;
                                                                }
                                                                if (l < 0L) break block63;
                                                                callSite3 = callSite;
                                                            }
                                                            if (callSite3 != false) {
                                                                try {
                                                                    if (blockHitResult3.getType() != HitResult.Type.BLOCK) break block59;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw matchException;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw matchException;
                                                                }
                                                                blockHitResult3 = object2;
                                                            }
                                                        }
                                                        object3 = blockHitResult3.getBlockPos().equals(blockPos);
                                                        if (l < 0L) break block64;
                                                        if (object3) break block59;
                                                        object3 = callSite;
                                                    }
                                                    if (object3) break block57;
                                                }
                                                Object[] objectArray3 = new Object[4];
                                                objectArray3[3] = vec34;
                                                objectArray3[2] = l11;
                                                objectArray3[1] = vec32;
                                                objectArray3[0] = aABB;
                                                object2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-8738620413056295446L, (long)l);
                                                if (object2 == null) break block57;
                                                try {
                                                    f = ((Pair)object2).getFirst();
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                if (f == null) break block57;
                                                if (((Pair)object2).getSecond() == null) break block57;
                                                d9 = vec33.distanceTo((Vec3)((Pair)object2).getFirst());
                                                callSite2 = callSite;
                                                if (l <= 0L) continue block45;
                                                if (callSite2 == false) break block65;
                                                try {
                                                    if (!(d9 < d)) break block57;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                double d14 = d9 - (double)this.a.F.b.a(new Object[0]).floatValue();
                                                d10 = d14 == 0.0 ? 0 : (d14 < 0.0 ? -1 : 1);
                                                if (l < 0L) break block60;
                                                if (d10 > 0) break block57;
                                                double d15 = d9;
                                                double d16 = d15 - (double)this.a.F.c.a(new Object[0]).floatValue();
                                                d10 = d16 == 0.0 ? 0 : (d16 < 0.0 ? -1 : 1);
                                            }
                                            if (l < 0L) break block66;
                                            if (d10 <= 0) break block67;
                                            Object[] objectArray4 = new Object[3];
                                            objectArray4[2] = (Vec3)((Pair)object2).getFirst();
                                            objectArray4[1] = vec33;
                                            objectArray4[0] = l13;
                                            d10 = (double)va_.c(objectArray4);
                                        }
                                        if (d10 == false) break block57;
                                    }
                                    blockHitResult2 = new BlockHitResult(vec34, direction, blockPos, aABB2.contains(vec33));
                                    d = d9;
                                }
                                ++n11;
                            }
                            callSite2 = callSite;
                            if (callSite2 != false) continue block45;
                        }
                        break;
                    }
                    n = callSite;
                    if (l < 0L) continue block43;
                    if (n != 0) continue block42;
                    blockHitResult = blockHitResult2;
                } while (l < 0L);
            }
            break;
        }
        return blockHitResult;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    @Override
    public boolean c(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l ^ 0x26AE68A40600L;
        ClientPlayerEntityAccessor clientPlayerEntityAccessor = (ClientPlayerEntityAccessor)((Object)ou_.l.player);
        Vec3 vec32 = new Vec3(clientPlayerEntityAccessor.getLastXClient(), clientPlayerEntityAccessor.getLastYClient(), clientPlayerEntityAccessor.getLastZClient());
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new float[]{clientPlayerEntityAccessor.getLastYawClient(), clientPlayerEntityAccessor.getLastPitchClient()};
        objectArray2[2] = vec32;
        objectArray2[1] = vec3;
        objectArray2[0] = l10;
        return (boolean)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)5987978452557616272L, (long)l);
    }

    @Override
    public boolean e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        float[] fArray = (float[])objectArray[2];
        long l10 = l ^ 0x252A0C1DA209L;
        Vec3 vec32 = ou_.l.player.position();
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = fArray;
        objectArray2[2] = vec32;
        objectArray2[1] = vec3;
        objectArray2[0] = l10;
        return (boolean)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-643855140631449447L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean f(Object[] objectArray) {
        double d;
        block27: {
            block28: {
                long l = (Long)objectArray[0];
                Vec3 vec3 = (Vec3)objectArray[1];
                Vec3 vec32 = (Vec3)objectArray[2];
                float[] fArray = (float[])objectArray[3];
                long l10 = l;
                long l11 = l10 ^ 0x43AF657277DL;
                long l12 = l10 ^ 0x3A047730BDFBL;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = Float.valueOf(fArray[0]);
                objectArray2[0] = Float.valueOf(fArray[1]);
                CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)6332816812479637403L, (long)l);
                AABB aABB = EntityTypes.END_CRYSTAL.getDimensions().makeBoundingBox(vec3);
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = callSite;
                objectArray3[2] = l11;
                objectArray3[1] = vec32;
                objectArray3[0] = aABB;
                CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)6262888963298199965L, (long)l);
                CallSite callSite3 = StringDecryptor.a("r", (long)6310643197232430298L, (long)l);
                Object object = callSite2;
                if (callSite3 == false) {
                    try {
                        if (object == null) {
                            return false;
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    object = vec32.add(0.0, ou_.l.player.getEyeHeight(ou_.l.player.getPose()), 0.0);
                }
                CallSite callSite4 = object;
                double d9 = ((Vec3)((Object)callSite4)).distanceTo((Vec3)((Object)callSite2));
                double d10 = d9 - (double)this.a.F.b.a(new Object[0]).floatValue();
                d = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
                CallSite callSite5 = callSite3;
                if (l > 0L) {
                    if (callSite5 == false) {
                        try {
                            if (d > 0) break block27;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        double d11 = d9 - (double)this.a.F.c.a(new Object[0]).floatValue();
                        d = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                    }
                    callSite5 = callSite3;
                }
                if (callSite5 != false) return (boolean)d;
                try {
                    if (d <= 0) break block28;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = callSite2;
                objectArray4[1] = callSite4;
                objectArray4[0] = l12;
                d = (double)va_.c(objectArray4);
                if (callSite3 != false) return (boolean)d;
                if (d == false) break block27;
            }
            d = 1.0;
            return (boolean)d;
        }
        d = 0.0;
        return (boolean)d;
    }

    @Override
    public boolean d(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        long l = (Long)objectArray[1];
        Vec3 vec32 = (Vec3)objectArray[2];
        long l10 = l ^ 0x49B518185C5L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = vec3;
        objectArray2[0] = l10;
        boolean bl = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)2611202112720093784L, (long)l) != null;
        return bl;
    }

    // removed duplicate method

    // removed duplicate method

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
    private boolean g(Object[] objectArray) {
        double d;
        AABB aABB = (AABB)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        long l = (Long)objectArray[2];
        l = c ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-654812513432199776L, (long)l);
        Vec3 vec32 = vec3;
        if (callSite == false) {
            if (vec32 == null) return 0 != 0;
            vec32 = vec3;
        }
        int n = (d = vec32.y() - aABB.minY) == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        CallSite callSite2 = callSite;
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
                double d9 = vec3.y() - aABB.maxY;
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
                double d10 = vec3.z() - aABB.minZ;
                n = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
            }
            callSite2 = callSite;
        }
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
    private boolean h(Object[] objectArray) {
        double d;
        AABB aABB = (AABB)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        long l = (Long)objectArray[2];
        l = c ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)170447726222797076L, (long)l);
        Vec3 vec32 = vec3;
        if (callSite == false) {
            if (vec32 == null) return 0 != 0;
            vec32 = vec3;
        }
        int n = (d = vec32.x() - aABB.minX) == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        CallSite callSite2 = callSite;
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
        long l = (Long)objectArray[0];
        AABB aABB = (AABB)objectArray[1];
        Vec3 vec3 = (Vec3)objectArray[2];
        l = c ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-7176869092793591248L, (long)l);
        Vec3 vec32 = vec3;
        if (callSite != false) {
            if (vec32 == null) return 0 != 0;
            vec32 = vec3;
        }
        int n = (d = vec32.x() - aABB.minX) == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        CallSite callSite2 = callSite;
        if (l > 0L) {
            if (callSite2 != false) {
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
            if (callSite2 != false) {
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
        if (l >= 0L) {
            if (callSite2 != false) {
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
        if (callSite2 == false) return n != 0;
        if (n > 0) return 0 != 0;
        return 1 != 0;
    }

    // removed duplicate method
}

