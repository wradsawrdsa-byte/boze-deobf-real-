/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.wj;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HayBlock;
import net.minecraft.world.level.block.HoneyBlock;
import net.minecraft.world.level.block.SlimeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.shapes.CollisionContext;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class u8
implements MinecraftAccess {
    private static final wj a;
    private static final wj b;
    private static final long c;
    private static final long d;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static wj a(Object[] var0) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        boolean v12 = false;
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        boolean v15 = false;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_7 = null;
        Object var11_8 = null;
        Object var12_9 = null;
        Object var13_10 = null;
        Object var14_11 = null;
        Object var15_12 = null;
        Object var16_13 = null;
        Object var17_14 = null;
        Object var18_15 = null;
        Object var19_16 = null;
        long var1_1 = 0L;
        Object var20_17 = null;
        Object var21_18 = null;
        Object var23_19 = null;
        Object var24_20 = null;
        Object var25_21 = null;
        Object var25_22 = null;
        Object var26_23 = null;
        Object var27_24 = null;
        Object var28_25 = null;
        double var29_26 = 0.0;
        long var3_2 = 0L;
        long var5_3 = 0L;
        Object var7_5 = null;
        Object var8_4 = null;
        Object var9_6 = null;
        block51: {
            var1_1 = (Long)var0[0];
            v0 = var1_1 = u8.c ^ var1_1;
            var3_2 = v0 ^ 60023798604787L;
            var5_3 = v0 ^ 42986272356398L;
            var8_4 = u8.l.player;
            var7_5 = StringDecryptor.a("r", (long)2074978860665743654L, (long)var1_1);
            if (var8_4 == null) return u8.b;
            try {
                if (u8.l.level == null) {
                    return u8.b;
                }
            }
            catch (MatchException v1) {
                throw v1;
            }
            catch (MatchException v2) {
                throw v2;
            }
            try {
                if (var8_4.isInWater()) {
                    return u8.a;
                }
            }
            catch (MatchException v3) {
                throw v3;
            }
            catch (MatchException v4) {
                throw v4;
            }
            if (var8_4.isSpectator() != false) return u8.a;
            if (var8_4.getAbilities().flying != false) return u8.a;
            if (var8_4.isPassenger()) {
                return u8.a;
            }
            if (var8_4.hasEffect(MobEffects.SLOW_FALLING) != false) return u8.a;
            try {
                v5 = var8_4;
            }
            catch (MatchException v6) {
                throw v6;
            }
            catch (MatchException v7) {
                throw v7;
            }
            if (v5.hasEffect(MobEffects.LEVITATION)) {
                return u8.a;
            }
            var9_6 = var8_4.getBoundingBox();
            var10_7 = Mth.floor(var9_6.minX + 1.0E-7);
            var11_8 = Mth.floor(var9_6.maxX - 1.0E-7);
            var12_9 = Mth.floor(var9_6.minZ + 1.0E-7);
            var13_10 = Mth.floor(var9_6.maxZ - 1.0E-7);
            var14_11 = Mth.floor(var9_6.minY + 1.0E-7);
            var15_12 = Math.max(u8.l.level.getMinY(), var14_11 - (int)u8.d);
            var16_13 = Mth.floor(var8_4.getX());
            var17_14 = Mth.floor(var8_4.getZ());
            var18_15 = CollisionContext.of(var8_4);
            var19_16 = new BlockPos.MutableBlockPos();
            var20_17 = var14_11;
            while (var20_17 >= var15_12) {
                var21_18 = -Infinity;
                var23_19 = null;
                var24_20 = 0;
                for (var25_21 = var10_7; var25_21 <= var11_8; ++var25_21) {
                    for (var26_23 = var12_9; var26_23 <= var13_10; ++var26_23) {
                        var19_16.set(var25_21, var20_17, var26_23);
                        var27_24 = u8.l.level.getBlockState(var19_16);
                        try {
                            if (var25_21 == var16_13) {
                            }
                            // pseudo: GOTO lbl_1000
                        }
                        catch (MatchException v8) {
                            throw v8;
                        }
                        catch (MatchException v9) {
                            throw v9;
                        }
                        v10 = var26_23;
                        if (v10 == var17_14) {
                            v12 = true;
                        } else lbl_1000:
                        // 2 sources

                        {
                            v12 = false;
                        }
                        v13 = new Object[3];
                        v13[2] = var3_2;
                        v13[1] = v12;
                        v13[0] = var27_24;
                        if (u8.a(v13)) {
                            return u8.a;
                        }
                        var28_25 = var27_24.getCollisionShape(u8.l.level, var19_16, var18_15);
                        if (var28_25.isEmpty()) continue;
                        var29_26 = (double)var20_17 + var28_25.max(Direction.Axis.Y);
                        if (var29_26 > var21_18) {
                            var21_18 = var29_26;
                            var23_19 = var19_16.immutable();
                        }
                        v14 = new Object[3];
                        v14[2] = var5_3;
                        v14[1] = var9_6.minY - var29_26;
                        v14[0] = var27_24;
                        var24_20 = Math.max(var24_20, u8.a(v14));
                    }
                }
                if (var23_19 == null) {
                    --var20_17;
                    continue;
                }
                break block51;
            }
            return u8.b;
        }
        var25_22 = var8_4.fallDistance + Math.max(0.0, var9_6.minY - var21_18);
        if (var24_20 <= 0) {
            v15 = true;
            return new wj(v15, var23_19, var21_18, BlockPos.containing(var8_4.getX(), var21_18, var8_4.getZ()), var25_22);
        }
        v15 = false;
        return new wj(v15, var23_19, var21_18, BlockPos.containing(var8_4.getX(), var21_18, var8_4.getZ()), var25_22);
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
     */
    static {
        c = 57892585831159L;
        long l = c ^ 0x542122BC8C5DL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 6237463697732363981L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                d = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = new wj(true, null, 0.0, null, 0.0);
                b = new wj(false, null, 0.0, null, 0.0);
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

