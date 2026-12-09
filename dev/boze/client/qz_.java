/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.boze.client.Module;
import dev.boze.client.dx_;
import dev.boze.client.p8;
import dev.boze.client.qk_;
import dev.boze.client.qq_;
import dev.boze.client.qs_;
import dev.boze.client.qy_;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class qz_
implements VertexConsumer {
    public static final qz_ a;
    private final float[] b = new float[4];
    private final float[] c = new float[4];
    private final float[] d = new float[4];
    private int e = 0;
    private static qk_ f;
    private static double g;
    private static double h;
    private static double i;
    private static qq_ j;
    private static float k;
    private static float l;
    private static dx_ m;
    private static qk_ n;
    private static final long o;
    private static final long p;

    public static void a(Object[] objectArray) {
        qk_ qk_2 = (qk_)objectArray[0];
        double d = (Double)objectArray[1];
        double d9 = (Double)objectArray[2];
        double d10 = (Double)objectArray[3];
        qq_ qq_2 = (qq_)objectArray[4];
        float f = ((Float)objectArray[5]).floatValue();
        float f5 = ((Float)objectArray[6]).floatValue();
        dx_ dx_2 = (dx_)((Object)objectArray[7]);
        qz_.f = qk_2;
        g = d;
        h = d9;
        i = d10;
        j = qq_2;
        k = f;
        l = f5;
        m = dx_2;
    }

    public static void b(Object[] objectArray) {
        qk_ qk_2 = (qk_)objectArray[0];
        n = qk_2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public VertexConsumer addVertex(float var1_1, float var2_2, float var3_3) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object[] v12 = new Object[0];
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        Object[] v15 = new Object[0];
        Object[] v16 = new Object[0];
        Object[] v17 = new Object[0];
        Object[] v18 = new Object[0];
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object[] v21 = new Object[0];
        Object[] v22 = new Object[0];
        Object[] v23 = new Object[0];
        Object[] v24 = new Object[0];
        Object[] v25 = new Object[0];
        Object[] v26 = new Object[0];
        Object[] v27 = new Object[0];
        Object[] v28 = new Object[0];
        Object v29 = null;
        Object v3 = null;
        Object[] v30 = new Object[0];
        Object[] v31 = new Object[0];
        Object[] v32 = new Object[0];
        Object[] v33 = new Object[0];
        Object[] v34 = new Object[0];
        Object[] v35 = new Object[0];
        Object[] v36 = new Object[0];
        Object[] v37 = new Object[0];
        Object[] v38 = new Object[0];
        Object[] v39 = new Object[0];
        Object v4 = null;
        Object[] v40 = new Object[0];
        Object v41 = null;
        Object[] v42 = new Object[0];
        Object[] v43 = new Object[0];
        Object[] v44 = new Object[0];
        Object[] v45 = new Object[0];
        Object[] v46 = new Object[0];
        Object[] v47 = new Object[0];
        Object[] v48 = new Object[0];
        Object[] v49 = new Object[0];
        Object v5 = null;
        Object[] v50 = new Object[0];
        Object[] v51 = new Object[0];
        Object[] v52 = new Object[0];
        Object v53 = null;
        boolean v54 = false;
        Object v55 = null;
        Object v6 = null;
        boolean v7 = false;
        Object[] v8 = new Object[0];
        Object v9 = null;
        long var10_7 = 0L;
        long var12_8 = 0L;
        long var14_9 = 0L;
        long var16_10 = 0L;
        long var18_11 = 0L;
        long var20_12 = 0L;
        long var22_13 = 0L;
        long var24_14 = 0L;
        long var26_15 = 0L;
        Object var28_16 = null;
        Object var29_17 = null;
        Object var30_18 = null;
        Object var31_19 = null;
        Object var31_20 = null;
        Object var32_21 = null;
        Object var33_22 = null;
        Object var34_23 = null;
        long var4_4 = 0L;
        long var6_5 = 0L;
        long var8_6 = 0L;
        block34: {
            block29: {
                block32: {
                    block35: {
                        block33: {
                            block31: {
                                v0 = var4_4 = qz_.o ^ 24942330016897L;
                                var6_5 = v0 ^ 140033907113590L;
                                var8_6 = v0 ^ 71029798677101L;
                                var10_7 = v0 ^ 30446332408131L;
                                var12_8 = v0 ^ 15805781645593L;
                                var14_9 = v0 ^ 58106767582287L;
                                var16_10 = v0 ^ 59441927370122L;
                                var18_11 = v0 ^ 77534904942440L;
                                var20_12 = v0 ^ 19572452289163L;
                                var22_13 = v0 ^ 97690701009170L;
                                var24_14 = v0 ^ 21803856546913L;
                                var26_15 = v0 ^ 59762618292982L;
                                this.b[this.e] = var1_1;
                                this.c[this.e] = var2_2;
                                var28_16 = qy_.c();
                                try {
                                    this.d[this.e] = var3_3;
                                    ++this.e;
                                    v1 = this;
                                }
                                catch (MatchException v2) {
                                    try {
                                        throw new RuntimeException(v2);
                                    }
                                    catch (MatchException v3) {
                                        try {
                                            throw new RuntimeException(v3);
                                        }
                                        catch (MatchException v4) {
                                            throw new RuntimeException(v4);
                                        }
                                    }
                                }
                                {
                                    if (v1.e != 4) break block29;
                                    v5 = qz_.j instanceof qs_;
                                }
                                if (v5) {
                                    try {
                                        if (p8.a) { /* pseudo: break block30 */ }
                                    }
                                    catch (MatchException v6) {
                                        throw new RuntimeException(v6);
                                    }
                                    v7 = true;
                                } else {
                                    v7 = false;
                                }
                                var29_17 = v7;
                                try {
                                    v8 = new Object[1];
                                    v8[0] = var14_9;
                                    v9 = qz_.m.b(v8);
                                }
                                catch (MatchException v10) {
                                    try {
                                        throw new RuntimeException(v10);
                                    }
                                    catch (MatchException v11) {
                                        throw new RuntimeException(v11);
                                    }
                                }
                                {
                                    if (!v9) break block31;
                                }
                                if (var29_17) {
                                    v12 = new Object[1];
                                    v12[0] = var16_10;
                                    qz_.f.b(v12);
                                    var30_18 = qz_.f.c;
                                } else {
                                    v13 = new Object[1];
                                    v13[0] = var10_7;
                                    qz_.f.a(v13);
                                    var30_18 = qz_.f.a;
                                }
                                v14 = new Object[3];
                                v14[2] = var24_14;
                                v14[1] = (int)qz_.p;
                                v14[0] = 4;
                                var30_18.i(v14);
                                v15 = new Object[4];
                                v15[3] = qz_.i + (double)this.d[0];
                                v15[2] = qz_.h + (double)this.c[0];
                                v15[1] = qz_.g + (double)this.b[0];
                                v15[0] = var6_5;
                                v16 = new Object[1];
                                v16[0] = var18_11;
                                v17 = new Object[3];
                                v17[2] = var22_13;
                                v17[1] = Float.valueOf(qz_.k);
                                v17[0] = qz_.j.a(v16);
                                var31_19 = var30_18.a(v15).e(v17).a(new Object[0]);
                                v18 = new Object[4];
                                v18[3] = qz_.i + (double)this.d[1];
                                v18[2] = qz_.h + (double)this.c[1];
                                v18[1] = qz_.g + (double)this.b[1];
                                v18[0] = var6_5;
                                v19 = new Object[1];
                                v19[0] = var18_11;
                                v20 = new Object[3];
                                v20[2] = var22_13;
                                v20[1] = Float.valueOf(qz_.k);
                                v20[0] = qz_.j.a(v19);
                                var32_21 = var30_18.a(v18).e(v20).a(new Object[0]);
                                v21 = new Object[4];
                                v21[3] = qz_.i + (double)this.d[2];
                                v21[2] = qz_.h + (double)this.c[2];
                                v21[1] = qz_.g + (double)this.b[2];
                                v21[0] = var6_5;
                                v22 = new Object[1];
                                v22[0] = var18_11;
                                v23 = new Object[3];
                                v23[2] = var22_13;
                                v23[1] = Float.valueOf(qz_.k);
                                v23[0] = qz_.j.a(v22);
                                var33_22 = var30_18.a(v21).e(v23).a(new Object[0]);
                                v24 = new Object[4];
                                v24[3] = qz_.i + (double)this.d[3];
                                v24[2] = qz_.h + (double)this.c[3];
                                v24[1] = qz_.g + (double)this.b[3];
                                v24[0] = var6_5;
                                v25 = new Object[1];
                                v25[0] = var18_11;
                                v26 = new Object[3];
                                v26[2] = var22_13;
                                v26[1] = Float.valueOf(qz_.k);
                                v26[0] = qz_.j.a(v25);
                                var34_23 = var30_18.a(v24).e(v26).a(new Object[0]);
                                v27 = new Object[5];
                                v27[4] = var34_23;
                                v27[3] = var33_22;
                                v27[2] = var32_21;
                                v27[1] = var8_6;
                                v27[0] = var31_19;
                                var30_18.b(v27);
                            }
                            v28 = new Object[1];
                            v28[0] = var26_15;
                            try {
                                if (!qz_.m.a(v28)) break block32;
                            }
                            catch (MatchException v29) {
                                throw new RuntimeException(v29);
                            }
                            if (var29_17) {
                                v30 = new Object[1];
                                v30[0] = var16_10;
                                qz_.f.b(v30);
                                var30_18 = qz_.f.d;
                            } else {
                                v31 = new Object[1];
                                v31[0] = var10_7;
                                qz_.f.a(v31);
                                var30_18 = qz_.f.b;
                            }
                            try {
                                v32 = new Object[1];
                                v32[0] = var12_8;
                                var30_18.h(v32);
                                v33 = new Object[1];
                                v33[0] = var18_11;
                                v34 = new Object[10];
                                v34[9] = var20_12;
                                v34[8] = Float.valueOf(qz_.l);
                                v34[7] = qz_.j.a(v33);
                                v34[6] = qz_.i + (double)this.d[1];
                                v34[5] = qz_.h + (double)this.c[1];
                                v34[4] = qz_.g + (double)this.b[1];
                                v34[3] = qz_.i + (double)this.d[0];
                                v34[2] = qz_.h + (double)this.c[0];
                                v34[1] = qz_.g + (double)this.b[0];
                                v34[0] = var30_18;
                                qz_.f.u(v34);
                                v35 = new Object[1];
                                v35[0] = var18_11;
                                v36 = new Object[10];
                                v36[9] = var20_12;
                                v36[8] = Float.valueOf(qz_.l);
                                v36[7] = qz_.j.a(v35);
                                v36[6] = qz_.i + (double)this.d[2];
                                v36[5] = qz_.h + (double)this.c[2];
                                v36[4] = qz_.g + (double)this.b[2];
                                v36[3] = qz_.i + (double)this.d[1];
                                v36[2] = qz_.h + (double)this.c[1];
                                v36[1] = qz_.g + (double)this.b[1];
                                v36[0] = var30_18;
                                qz_.f.u(v36);
                                v37 = new Object[1];
                                v37[0] = var18_11;
                                v38 = new Object[10];
                                v38[9] = var20_12;
                                v38[8] = Float.valueOf(qz_.l);
                                v38[7] = qz_.j.a(v37);
                                v38[6] = qz_.i + (double)this.d[3];
                                v38[5] = qz_.h + (double)this.c[3];
                                v38[4] = qz_.g + (double)this.b[3];
                                v38[3] = qz_.i + (double)this.d[2];
                                v38[2] = qz_.h + (double)this.c[2];
                                v38[1] = qz_.g + (double)this.b[2];
                                v38[0] = var30_18;
                                qz_.f.u(v38);
                                v39 = new Object[1];
                                v39[0] = var18_11;
                                v40 = new Object[10];
                                v40[9] = var20_12;
                                v40[8] = Float.valueOf(qz_.l);
                                v40[7] = qz_.j.a(v39);
                                v40[6] = qz_.i + (double)this.d[0];
                                v40[5] = qz_.h + (double)this.c[0];
                                v40[4] = qz_.g + (double)this.b[0];
                                v40[3] = qz_.i + (double)this.d[3];
                                v40[2] = qz_.h + (double)this.c[3];
                                v40[1] = qz_.g + (double)this.b[3];
                                v40[0] = var30_18;
                                qz_.f.u(v40);
                                if (qz_.n == null) break block32;
                                if (!var29_17) break block33;
                            }
                            catch (MatchException v41) {
                                throw new RuntimeException(v41);
                            }
                            v42 = new Object[1];
                            v42[0] = var16_10;
                            qz_.n.b(v42);
                            var31_20 = qz_.n.d;
                            break block35;
                        }
                        v43 = new Object[1];
                        v43[0] = var10_7;
                        qz_.n.a(v43);
                        var31_20 = qz_.n.b;
                    }
                    v44 = new Object[1];
                    v44[0] = var12_8;
                    var31_20.h(v44);
                    v45 = new Object[1];
                    v45[0] = var18_11;
                    v46 = new Object[10];
                    v46[9] = var20_12;
                    v46[8] = Float.valueOf(qz_.l);
                    v46[7] = qz_.j.a(v45);
                    v46[6] = qz_.i + (double)this.d[1];
                    v46[5] = qz_.h + (double)this.c[1];
                    v46[4] = qz_.g + (double)this.b[1];
                    v46[3] = qz_.i + (double)this.d[0];
                    v46[2] = qz_.h + (double)this.c[0];
                    v46[1] = qz_.g + (double)this.b[0];
                    v46[0] = var31_20;
                    qz_.n.u(v46);
                    v47 = new Object[1];
                    v47[0] = var18_11;
                    v48 = new Object[10];
                    v48[9] = var20_12;
                    v48[8] = Float.valueOf(qz_.l);
                    v48[7] = qz_.j.a(v47);
                    v48[6] = qz_.i + (double)this.d[2];
                    v48[5] = qz_.h + (double)this.c[2];
                    v48[4] = qz_.g + (double)this.b[2];
                    v48[3] = qz_.i + (double)this.d[1];
                    v48[2] = qz_.h + (double)this.c[1];
                    v48[1] = qz_.g + (double)this.b[1];
                    v48[0] = var31_20;
                    qz_.n.u(v48);
                    v49 = new Object[1];
                    v49[0] = var18_11;
                    v50 = new Object[10];
                    v50[9] = var20_12;
                    v50[8] = Float.valueOf(qz_.l);
                    v50[7] = qz_.j.a(v49);
                    v50[6] = qz_.i + (double)this.d[3];
                    v50[5] = qz_.h + (double)this.c[3];
                    v50[4] = qz_.g + (double)this.b[3];
                    v50[3] = qz_.i + (double)this.d[2];
                    v50[2] = qz_.h + (double)this.c[2];
                    v50[1] = qz_.g + (double)this.b[2];
                    v50[0] = var31_20;
                    qz_.n.u(v50);
                    v51 = new Object[1];
                    v51[0] = var18_11;
                    v52 = new Object[10];
                    v52[9] = var20_12;
                    v52[8] = Float.valueOf(qz_.l);
                    v52[7] = qz_.j.a(v51);
                    v52[6] = qz_.i + (double)this.d[0];
                    v52[5] = qz_.h + (double)this.c[0];
                    v52[4] = qz_.g + (double)this.b[0];
                    v52[3] = qz_.i + (double)this.d[3];
                    v52[2] = qz_.h + (double)this.c[3];
                    v52[1] = qz_.g + (double)this.b[3];
                    v52[0] = var31_20;
                    qz_.n.u(v52);
                }
                this.e = 0;
            }
            try {
                try {
                    if (!Module.t()) break block34;
                }
                catch (MatchException v53) {
                    throw new RuntimeException(v53);
                }
                v54 = false;
            }
            catch (MatchException v55) {
                throw new RuntimeException(v55);
            }
            qy_.b((boolean)v54);
        }
        return this;
    }

    @Override
    public VertexConsumer setColor(int n, int n10, int n11, int n12) {
        return this;
    }

    @Override
    public VertexConsumer setColor(int n) {
        return this;
    }

    @Override
    public VertexConsumer setUv(float f, float f5) {
        return this;
    }

    @Override
    public VertexConsumer setUv1(int n, int n10) {
        return this;
    }

    @Override
    public VertexConsumer setUv2(int n, int n10) {
        return this;
    }

    @Override
    public VertexConsumer setNormal(float f, float f5, float f10) {
        return this;
    }

    @Override
    public VertexConsumer setLineWidth(float f) {
        return this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        o = 121991329003458L;
        long l = o ^ 0x70A880865BB3L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -6739521752728566375L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                p = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = new qz_();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

