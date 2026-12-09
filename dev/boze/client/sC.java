/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.s8;
import dev.boze.client.sB;
import dev.boze.client.ss_;
import dev.boze.client.sz_;
import dev.boze.client.tX;
import dev.boze.client.u1;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class sC
implements sB {
    public static final sC a;
    private double b = 4.5;
    private double c = 0.0;
    private static final long d;
    private static final long e;

    private sC() {
    }

    public void a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        this.b = d;
        this.c = d9;
    }

    public void b(Object[] objectArray) {
        this.b = 4.5;
        this.c = 0.0;
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public BlockHitResult c(Object[] objectArray) {
        BlockHitResult blockHitResult;
        block29: {
            boolean bl;
            long l;
            block30: {
                block28: {
                    Vec3 vec3;
                    CallSite callSite;
                    Vec3 vec32;
                    long l10;
                    Direction direction;
                    BlockPos blockPos;
                    block26: {
                        blockPos = (BlockPos)objectArray[0];
                        direction = (Direction)objectArray[1];
                        l = (Long)objectArray[2];
                        long l11 = l;
                        long l12 = l11 ^ 0xB180A98CF8FL;
                        long l13 = l11 ^ 0x7AE9E0564D62L;
                        long l14 = l11 ^ 0x2281AC49DB5EL;
                        l10 = l11 ^ 0xBE5EA8699D4L;
                        vec32 = s8.a(new Object[0]);
                        CallSite callSite2 = StringDecryptor.a("r", (long)-8121684212886351442L, (long)l);
                        Object[] objectArray2 = new Object[4];
                        objectArray2[3] = 0.005;
                        objectArray2[2] = direction;
                        objectArray2[1] = l14;
                        objectArray2[0] = blockPos;
                        Vec3[] vec3Array = sz_.a(objectArray2);
                        Vec3[] vec3Array2 = new Vec3[vec3Array.length + 1];
                        System.arraycopy(vec3Array, 0, vec3Array2, 1, vec3Array.length);
                        callSite = callSite2;
                        Object[] objectArray3 = new Object[3];
                        objectArray3[2] = direction;
                        objectArray3[1] = l12;
                        objectArray3[0] = blockPos;
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = u1.c(objectArray3);
                        objectArray4[0] = vec32;
                        vec3Array2[0] = tX.a(objectArray4);
                        vec3 = null;
                        double d = Double.MAX_VALUE;
                        for (Vec3 vec33 : vec3Array2) {
                            double d9;
                            block27: {
                                double d10;
                                d9 = vec33.distanceTo(vec32);
                                if (callSite != false) break block26;
                                try {
                                    double d11 = d9 - this.b;
                                    d10 = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (d10 > 0) continue;
                                Object[] objectArray5 = new Object[4];
                                objectArray5[3] = blockPos;
                                objectArray5[2] = l13;
                                objectArray5[1] = vec33;
                                objectArray5[0] = vec32;
                                boolean bl2 = sC.m(objectArray5);
                                try {
                                    if (bl2) break block27;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                double d12 = d9;
                                double d13 = this.c;
                                if (d12 > d13) {
                                    continue;
                                }
                                d9 += 10.0;
                            }
                            if (!(d9 < d)) continue;
                            vec3 = vec33;
                            d = d9;
                        }
                        if (vec3 == null) {
                            return null;
                        }
                    }
                    Object[] objectArray6 = new Object[2];
                    objectArray6[1] = l10;
                    objectArray6[0] = blockPos;
                    AABB aABB = u1.d(objectArray6);
                    blockHitResult = new BlockHitResult(vec3, direction, blockPos, aABB.contains(vec32));
                    if (StringDecryptor.a("r", (long)-8139860967733767039L, (long)l) == false) break block29;
                    try {
                        if (callSite == false) break block28;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = false;
                    break block30;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)-8252439357755111035L, (long)l);
        }
        return blockHitResult;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean m(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        Vec3 vec32 = (Vec3)objectArray[1];
        long l = (Long)objectArray[2];
        BlockPos blockPos = (BlockPos)objectArray[3];
        l = d ^ l;
        BlockHitResult blockHitResult = sC.l.level.clip(new ClipContext(vec3, vec32, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, sC.l.player));
        CallSite callSite = StringDecryptor.a("r", (long)1322854420373176479L, (long)l);
        BlockHitResult blockHitResult2 = blockHitResult;
        if (callSite != false) {
            try {
                if (blockHitResult2.getType() == HitResult.Type.MISS) {
                    return true;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            blockHitResult2 = blockHitResult;
        }
        boolean bl = blockHitResult2.getBlockPos().equals(blockPos);
        if (callSite == false) return bl;
        try {
            if (bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl2 = blockHitResult.getBlockPos().equals(BlockPos.containing(sC.l.player.getEyePosition()));
        if (bl2) return true;
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean l(Object[] objectArray) {
        List list;
        boolean bl;
        long l;
        Direction direction;
        BlockPos blockPos;
        block15: {
            BlockPos blockPos2;
            long l10;
            block14: {
                long l11;
                block13: {
                    blockPos = (BlockPos)objectArray[0];
                    long l12 = (Long)objectArray[1];
                    direction = (Direction)objectArray[2];
                    boolean bl2 = (Boolean)objectArray[3];
                    long l13 = l12;
                    l11 = l13 ^ 0x4B2CC519C5C9L;
                    l10 = l13 ^ 0x2C466F231B82L;
                    l = l13 ^ 0x4859CA6CF6D9L;
                    CallSite callSite = StringDecryptor.a("r", (long)7713482828959087055L, (long)l12);
                    boolean bl3 = bl2;
                    if (callSite == false) return bl3;
                    if (bl3) break block13;
                    return true;
                }
                blockPos2 = BlockPos.containing(sC.l.player.getX(), sC.l.player.getEyeY(), sC.l.player.getZ());
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l11;
                objectArray2[1] = blockPos2;
                objectArray2[0] = blockPos;
                if (!this.n(objectArray2)) break block14;
                return true;
            }
            VoxelShape voxelShape = sC.l.level.getBlockState(blockPos).getCollisionShape(sC.l.level, blockPos);
            boolean bl4 = voxelShape == Shapes.block();
            bl = bl4;
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = l10;
            objectArray3[2] = bl;
            objectArray3[1] = blockPos2;
            objectArray3[0] = blockPos;
            list = this.a(objectArray3);
            boolean bl5 = list.contains(direction);
            if (bl5) break block15;
            return false;
        }
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = bl;
        objectArray4[3] = direction;
        objectArray4[2] = list;
        objectArray4[1] = blockPos;
        objectArray4[0] = l;
        if (this.o(objectArray4)) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean n(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        BlockPos blockPos2 = (BlockPos)objectArray[1];
        long l = (Long)objectArray[2];
        l = d ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)9129561901444178005L, (long)l);
        int n = blockPos2.getX();
        int n10 = blockPos.getX();
        if (callSite == false) {
            try {
                if (n != n10) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            n = blockPos2.getY();
            n10 = blockPos.getY();
        }
        if (callSite == false) {
            try {
                if (n != n10) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            n = blockPos2.getZ();
            n10 = blockPos.getZ();
        }
        if (n != n10) return false;
        return true;
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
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
    private boolean o(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        List list = (List)objectArray[2];
        Direction direction = (Direction)objectArray[3];
        boolean bl2 = (Boolean)objectArray[4];
        l = d ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)5594239677099938629L, (long)l);
        if (bl2) {
            BlockPos blockPos2 = blockPos.relative(direction);
            BlockState blockState = sC.l.level.getBlockState(blockPos2);
            try {
                if (blockState.getCollisionShape(sC.l.level, blockPos2) != Shapes.block()) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (blockState.getCollisionShape(sC.l.level, blockPos2).isEmpty()) return false;
            return true;
        }
        Iterator iterator = list.iterator();
        do {
            if (!iterator.hasNext()) return true;
            Direction direction2 = (Direction)iterator.next();
            BlockPos blockPos3 = blockPos.relative(direction2);
            BlockState blockState = sC.l.level.getBlockState(blockPos3);
            boolean bl3 = blockState.getCollisionShape(sC.l.level, blockPos3) == Shapes.block();
            try {
                if (!bl3) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = blockState.getCollisionShape(sC.l.level, blockPos3).isEmpty();
        } while (bl);
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = 99586455490743L;
        long l = d ^ 0x16101980E572L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -9173679264248713353L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                e = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = new sC();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

