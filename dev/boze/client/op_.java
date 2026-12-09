/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.f0;
import dev.boze.client.f1;
import dev.boze.client.jY;
import dev.boze.client.lK;
import dev.boze.client.lL;
import dev.boze.client.oE;
import dev.boze.client.on_;
import java.lang.invoke.CallSite;
import java.util.HashSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.HitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class op_
implements on_,
MinecraftAccess {
    private final lK a;
    private static final long b = 76446987367217L;

    public op_(lK lK2) {
        this.a = lK2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public HitResult[] a(Object[] var1_1) {
        Object v0 = null;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object[] v12 = new Object[0];
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        Object[] v2 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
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
        Object var20_17 = null;
        Object var21_18 = null;
        Object var22_19 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        block31: {
            block32: {
                var2_2 = (Long)var1_1[0];
                v0 = var2_2;
                var4_3 = v0 ^ 80865493106496L;
                var6_4 = v0 ^ 97546003020882L;
                var8_5 = StringDecryptor.a("r", (long)-5309020766634840060L, (long)var2_2);
                v1 = new Object[1];
                v1[0] = var6_4;
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)v1, (long)-5379409155245819731L, (long)var2_2) == false) {
                    return null;
                }
                var9_6 = StringDecryptor.a("\u00fd", (Object)lL.x.B.u, (long)-5400483126244316853L, (long)var2_2);
                if (!op_.l.level.getBlockState((BlockPos)var9_6).isAir()) {
                    return null;
                }
                var10_7 = null;
                v2 = new Object[3];
                v2[2] = var9_6;
                v2[1] = null;
                v2[0] = var4_3;
                var11_8 = StringDecryptor.a("\u00fd", (Object)this.a.ad, (Object)v2, (long)-5310699062720758222L, (long)var2_2);
                if (var2_2 <= 0L) { /* pseudo: GOTO lbl28 */ }
                v3 = 0;
                if (var8_5 == false) break block32;
                try {
                    jY.c = v3;
lbl28:
                    // 2 sources

                    if (var11_8 == null) break block31;
                }
                catch (MatchException v4) {
                    throw v4;
                }
                catch (MatchException v5) {
                    throw v5;
                }
                v3 = 1;
            }
            v6 = new HitResult[v3];
            v6[0] = var11_8;
            return v6;
        }
        var12_9 = Direction.values();
        var13_10 = var12_9.length;
        var14_11 = 0;
        while (var14_11 < var13_10) {
            block33: {
                block39: {
                    block40: {
                        block38: {
                            block37: {
                                block36: {
                                    block34: {
                                        block35: {
                                            var15_12 = var12_9[var14_11];
                                            if (var15_12.getAxis() == Direction.Axis.Y) break block33;
                                            var16_13 = var9_6.relative(var15_12);
                                            v7 = op_.l.level.getBlockState(var16_13).isAir();
                                            v8 = var8_5;
                                            if (var2_2 < 0L) break block34;
                                            if (v8 == false) break block35;
                                            if (!v7 && var2_2 >= 0L) break block33;
                                            v7 = lL.x.B.n.a();
                                        }
                                        v8 = var8_5;
                                    }
                                    if (v8 == false) break block36;
                                    if (!v7) break block37;
                                    v7 = true;
                                }
                                jY.c = v7;
                            }
                            v9 = new Object[3];
                            v9[2] = var16_13;
                            v9[1] = null;
                            v9[0] = var4_3;
                            var17_14 = StringDecryptor.a("\u00fd", (Object)this.a.ad, (Object)v9, (long)-5310699062720758222L, (long)var2_2);
                            if (var2_2 <= 0L) break block38;
                            v10 /* !! */  = false;
                            if (var8_5 == false) break block39;
                            jY.c = v10 /* !! */ ;
                        }
                        if (var17_14 == null) break block40;
                        var18_15 = new HashSet<E>();
                        var18_15.add(var16_13);
                        v11 = new Object[3];
                        v11[2] = var9_6;
                        v11[1] = var18_15;
                        v11[0] = var4_3;
                        var19_16 = StringDecryptor.a("\u00fd", (Object)this.a.ad, (Object)v11, (long)-5310699062720758222L, (long)var2_2);
                        if (var2_2 >= 0L && var19_16 != null) {
                            return new HitResult[]{var17_14, var19_16};
                        }
                        v10 /* !! */  = var8_5;
                        if (var2_2 <= 0L) break block39;
                        if (v10 /* !! */ ) break block33;
                    }
                    v10 /* !! */  = lL.x.B.n.a();
                }
                if (!v10 /* !! */  && op_.l.level.getBlockState((BlockPos)(var18_15 = var16_13.below())).isAir()) {
                    v12 = new Object[3];
                    v12[2] = var18_15;
                    v12[1] = null;
                    v12[0] = var4_3;
                    var19_16 = StringDecryptor.a("\u00fd", (Object)this.a.ad, (Object)v12, (long)-5310699062720758222L, (long)var2_2);
                    if (var8_5 == false) continue;
                    if (var19_16 != null) {
                        var20_17 = new HashSet<Object>();
                        var20_17.add(var18_15);
                        v13 = new Object[3];
                        v13[2] = var16_13;
                        v13[1] = var20_17;
                        v13[0] = var4_3;
                        var21_18 = StringDecryptor.a("\u00fd", (Object)this.a.ad, (Object)v13, (long)-5310699062720758222L, (long)var2_2);
                        if (var21_18 != null) {
                            var20_17.add(var16_13);
                            v14 = new Object[3];
                            v14[2] = var9_6;
                            v14[1] = var20_17;
                            v14[0] = var4_3;
                            var22_19 = StringDecryptor.a("\u00fd", (Object)this.a.ad, (Object)v14, (long)-5310699062720758222L, (long)var2_2);
                            if (var22_19 != null) {
                                return new HitResult[]{var19_16, var21_18, var22_19};
                            }
                        }
                    }
                }
            }
            ++var14_11;
        }
        return var10_7;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    @Override
    public void b(Object[] objectArray) {
        f1 f12 = (f1)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    @Override
    public void c(Object[] objectArray) {
        f0 f02 = (f0)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }
}

