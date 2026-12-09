/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dx_;
import dev.boze.client.p5;
import dev.boze.client.qk_;
import dev.boze.client.qq_;
import dev.boze.client.qv_;
import dev.boze.client.qz_;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class qy_ {
    private static final PoseStack a;
    public static boolean b;
    public static boolean c;
    private static final SubmitNodeStorage d;
    private static final FeatureRenderDispatcher e;
    private static final long g;

    public static void a(Object[] objectArray) {
        qk_ qk_2 = (qk_)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        Entity entity = (Entity)objectArray[2];
        qv_ qv_2 = (qv_)objectArray[3];
        boolean bl = (Boolean)objectArray[4];
        dx_ dx_2 = (dx_)((Object)objectArray[5]);
        long l = (Long)objectArray[6];
        long l10 = (l = g ^ l) ^ 0x6CD95981F0A6L;
        Object[] objectArray2 = new Object[9];
        objectArray2[8] = dx_2;
        objectArray2[7] = bl;
        objectArray2[6] = l10;
        objectArray2[5] = Float.valueOf(qv_2.d);
        objectArray2[4] = Float.valueOf(qv_2.c);
        objectArray2[3] = qv_2.b;
        objectArray2[2] = entity;
        objectArray2[1] = Float.valueOf(f);
        objectArray2[0] = qk_2;
        qy_.b(objectArray2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] var0) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object[] v4 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        boolean v8 = false;
        Object var10_9 = null;
        Object var11_10 = null;
        Object var12_11 = null;
        Object var14_12 = null;
        Object var16_13 = null;
        Object var18_14 = null;
        Object var1_3 = null;
        Object var20_15 = null;
        Object var22_16 = null;
        Object var24_17 = null;
        Object var25_18 = null;
        Object var26_19 = null;
        Object var2_2 = null;
        Object var3_1 = null;
        boolean var4_8 = false;
        Object var5_4 = null;
        long var6_7 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        block30: {
            block31: {
                block24: {
                    block27: {
                        block25: {
                            block26: {
                                var3_1 = (qk_)var0[0];
                                var2_2 = ((Float)var0[1]).floatValue();
                                var1_3 = (Entity)var0[2];
                                var5_4 = (qq_)var0[3];
                                var8_5 = ((Float)var0[4]).floatValue();
                                var9_6 = ((Float)var0[5]).floatValue();
                                var6_7 = (Long)var0[6];
                                var4_8 = (Boolean)var0[7];
                                var10_9 = (dx_)var0[8];
                                var6_7 = qy_.g ^ var6_7;
                                var11_10 = StringDecryptor.a("r", (long)558668435007412140L, (long)var6_7);
                                if (Minecraft.getInstance().level.tickRateManager().isFrozen()) {
                                    var2_2 = 1.0f;
                                }
                                var12_11 = var1_3.xOld;
                                var14_12 = var1_3.yOld;
                                var16_13 = var1_3.zOld;
                                v0 = var12_11;
                                v1 = 0.0;
                                if (var11_10 != false) break block25;
                                if (v0 != v1 || var14_12 != 0.0) break block26;
                                v2 = var16_13;
                                if (var6_7 < 0L) break block27;
                                if (v2 == 0.0) {
                                    var12_11 = var1_3.getX();
                                    var14_12 = var1_3.getY();
                                    var16_13 = var1_3.getZ();
                                }
                            }
                            v0 = var2_2;
                            v1 = var12_11;
                        }
                        v2 = Mth.lerp(v0, v1, var1_3.getX());
                    }
                    var18_14 = v2;
                    var20_15 = Mth.lerp((double)var2_2, var14_12, var1_3.getY());
                    var22_16 = Mth.lerp((double)var2_2, var16_13, var1_3.getZ());
                    qy_.b = true;
                    qy_.c = var4_8;
                    try {
                        block29: {
                            block28: {
                                var24_17 = Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(var1_3);
                                var25_18 = var24_17.createRenderState(var1_3, var2_2);
                                var25_18.isInvisible = false;
                                v3 = var25_18;
                                if (var11_10 != false) break block28;
                                if (!(v3 instanceof LivingEntityRenderState)) break block29;
                                v3 = var25_18;
                            }
                            var26_19 = (LivingEntityRenderState)v3;
                            var26_19.isInvisibleToPlayer = false;
                        }
                        var26_19 = var24_17.getRenderOffset(var25_18);
                        var18_14 += var26_19.x;
                        var20_15 += var26_19.y;
                        var22_16 += var26_19.z;
                        v4 = new Object[8];
                        v4[7] = var10_9;
                        v4[6] = Float.valueOf(var9_6);
                        v4[5] = Float.valueOf(var8_5);
                        v4[4] = var5_4;
                        v4[3] = var22_16;
                        v4[2] = var20_15;
                        v4[1] = var18_14;
                        v4[0] = var3_1;
                        qz_.a(v4);
                        var24_17.submit(var25_18, qy_.a, qy_.d, Minecraft.getInstance().gameRenderer.gameRenderState().levelRenderState.cameraRenderState);
                        qy_.e.renderAllFeatures(qy_.d);
                    }
                    finally {
                        qy_.c = false;
                        qy_.b = false;
                        qy_.d.submitsPerOrder.clear();
                    }
                    v5 = var11_10;
                    if (var6_7 <= 0L) { /* pseudo: GOTO lbl82 */ }
                    if (v5 == false) break block30;
                    try {
                        v5 = StringDecryptor.a("r", (long)390974736383991525L, (long)var6_7);
lbl82:
                        // 2 sources

                        if (v5 == false) break block24;
                    }
                    catch (MatchException v6) {
                        throw v6;
                    }
                    catch (MatchException v7) {
                        throw v7;
                    }
                    v8 = false;
                    break block31;
                }
                v8 = true;
            }
            StringDecryptor.a("r", (boolean)v8, (long)410593696808437555L, (long)var6_7);
        }
    }

    static {
        g = 25013653150168L;
        long l = g ^ 0x44FA35A4B7AFL;
        long l10 = l ^ 0x6DF4AD68F212L;
        a = new PoseStack();
        d = new SubmitNodeStorage();
        qy_.b((boolean)false);
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        e = new FeatureRenderDispatcher(p5.a(objectArray), Minecraft.getInstance().getModelManager(), Minecraft.getInstance().getAtlasManager(), Minecraft.getInstance().font, Minecraft.getInstance().gameRenderer.gameRenderState());
    }
}

