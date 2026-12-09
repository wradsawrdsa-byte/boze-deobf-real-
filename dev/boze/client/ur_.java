/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.StringDecryptor;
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
import java.util.HashMap;
import java.util.Map;
import net.minecraft.network.chat.Style;

public class ur_
implements uo_ {
    private final String a;
    private final boolean b;
    private double c;
    private static final Map f = new HashMap(13);

    public ur_(String string, boolean bl) {
        this.a = string;
        this.b = bl;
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
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object[] v11 = new Object[0];
        Object[] v12 = new Object[0];
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        boolean v19 = false;
        Object[] v2 = new Object[0];
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object[] v23 = new Object[0];
        Object[] v24 = new Object[0];
        Object v25 = null;
        Object v26 = null;
        boolean v27 = false;
        Object v28 = null;
        Object v29 = null;
        Object[] v3 = new Object[0];
        boolean v31 = false;
        Object v32 = null;
        Object v33 = null;
        Object[] v34 = new Object[0];
        Object[] v35 = new Object[0];
        Object[] v36 = new Object[0];
        Object[] v37 = new Object[0];
        Object[] v38 = new Object[0];
        Object[] v39 = new Object[0];
        Object[] v4 = new Object[0];
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object v43 = null;
        Object[] v44 = new Object[0];
        Object[] v45 = new Object[0];
        Object[] v46 = new Object[0];
        Object[] v47 = new Object[0];
        Object[] v48 = new Object[0];
        Object[] v49 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object[] v8 = new Object[0];
        Object[] v9 = new Object[0];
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
        Object var2_3 = null;
        long var30_17 = 0L;
        long var32_18 = 0L;
        long var34_19 = 0L;
        long var36_20 = 0L;
        long var38_21 = 0L;
        long var3_4 = 0L;
        Object var40_22 = null;
        Object var41_23 = null;
        Object var43_24 = null;
        Object var44_25 = null;
        Object var45_26 = null;
        Object var46_27 = null;
        Object var47_28 = null;
        Object var49_29 = null;
        Object var51_30 = null;
        Object var53_31 = null;
        Object var54_32 = null;
        Object var56_33 = null;
        Object var56_34 = null;
        Object var58_35 = null;
        double var5_5 = 0.0;
        Object var60_36 = null;
        Object var62_37 = null;
        Object var64_38 = null;
        Object var65_39 = null;
        Object var66_40 = null;
        Object var7_2 = null;
        long var8_6 = 0L;
        block72: {
            block68: {
                block73: {
                    block67: {
                        block66: {
                            block71: {
                                block64: {
                                    block70: {
                                        block63: {
                                            block69: {
                                                block62: {
                                                    var7_2 = ((Float)var1_1[0]).floatValue();
                                                    var2_3 = ((Float)var1_1[1]).floatValue();
                                                    var3_4 = (Long)var1_1[2];
                                                    var5_5 = (Double)var1_1[3];
                                                    v0 = var3_4;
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
                                                    v1 = StringDecryptor.a("r", (long)-3938172275759274328L, (long)var3_4);
                                                    v2 = new Object[1];
                                                    v2[0] = var30_17;
                                                    v3 = new Object[2];
                                                    v3[1] = var12_8;
                                                    v3[0] = (double)lb_.x.H.a(new Object[0]).floatValue();
                                                    q6.a(v2).k(v3);
                                                    var40_22 = v1;
                                                    v4 = new Object[2];
                                                    v4[1] = var14_9;
                                                    v4[0] = (double)lb_.x.H.a(new Object[0]).floatValue();
                                                    qc_.b(v4);
                                                    var41_23 = (float)lb_.x.E.a(new Object[0]).intValue() * lb_.x.H.a(new Object[0]).floatValue();
                                                    var43_24 = this.a;
                                                    var44_25 = this.b != false ? dv_.TOGGLE_ON : dv_.TOGGLE_OFF;
                                                    var45_26 = lb_.x.D.a();
                                                    var46_27 = lb_.x.N.a();
                                                    try {
                                                        if (!var46_27) break block62;
                                                    }
                                                    catch (MatchException v5) {
                                                        throw v5;
                                                    }
                                                    catch (MatchException v6) {
                                                        throw v6;
                                                    }
                                                    v7 = (float)lb_.x.P.a(new Object[0]).intValue() * lb_.x.H.a(new Object[0]).floatValue();
                                                    break block69;
                                                }
                                                v7 = 0.0;
                                            }
                                            var47_28 = v7;
                                            var49_29 = var46_27 != false ? var41_23 * (double)lb_.x.Q.a(new Object[0]).floatValue() : 0.0;
                                            v8 = new Object[1];
                                            v8[0] = var30_17;
                                            v9 = new Object[3];
                                            v9[2] = var45_26;
                                            v9[1] = var43_24;
                                            v9[0] = var38_21;
                                            v10 = new Object[1];
                                            v10[0] = var36_20;
                                            var51_30 = q6.a(v8).e(v9) + var44_25.a(v10) + var41_23 * 3.0;
                                            v11 = new Object[1];
                                            v11[0] = var30_17;
                                            v12 = new Object[2];
                                            v12[1] = var18_11;
                                            v12[0] = var45_26;
                                            try {
                                                v13 = q6.a(v11).g(v12) + var41_23 * 2.0;
                                                if (!var46_27) break block63;
                                            }
                                            catch (MatchException v14) {
                                                throw v14;
                                            }
                                            catch (MatchException v15) {
                                                throw v15;
                                            }
                                            v16 = var49_29 + var47_28;
                                            break block70;
                                        }
                                        v16 = 0.0;
                                    }
                                    this.c = v13 + v16;
                                    try {
                                        if (lb_.x.z.a() != s__.TopRight) {
                                        }
                                        // pseudo: GOTO lbl_1000
                                    }
                                    catch (MatchException v17) {
                                        throw v17;
                                    }
                                    catch (MatchException v18) {
                                        throw v18;
                                    }
                                    if (lb_.x.z.a() == s__.BottomRight) lbl_1000:
                                    // 2 sources

                                    {
                                        v19 = true;
                                    } else {
                                        v19 = false;
                                    }
                                    var53_31 = v19;
                                    try {
                                        if (!var53_31) break block64;
                                    }
                                    catch (MatchException v20) {
                                        throw v20;
                                    }
                                    catch (MatchException v21) {
                                        throw v21;
                                    }
                                    v22 = (double)ur_.l.getWindow().getGuiScaledWidth() - (var51_30 + 10.0) * (double)var7_2;
                                    break block71;
                                }
                                v22 = -var51_30 + (var51_30 + 10.0) * (double)var7_2;
                            }
                            var54_32 = v22;
                            qj_.c(new Object[0]);
                            v23 = new Object[5];
                            v23[4] = this.c;
                            v23[3] = var20_12;
                            v23[2] = var51_30;
                            v23[1] = var5_5;
                            v23[0] = var54_32;
                            up_.a(v23);
                            if (!var46_27) break block72;
                            var56_33 = var54_32 + var41_23;
                            var58_35 = var5_5 + this.c - var41_23 - var47_28;
                            var60_36 = var51_30 - var41_23 * 2.0;
                            var62_37 = var60_36 * (double)var2_3;
                            if (!(var62_37 > 0.0)) break block72;
                            var64_38 = lb_.x.O.a(new Object[0]);
                            v24 = new Object[1];
                            v24[0] = var22_13;
                            if (uq_.a(v24)) {
                                try {
                                    if (uq_.e == null) { /* pseudo: break block65 */ }
                                }
                                catch (MatchException v25) {
                                    throw v25;
                                }
                                catch (MatchException v26) {
                                    throw v26;
                                }
                                v27 = true;
                            } else {
                                v27 = false;
                            }
                            var65_39 = v27;
                            try {
                                if (!var65_39) break block66;
                            }
                            catch (MatchException v28) {
                                throw v28;
                            }
                            catch (MatchException v29) {
                                throw v29;
                            }
                            if (lb_.x.S.a() == di_.Off) break block67;
                        }
                        v31 = true;
                        break block73;
                    }
                    v31 = false;
                }
                var66_40 = v31;
                try {
                    if (!var66_40) break block68;
                }
                catch (MatchException v32) {
                    throw v32;
                }
                catch (MatchException v33) {
                    throw v33;
                }
                v34 = new Object[6];
                v34[5] = var64_38;
                v34[4] = var47_28;
                v34[3] = var62_37;
                v34[2] = var58_35;
                v34[1] = var26_15;
                v34[0] = var56_33;
                qj_.g(v34);
            }
            if (var65_39) {
                v35 = new Object[1];
                v35[0] = var28_16;
                v36 = new Object[7];
                v36[6] = var34_19;
                v36[5] = Float.valueOf(var64_38.c);
                v36[4] = var64_38.b.a(v35);
                v36[3] = var47_28;
                v36[2] = var62_37;
                v36[1] = var58_35;
                v36[0] = var56_33;
                uq_.e.r(v36);
            }
        }
        v37 = new Object[1];
        v37[0] = var24_14;
        qj_.d(v37);
        v38 = new Object[1];
        v38[0] = var30_17;
        v39 = new Object[6];
        v39[5] = var45_26;
        v39[4] = lb_.x.C.a(new Object[0]);
        v39[3] = var5_5 + var41_23;
        v39[2] = var54_32 + var41_23;
        v39[1] = var43_24;
        v39[0] = var32_18;
        q6.a(v38).i(v39);
        if (this.b) { /* pseudo: GOTO lbl_1000 */ }
        try {
            v40 = lb_.x;
        }
        catch (MatchException v41) {
            throw v41;
        }
        catch (MatchException v42) {
            throw v42;
        }
        if (v40.L.a().booleanValue()) {
            v43 = lb_.x.M.a(new Object[0]);
        } else lbl_1000:
        // 2 sources

        {
            v43 = lb_.x.C.a(new Object[0]);
        }
        var56_34 = v43;
        v44 = new Object[1];
        v44[0] = var30_17;
        v45 = new Object[3];
        v45[2] = var45_26;
        v45[1] = var43_24;
        v45[0] = var38_21;
        v46 = new Object[5];
        v46[4] = var45_26;
        v46[3] = var56_34;
        v46[2] = var5_5 + var41_23;
        v46[1] = var8_6;
        v46[0] = var54_32 + var41_23 + q6.a(v44).e(v45) + var41_23;
        var44_25.b(v46);
        v47 = new Object[1];
        v47[0] = var30_17;
        v48 = new Object[1];
        v48[0] = var10_7;
        q6.a(v47).n(v48);
        v49 = new Object[1];
        v49[0] = var16_10;
        qc_.d(v49);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void q(Object[] objectArray) {
        int n;
        long l;
        long l10;
        long l11;
        long l12;
        block12: {
            block10: {
                String string;
                CallSite callSite;
                String string2;
                int n10;
                block13: {
                    block11: {
                        l12 = (Long)objectArray[0];
                        int n11 = ((Boolean)objectArray[1]).booleanValue();
                        long l13 = l12;
                        l11 = l13 ^ 0x3872BDCA8132L;
                        l10 = l13 ^ 0x46F98AFE45E6L;
                        l = l13 ^ 0x61EFC5E4C6D3L;
                        CallSite callSite2 = StringDecryptor.a("r", (long)4297814278772446292L, (long)l12);
                        n = n11;
                        if (callSite2 != null) break block12;
                        try {
                            if (n == 0) break block10;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        n10 = 0;
                        string2 = this.a;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l11;
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = l;
                        objectArray3[0] = 255;
                        callSite = StringDecryptor.a("\u00fd", (Object)Style.EMPTY, (int)qx_.j.b.a(objectArray2).g(objectArray3), (long)4135007431541241944L, (long)l12);
                        if (!this.b) break block11;
                        string = "(green)enabled";
                        break block13;
                    }
                    string = "(red)disabled";
                }
                String string3 = " has been " + string;
                CallSite callSite3 = callSite;
                String string4 = string2;
                int n12 = n10;
                ChatUtility.a(l10, n12, string4, (Style)((Object)callSite3), string3);
                return;
            }
            n = 7773;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l11;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l;
        objectArray5[0] = 255;
        String string = " has been " + (this.b ? "(green)enabled" : "(red)disabled");
        CallSite callSite = StringDecryptor.a("\u00fd", (Object)Style.EMPTY, (int)qx_.j.b.a(objectArray4).g(objectArray5), (long)4135007431541241944L, (long)l12);
        String string5 = this.a;
        int n13 = n;
        ChatUtility.a(l10, n13, string5, (Style)((Object)callSite), string);
    }

    @Override
    public double k(Object[] objectArray) {
        return this.c;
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

