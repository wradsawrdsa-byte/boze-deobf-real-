/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dR;
import dev.boze.client.di_;
import dev.boze.client.dv_;
import dev.boze.client.lb_;
import dev.boze.client.q6;
import dev.boze.client.qc_;
import dev.boze.client.qj_;
import dev.boze.client.qx_;
import dev.boze.client.s__;
import dev.boze.client.uo_;
import dev.boze.client.up_;
import dev.boze.client.uq_;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class un_
implements uo_ {
    private final String a;
    private final String b;
    private final dv_ c;
    private final dR d;
    private double e;
    private static final long g;

    public un_(String string, String string2, dv_ dv_2, dR dR2) {
        this.a = string;
        this.b = string2;
        this.c = dv_2;
        this.d = dR2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void p(Object[] var1_1) {
        Object v0 = null;
        Object[] v1 = new Object[0];
        String v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object[] v17 = new Object[0];
        Object[] v18 = new Object[0];
        Object[] v19 = new Object[0];
        Object[] v2 = new Object[0];
        Object[] v20 = new Object[0];
        Object[] v21 = new Object[0];
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object[] v3 = new Object[0];
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object[] v35 = new Object[0];
        Object[] v36 = new Object[0];
        Object v37 = null;
        Object v38 = null;
        boolean v39 = false;
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        boolean v43 = false;
        Object v44 = null;
        Object v45 = null;
        Object[] v46 = new Object[0];
        Object[] v47 = new Object[0];
        Object[] v48 = new Object[0];
        Object[] v49 = new Object[0];
        Object v5 = null;
        Object[] v50 = new Object[0];
        Object[] v51 = new Object[0];
        Object[] v52 = new Object[0];
        Object v53 = null;
        Object v54 = null;
        Object v55 = null;
        Object v56 = null;
        Object v57 = null;
        Object[] v58 = new Object[0];
        Object[] v59 = new Object[0];
        Object v6 = null;
        Object[] v60 = new Object[0];
        Object[] v61 = new Object[0];
        Object v7 = null;
        Object v8 = null;
        long var10_7 = 0L;
        long var12_8 = 0L;
        long var14_9 = 0L;
        long var16_10 = 0L;
        long var18_11 = 0L;
        long var20_12 = 0L;
        long var22_13 = 0L;
        long var24_14 = 0L;
        long var26_15 = 0L;
        long var28_16 = 0L;
        long var2_4 = 0L;
        long var30_17 = 0L;
        long var32_18 = 0L;
        long var34_19 = 0L;
        long var36_20 = 0L;
        long var38_21 = 0L;
        Object var40_39 = null;
        Object var41_40 = null;
        Object var42_41 = null;
        Object var44_23 = null;
        Object var45_22 = null;
        Object var47_24 = null;
        Object var48_25 = null;
        Object var49_26 = null;
        double var4_5 = 0.0;
        Object var50_27 = null;
        Object var52_28 = null;
        Object var54_29 = null;
        Object var56_30 = null;
        Object var57_31 = null;
        Object var59_32 = null;
        Object var61_33 = null;
        Object var63_34 = null;
        Object var65_35 = null;
        Object var67_36 = null;
        Object var68_37 = null;
        Object var69_38 = null;
        Object var6_3 = null;
        Object var7_2 = null;
        long var8_6 = 0L;
        block91: {
            block90: {
                block79: {
                    block87: {
                        block88: {
                            block78: {
                                block89: {
                                    block77: {
                                        block76: {
                                            block86: {
                                                block74: {
                                                    block85: {
                                                        block84: {
                                                            block83: {
                                                                block72: {
                                                                    block82: {
                                                                        block80: {
                                                                            block70: {
                                                                                block81: {
                                                                                    block71: {
                                                                                        var7_2 = ((Float)var1_1[0]).floatValue();
                                                                                        var6_3 = ((Float)var1_1[1]).floatValue();
                                                                                        var2_4 = (Long)var1_1[2];
                                                                                        var4_5 = (Double)var1_1[3];
                                                                                        v0 = var2_4;
                                                                                        var8_6 = v0 ^ 942234769739L;
                                                                                        var10_7 = v0 ^ 78993658486528L;
                                                                                        var12_8 = v0 ^ 87768667741992L;
                                                                                        var14_9 = v0 ^ 66300605701999L;
                                                                                        var16_10 = v0 ^ 114725411825209L;
                                                                                        var18_11 = v0 ^ 87120147121463L;
                                                                                        var20_12 = v0 ^ 51264127225144L;
                                                                                        var22_13 = v0 ^ 62239591837477L;
                                                                                        var24_14 = v0 ^ 68299329773350L;
                                                                                        var26_15 = v0 ^ 98323980408798L;
                                                                                        var28_16 = v0 ^ 19844326781902L;
                                                                                        var30_17 = v0 ^ 129826454538563L;
                                                                                        var32_18 = v0 ^ 56818589123520L;
                                                                                        var34_19 = v0 ^ 6116293211710L;
                                                                                        var36_20 = v0 ^ 89511020208652L;
                                                                                        var38_21 = v0 ^ 57986038510086L;
                                                                                        v1 = new Object[1];
                                                                                        v1[0] = var30_17;
                                                                                        v2 = new Object[2];
                                                                                        v2[1] = var12_8;
                                                                                        v2[0] = (double)lb_.x.H.a(new Object[0]).floatValue();
                                                                                        q6.a(v1).k(v2);
                                                                                        v3 = new Object[2];
                                                                                        v3[1] = var14_9;
                                                                                        v3[0] = (double)lb_.x.H.a(new Object[0]).floatValue();
                                                                                        qc_.b(v3);
                                                                                        var45_22 = (float)lb_.x.E.a(new Object[0]).intValue() * lb_.x.H.a(new Object[0]).floatValue();
                                                                                        var44_23 = StringDecryptor.a("r", (long)-3938172275759274328L, (long)var2_4);
                                                                                        v4 = this;
                                                                                        if (var44_23 != null) break block80;
                                                                                        try {
                                                                                            if (v4.a == null) break block70;
                                                                                        }
                                                                                        catch (MatchException v5) {
                                                                                            throw v5;
                                                                                        }
                                                                                        catch (MatchException v6) {
                                                                                            throw v6;
                                                                                        }
                                                                                        v7 = this.a;
                                                                                        v8 = this.b;
                                                                                        if (!v8.startsWith(" ")) break block71;
                                                                                        v11 = "";
                                                                                        break block81;
                                                                                    }
                                                                                    v11 = " - ";
                                                                                }
                                                                                v12 = v7 + v11 + this.b;
                                                                                break block82;
                                                                            }
                                                                            v4 = this;
                                                                        }
                                                                        v12 = v4.b;
                                                                    }
                                                                    var47_24 = v12;
                                                                    var48_25 = lb_.x.D.a();
                                                                    v13 = var49_26 = lb_.x.N.a().booleanValue();
                                                                    if (var44_23 == null) {
                                                                        try {
                                                                            if (v13 == 0) break block72;
                                                                        }
                                                                        catch (MatchException v14) {
                                                                            throw v14;
                                                                        }
                                                                        catch (MatchException v15) {
                                                                            throw v15;
                                                                        }
                                                                        v13 = lb_.x.P.a(new Object[0]);
                                                                    }
                                                                    v16 = (float)v13 * lb_.x.H.a(new Object[0]).floatValue();
                                                                    break block83;
                                                                }
                                                                v16 = 0.0;
                                                            }
                                                            var50_27 = v16;
                                                            var52_28 = var49_26 != 0 ? var45_22 * (double)lb_.x.Q.a(new Object[0]).floatValue() : 0.0;
                                                            v17 = new Object[1];
                                                            v17[0] = var30_17;
                                                            v18 = new Object[3];
                                                            v18[2] = var48_25;
                                                            v18[1] = var47_24;
                                                            v18[0] = var38_21;
                                                            v19 = new Object[1];
                                                            v19[0] = var36_20;
                                                            var54_29 = q6.a(v17).e(v18) + this.c.a(v19) + var45_22 * 3.0;
                                                            v20 = new Object[1];
                                                            v20[0] = var30_17;
                                                            v21 = new Object[2];
                                                            v21[1] = var18_11;
                                                            v21[0] = var48_25;
                                                            v22 = q6.a(v20).g(v21);
                                                            v23 = var45_22 * 2.0;
                                                            if (var44_23 == null) {
                                                                block73: {
                                                                    try {
                                                                        v22 = v22 + v23;
                                                                        if (var49_26 == 0) break block73;
                                                                    }
                                                                    catch (MatchException v24) {
                                                                        throw v24;
                                                                    }
                                                                    catch (MatchException v25) {
                                                                        throw v25;
                                                                    }
                                                                    v23 = var52_28 + var50_27;
                                                                    break block84;
                                                                }
                                                                v23 = 0.0;
                                                            }
                                                        }
                                                        this.e = v22 + v23;
                                                        v26 = lb_.x.z.a();
                                                        v27 = s__.TopRight;
                                                        if (var44_23 != null) break block85;
                                                        try {
                                                            if (v26 != v27) {
                                                            }
                                                            // pseudo: GOTO lbl_1000
                                                        }
                                                        catch (MatchException v28) {
                                                            throw v28;
                                                        }
                                                        catch (MatchException v29) {
                                                            throw v29;
                                                        }
                                                        v26 = lb_.x.z.a();
                                                        v27 = s__.BottomRight;
                                                    }
                                                    if (v26 == v27) lbl_1000:
                                                    // 2 sources

                                                    {
                                                        v30 = 1;
                                                    } else {
                                                        v30 = 0;
                                                    }
                                                    v31 = var56_30 = v30;
                                                    if (var44_23 == null) {
                                                        try {
                                                            if (v31 == 0) break block74;
                                                        }
                                                        catch (MatchException v32) {
                                                            throw v32;
                                                        }
                                                        catch (MatchException v33) {
                                                            throw v33;
                                                        }
                                                        v31 = un_.l.getWindow().getGuiScaledWidth();
                                                    }
                                                    v34 = (double)v31 - (var54_29 + 10.0) * (double)var7_2;
                                                    break block86;
                                                }
                                                v34 = -var54_29 + (var54_29 + 10.0) * (double)var7_2;
                                            }
                                            var57_31 = v34;
                                            qj_.c(new Object[0]);
                                            v35 = new Object[5];
                                            v35[4] = this.e;
                                            v35[3] = var20_12;
                                            v35[2] = var54_29;
                                            v35[1] = var4_5;
                                            v35[0] = var57_31;
                                            up_.a(v35);
                                            if (var44_23 != null) break block87;
                                            if (var49_26 == 0) break block88;
                                            var59_32 = var57_31 + var45_22;
                                            var61_33 = var4_5 + this.e - var45_22 - var50_27;
                                            var63_34 = var54_29 - var45_22 * 2.0;
                                            var65_35 = var63_34 * (double)var6_3;
                                            if (!(var65_35 > 0.0)) break block88;
                                            var67_36 = lb_.x.O.a(new Object[0]);
                                            v36 = new Object[1];
                                            v36[0] = var22_13;
                                            if (uq_.a(v36)) {
                                                try {
                                                    if (uq_.e == null) { /* pseudo: break block75 */ }
                                                }
                                                catch (MatchException v37) {
                                                    throw v37;
                                                }
                                                catch (MatchException v38) {
                                                    throw v38;
                                                }
                                                v39 = true;
                                            } else {
                                                v39 = false;
                                            }
                                            var68_37 = v39;
                                            try {
                                                if (!var68_37) break block76;
                                            }
                                            catch (MatchException v40) {
                                                throw v40;
                                            }
                                            catch (MatchException v41) {
                                                throw v41;
                                            }
                                            if (lb_.x.S.a() == di_.Off) break block77;
                                        }
                                        v43 = true;
                                        break block89;
                                    }
                                    v43 = false;
                                }
                                var69_38 = v43;
                                try {
                                    if (!var69_38) break block78;
                                }
                                catch (MatchException v44) {
                                    throw v44;
                                }
                                catch (MatchException v45) {
                                    throw v45;
                                }
                                v46 = new Object[6];
                                v46[5] = var67_36;
                                v46[4] = var50_27;
                                v46[3] = var65_35;
                                v46[2] = var61_33;
                                v46[1] = var26_15;
                                v46[0] = var59_32;
                                qj_.g(v46);
                            }
                            if (var68_37) {
                                v47 = new Object[1];
                                v47[0] = var28_16;
                                v48 = new Object[7];
                                v48[6] = var34_19;
                                v48[5] = Float.valueOf(var67_36.c);
                                v48[4] = var67_36.b.a(v47);
                                v48[3] = var50_27;
                                v48[2] = var65_35;
                                v48[1] = var61_33;
                                v48[0] = var59_32;
                                uq_.e.r(v48);
                            }
                        }
                        v49 = new Object[1];
                        v49[0] = var24_14;
                        qj_.d(v49);
                        v50 = new Object[1];
                        v50[0] = var30_17;
                        v51 = new Object[1];
                        v51[0] = var36_20;
                        v52 = new Object[6];
                        v52[5] = var48_25;
                        v52[4] = lb_.x.C.a(new Object[0]);
                        v52[3] = var4_5 + var45_22;
                        v52[2] = var57_31 + var45_22 + this.c.a(v51) + var45_22;
                        v52[1] = var47_24;
                        v52[0] = var32_18;
                        q6.a(v50).i(v52);
                    }
                    v53 = this.d;
                    v54 = dR.Normal;
                    if (var44_23 != null) break block90;
                    try {
                        if (v53 != v54) break block79;
                    }
                    catch (MatchException v55) {
                        throw v55;
                    }
                    catch (MatchException v56) {
                        throw v56;
                    }
                    v57 = lb_.x.C.a(new Object[0]);
                    break block91;
                }
                v53 = this.d;
                v54 = dR.Yellow;
            }
            v57 = v53 == v54 ? qx_.e : qx_.f;
        }
        var40_39 = var48_25;
        var41_40 = v57;
        var42_41 = var4_5 + var45_22;
        v58 = new Object[5];
        v58[4] = var40_39;
        v58[3] = var41_40;
        v58[2] = var42_41;
        v58[1] = var8_6;
        v58[0] = var57_31 + var45_22;
        this.c.b(v58);
        v59 = new Object[1];
        v59[0] = var30_17;
        v60 = new Object[1];
        v60[0] = var10_7;
        q6.a(v59).n(v60);
        v61 = new Object[1];
        v61[0] = var16_10;
        qc_.d(v61);
        if (StringDecryptor.a("r", (long)-3829812121124390803L, (long)var2_4) != false) return;
        StringDecryptor.a("r", (Object)new Module[1], (long)-3779911153697703686L, (long)var2_4);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void q(Object[] objectArray) {
        long l = (Long)objectArray[0];
        boolean bl = (Boolean)objectArray[1];
        long l10 = l;
        long l11 = l10 ^ 0x53A9988D5781L;
        long l12 = l10 ^ 0x3D0B6120D9DBL;
        CallSite callSite = StringDecryptor.a("r", (long)4297814278772446292L, (long)l);
        int n = bl;
        if (callSite == null) {
            block7: {
                try {
                    if (n == false) break block7;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = new Object[0];
                objectArray2[2] = this.b;
                objectArray2[1] = this.a;
                objectArray2[0] = l12;
                ChatUtility.d(objectArray2);
                return;
            }
            n = (int)g;
        }
        Object[] objectArray3 = new Object[]{};
        String string = this.b;
        String string2 = this.a;
        int n10 = n;
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = objectArray3;
        objectArray4[3] = string;
        objectArray4[2] = string2;
        objectArray4[1] = n10;
        objectArray4[0] = l11;
        ChatUtility.e(objectArray4);
    }

    @Override
    public double k(Object[] objectArray) {
        return this.e;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = 0x6E5DF6016928L ^ 0x6DF9B2AEBE5AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -8384409850213558210L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                g = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

