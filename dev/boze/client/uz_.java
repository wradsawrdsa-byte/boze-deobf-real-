/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.d3;
import dev.boze.client.dS;
import dev.boze.client.dT;
import dev.boze.client.dW;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixininterfaces.IBlockHitResult;
import dev.boze.client.mixininterfaces.IEndCrystalEntity;
import dev.boze.client.od_;
import dev.boze.client.s7;
import dev.boze.client.sL;
import dev.boze.client.uC;
import dev.boze.client.uD;
import dev.boze.client.uE;
import dev.boze.client.vd_;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class uz_
implements MinecraftAccess {
    private static final HashSet a;
    private static final LinkedList b;
    private static final long c;
    private static final Map f;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = c ^ l) ^ 0x190F8A679E99L;
        CallSite callSite = StringDecryptor.a("r", (long)-8468586323377293694L, (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = true;
        objectArray2[0] = l10;
        boolean bl = vd_.a.a(objectArray2).containsKey(blockPos);
        if (callSite == false) {
            try {
                if (!bl) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = blockPos.equals(((ClientPlayerInteractionManagerAccessor)((Object)uz_.l.gameMode)).getDestroyBlockPos());
        }
        if (callSite != false) return bl;
        if (bl) return false;
        return true;
    }

    // removed duplicate method

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static HitResult[] b(Object[] var0) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object v13 = null;
        Object v14 = null;
        Object[] v15 = new Object[0];
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object[] v24 = new Object[0];
        Object[] v25 = new Object[0];
        Object[] v27 = new Object[0];
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object[] v33 = new Object[0];
        Object v34 = null;
        Object v35 = null;
        Object[] v36 = new Object[0];
        Object[] v37 = new Object[0];
        Object[] v38 = new Object[0];
        Object[] v39 = new Object[0];
        Object[] v4 = new Object[0];
        Object v40 = null;
        Object v42 = null;
        Object v43 = null;
        Object[] v44 = new Object[0];
        Object[] v45 = new Object[0];
        Object v46 = null;
        Object[] v47 = new Object[0];
        Object v48 = null;
        Object v50 = null;
        Object v51 = null;
        Object[] v52 = new Object[0];
        Object[] v53 = new Object[0];
        Object[] v55 = new Object[0];
        Object v56 = null;
        Object v57 = null;
        Object[] v58 = new Object[0];
        Object[] v59 = new Object[0];
        Object[] v6 = new Object[0];
        Object[] v61 = new Object[0];
        Object v62 = null;
        Object v63 = null;
        Object[] v64 = new Object[0];
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        Object[] v9 = new Object[0];
        long var11_8 = 0L;
        long var13_9 = 0L;
        long var15_10 = 0L;
        long var17_11 = 0L;
        long var19_12 = 0L;
        Object var1_4 = null;
        long var21_13 = 0L;
        Object var23_15 = null;
        Object var24_14 = null;
        Object var25_42 = null;
        Object var26_16 = null;
        Object var26_17 = null;
        Object var27_18 = null;
        Object var27_19 = null;
        Object var28_20 = null;
        Object var28_21 = null;
        Object var28_22 = null;
        Object var28_23 = null;
        Object var29_24 = null;
        Object var2_1 = null;
        Object var30_25 = null;
        Object var30_27 = null;
        Object var30_29 = null;
        Object var30_31 = null;
        boolean var30_32 = false;
        Object var30_33 = null;
        Object var30_34 = null;
        Object var30_35 = null;
        Object var31_36 = null;
        Object var31_37 = null;
        Object var31_38 = null;
        Object var31_39 = null;
        Object var31_40 = null;
        Object var31_41 = null;
        Object var32_45 = null;
        boolean var32_46 = false;
        Object var32_47 = null;
        Object var32_48 = null;
        Object var32_50 = null;
        Object var32_51 = null;
        Object var33_53 = null;
        Object var33_54 = null;
        Object var33_55 = null;
        Object var33_56 = null;
        Object var34_59 = null;
        Object var34_60 = null;
        Object var34_61 = null;
        Object var35_62 = null;
        Object var35_64 = null;
        Object var35_65 = null;
        Object var35_67 = null;
        Object var3_2 = null;
        long var4_3 = 0L;
        Object var6_5 = null;
        long var7_6 = 0L;
        long var9_7 = 0L;
        block160: {
            block154: {
                block153: {
                    block152: {
                        block159: {
                            block151: {
                                var2_1 = (uD)var0[0];
                                var3_2 = (AABB)var0[1];
                                var4_3 = (Long)var0[2];
                                var1_4 = (dS)var0[3];
                                var6_5 = (Predicate)var0[4];
                                v0 = var4_3 = uz_.c ^ var4_3;
                                var7_6 = v0 ^ 89267421693226L;
                                var9_7 = v0 ^ 20907304138677L;
                                var11_8 = v0 ^ 137412240709203L;
                                var13_9 = v0 ^ 94561093682023L;
                                var15_10 = v0 ^ 109112838932074L;
                                var17_11 = v0 ^ 45083355349202L;
                                var19_12 = v0 ^ 54067391480896L;
                                var21_13 = v0 ^ 14037234371950L;
                                v1 = new Object[3];
                                v1[2] = var15_10;
                                v1[1] = var1_4;
                                v1[0] = var3_2;
                                var24_14 = uz_.a(v1);
                                var23_15 = StringDecryptor.a("r", (long)-2499321763822755413L, (long)var4_3);
                                try {
                                    if (!var2_1.J.a().booleanValue()) break block151;
                                }
                                catch (MatchException v2) {
                                    throw v2;
                                }
                                catch (MatchException v3) {
                                    throw v3;
                                }
                                if (var2_1.J.e(new Object[0])) break block159;
                            }
                            var25_42 = var24_14;
                            // pseudo: GOTO lbl51
                        }
                        var26_16 = var24_14;
                        var27_18 = var26_16.length;
                        var28_20 = 0;
                        while (true) {
                            if (var28_20 < var27_18) {
                                var29_24 = var26_16[var28_20];
                                // pseudo: var30_25 = uz_.l.level.getEntitiesOfClass(Player.class, new AABB((BlockPos)var29_24), (Predicate<Player>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$getNextNActions$1(net.minecraft.world.entity.player.Player ), (Lnet/minecraft/world/entity/player/Player;)Z)()).iterator();
                            } else {
                                v4 = new Object[3];
                                v4[2] = var15_10;
                                v4[1] = var1_4;
                                v4[0] = var3_2;
                                var25_42 = uz_.a(v4);
lbl51:
                                // 3 sources

                                if (var2_1.K.a() != dW.Mine) {
                                    break;
                                }
                                break block152;
                            }
                            while (var30_25.hasNext()) {
                                var31_36 = var30_25.next();
                                v6 = new Object[1];
                                v6[0] = var31_36.getY();
                                v7 = new Object[1];
                                v7[0] = uz_.l.player.getY();
                                if (uD.c(v6) < uD.c(v7)) {
                                    v8 = new Object[1];
                                    v8[0] = uz_.l.player.getY();
                                    v9 = new Object[1];
                                    v9[0] = var31_36.getY();
                                    var3_2 = var3_2.minmax(var31_36.getBoundingBox().move(0.0, uD.c(v8) - uD.c(v9), 0.0).contract(1.0E-4, 0.0, 1.0E-4));
                                    continue;
                                }
                                var3_2 = var3_2.minmax(var31_36.getBoundingBox().contract(1.0E-4, 0.0, 1.0E-4));
                            }
                            ++var28_20;
                        }
                        v10 = var2_1.K.a();
                        v11 = dW.Both;
                        try {
                            if (v10 != v11) break block153;
                        }
                        catch (MatchException v13) {
                            throw v13;
                        }
                        catch (MatchException v14) {
                            throw v14;
                        }
                    }
                    if (var2_1.K.e(new Object[0])) {
                        var26_16 = (BlockPos[])var25_42.clone();
                        var27_18 = var26_16.length;
                        for (var28_20 = 0; var28_20 < var27_18; ++var28_20) {
                            var29_24 = var26_16[var28_20];
                            v15 = new Object[2];
                            v15[1] = var11_8;
                            v15[0] = var29_24;
                            if (!uz_.a(v15)) continue;
                            var30_27 = new BlockPos[var25_42.length + 5];
                            System.arraycopy(var25_42, 0, var30_27, 0, var25_42.length);
                            var31_37 = 0;
                            for (Direction var35_62 : Direction.values()) {
                                try {
                                    if (var35_62 == Direction.DOWN) {
                                        continue;
                                    }
                                }
                                catch (MatchException v16) {
                                    throw v16;
                                }
                                catch (MatchException v17) {
                                    throw v17;
                                }
                                var30_27[var25_42.length + var31_37] = var29_24.relative(var35_62);
                                ++var31_37;
                            }
                            var25_42 = var30_27;
                        }
                    }
                }
                if (var2_1.K.a() != dW.PrePlace) {
                    v18 = var2_1.K.a();
                    try {
                        if (v18 != dW.Both) break block154;
                    }
                    catch (MatchException v20) {
                        throw v20;
                    }
                    catch (MatchException v21) {
                        throw v21;
                    }
                }
                var26_16 = (BlockPos[])var25_42.clone();
                var27_18 = var26_16.length;
                for (var28_20 = 0; var28_20 < var27_18; ++var28_20) {
                    var29_24 = var26_16[var28_20];
                    var30_29 = new AABB((BlockPos)var29_24);
                    var31_38 = var30_29.move(0.0, 1.0, 0.0);
                    var32_45 = var30_29.minmax(var31_38);
                    // pseudo: var33_53 = uz_.l.level.getEntities((Entity)null, var32_45, (Predicate<Entity>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$getNextNActions$2(net.minecraft.world.entity.Entity ), (Lnet/minecraft/world/entity/Entity;)Z)());
                    if (var33_53.isEmpty() || !((var35_64 = var33_53.get(0)) instanceof EndCrystal)) continue;
                    var34_59 = (EndCrystal)var35_64;
                    var35_65 = new BlockPos[var25_42.length + 1];
                    System.arraycopy(var25_42, 0, var35_65, 0, var25_42.length);
                    var35_65[var25_42.length] = BlockPos.containing(var34_59.position());
                    var25_42 = var35_65;
                }
            }
            var26_17 = var25_42.length;
            for (var27_18 = 0; var27_18 < var25_42.length; ++var27_18) {
                block155: {
                    var28_21 = var25_42[var27_18];
                    try {
                        if (var6_5.test(var28_21)) break block155;
                    }
                    catch (MatchException v22) {
                        throw v22;
                    }
                    catch (MatchException v23) {
                        throw v23;
                    }
                    var25_42[var27_18] = null;
                    --var26_17;
                    continue;
                }
                v24 = new Object[4];
                v24[3] = d3.NotCrystals;
                v24[2] = var28_21;
                v24[1] = uz_.a;
                v24[0] = var19_12;
                if (!uE.a(v24)) {
                    var25_42[var27_18] = null;
                    --var26_17;
                    continue;
                }
                v25 = new Object[3];
                v25[2] = var28_21;
                v25[1] = uz_.a;
                v25[0] = var17_11;
                var29_24 = var2_1.a(v25);
                if (var29_24 == null) continue;
                uz_.b.add(var29_24);
                uz_.a.add(var28_21);
                var25_42[var27_18] = null;
                --var26_17;
                try {
                    v27 = new Object[1];
                    v27[0] = var13_9;
                    if (uz_.b.size() < var2_1.a(v27)) continue;
                    break;
                }
                catch (MatchException v28) {
                    throw v28;
                }
                catch (MatchException v29) {
                    throw v29;
                }
            }
            var27_19 = new HashSet<Object>();
            if (var26_17 <= 0) break block160;
            try {
                v30 = uz_.b;
            }
            catch (MatchException v31) {
                throw v31;
            }
            catch (MatchException v32) {
                throw v32;
            }
            v33 = new Object[1];
            v33[0] = var13_9;
            if (v30.size() >= var2_1.a(v33)) break block160;
            for (var28_22 = 0; var28_22 < var25_42.length; ++var28_22) {
                block157: {
                    block162: {
                        block161: {
                            var29_24 = var25_42[var28_22];
                            if (var29_24 == null) continue;
                            try {
                                if (var27_19.contains(var29_24)) {
                                    continue;
                                }
                            }
                            catch (MatchException v34) {
                                throw v34;
                            }
                            catch (MatchException v35) {
                                throw v35;
                            }
                            if ((double)var29_24.getY() > var3_2.maxY) break block161;
                            var30_32 = true;
                            break block162;
                        }
                        var30_31 = Direction.values();
                        var31_39 = var30_31.length;
                        var32_46 = false;
                        while (var32_47 < var31_39 && !uE.a.containsKey(var34_60 = var29_24.relative(var33_54 = var30_31[var32_47]))) {
                            block156: {
                                v36 = new Object[4];
                                v36[3] = d3.NotCrystals;
                                v36[2] = var34_60;
                                v36[1] = uz_.a;
                                v36[0] = var19_12;
                                if (uE.a(v36)) {
                                    v37 = new Object[3];
                                    v37[2] = var34_60;
                                    v37[1] = uz_.a;
                                    v37[0] = var17_11;
                                    var35_67 = var2_1.a(v37);
                                    if (var35_67 != null) {
                                        v38 = new Object[1];
                                        v38[0] = var7_6;
                                        v39 = new Object[4];
                                        v39[3] = (boolean)var2_1.q.a();
                                        v39[2] = var33_54.getOpposite();
                                        v39[1] = var9_7;
                                        v39[0] = var34_60;
                                        v40 = var2_1.a((Object[])v38).ac.l(v39);
                                        try {
                                            if (!v40) break block156;
                                        }
                                        catch (MatchException v42) {
                                            throw v42;
                                        }
                                        catch (MatchException v43) {
                                            throw v43;
                                        }
                                        var27_19.add(var29_24);
                                        uz_.b.add(var35_67);
                                        uz_.a.add(var34_60);
                                        break block157;
                                    }
                                }
                            }
                            ++var32_47;
                        }
                        break block157;
                    }
                    while (var30_33 <= 3) {
                        var31_40 = var29_24.relative(Direction.DOWN, (int)var30_33);
                        v44 = new Object[4];
                        v44[3] = d3.NotCrystals;
                        v44[2] = var31_40;
                        v44[1] = uz_.a;
                        v44[0] = var19_12;
                        if (uE.a(v44)) {
                            v45 = new Object[3];
                            v45[2] = var31_40;
                            v45[1] = uz_.a;
                            v45[0] = var17_11;
                            var32_48 = var2_1.a(v45);
                            if (var32_48 != null) {
                                block158: {
                                    uz_.b.add(var32_48);
                                    uz_.a.add(var31_40);
                                    v46 = uz_.b.size();
                                    v47 = new Object[1];
                                    v47[0] = var13_9;
                                    v48 = var2_1.a(v47);
                                    try {
                                        if (v46 < v48) break block158;
                                        break;
                                    }
                                    catch (MatchException v50) {
                                        throw v50;
                                    }
                                    catch (MatchException v51) {
                                        throw v51;
                                    }
                                }
                                for (var33_55 = var30_33 - true; var33_55 >= true; --var33_55) {
                                    var34_60 = var29_24.relative(Direction.DOWN, (int)var33_55);
                                    v52 = new Object[4];
                                    v52[3] = d3.NotCrystals;
                                    v52[2] = var34_60;
                                    v52[1] = uz_.a;
                                    v52[0] = var19_12;
                                    if (!uE.a(v52)) continue;
                                    v53 = new Object[3];
                                    v53[2] = var34_60;
                                    v53[1] = uz_.a;
                                    v53[0] = var17_11;
                                    var32_50 = var2_1.a(v53);
                                    if (var32_50 == null) continue;
                                    uz_.b.add(var32_50);
                                    uz_.a.add(var34_60);
                                    try {
                                        v55 = new Object[1];
                                        v55[0] = var13_9;
                                        if (uz_.b.size() < var2_1.a(v55)) continue;
                                        break;
                                    }
                                    catch (MatchException v56) {
                                        throw v56;
                                    }
                                    catch (MatchException v57) {
                                        throw v57;
                                    }
                                }
                                v58 = new Object[1];
                                v58[0] = var13_9;
                                if (uz_.b.size() >= var2_1.a(v58)) break;
                            }
                        }
                        ++var30_33;
                    }
                }
                v59 = new Object[3];
                v59[2] = var29_24;
                v59[1] = uz_.a;
                v59[0] = var17_11;
                var30_34 = var2_1.a(v59);
                if (var30_34 == null) continue;
                uz_.b.add(var30_34);
                uz_.a.add(var29_24);
                var25_42[var28_22] = null;
                --var26_17;
                try {
                    v61 = new Object[1];
                    v61[0] = var13_9;
                    if (uz_.b.size() < var2_1.a(v61)) continue;
                    break;
                }
                catch (MatchException v62) {
                    throw v62;
                }
                catch (MatchException v63) {
                    throw v63;
                }
            }
        }
        uz_.a.clear();
        var28_23 = uz_.b.toArray(new HitResult[0]);
        uz_.b.clear();
        var29_24 = var28_23;
        var30_35 = ((HitResult[])var29_24).length;
        var31_41 = 0;
        while (true) {
            if (var31_41 >= var30_35) {
                return var28_23;
            }
            var32_51 = var29_24[var31_41];
            if (var32_51 instanceof BlockHitResult) {
                var33_56 = (BlockHitResult)var32_51;
                v64 = new Object[3];
                v64[2] = var33_56;
                v64[1] = var21_13;
                v64[0] = var2_1;
                var34_61 = uz_.a(v64);
                if (var34_61 != null) {
                    ((IBlockHitResult)var33_56).boze$setAttack(var34_61);
                }
            }
            ++var31_41;
        }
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
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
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
    public static BlockPos[] c(Object[] objectArray) {
        BlockPos[] blockPosArray;
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    l = (Long)objectArray[0];
                    AABB aABB = (AABB)objectArray[1];
                    l = c ^ l;
                    CallSite callSite = StringDecryptor.a("r", (long)9177019885440204619L, (long)l);
                    blockPosArray = new BlockPos[]{BlockPos.containing(aABB.minX - 1.0, aABB.minY, aABB.minZ), BlockPos.containing(aABB.minX, aABB.minY, aABB.minZ - 1.0), BlockPos.containing(aABB.maxX + 1.0, aABB.minY, aABB.minZ), BlockPos.containing(aABB.maxX, aABB.minY, aABB.minZ - 1.0), BlockPos.containing(aABB.minX - 1.0, aABB.minY, aABB.maxZ), BlockPos.containing(aABB.minX, aABB.minY, aABB.maxZ + 1.0), BlockPos.containing(aABB.maxX + 1.0, aABB.minY, aABB.maxZ), BlockPos.containing(aABB.maxX, aABB.minY, aABB.maxZ + 1.0), BlockPos.containing(aABB.maxX + 1.0, aABB.minY, aABB.maxZ + 1.0), BlockPos.containing(aABB.maxX + 1.0, aABB.minY, aABB.minZ - 1.0), BlockPos.containing(aABB.minX - 1.0, aABB.minY, aABB.maxZ + 1.0), BlockPos.containing(aABB.minX - 1.0, aABB.minY, aABB.minZ - 1.0)};
                    if (callSite != false) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)9146996444811267140L, (long)l) == false) break block5;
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
            StringDecryptor.a("r", (boolean)bl, (long)9156014307436625297L, (long)l);
        }
        return blockPosArray;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ boolean lambda$getNextNActions$2(Entity entity) {
        boolean bl;
        boolean bl2;
        block7: {
            long l = c ^ 0x1E5BA690207AL;
            long l10 = l ^ 0x5486C006CD17L;
            bl2 = uC.f();
            try {
                bl = entity instanceof EndCrystal;
                if (bl2) break block7;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            {
                if (!bl) return false;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = entity.getId();
            objectArray[0] = l10;
            bl = s7.a(objectArray);
        }
        try {
            if (bl2) return bl;
            if (bl) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    private static /* synthetic */ boolean lambda$getNextNActions$1(Player player) {
        boolean bl;
        long l = c ^ 0x717E1823066L;
        try {
            bl = player != uz_.l.player;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    static {
        c = 93989947031930L;
        f = new HashMap(13);
        a = new HashSet();
        b = new LinkedList();
    }
}

