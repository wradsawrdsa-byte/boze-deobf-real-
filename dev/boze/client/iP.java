/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.dA;
import dev.boze.client.dv_;
import dev.boze.client.hS;
import dev.boze.client.hq_;
import dev.boze.client.hu_;
import dev.boze.client.hv_;
import dev.boze.client.i4;
import dev.boze.client.iK;
import dev.boze.client.iN;
import dev.boze.client.iU;
import dev.boze.client.i__;
import dev.boze.client.iz_;
import dev.boze.client.jg_;
import dev.boze.client.jh_;
import dev.boze.client.jj_;
import dev.boze.client.k5;
import dev.boze.client.qq_;
import dev.boze.client.qr_;
import dev.boze.client.qs_;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import dev.boze.client.rt_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class iP
extends iK {
    private final rt_ r;
    private final hq_ s;
    private final hq_ t;
    private static final long u = 108112311354622L;
    private static final Map x = new HashMap(13);

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public iP(rt_ rt_2, long l) {
        block5: {
            CallSite callSite;
            block4: {
                long l10 = (l = u ^ l) ^ 0x425E2A267B77L;
                int n = (int)(l10 >>> 48);
                long l11 = l10 << 16 >>> 16;
                callSite = StringDecryptor.a("r", (long)8281377484647342746L, (long)l);
                int n10 = rt_2.o ? 1 : 2;
                double d = 0.4;
                double d9 = 0.125;
                i__ i__2 = i__.TextAddClose;
                String string = "Choose " + rt_2.a;
                super((char)n, string, i__2, d9, d, n10, l11);
                this.r = rt_2;
                this.s = new hu_(this, rt_2.o ? "Opacity" : "Fill Opacity", 0.0, 0.0, 0.0, 0.0, rt_2);
                if (callSite != false) break block4;
                if (rt_2.o) break block5;
                this.t = new hv_(this, "Outline Opacity", 0.0, 0.0, 0.0, 0.0, rt_2);
            }
            if (callSite == false) return;
        }
        this.t = null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private List a(Object[] objectArray) {
        HashMap hashMap = k5.x.y;
        synchronized (hashMap) {
            return k5.x.y.entrySet().stream().filter(entry -> {
                long l = u ^ 0x27B878A27ECFL;
                long l10 = l ^ 0x1FA1F0786C15L;
                Object[] objectArray = new Object[2];
                objectArray[1] = l10;
                objectArray[0] = (qq_)entry.getValue();
                return this.r.h(objectArray);
            }).map(Map.Entry::getKey).sorted().collect(Collectors.toList());
        }
    }

    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    // removed duplicate method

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
        Object[] v10 = new Object[0];
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        Object v15 = null;
        Object v16 = null;
        Object[] v17 = new Object[0];
        Object[] v19 = new Object[0];
        Object[] v2 = new Object[0];
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v24 = null;
        Object[] v27 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object[] v8 = new Object[0];
        Object v9 = null;
        double var10_8 = 0.0;
        Object var12_2 = null;
        Object var13_3 = null;
        long var14_9 = 0L;
        long var16_10 = 0L;
        long var18_11 = 0L;
        long var20_12 = 0L;
        long var22_13 = 0L;
        long var24_14 = 0L;
        long var26_15 = 0L;
        Object var28_18 = null;
        Object var29_16 = null;
        double var2_4 = 0.0;
        Object var30_17 = null;
        Object var31_19 = null;
        Object var32_20 = null;
        Object var34_21 = null;
        double var4_5 = 0.0;
        long var6_6 = 0L;
        double var8_7 = 0.0;
        block37: {
            block39: {
                block40: {
                    var12_2 = (GuiGraphicsExtractor)var1_1[0];
                    var13_3 = (Integer)var1_1[1];
                    var2_4 = (Double)var1_1[2];
                    var4_5 = (Double)var1_1[3];
                    var6_6 = (Long)var1_1[4];
                    var8_7 = (Double)var1_1[5];
                    var10_8 = (Double)var1_1[6];
                    v0 = var6_6;
                    var14_9 = v0 ^ 21614466536839L;
                    var16_10 = v0 ^ 2079705918996L;
                    var18_11 = v0 ^ 29421955565951L;
                    var20_12 = v0 ^ 5944807906094L;
                    var22_13 = v0 ^ 68583226104960L;
                    var24_14 = v0 ^ 24885176392824L;
                    var26_15 = v0 ^ 99366388593858L;
                    v1 = new Object[2];
                    v1[1] = var13_3;
                    v1[0] = var18_11;
                    var29_16 = this.a(v1);
                    v2 = new Object[2];
                    v2[1] = var13_3;
                    v2[0] = var20_12;
                    var30_17 = this.a(v2);
                    var28_18 = StringDecryptor.a("r", (long)5726351978575994639L, (long)var6_6);
                    v3 = var13_3;
                    if (var28_18 != false) break block40;
                    try {
                        if (v3 == 0) {
                        }
                        // pseudo: GOTO lbl_1000
                    }
                    catch (MatchException v4) {
                        throw v4;
                    }
                    catch (MatchException v5) {
                        throw v5;
                    }
                    v6 = this.r;
                    v8 = new Object[2];
                    v8[1] = var24_14;
                    v8[0] = this.r.q;
                    v3 = (int)v6.h(v8);
                }
                if (v3 != 0) {
                    v9 = this.r.a((Object[])new Object[0]).a.startsWith("_default");
                } else lbl_1000:
                // 2 sources

                {
                    v9 = this.r.a((Object[])new Object[0]).a.equals(var29_16);
                }
                var31_19 = v9;
                v10 = new Object[6];
                v10[5] = var31_19;
                v10[4] = var10_8;
                v10[3] = var26_15;
                v10[2] = var8_7;
                v10[1] = var4_5;
                v10[0] = var2_4;
                jg_.c(v10);
                v11 = var2_4;
                v12 = var4_5;
                if (var28_18 == false) {
                    block36: {
                        try {
                            v13 = new Object[5];
                            v13[4] = var22_13;
                            v13[3] = var30_17;
                            v13[2] = var10_8;
                            v13[1] = v12;
                            v13[0] = v11;
                            jg_.a(v13);
                            v14 = new Object[5];
                            v14[4] = var14_9;
                            v14[3] = var10_8;
                            v14[2] = var4_5;
                            v14[1] = var2_4;
                            v14[0] = var29_16;
                            jg_.b(v14);
                            if (var13_3 != 0) break block36;
                        }
                        catch (MatchException v15) {
                            throw v15;
                        }
                        catch (MatchException v16) {
                            throw v16;
                        }
                        v17 = new Object[2];
                        v17[1] = var24_14;
                        v17[0] = this.r.q;
                        if (this.r.h(v17)) break block37;
                    }
                    v11 = var4_5;
                    v12 = var10_8;
                }
                v19 = new Object[2];
                v19[1] = v12;
                v19[0] = v11;
                var32_20 = jj_.d(v19);
                var34_21 = new ArrayList<dv_>();
                var34_21.add(dv_.DELETE);
                v20 = var34_21.add(dv_.DUPLICATE);
                if (var28_18 == false) {
                    block38: {
                        try {
                            if (this.r.a(new Object[0]) == dA.ALL) break block38;
                        }
                        catch (MatchException v21) {
                            throw v21;
                        }
                        catch (MatchException v22) {
                            throw v22;
                        }
                        if (this.r.a(new Object[0]) != dA.SIMPLE) break block39;
                        v24 = var30_17 instanceof qs_;
                        if (v24) break block39;
                    }
                    v20 = var34_21.add(dv_.EDIT);
                }
            }
            v27 = new Object[5];
            v27[4] = var16_10;
            v27[3] = var34_21.toArray(new dv_[0]);
            v27[2] = var32_20;
            v27[1] = var8_7;
            v27[0] = var2_4;
            jh_.b(v27);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] var1_1) {
        Object v0 = null;
        long v1 = 0L;
        Object[] v10 = new Object[0];
        Object[] v11 = new Object[0];
        Object[] v12 = new Object[0];
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        Object[] v15 = new Object[0];
        Object[] v16 = new Object[0];
        Object[] v17 = new Object[0];
        Object v18 = null;
        Object v19 = null;
        Object[] v2 = new Object[0];
        Object v20 = null;
        Object[] v22 = new Object[0];
        Object[] v23 = new Object[0];
        Object[] v24 = new Object[0];
        Object[] v25 = new Object[0];
        Object[] v26 = new Object[0];
        Object v3 = null;
        Object[] v4 = new Object[0];
        Object[] v5 = new Object[0];
        Object[] v6 = new Object[0];
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        Object[] v9 = new Object[0];
        double var11_7 = 0.0;
        double var13_8 = 0.0;
        double var15_9 = 0.0;
        long var18_10 = 0L;
        long var20_11 = 0L;
        long var22_12 = 0L;
        long var24_13 = 0L;
        long var26_14 = 0L;
        long var28_15 = 0L;
        long var2_3 = 0L;
        long var30_16 = 0L;
        long var32_17 = 0L;
        long var34_18 = 0L;
        long var36_19 = 0L;
        Object var38_20 = null;
        Object var39_21 = null;
        Object var40_22 = null;
        long var41_23 = 0L;
        long var43_24 = 0L;
        long var45_25 = 0L;
        long var47_26 = 0L;
        Object var49_27 = null;
        Object var4_2 = null;
        Object var50_28 = null;
        Object var51_29 = null;
        Object var52_30 = null;
        Object var54_31 = null;
        Object var54_32 = null;
        Object var55_33 = null;
        Object var56_34 = null;
        double var5_4 = 0.0;
        double var7_5 = 0.0;
        double var9_6 = 0.0;
        block65: {
            block64: {
                var4_2 = (Integer)var1_1[0];
                var2_3 = (Long)var1_1[1];
                ((Integer)var1_1[2]).intValue();
                var5_4 = (Double)var1_1[3];
                var7_5 = (Double)var1_1[4];
                var9_6 = (Double)var1_1[5];
                var11_7 = (Double)var1_1[6];
                var13_8 = (Double)var1_1[7];
                var15_9 = (Double)var1_1[8];
                v0 = var2_3;
                var18_10 = v0 ^ 22626564391195L;
                var20_11 = v0 ^ 33682372999109L;
                var22_12 = v0 ^ 99571396280275L;
                var24_13 = v0 ^ 129169775468937L;
                var26_14 = v0 ^ 53667185496444L;
                var28_15 = v0 ^ 19346094188409L;
                var30_16 = v0 ^ 128714381748221L;
                var32_17 = v0 ^ 2553209348143L;
                var34_18 = v0 ^ 85063293228991L;
                var36_19 = v0 ^ 94712818399169L;
                v1 = v0 ^ 84005204735655L;
                var38_20 = (int)(v1 >>> 48);
                var39_21 = (int)(v1 << 16 >>> 32);
                var40_22 = (int)(v1 << 48 >>> 48);
                var41_23 = v0 ^ 53014173053649L;
                var43_24 = v0 ^ 29827515856354L;
                var45_25 = v0 ^ 54204338710079L;
                var47_26 = v0 ^ 15608616744232L;
                var49_27 = StringDecryptor.a("r", (long)-923516956716620968L, (long)var2_3);
                if (var4_2 != 0) { /* pseudo: GOTO lbl_1000 */ }
                v2 = new Object[2];
                v2[1] = var32_17;
                v2[0] = this.r.q;
                if (this.r.h(v2)) {
                    v3 = "_default";
                } else lbl_1000:
                // 2 sources

                {
                    v4 = new Object[2];
                    v4[1] = var4_2;
                    v4[0] = var47_26;
                    v3 = this.a(v4);
                }
                var50_28 = v3;
                v5 = new Object[2];
                v5[1] = var4_2;
                v5[0] = var28_15;
                var51_29 = this.a(v5);
                v6 = new Object[2];
                v6[1] = var11_7;
                v6[0] = var7_5;
                var52_30 = jj_.d(v6);
                if (var4_2 != 0) break block64;
                v7 = new Object[2];
                v7[1] = var32_17;
                v7[0] = this.r.q;
                if (this.r.h(v7)) break block65;
            }
            v8 = new Object[4];
            v8[3] = 0;
            v8[2] = var9_6;
            v8[1] = var5_4;
            v8[0] = var41_23;
            v9 = new Object[5];
            v9[4] = var52_30;
            v9[3] = jj_.c(v8);
            v9[2] = var15_9;
            v9[1] = var34_18;
            v9[0] = var13_8;
            if (jj_.b(v9)) {
                var54_31 = k5.x.y;
                synchronized (var54_31) {
                    v10 = new Object[1];
                    v10[0] = var22_12;
                    var51_29.c(v10);
                    k5.x.y.remove(var50_28);
                }
                if (this.r.a((Object[])new Object[0]).a.equals(var50_28) == false) return true;
                v11 = new Object[1];
                v11[0] = var24_13;
                this.r.b(v11);
                return true;
            }
            v12 = new Object[4];
            v12[3] = 1;
            v12[2] = var9_6;
            v12[1] = var5_4;
            v12[0] = var41_23;
            v13 = new Object[5];
            v13[4] = var52_30;
            v13[3] = jj_.c(v12);
            v13[2] = var15_9;
            v13[1] = var34_18;
            v13[0] = var13_8;
            if (jj_.b(v13)) {
                var54_32 = this.p;
                if (this.p.isEmpty()) {
                    var54_32 = "Copy_Of_" + (var50_28.equals("_default") != false ? this.r.a : var50_28);
                    var55_33 = k5.x.y;
                    synchronized (var55_33) {
                        while (k5.x.y.containsKey(var54_32)) {
                            var54_32 = (String)var54_32 + "_";
                        }
                    }
                }
                var55_33 = k5.x.y;
                synchronized (var55_33) {
                    if (!k5.x.y.containsKey(var54_32)) {
                        if (var51_29 instanceof qt_) {
                            var56_34 /* !! */  = ((qt_)var51_29).c(new Object[0]);
                        } else if (var51_29 instanceof qr_) {
                            v14 = new Object[1];
                            v14[0] = var36_19;
                            var56_34 /* !! */  = ((qr_)var51_29).b(v14);
                        } else {
                            if (!(var51_29 instanceof qs_)) {
                                this.p = "";
                                return true;
                            }
                            v15 = new Object[2];
                            v15[1] = var54_32;
                            v15[0] = var26_14;
                            var56_34 /* !! */  = ((qs_)var51_29).b(v15);
                        }
                        k5.x.y.put(var54_32, var56_34 /* !! */ );
                        jj_.a(new Object[0]);
                    }
                }
                this.p = "";
                return true;
            }
            v16 = new Object[4];
            v16[3] = 2;
            v16[2] = var9_6;
            v16[1] = var5_4;
            v16[0] = var41_23;
            v17 = new Object[5];
            v17[4] = var52_30;
            v17[3] = jj_.c(v16);
            v17[2] = var15_9;
            v17[1] = var34_18;
            v17[0] = var13_8;
            if (jj_.b(v17)) {
                block63: {
                    try {
                        v18 = var51_29 instanceof qt_;
                    }
                    catch (MatchException v19) {
                        throw v19;
                    }
                    catch (MatchException v20) {
                        throw v20;
                    }
                    if (!v18) break block63;
                    v22 = new Object[3];
                    v22[2] = new i4((char)var38_20, var50_28, var39_21, (short)var40_22, (qt_)var51_29, this);
                    v22[1] = this;
                    v22[0] = var43_24;
                    wo.j.b(v22);
                    return true;
                }
                if (var51_29 instanceof qr_) {
                    v23 = new Object[3];
                    v23[2] = new iN(var45_25, var50_28, (qr_)var51_29, this);
                    v23[1] = this;
                    v23[0] = var43_24;
                    wo.j.b(v23);
                    return true;
                }
                if (var51_29 instanceof qs_ == false) return true;
                v24 = new Object[3];
                v24[2] = new iU(var50_28, (qs_)var51_29, var20_11, this);
                v24[1] = this;
                v24[0] = var43_24;
                wo.j.b(v24);
                return true;
            }
        }
        v25 = new Object[7];
        v25[6] = var11_7;
        v25[5] = var30_16;
        v25[4] = var9_6;
        v25[3] = var7_5;
        v25[2] = var5_4;
        v25[1] = var15_9;
        v25[0] = var13_8;
        if (jj_.a(v25) == false) return false;
        v26 = new Object[2];
        v26[1] = new qv_(var50_28, var51_29, this.r.a((Object[])new Object[0]).c, this.r.a((Object[])new Object[0]).d);
        v26[0] = var18_10;
        this.r.c(v26);
        jj_.a(new Object[0]);
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void s(Object[] objectArray) {
        block6: {
            GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
            double d = (Double)objectArray[1];
            double d9 = (Double)objectArray[2];
            long l = (Long)objectArray[3];
            long l10 = l ^ 0x204376C3A1A2L;
            this.s.c = this.b + hS.a * 12.0;
            this.s.d = d;
            CallSite callSite = StringDecryptor.a("r", (long)7415666177483539497L, (long)l);
            this.s.e = this.d - hS.a * 24.0;
            this.s.f = d9;
            Object[] objectArray2 = new Object[5];
            objectArray2[4] = Float.valueOf(0.0f);
            objectArray2[3] = 0;
            objectArray2[2] = 0;
            objectArray2[1] = guiGraphicsExtractor;
            objectArray2[0] = l10;
            this.s.a(objectArray2);
            iP iP2 = this;
            if (callSite != false) {
                try {
                    if (iP2.r.o) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.t.c = this.b + hS.a * 12.0;
                this.t.d = d + d9 + hS.a * 2.0;
                this.t.e = this.d - hS.a * 24.0;
                this.t.f = d9;
                iP2 = this;
            }
            Object[] objectArray3 = new Object[5];
            objectArray3[4] = Float.valueOf(0.0f);
            objectArray3[3] = 0;
            objectArray3[2] = 0;
            objectArray3[1] = guiGraphicsExtractor;
            objectArray3[0] = l10;
            iP2.t.a(objectArray3);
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
    @Override
    public boolean b(Object[] objectArray) {
        boolean bl;
        long l;
        double d;
        double d9;
        int n;
        double d10;
        double d11;
        block19: {
            d11 = (Double)objectArray[0];
            d10 = (Double)objectArray[1];
            n = (Integer)objectArray[2];
            d9 = (Double)objectArray[3];
            long l10 = (Long)objectArray[4];
            d = (Double)objectArray[5];
            long l11 = l10;
            long l12 = l11 ^ 0x3739B19293C8L;
            l = l11 ^ 0L;
            CallSite callSite = StringDecryptor.a("r", (long)3915358005368645153L, (long)l10);
            Object[] objectArray2 = new Object[6];
            objectArray2[5] = d;
            objectArray2[4] = d9;
            objectArray2[3] = n;
            objectArray2[2] = d10;
            objectArray2[1] = d11;
            objectArray2[0] = l12;
            bl = this.s.b(objectArray2);
            if (callSite == false) {
                try {
                    if (bl) {
                        return true;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = this.r.o;
            }
            if (callSite != false) return bl;
            try {
                if (bl) break block19;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray3 = new Object[6];
            objectArray3[5] = d;
            objectArray3[4] = d9;
            objectArray3[3] = n;
            objectArray3[2] = d10;
            objectArray3[1] = d11;
            objectArray3[0] = l12;
            boolean bl2 = this.t.b(objectArray3);
            if (bl2) {
                return true;
            }
        }
        Object[] objectArray4 = new Object[6];
        objectArray4[5] = d;
        objectArray4[4] = l;
        objectArray4[3] = d9;
        objectArray4[2] = n;
        objectArray4[1] = d10;
        objectArray4[0] = d11;
        bl = super.b(objectArray4);
        return bl;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x2A3D7718FAF5L;
        int n = (int)(l11 >>> 48);
        int n10 = (int)(l11 << 16 >>> 32);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x7D7B490779B0L;
        long l13 = l10 ^ 0xE1440488D7DL;
        HashMap hashMap = k5.x.y;
        synchronized (hashMap) {
            CallSite callSite = StringDecryptor.a("r", (long)4591947826816376185L, (long)l);
            if (this.p.isEmpty()) return;
            if (k5.x.y.containsKey(this.p)) return;
            if (this.r.a(new Object[0]) == dA.STATIC) {
                qt_ qt_2 = new qt_(148, 123, 211);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = new i4((char)n, this.p, n10, (short)n11, qt_2, this);
                objectArray2[1] = this;
                objectArray2[0] = l12;
                wo.j.b(objectArray2);
                this.p = "";
            } else {
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = new iz_(l13, this, this.p);
                objectArray3[1] = this;
                objectArray3[0] = l12;
                wo.j.b(objectArray3);
                this.p = "";
            }
            return;
        }
    }

    // removed duplicate method

    private static String b(byte[] byArray) {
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

