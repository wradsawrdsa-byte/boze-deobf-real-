/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.boze.api.client.module.BaseModule;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.dw_;
import dev.boze.client.lb_;
import dev.boze.client.qC;
import dev.boze.client.qD;
import dev.boze.client.qE;
import dev.boze.client.qM;
import dev.boze.client.qg_;
import dev.boze.client.qi_;
import dev.boze.client.qj_;
import dev.boze.client.qs_;
import dev.boze.client.r__;
import dev.boze.client.s__;
import dev.boze.client.uo_;
import dev.boze.client.ur_;
import dev.boze.client.vX;
import dev.boze.client.vZ;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Optional;
import org.joml.Vector4f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class uq_
implements MinecraftAccess {
    private static final LinkedList a;
    private static final LinkedHashMap b;
    private static final HashMap c;
    public static qj_ d;
    public static qj_ e;
    private static qC f;
    private static GpuTextureView g;
    public static boolean h;
    private static long i;
    private static final long k;
    private static final Map o;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = k ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-2263409071206461594L, (long)l);
        boolean bl = lb_.x.R.a(new Object[0]).intValue();
        if (callSite == null) {
            try {
                if (bl <= false) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = lb_.x.N.a();
        }
        if (callSite == null) {
            try {
                if (!bl) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = lb_.x.U.a();
        }
        if (callSite != null) return bl;
        if (!bl) return false;
        return true;
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    public static void b(Object[] objectArray) {
        boolean bl;
        long l;
        BaseModule baseModule;
        block3: {
            block4: {
                baseModule = (BaseModule)objectArray[0];
                long l10 = (Long)objectArray[1];
                l = (l10 = k ^ l10) ^ 0xE1F021616DCL;
                CallSite callSite = StringDecryptor.a("r", (long)1227960362254171898L, (long)l10);
                bl = lb_.x.ae.a();
                if (callSite != null) break block3;
                if (bl) break block4;
                return;
            }
            bl = baseModule.shouldNotify();
        }
        if (!bl) {
            return;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = new ur_(baseModule.getTitle(), baseModule.getState());
        uq_.a(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    public static void c(Object[] objectArray) {
        int n;
        long l;
        block9: {
            block10: {
                CallSite callSite;
                block7: {
                    block8: {
                        long l10 = (Long)objectArray[0];
                        long l11 = l10 = k ^ l10;
                        l = l11 ^ 0x2713DCB9690BL;
                        long l12 = l11 ^ 0xE53B702874AL;
                        callSite = StringDecryptor.a("r", (long)3877794441802635808L, (long)l10);
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l12;
                        n = uq_.b(objectArray2);
                        if (callSite != null) break block7;
                        if (n != 0) break block8;
                        return;
                    }
                    n = uq_.a(new Object[0]);
                }
                if (callSite != null) break block9;
                if (n <= 0) break block10;
                n = 1;
                break block9;
            }
            n = 0;
        }
        h = n;
        try {
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            uq_.d(objectArray3);
        }
        finally {
            h = false;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void d(Object[] var0) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object[] v17 = new Object[0];
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        boolean v20 = false;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object[] v31 = new Object[0];
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object[] v36 = new Object[0];
        Object[] v37 = new Object[0];
        Object[] v38 = new Object[0];
        Object[] v39 = new Object[0];
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        long var11_6 = 0L;
        long var13_7 = 0L;
        Object var15_9 = null;
        Object var16_8 = null;
        Object var18_10 = null;
        long var1_1 = 0L;
        Object var20_11 = null;
        Object var21_12 = null;
        Object var22_13 = null;
        Object var23_14 = null;
        Object var24_15 = null;
        Object var25_16 = null;
        Object var26_17 = null;
        Object var28_18 = null;
        Object var29_19 = null;
        Object var30_20 = null;
        Object var30_21 = null;
        Object var32_22 = null;
        Object var34_23 = null;
        Object var36_24 = null;
        Object var37_25 = null;
        Object var38_26 = null;
        Object var39_27 = null;
        long var3_2 = 0L;
        Object var41_28 = null;
        Object var42_29 = null;
        Object var43_30 = null;
        Object var45_31 = null;
        Object var47_32 = null;
        Object var48_33 = null;
        Object var50_34 = null;
        long var5_3 = 0L;
        long var7_4 = 0L;
        long var9_5 = 0L;
        block118: {
            block117: {
                block114: {
                    block111: {
                        block112: {
                            block110: {
                                var1_1 = (Long)var0[0];
                                v0 = var1_1 = uq_.k ^ var1_1;
                                var3_2 = v0 ^ 95782372883533L;
                                var5_3 = v0 ^ 90068346801646L;
                                var7_4 = v0 ^ 122622835463016L;
                                var9_5 = v0 ^ 126567687170777L;
                                var11_6 = v0 ^ 122715917570713L;
                                var13_7 = v0 ^ 8794123324091L;
                                var16_8 = System.currentTimeMillis();
                                var15_9 = StringDecryptor.a("r", (long)6498873106572981696L, (long)var1_1);
                                try {
                                    if (uq_.i != 0L) break block110;
                                }
                                catch (MatchException v1) {
                                    throw v1;
                                }
                                catch (MatchException v2) {
                                    throw v2;
                                }
                                uq_.i = var16_8;
                            }
                            var18_10 = var16_8 - uq_.i;
                            uq_.i = var16_8;
                            var20_11 = lb_.x.J.a(new Object[0]);
                            while (uq_.b.size() < var20_11) {
                                try {
                                    if (uq_.a.isEmpty()) break;
                                }
                                catch (MatchException v3) {
                                    throw v3;
                                }
                                catch (MatchException v4) {
                                    throw v4;
                                }
                                uq_.b.put((uo_)uq_.a.pop(), var16_8);
                            }
                            var21_12 = lb_.x.V.a() != false && uq_.b.isEmpty() == false;
                            try {
                                if (!var21_12) break block111;
                            }
                            catch (MatchException v5) {
                                throw v5;
                            }
                            catch (MatchException v6) {
                                throw v6;
                            }
                            v7 = uq_.d;
                            if (v7 != null) break block112;
                            uq_.d = new qj_(dw_.RGBA);
                        }
                        v10 = new Object[1];
                        v10[0] = var5_3;
                        uq_.d.u(v10);
                        uq_.d.b = true;
                    }
                    v11 = new Object[1];
                    v11[0] = var3_2;
                    v12 = var22_13 = uq_.a(v11) != false && uq_.b.isEmpty() == false;
                    if (var22_13) {
                        block113: {
                            try {
                                v13 = uq_.e;
                            }
                            catch (MatchException v14) {
                                throw v14;
                            }
                            catch (MatchException v15) {
                                throw v15;
                            }
                            if (v13 != null) break block113;
                            uq_.e = new qj_(dw_.RGBA);
                        }
                        v17 = new Object[1];
                        v17[0] = var5_3;
                        uq_.e.u(v17);
                        uq_.e.b = true;
                    }
                    try {
                        if (lb_.x.z.a() != s__.TopRight) {
                        }
                        // pseudo: GOTO lbl_1000
                    }
                    catch (MatchException v18) {
                        throw v18;
                    }
                    catch (MatchException v19) {
                        throw v19;
                    }
                    if (lb_.x.z.a() == s__.TopLeft) lbl_1000:
                    // 2 sources

                    {
                        v20 = true;
                    } else {
                        v20 = false;
                    }
                    var23_14 = v20;
                    var25_16 = var24_15 = lb_.x.A.a() == r__.BottomUp;
                    try {
                        if (!var23_14) break block114;
                    }
                    catch (MatchException v21) {
                        throw v21;
                    }
                    catch (MatchException v22) {
                        throw v22;
                    }
                    v23 = 10.0;
                    break block117;
                }
                v23 = uq_.l.getWindow().getGuiScaledHeight() - 10;
            }
            var26_17 = v23;
            var28_18 = uq_.b.entrySet().iterator();
            while (var28_18.hasNext()) {
                var29_19 = var28_18.next();
                var30_20 = var16_8 - (Long)var29_19.getValue();
                if (var30_20 < (long)uq_.d(new Object[0])) continue;
                var28_18.remove();
                uq_.c.remove(var29_19.getKey());
            }
            var29_19 = new ArrayList<Map.Entry<K, V>>(uq_.b.entrySet());
            if (var25_16) {
                Collections.reverse(var29_19);
            }
            var30_21 = var26_17;
            var32_22 = lb_.x.I.a(new Object[0]);
            var34_23 = (float)lb_.x.E.a(new Object[0]).intValue() * lb_.x.H.a(new Object[0]).floatValue();
            var36_24 = var29_19.iterator();
            while (var36_24.hasNext()) {
                block115: {
                    var37_25 = (Map.Entry)var36_24.next();
                    var38_26 = (uo_)var37_25.getKey();
                    var39_27 = var16_8 - (Long)var37_25.getValue();
                    var41_28 = 1.0f;
                    if (var39_27 < (long)uq_.c(new Object[0])) {
                        var41_28 = (float)var39_27 / (float)uq_.c(new Object[0]);
                    } else if (var39_27 >= (long)(uq_.b(new Object[0]) + uq_.c(new Object[0]))) {
                        var41_28 = 1.0f - (float)(var39_27 - (long)uq_.b(new Object[0]) - (long)uq_.c(new Object[0])) / (float)uq_.c(new Object[0]);
                    }
                    var42_29 = var39_27 < (long)uq_.c(new Object[0]) ? 1.0f : (var39_27 < (long)(uq_.c(new Object[0]) + uq_.b(new Object[0])) ? 1.0f - (float)(var39_27 - (long)uq_.c(new Object[0])) / (float)uq_.b(new Object[0]) : 0.0f);
                    if (var42_29 < 0.0f) {
                        var42_29 = 0.0f;
                    } else {
                        try {
                            v24 = var42_29;
                        }
                        catch (MatchException v25) {
                            throw v25;
                        }
                        catch (MatchException v26) {
                            throw v26;
                        }
                        if (v24 > 1.0f) {
                            var42_29 = 1.0f;
                        }
                    }
                    var43_30 = var38_26.k(new Object[0]);
                    var45_31 = var23_14 == false ? (var30_21 -= var43_30) : var30_21;
                    var47_32 = (Double)uq_.c.get(var38_26);
                    try {
                        if (var47_32 != null) break block115;
                    }
                    catch (MatchException v27) {
                        throw v27;
                    }
                    catch (MatchException v28) {
                        throw v28;
                    }
                    var47_32 = var45_31;
                }
                try {
                    if (var32_22 > 0.0) {
                    }
                    // pseudo: GOTO lbl_1000
                }
                catch (MatchException v29) {
                    throw v29;
                }
                catch (MatchException v30) {
                    throw v30;
                }
                if (var18_10 > 0L) {
                    var48_33 = var32_22 * 1000.0;
                    var50_34 = Math.min(1.0, (double)var18_10 / var48_33);
                    var47_32 = var47_32 + (var45_31 - var47_32) * var50_34;
                } else lbl_1000:
                // 2 sources

                {
                    var47_32 = var45_31;
                }
                uq_.c.put(var38_26, var47_32);
                v31 = new Object[4];
                v31[3] = (double)var47_32;
                v31[2] = var7_4;
                v31[1] = Float.valueOf(var42_29);
                v31[0] = Float.valueOf(var41_28);
                var38_26.p(v31);
                if (var23_14) {
                    var30_21 += var43_30 + var34_23;
                    continue;
                }
                var30_21 -= var34_23;
            }
            if (var21_12) {
                block116: {
                    try {
                        v32 = uq_.b.isEmpty();
                    }
                    catch (MatchException v33) {
                        throw v33;
                    }
                    catch (MatchException v34) {
                        throw v34;
                    }
                    if (v32) break block116;
                    var36_24 = lb_.x.W.a((Object[])new Object[0]).b instanceof qs_ != false ? qM.l : qM.k;
                    v36 = new Object[1];
                    v36[0] = var13_7;
                    var36_24.h(v36);
                    break block118;
                }
                v37 = new Object[2];
                v37[1] = uq_.l.gameRenderer.mainRenderTarget();
                v37[0] = var11_6;
                uq_.d.x(v37);
            }
        }
        if (var22_13 == false) return;
        if (!uq_.b.isEmpty()) {
            v38 = new Object[1];
            v38[0] = var9_5;
            uq_.e(v38);
            return;
        }
        v39 = new Object[2];
        v39[1] = uq_.l.gameRenderer.mainRenderTarget();
        v39[0] = var11_6;
        uq_.e.x(v39);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void e(Object[] objectArray) {
        GpuBufferSlice gpuBufferSlice;
        GpuBufferSlice gpuBufferSlice2;
        GpuTextureView gpuTextureView;
        long l;
        long l10;
        long l11;
        block23: {
            di_ di_2;
            CallSite callSite;
            long l12;
            long l13;
            long l14;
            long l15;
            block25: {
                qC qC2;
                int n;
                long l16;
                block24: {
                    block21: {
                        long l17 = (Long)objectArray[0];
                        long l18 = l17 = k ^ l17;
                        l16 = l18 ^ 0x72C0E88BD6DBL;
                        l11 = l18 ^ 0x3FFED95FE6DAL;
                        l15 = l18 ^ 0x506FE9C6DED3L;
                        l14 = l18 ^ 0x6F267CB4825FL;
                        l13 = l18 ^ 0x2DAAC8A9584AL;
                        l12 = l18 ^ 0x366993392E9CL;
                        l10 = l18 ^ 0x48750D68140EL;
                        l = l18 ^ 0x57FB5D4FE744L;
                        long l19 = l18 ^ 0x13CB3803A6E4L;
                        n = lb_.x.R.a(new Object[0]);
                        callSite = StringDecryptor.a("r", (long)-719760717517907470L, (long)l17);
                        if (n <= 0) {
                            return;
                        }
                        di_2 = (di_)lb_.x.S.a();
                        qC2 = f;
                        if (callSite != null) break block24;
                        try {
                            if (qC2 != null) break block21;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        f = new qC(n, 1.0f, l19, false);
                        break block25;
                    }
                    qC2 = f;
                }
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = l16;
                objectArray2[2] = false;
                objectArray2[1] = Float.valueOf(1.0f);
                objectArray2[0] = n;
                qC2.a(objectArray2);
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l13;
            GpuTextureView gpuTextureView2 = f.a(objectArray3);
            RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Bar Bloom Clear", gpuTextureView2, Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = l14;
            objectArray4[1] = null;
            objectArray4[0] = gpuTextureView2;
            e.y(objectArray4);
            if (callSite == null) {
                block22: {
                    try {
                        if (di_2 != di_.Keep) break block22;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l12;
                    uq_.f(objectArray5);
                    RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Bar Bloom Mask Clear", g, Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
                    Object[] objectArray6 = new Object[3];
                    objectArray6[2] = l14;
                    objectArray6[1] = null;
                    objectArray6[0] = g;
                    e.y(objectArray6);
                }
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l15;
                f.d(objectArray7);
            }
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l13;
            gpuTextureView = f.a(objectArray8);
            float f = lb_.x.T.a(new Object[0]).floatValue();
            gpuBufferSlice2 = qE.d.writeUniform(new vZ(uq_.l.getWindow().getWidth(), uq_.l.getWindow().getHeight()));
            gpuBufferSlice = qC.k.writeUniform(new vX(f));
            if (callSite == null) {
                try {
                    if (di_2 != di_.Keep) break block23;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray9 = new Object[4];
                objectArray9[3] = l10;
                objectArray9[2] = qD.a;
                objectArray9[1] = qg_.L;
                objectArray9[0] = uq_.l.gameRenderer.mainRenderTarget();
                Object[] objectArray10 = new Object[4];
                objectArray10[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
                objectArray10[2] = l;
                objectArray10[1] = gpuTextureView;
                objectArray10[0] = "u_Texture";
                Object[] objectArray11 = new Object[4];
                objectArray11[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
                objectArray11[2] = l;
                objectArray11[1] = g;
                objectArray11[0] = "u_Mask";
                Object[] objectArray12 = new Object[2];
                objectArray12[1] = gpuBufferSlice2;
                objectArray12[0] = "SizeUBO";
                Object[] objectArray13 = new Object[2];
                objectArray13[1] = gpuBufferSlice;
                objectArray13[0] = "BloomUBO";
                Object[] objectArray14 = new Object[1];
                objectArray14[0] = l11;
                qi_.d(objectArray9).f(objectArray10).f(objectArray11).e(objectArray12).e(objectArray13).a(objectArray14);
            }
            if (callSite == null) return;
        }
        Object[] objectArray15 = new Object[4];
        objectArray15[3] = l10;
        objectArray15[2] = qD.a;
        objectArray15[1] = qg_.K;
        objectArray15[0] = uq_.l.gameRenderer.mainRenderTarget();
        Object[] objectArray16 = new Object[4];
        objectArray16[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        objectArray16[2] = l;
        objectArray16[1] = gpuTextureView;
        objectArray16[0] = "u_Texture";
        Object[] objectArray17 = new Object[2];
        objectArray17[1] = gpuBufferSlice2;
        objectArray17[0] = "SizeUBO";
        Object[] objectArray18 = new Object[2];
        objectArray18[1] = gpuBufferSlice;
        objectArray18[0] = "BloomUBO";
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l11;
        qi_.d(objectArray15).f(objectArray16).e(objectArray17).e(objectArray18).a(objectArray19);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void f(Object[] objectArray) {
        block25: {
            long l = (Long)objectArray[0];
            l = k ^ l;
            int n = uq_.l.getWindow().getWidth();
            int n10 = uq_.l.getWindow().getHeight();
            CallSite callSite = StringDecryptor.a("r", (long)-2416770687958077051L, (long)l);
            GpuTextureView gpuTextureView = g;
            if (callSite == null) {
                block24: {
                    try {
                        if (gpuTextureView == null) break block24;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    GpuTextureView gpuTextureView2 = g;
                    if (gpuTextureView2.getWidth(0) != n) break block24;
                    GpuTextureView gpuTextureView3 = g;
                    if (gpuTextureView3.getHeight(0) == n10) break block25;
                }
                gpuTextureView = g;
            }
            if (callSite == null) {
                block26: {
                    try {
                        if (gpuTextureView == null) break block26;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    g.close();
                }
                gpuTextureView = RenderSystem.getDevice().createTextureView(RenderSystem.getDevice().createTexture("Boze Bar Bloom Mask", 15, GpuFormat.RGBA8_UNORM, n, n10, 1, 1));
            }
            g = gpuTextureView;
        }
    }

    public static void g(Object[] objectArray) {
        block7: {
            GpuTextureView gpuTextureView;
            block6: {
                CallSite callSite;
                block5: {
                    qC qC2;
                    long l;
                    int n;
                    int n10;
                    block4: {
                        long l10 = (Long)objectArray[0];
                        n10 = (Integer)objectArray[1];
                        n = (Integer)objectArray[2];
                        l = (l10 = k ^ l10) ^ 0x596EFA7004ACL;
                        callSite = StringDecryptor.a("r", (long)8177689682099773068L, (long)l10);
                        qC2 = f;
                        if (callSite != null) break block4;
                        if (qC2 == null) break block5;
                        qC2 = f;
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l;
                    objectArray2[1] = n;
                    objectArray2[0] = n10;
                    qC2.i(objectArray2);
                }
                gpuTextureView = g;
                if (callSite != null) break block6;
                if (gpuTextureView == null) break block7;
                gpuTextureView = g;
            }
            gpuTextureView.close();
            g = null;
        }
    }

    // removed duplicate method

    // removed duplicate method
    // removed duplicate method

    static {
        k = 58018138359531L;
        long l = k ^ 0x74F97A8F6852L;
        o = new HashMap(13);
        uq_.b(null);
        a = new LinkedList();
        b = new LinkedHashMap();
        c = new HashMap();
        f = null;
        g = null;
        h = false;
        i = 0L;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n10 = byArray.length;
        char[] cArray = new char[n10];
        for (int i = 0; i < n10; ++i) {
            char c;
            int n11 = 0xFF & byArray[i];
            if (n11 < 192) {
                cArray[n++] = (char)n11;
                continue;
            }
            if (n11 < 224) {
                c = (char)((char)(n11 & 0x1F) << 6);
                n11 = byArray[++i];
                c = (char)(c | (char)(n11 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n10 - 2) continue;
            c = (char)((char)(n11 & 0xF) << 12);
            n11 = byArray[++i];
            c = (char)(c | (char)(n11 & 0x3F) << 6);
            n11 = byArray[++i];
            c = (char)(c | (char)(n11 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

