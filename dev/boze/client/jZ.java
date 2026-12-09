/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.j0;
import dev.boze.client.jY;
import dev.boze.client.lc_;
import dev.boze.client.lg_;
import dev.boze.client.t6;
import dev.boze.client.va_;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class jZ
implements MinecraftAccess {
    public static ConcurrentHashMap a;
    private static final long b;
    private static final Map e;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static j0 a(Object[] objectArray) {
        BlockPos blockPos;
        int n;
        int n10;
        int n11;
        long l;
        long l10;
        int n12;
        int n13;
        InteractionHand interactionHand;
        boolean bl;
        boolean bl2;
        boolean bl3;
        boolean bl4;
        BlockPos blockPos2;
        block8: {
            block9: {
                blockPos2 = (BlockPos)objectArray[0];
                bl4 = (Boolean)objectArray[1];
                bl3 = (Boolean)objectArray[2];
                bl2 = (Boolean)objectArray[3];
                bl = (Boolean)objectArray[4];
                interactionHand = (InteractionHand)((Object)objectArray[5]);
                n13 = (Integer)objectArray[6];
                long l11 = (Long)objectArray[7];
                long l12 = l11 = b ^ l11;
                long l13 = l12 ^ 0x1D61CEFE2810L;
                long l14 = l12 ^ 0x21AE15DE443AL;
                n12 = (int)(l14 >>> 56);
                l10 = l14 << 8 >>> 8;
                l = l12 ^ 0x7CCB0A702229L;
                long l15 = l12 ^ 0x34B1E48614BDL;
                n11 = (int)(l15 >>> 48);
                n10 = (int)(l15 << 16 >>> 48);
                n = (int)(l15 << 32 >>> 32);
                CallSite callSite = StringDecryptor.a("r", (long)-9081582575246581647L, (long)l11);
                blockPos = blockPos2;
                if (callSite == false) break block8;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = blockPos;
                objectArray2[0] = l13;
                if (jZ.a(objectArray2)) break block9;
                return null;
            }
            blockPos = blockPos2;
        }
        Object[] objectArray3 = new Object[6];
        objectArray3[5] = bl;
        objectArray3[4] = n;
        objectArray3[3] = (int)((short)n10);
        objectArray3[2] = (int)((short)n11);
        objectArray3[1] = bl2;
        objectArray3[0] = blockPos;
        Direction direction = jZ.a(objectArray3);
        if (direction == null) {
            return null;
        }
        BlockPos blockPos3 = blockPos2.relative(direction);
        Direction direction2 = direction.getOpposite();
        Vec3 vec3 = new Vec3((double)blockPos3.getX() + 0.5, (double)blockPos3.getY() + 0.5, (double)blockPos3.getZ() + 0.5).add(new Vec3(direction2.step()).scale(0.5));
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l;
        objectArray4[0] = vec3;
        float[] fArray = t6.a(objectArray4);
        return new j0(blockPos3, direction2, fArray[0], fArray[1], interactionHand, (byte)n12, bl3, l10, bl4, n13);
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        int n;
        int n10;
        int n11;
        boolean bl;
        boolean bl2;
        BlockPos blockPos;
        block42: {
            boolean bl3;
            block43: {
                boolean bl4;
                block41: {
                    long l = (Long)objectArray[0];
                    blockPos = (BlockPos)objectArray[1];
                    bl2 = (Boolean)objectArray[2];
                    bl = (Boolean)objectArray[3];
                    long l10 = (l = b ^ l) ^ 0x64CBF9D2893CL;
                    n11 = (int)(l10 >>> 48);
                    n10 = (int)(l10 << 16 >>> 48);
                    n = (int)(l10 << 32 >>> 32);
                    CallSite callSite = StringDecryptor.a("r", (long)2051086961797004784L, (long)l);
                    try {
                        if (jY.e) break block41;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    boolean bl5 = a.containsKey(blockPos);
                    if (!bl5) break block41;
                    long l11 = System.currentTimeMillis() - (Long)a.get(blockPos) - 500L;
                    long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                    if (l12 <= 0) return false;
                    a.remove(blockPos);
                }
                if (jY.f || jZ.l.level.getBlockState(blockPos).canBeReplaced()) break block42;
                if (!jY.g) break block43;
                try {
                    bl4 = jZ.l.level.getBlockState(blockPos).getBlock() instanceof BedBlock;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (bl4) break block42;
            }
            if (!jY.k) return false;
            try {
                bl3 = jZ.l.level.getBlockState(blockPos).getBlock() instanceof RespawnAnchorBlock;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!bl3) return false;
        }
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = bl;
        objectArray2[4] = n;
        objectArray2[3] = (int)((short)n10);
        objectArray2[2] = (int)((short)n11);
        objectArray2[1] = bl2;
        objectArray2[0] = blockPos;
        if (jZ.a(objectArray2) == null) {
            return false;
        }
        try {
            if (!jY.a) return jZ.l.level.isUnobstructed(Blocks.DIRT.defaultBlockState(), blockPos, CollisionContext.empty());
            return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Object[] objectArray) {
        CallSite callSite;
        BlockPos blockPos;
        block86: {
            blockPos = (BlockPos)objectArray[0];
            long l = (Long)objectArray[1];
            long l10 = (l = b ^ l) ^ 0x1CF185194593L;
            callSite = StringDecryptor.a("r", (long)-6464925834430136703L, (long)l);
            Object object = jY.h;
            if (callSite == false) {
                try {
                    if (object == 0) break block86;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                object = StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)objectArray2, (long)-6506196400260861772L, (long)l);
            }
            if (callSite == false) {
                try {
                    if (object != 0) break block86;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = lg_.x.I.a();
            }
            if (callSite == false) {
                try {
                    if (object == 0) break block86;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = a.containsKey(blockPos);
            }
            if (callSite == false) {
                try {
                    if (object == 0) break block86;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                long l11 = System.currentTimeMillis() - (Long)a.get(blockPos) - 500L;
                object = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
            }
            if (object > 0) {
                a.remove(blockPos);
            }
        }
        BlockState blockState = jZ.l.level.getBlockState(blockPos);
        boolean bl = jY.i;
        if (callSite == false) {
            block87: {
                try {
                    if (bl) break block87;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                boolean bl2 = blockState.getBlock() instanceof BedBlock;
                if (bl2) {
                    return false;
                }
            }
            bl = blockState.isAir();
        }
        if (callSite == false) {
            block88: {
                try {
                    if (bl) break block88;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                boolean bl3 = blockState.getFluidState().isEmpty();
                if (!bl3) break block88;
                boolean bl4 = blockState.canBeReplaced();
                if (bl4) {
                    return false;
                }
            }
            bl = jY.c;
        }
        if (callSite == false) {
            block89: {
                try {
                    if (!bl) break block89;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                boolean bl5 = blockState.isAir();
                if (bl5) return true;
            }
            bl = jY.d;
        }
        if (callSite == false) {
            block90: {
                try {
                    if (!bl) break block90;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                boolean bl6 = blockState.getFluidState().isEmpty();
                if (!bl6) return true;
            }
            bl = blockState.isAir();
        }
        if (callSite == false) {
            try {
                if (bl) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = blockState.getFluidState().isEmpty();
        }
        if (callSite != false) return bl;
        if (!bl) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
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

    private static /* synthetic */ Double lambda$getPlaceDirection$0(BlockPos blockPos, Direction direction) {
        return t6.a(new Object[]{jZ.l.player}).distanceTo(new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5).add(new Vec3(direction.step()).scale(0.5)));
    }

    static {
        b = 106066902315025L;
        e = new HashMap(13);
        a = new ConcurrentHashMap();
    }
}

