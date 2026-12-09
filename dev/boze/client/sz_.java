/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.sA;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;

public class sz_ {
    private static final long a = 109453227557070L;

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Vec3[] a(Object[] var0) {
        var2_1 = (BlockPos)var0[0];
        var5_2 = (Long)var0[1];
        var1_3 = (Direction)var0[2];
        var3_4 = (Double)var0[3];
        var5_2 = sz_.a ^ var5_2;
        var8_5 = new Vec3[5];
        var9_6 = (double)var2_1.getX() + var3_4;
        var11_7 = (double)var2_1.getY() + var3_4;
        var13_8 = (double)var2_1.getZ() + var3_4;
        var15_9 = var9_6 + 1.0 - var3_4;
        var17_10 = var11_7 + 1.0 - var3_4;
        var19_11 = var13_8 + 1.0 - var3_4;
        var7_12 = StringDecryptor.a("r", (long)-3161851978384161062L, (long)var5_2);
        try {
            if (var7_12 == false) { /* pseudo: GOTO lbl24 */ }
            switch (sA.a[var1_3.ordinal()]) {
                case 1: {
                    var8_5[0] = new Vec3(var9_6, var11_7, var13_8);
                    var8_5[1] = new Vec3(var15_9, var11_7, var13_8);
                    var8_5[2] = new Vec3(var9_6, var17_10, var13_8);
                    var8_5[3] = new Vec3(var15_9, var17_10, var13_8);
                    var8_5[4] = new Vec3((var9_6 + var15_9) / 2.0, (var11_7 + var17_10) / 2.0, var13_8);
lbl24:
                    // 2 sources

                    if (var7_12 != false) return var8_5;
                }
                case 2: {
                    var8_5[0] = new Vec3(var9_6, var11_7, var19_11);
                    var8_5[1] = new Vec3(var15_9, var11_7, var19_11);
                    var8_5[2] = new Vec3(var9_6, var17_10, var19_11);
                    var8_5[3] = new Vec3(var15_9, var17_10, var19_11);
                    var8_5[4] = new Vec3((var9_6 + var15_9) / 2.0, (var11_7 + var17_10) / 2.0, var19_11);
                    if (var7_12 != false) return var8_5;
                }
                case 3: {
                    var8_5[0] = new Vec3(var15_9, var11_7, var13_8);
                    var8_5[1] = new Vec3(var15_9, var11_7, var19_11);
                    var8_5[2] = new Vec3(var15_9, var17_10, var13_8);
                    var8_5[3] = new Vec3(var15_9, var17_10, var19_11);
                    var8_5[4] = new Vec3(var15_9, (var11_7 + var17_10) / 2.0, (var13_8 + var19_11) / 2.0);
                    if (var7_12 != false) return var8_5;
                }
                case 4: {
                    var8_5[0] = new Vec3(var9_6, var11_7, var13_8);
                    var8_5[1] = new Vec3(var9_6, var11_7, var19_11);
                    var8_5[2] = new Vec3(var9_6, var17_10, var13_8);
                    var8_5[3] = new Vec3(var9_6, var17_10, var19_11);
                    var8_5[4] = new Vec3(var9_6, (var11_7 + var17_10) / 2.0, (var13_8 + var19_11) / 2.0);
                    if (var7_12 != false) return var8_5;
                }
                case 5: {
                    var8_5[0] = new Vec3(var9_6, var17_10, var13_8);
                    var8_5[1] = new Vec3(var15_9, var17_10, var13_8);
                    var8_5[2] = new Vec3(var9_6, var17_10, var19_11);
                    var8_5[3] = new Vec3(var15_9, var17_10, var19_11);
                    var8_5[4] = new Vec3((var9_6 + var15_9) / 2.0, var17_10, (var13_8 + var19_11) / 2.0);
                    if (var7_12 != false) return var8_5;
                }
                case 6: {
                    var8_5[0] = new Vec3(var9_6, var11_7, var13_8);
                    var8_5[1] = new Vec3(var15_9, var11_7, var13_8);
                    var8_5[2] = new Vec3(var9_6, var11_7, var19_11);
                    var8_5[3] = new Vec3(var15_9, var11_7, var19_11);
                    var8_5[4] = new Vec3((var9_6 + var15_9) / 2.0, var11_7, (var13_8 + var19_11) / 2.0);
                    return var8_5;
                }
            }
            return var8_5;
        }
        catch (MatchException v4) {
            throw StringDecryptor.a("r", (Object)v4, (long)-3137294735618313194L, (long)var5_2);
        }
        catch (MatchException v5) {
            throw v5;
        }
    }
}

