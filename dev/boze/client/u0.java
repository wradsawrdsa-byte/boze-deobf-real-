/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.va_;
import dev.boze.client.wf_;
import dev.boze.client.wg;
import dev.boze.client.wh;
import dev.boze.client.wi;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class u0 {
    private static final Comparator a;
    private static final long b;
    private static final long c;

    public static List a(Object[] objectArray) {
        Level level = (Level)objectArray[0];
        Collection collection = (Collection)objectArray[1];
        long l = (Long)objectArray[2];
        ToDoubleFunction toDoubleFunction = (ToDoubleFunction)objectArray[3];
        long l10 = (l = b ^ l) ^ 0x2D495335DFDEL;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = (int)c;
        objectArray2[3] = toDoubleFunction;
        objectArray2[2] = collection;
        objectArray2[1] = l10;
        objectArray2[0] = level;
        return u0.b(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static List b(Object[] objectArray) {
        Level level = (Level)objectArray[0];
        long l = (Long)objectArray[1];
        Collection collection = (Collection)objectArray[2];
        ToDoubleFunction toDoubleFunction = (ToDoubleFunction)objectArray[3];
        int n = (Integer)objectArray[4];
        long l10 = l = b ^ l;
        long l11 = l10 ^ 0x20DD076AC9D9L;
        long l12 = l10 ^ 0x3581BEA37E20L;
        long l13 = l10 ^ 0x466C1CE1B567L;
        List<BlockPos> list = collection.stream().map(BlockPos::immutable).distinct().sorted(a).toList();
        HashSet<BlockPos> hashSet = new HashSet<BlockPos>();
        ArrayList<wf_> arrayList = new ArrayList<wf_>();
        Iterator<BlockPos> iterator = list.iterator();
        CallSite callSite = StringDecryptor.a("r", (long)7004378949692970201L, (long)l);
        while (true) {
            wh wh2;
            ArrayList<BlockPos> arrayList2;
            block22: {
                block21: {
                    if (!iterator.hasNext()) {
                        return List.copyOf(arrayList);
                    }
                    BlockPos blockPos2 = iterator.next();
                    if (hashSet.contains(blockPos2)) continue;
                    BlockState blockState = level.getBlockState(blockPos2);
                    try {
                        if (!(blockState.getBlock() instanceof BedBlock)) {
                            continue;
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Direction direction = (Direction)blockState.getValue(BedBlock.FACING);
                    Direction direction2 = blockState.getValue(BedBlock.PART) == BedPart.FOOT ? direction : direction.getOpposite();
                    BlockPos blockPos3 = blockPos2.relative(direction2).immutable();
                    if (!(level.getBlockState(blockPos3).getBlock() instanceof BedBlock)) continue;
                    arrayList2 = new ArrayList<BlockPos>(List.of(blockPos2, blockPos3));
                    arrayList2.sort(a);
                    hashSet.addAll(arrayList2);
                    Level level2 = level;
                    boolean bl = arrayList2.stream().anyMatch(blockPos -> {
                        long l = b ^ 0x4FB2712C2EFDL;
                        long l10 = l ^ 0x4AEF51D819ACL;
                        Object[] objectArray = new Object[3];
                        objectArray[2] = l10;
                        objectArray[1] = blockPos;
                        objectArray[0] = level2;
                        return u0.a(objectArray);
                    });
                    try {
                        if (!bl) break block21;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = toDoubleFunction;
                    objectArray2[1] = l12;
                    objectArray2[0] = arrayList2;
                    arrayList.add(new wf_(arrayList2, List.of(), u0.c(objectArray2), true, false));
                    continue;
                }
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = n;
                objectArray3[2] = arrayList2;
                objectArray3[1] = l11;
                objectArray3[0] = level;
                wh2 = u0.a(objectArray3);
                try {
                    if (!wh2.cb()) break block22;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                arrayList.add(new wf_(arrayList2, List.of(), List.of(), false, true));
                continue;
            }
            ArrayList<BlockPos> arrayList3 = arrayList2;
            List<BlockPos> list2 = wh2.ca().stream().filter(blockPos -> {
                boolean bl;
                block2: {
                    block3: {
                        long l = b ^ 0x1CA638B083EEL;
                        Module[] moduleArray = va_.b();
                        try {
                            bl = arrayList3.contains(blockPos);
                            if (moduleArray == null) break block2;
                            if (bl) break block3;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        bl = true;
                        break block2;
                    }
                    bl = false;
                }
                return bl;
            }).sorted(a).toList();
            ArrayList<BlockPos> arrayList4 = arrayList2;
            Level level3 = level;
            List<BlockPos> list3 = wh2.ca().stream().filter(blockPos -> {
                boolean bl;
                block2: {
                    block3: {
                        long l = b ^ 0x5549E521E6A6L;
                        Module[] moduleArray = va_.b();
                        try {
                            bl = arrayList4.contains(blockPos);
                            if (moduleArray == null) break block2;
                            if (bl) break block3;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        bl = true;
                        break block2;
                    }
                    bl = false;
                }
                return bl;
            }).filter(blockPos -> {
                long l = b ^ 0xF8750FDE29L;
                long l10 = l ^ 0x5A555FBE978L;
                Object[] objectArray = new Object[3];
                objectArray[2] = l10;
                objectArray[1] = blockPos;
                objectArray[0] = level3;
                return u0.a(objectArray);
            }).sorted(a).toList();
            Object[] objectArray4 = new Object[5];
            objectArray4[4] = toDoubleFunction;
            objectArray4[3] = list3;
            objectArray4[2] = arrayList2;
            objectArray4[1] = wh2.ca();
            objectArray4[0] = l13;
            List list4 = u0.d(objectArray4);
            arrayList.add(new wf_(arrayList2, list2, list4, false, false));
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private static List c(Object[] objectArray) {
        List list = (List)objectArray[0];
        long l = (Long)objectArray[1];
        ToDoubleFunction toDoubleFunction = (ToDoubleFunction)objectArray[2];
        long l10 = l = b ^ l;
        long l11 = l10 ^ 0xC221E17FD06L;
        long l12 = l10 ^ 0x1BEDC64FEF32L;
        double d = Double.POSITIVE_INFINITY;
        ArrayList<wg> arrayList = new ArrayList<wg>();
        Iterator iterator = list.iterator();
        CallSite callSite = StringDecryptor.a("r", (long)8424486065409835268L, (long)l);
        while (iterator.hasNext()) {
            double d9;
            BlockPos blockPos;
            block10: {
                blockPos = (BlockPos)iterator.next();
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l11;
                objectArray2[0] = toDoubleFunction.applyAsDouble(blockPos);
                d9 = u0.a(objectArray2);
                if (!Double.isFinite(d9)) {
                    continue;
                }
                if (!(d9 + 1.0E-6 < d)) break block10;
                d = d9;
                arrayList.clear();
            }
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = d;
            objectArray3[1] = d9;
            objectArray3[0] = l12;
            if (!u0.c(objectArray3)) continue;
            arrayList.add(new wg(blockPos, List.of(blockPos), d9));
        }
        return List.copyOf(arrayList);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static List d(Object[] var0) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        boolean v12 = false;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object[] v18 = new Object[0];
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v3 = null;
        Object[] v4 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object[] v7 = new Object[0];
        Object v8 = null;
        Object v9 = null;
        Object var11_9 = null;
        Object var12_8 = null;
        Object var13_10 = null;
        Object var14_11 = null;
        Object var15_12 = null;
        Object var15_13 = null;
        Object var16_14 = null;
        Object var17_15 = null;
        Object var17_17 = null;
        Object var18_19 = null;
        Object var19_20 = null;
        Object var19_22 = null;
        Object var1_4 = null;
        Object var20_23 = null;
        Object var20_24 = null;
        Object var21_25 = null;
        Object var22_32 = null;
        Object var23_26 = null;
        Object var23_27 = null;
        Object var24_33 = null;
        Object var25_28 = null;
        Object var27_29 = null;
        Object var28_30 = null;
        Object var29_31 = null;
        long var2_1 = 0L;
        Object var4_2 = null;
        Object var5_5 = null;
        Object var6_3 = null;
        long var7_6 = 0L;
        long var9_7 = 0L;
        var2_1 = (Long)var0[0];
        var4_2 = (Set)var0[1];
        var6_3 = (List)var0[2];
        var1_4 = (List)var0[3];
        var5_5 = (ToDoubleFunction)var0[4];
        v0 = var2_1 = u0.b ^ var2_1;
        var7_6 = v0 ^ 140530194658881L;
        var9_7 = v0 ^ 114350887871605L;
        var12_8 = new HashMap<Object, Double>();
        var11_9 = StringDecryptor.a("r", (long)-4634561784425379261L, (long)var2_1);
        var13_10 = new HashMap<BlockPos, BlockPos>();
        // pseudo: var14_11 = new PriorityQueue<wi>(Comparator.comparingDouble((ToDoubleFunction<wi>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, cd(), (Ldev/boze/client/wi;)D)()).thenComparing((Function<wi, BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, cc(), (Ldev/boze/client/wi;)Lnet/minecraft/core/BlockPos;)(), u0.a));
        for (Direction[] var16_14 : var6_3) {
            v1 = new Object[2];
            v1[1] = var7_6;
            v1[0] = var5_5.applyAsDouble(var16_14);
            var17_15 = u0.a(v1);
            if (!Double.isFinite(var17_15)) continue;
            var12_8.put(var16_14, var17_15);
            var14_11.add(new wi((BlockPos)var16_14, var17_15));
        }
        while (!var14_11.isEmpty()) {
            var15_12 = (wi)var14_11.remove();
            try {
                if (var15_12.cd() > var12_8.getOrDefault(var15_12.cc(), Infinity) + 1.0E-6) {
                    continue;
                }
            }
            catch (MatchException v2) {
                throw v2;
            }
            catch (MatchException v3) {
                throw v3;
            }
            for (Direction var19_20 : Direction.values()) {
                block62: {
                    var20_23 = var15_12.cc().relative(var19_20).immutable();
                    if (!var4_2.contains(var20_23)) continue;
                    v4 = new Object[2];
                    v4[1] = var7_6;
                    v4[0] = var5_5.applyAsDouble(var20_23);
                    var21_25 = u0.a(v4);
                    try {
                        if (!Double.isFinite(var21_25)) {
                            continue;
                        }
                    }
                    catch (MatchException v5) {
                        throw v5;
                    }
                    catch (MatchException v6) {
                        throw v6;
                    }
                    var23_26 = var15_12.cd() + var21_25;
                    var25_28 = var12_8.getOrDefault(var20_23, Infinity);
                    var27_29 = (BlockPos)var13_10.get(var20_23);
                    v7 = new Object[3];
                    v7[2] = var25_28;
                    v7[1] = var23_26;
                    v7[0] = var9_7;
                    if (!u0.c(v7)) { /* pseudo: GOTO lbl_1000 */ }
                    try {
                        if (var27_29 != null) {
                        }
                        // pseudo: GOTO lbl_1000
                    }
                    catch (MatchException v8) {
                        throw v8;
                    }
                    catch (MatchException v9) {
                        throw v9;
                    }
                    v10 = u0.a.compare(var15_12.cc(), var27_29);
                    if (v10 < 0) lbl_1000:
                    // 2 sources

                    {
                        v12 = true;
                    } else lbl_1000:
                    // 2 sources

                    {
                        v12 = false;
                    }
                    var28_30 = v12;
                    try {
                        if (var23_26 + 1.0E-6 < var25_28) break block62;
                    }
                    catch (MatchException v13) {
                        throw v13;
                    }
                    catch (MatchException v14) {
                        throw v14;
                    }
                    v15 = var28_30;
                    if (!v15) continue;
                }
                var12_8.put(var20_23, var23_26);
                var13_10.put(var20_23, var15_12.cc());
                var14_11.add(new wi(var20_23, var23_26));
            }
        }
        var29_31 = var12_8;
        // pseudo: var15_13 = var1_4.stream().mapToDouble((ToDoubleFunction<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$findCandidates$0(java.util.Map net.minecraft.core.BlockPos ), (Lnet/minecraft/core/BlockPos;)D)(var29_31)).min().orElse(Infinity);
        if (!Double.isFinite(var15_13)) {
            return List.of();
        }
        var17_17 = new ArrayList<wg>();
        var18_19 = var1_4.iterator();
        while (true) {
            if (!var18_19.hasNext()) {
                return List.copyOf(var17_17);
            }
            var19_22 = (BlockPos)var18_19.next();
            var20_24 = var12_8.getOrDefault(var19_22, Infinity);
            v18 = new Object[3];
            v18[2] = var15_13;
            v18[1] = var20_24;
            v18[0] = var9_7;
            if (!u0.c(v18)) continue;
            var22_32 = new ArrayList<BlockPos>();
            var23_27 = new HashSet<BlockPos>();
            var24_33 = var19_22;
            while (var24_33 != null) {
                try {
                    if (!var23_27.add(var24_33)) break;
                }
                catch (MatchException v19) {
                    throw v19;
                }
                catch (MatchException v20) {
                    throw v20;
                }
                var22_32.add(var24_33);
                v21 = var6_3;
                if (v21.contains(var24_33)) {
                    break;
                }
                var24_33 = (BlockPos)var13_10.get(var24_33);
            }
            if (var22_32.isEmpty() || !var6_3.contains(var22_32.get(var22_32.size() - 1))) continue;
            var17_17.add(new wg(var19_22, var22_32, var20_24));
        }
    }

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
    // removed duplicate method

    private static /* synthetic */ double lambda$findCandidates$0(Map map, BlockPos blockPos) {
        return map.getOrDefault(blockPos, Double.POSITIVE_INFINITY);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = 124777154243581L;
        long l = b ^ 0x646AE6521196L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -2469652280459093679L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                c = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = Comparator.comparingInt(blockPos -> blockPos.getX()).thenComparingInt(blockPos -> blockPos.getY()).thenComparingInt(blockPos -> blockPos.getZ());
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

