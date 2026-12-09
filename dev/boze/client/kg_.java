/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.addon.AddonHudModule;
import dev.boze.api.render.ClientColor;
import dev.boze.api.render.HudLine;
import dev.boze.api.render.HudText;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.eg_;
import dev.boze.client.kf_;
import dev.boze.client.nM;
import dev.boze.client.q6;
import dev.boze.client.qb_;
import dev.boze.client.qj_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.ToDoubleFunction;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class kg_
extends kf_ {
    private final AddonHudModule K;
    private static final long L = 56298340825096L;

    public kg_(long l, AddonHudModule addonHudModule) {
        long l10 = (l = L ^ l) ^ 0x3D09974CBEA5L;
        super(addonHudModule.getName(), addonHudModule.getDescription(), l10, ModuleCategory.Hud, 40.0, 40.0);
        this.K = addonHudModule;
    }

    @Override
    public String a() {
        return this.K.getTitle();
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.K.setState(true);
    }

    @Override
    public void l() {
        this.K.setState(false);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object[] v11 = new Object[0];
        Object[] v12 = new Object[0];
        Object[] v13 = new Object[0];
        Object v14 = null;
        Object[] v15 = new Object[0];
        Object[] v16 = new Object[0];
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v22 = null;
        Object v23 = null;
        Object[] v26 = new Object[0];
        Object[] v27 = new Object[0];
        Object[] v28 = new Object[0];
        Object[] v29 = new Object[0];
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object[] v35 = new Object[0];
        Object[] v36 = new Object[0];
        Object[] v37 = new Object[0];
        Object v38 = null;
        Object v39 = null;
        Object v40 = null;
        Object[] v43 = new Object[0];
        Object[] v44 = new Object[0];
        Object[] v45 = new Object[0];
        Object v46 = null;
        Object[] v47 = new Object[0];
        Object[] v48 = new Object[0];
        Object[] v49 = new Object[0];
        Object[] v50 = new Object[0];
        Object[] v51 = new Object[0];
        Object[] v52 = new Object[0];
        Object v53 = null;
        Object[] v6 = new Object[0];
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        Object[] v9 = new Object[0];
        long var11_7 = 0L;
        long var13_8 = 0L;
        long var15_9 = 0L;
        long var17_10 = 0L;
        long var19_11 = 0L;
        long var21_12 = 0L;
        long var23_13 = 0L;
        long var25_14 = 0L;
        long var27_15 = 0L;
        Object var29_17 = null;
        long var2_2 = 0L;
        Object var30_16 = null;
        Object var31_18 = null;
        Object var32_19 = null;
        Object var34_20 = null;
        Object var36_21 = null;
        Object var38_22 = null;
        Object var40_23 = null;
        Object var42_24 = null;
        Object var44_25 = null;
        Object var44_26 = null;
        Object var45_27 = null;
        Object var45_28 = null;
        Object var47_29 = null;
        Object var48_30 = null;
        Object var49_31 = null;
        Object var4_3 = null;
        Object var52_33 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block76: {
            block74: {
                block73: {
                    block71: {
                        block72: {
                            block68: {
                                block69: {
                                    block67: {
                                        block65: {
                                            block66: {
                                                block64: {
                                                    block63: {
                                                        var2_2 = (Long)var1_1[0];
                                                        var4_3 = (GuiGraphicsExtractor)var1_1[1];
                                                        v0 = var2_2;
                                                        var5_4 = v0 ^ 135336632880259L;
                                                        var7_5 = v0 ^ 82386935109954L;
                                                        var9_6 = v0 ^ 26411641879116L;
                                                        var11_7 = v0 ^ 91697474739804L;
                                                        var13_8 = v0 ^ 53876145232865L;
                                                        var15_9 = v0 ^ 136454285082817L;
                                                        var17_10 = v0 ^ 22747422839635L;
                                                        var19_11 = v0 ^ 114501966444099L;
                                                        var21_12 = v0 ^ 63377432250946L;
                                                        var23_13 = v0 ^ 17150374821820L;
                                                        var25_14 = v0 ^ 68950394043268L;
                                                        var27_15 = v0 ^ 76094269574325L;
                                                        var30_16 = this.K.getLines();
                                                        var29_17 = StringDecryptor.a("r", (long)-8977030351085358495L, (long)var2_2);
                                                        if (var29_17 != false) return;
                                                        try {
                                                            if (var30_16 == null) break block63;
                                                        }
                                                        catch (MatchException v1) {
                                                            throw v1;
                                                        }
                                                        catch (MatchException v2) {
                                                            throw v2;
                                                        }
                                                        v3 = var30_16.isEmpty();
                                                        if (!v3) break block64;
                                                    }
                                                    v6 = new Object[1];
                                                    v6[0] = 0.0;
                                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v6, (long)-9086459215521021660L, (long)var2_2);
                                                    v7 = new Object[1];
                                                    v7[0] = 0.0;
                                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v7, (long)-8998889138698315926L, (long)var2_2);
                                                    return;
                                                }
                                                v8 = new Object[3];
                                                v8[2] = this.K.sortByLength();
                                                v8[1] = var30_16;
                                                v8[0] = var19_11;
                                                var30_16 = StringDecryptor.a("\u00fd", (Object)this, (Object)v8, (long)-9010702473595856671L, (long)var2_2);
                                                var31_18 = nM.x.M.a();
                                                var32_19 = nM.x.C.a(new Object[0]).intValue();
                                                var34_20 = nM.x.D.a(new Object[0]).intValue();
                                                v9 = new Object[1];
                                                v9[0] = var15_9;
                                                v10 = new Object[3];
                                                v10[2] = var31_18;
                                                v10[1] = " ";
                                                v10[0] = var25_14;
                                                var36_21 = q6.a(v9).e(v10);
                                                var38_22 = nM.x.O.a(new Object[0]);
                                                v11 = new Object[1];
                                                v11[0] = var15_9;
                                                v12 = new Object[2];
                                                v12[1] = var27_15;
                                                v12[0] = var31_18;
                                                var40_23 = q6.a(v11).g(v12) + var38_22;
                                                var42_24 = 0.0;
                                                var44_25 = var30_16.iterator();
                                                while (var44_25.hasNext()) {
                                                    var45_27 = (HudLine)var44_25.next();
                                                    v13 = new Object[4];
                                                    v13[3] = var36_21;
                                                    v13[2] = var5_4;
                                                    v13[1] = var31_18;
                                                    v13[0] = var45_27;
                                                    var42_24 = Math.max(var42_24, (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v13, (long)-9157310364430159780L, (long)var2_2));
                                                    v14 /* !! */  = var29_17;
                                                    if (var2_2 < 0L) break block65;
                                                    if (v14 /* !! */  == false) {
                                                        continue;
                                                    }
                                                    break block66;
                                                }
                                                v15 = new Object[1];
                                                v15[0] = var42_24 + var32_19 * 2.0;
                                                StringDecryptor.a("\u00fd", (Object)this, (Object)v15, (long)-9086459215521021660L, (long)var2_2);
                                                v16 = new Object[1];
                                                v16[0] = (double)var30_16.size() * var40_23 - var38_22 + var34_20 * 2.0;
                                                StringDecryptor.a("\u00fd", (Object)this, (Object)v16, (long)-8998889138698315926L, (long)var2_2);
                                            }
                                            v14 /* !! */  = (CallSite)nM.x.ac.a();
                                        }
                                        try {
                                            if (v14 /* !! */  == false) break block67;
                                        }
                                        catch (MatchException v17) {
                                            throw v17;
                                        }
                                        catch (MatchException v18) {
                                            throw v18;
                                        }
                                        v19 = this.y.a();
                                        if (!v19) break block67;
                                        v22 /* !! */  = nM.x.aa.a();
                                        v23 = var29_17;
                                        if (var2_2 < 0L) break block68;
                                        if (v23 != false) break block69;
                                        if (!v22 /* !! */ ) break block67;
                                        v26 = new Object[1];
                                        v26[0] = var17_10;
                                        v27 = new Object[1];
                                        v27[0] = var13_8;
                                        v28 = new Object[1];
                                        v28[0] = var9_6;
                                        v29 = new Object[7];
                                        v29[6] = var23_13;
                                        v29[5] = Float.valueOf(1.0f);
                                        v29[4] = qx_.a.b.a(v28);
                                        v29[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)var2_2);
                                        v29[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var2_2);
                                        v29[1] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v27, (long)-9061550572622596681L, (long)var2_2);
                                        v29[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v26, (long)-9129062782000685416L, (long)var2_2);
                                        qb_.a.r(v29);
                                    }
                                    v22 /* !! */  = this.y.a();
                                }
                                v23 = var29_17;
                            }
                            if (v23 == false) {
                                block70: {
                                    try {
                                        if (!v22 /* !! */ ) break block70;
                                    }
                                    catch (MatchException v30) {
                                        throw v30;
                                    }
                                    catch (MatchException v31) {
                                        throw v31;
                                    }
                                    v22 /* !! */  = nM.x.aa.a();
                                    v32 /* !! */  = var29_17;
                                    if (var2_2 < 0L) break block71;
                                    if (v32 /* !! */  != false) break block72;
                                    if (!v22 /* !! */ ) break block70;
                                    v35 = new Object[1];
                                    v35[0] = var17_10;
                                    v36 = new Object[1];
                                    v36[0] = var13_8;
                                    v37 = new Object[6];
                                    v37[5] = nM.x.ab.a(new Object[0]);
                                    v37[4] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)var2_2);
                                    v37[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var2_2);
                                    v37[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v36, (long)-9061550572622596681L, (long)var2_2);
                                    v37[1] = var11_7;
                                    v37[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v35, (long)-9129062782000685416L, (long)var2_2);
                                    qj_.g(v37);
                                }
                                v22 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var2_2);
                            }
                        }
                        v32 /* !! */  = var29_17;
                    }
                    if (var2_2 < 0L) { /* pseudo: GOTO lbl212 */ }
                    if (v32 /* !! */  != false) break block76;
                    try {
                        v32 /* !! */  = (CallSite)2;
lbl212:
                        // 2 sources

                        if (v22 /* !! */  == v32 /* !! */ ) break block73;
                    }
                    catch (MatchException v38) {
                        throw v38;
                    }
                    catch (MatchException v39) {
                        throw v39;
                    }
                    v40 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var2_2);
                    if (v40 != 4) break block74;
                }
                v22 /* !! */  = true;
                break block76;
            }
            v22 /* !! */  = false;
        }
        var44_26 /* !! */  = v22 /* !! */ ;
        v43 = new Object[1];
        v43[0] = var13_8;
        var45_28 = StringDecryptor.a("\u00fd", (Object)this, (Object)v43, (long)-9061550572622596681L, (long)var2_2) + var34_20;
        var47_29 = var30_16.iterator();
        block54: do {
            block75: {
                if (var47_29.hasNext() == false) return;
                var48_30 = (HudLine)var47_29.next();
                if (var44_26 /* !! */ ) {
                    v44 = new Object[1];
                    v44[0] = var17_10;
                    v45 = new Object[4];
                    v45[3] = var36_21;
                    v45[2] = var5_4;
                    v45[1] = var31_18;
                    v45[0] = var48_30;
                    v46 = StringDecryptor.a("\u00fd", (Object)this, (Object)v44, (long)-9129062782000685416L, (long)var2_2) + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var2_2) - var32_19 - StringDecryptor.a("\u00fd", (Object)this, (Object)v45, (long)-9157310364430159780L, (long)var2_2);
                } else {
                    v47 = new Object[1];
                    v47[0] = var17_10;
                    v46 = StringDecryptor.a("\u00fd", (Object)this, (Object)v47, (long)-9129062782000685416L, (long)var2_2) + var32_19;
                }
                var49_31 = v46;
                for (HudText var52_33 : var48_30.texts()) {
                    v48 = new Object[1];
                    v48[0] = var15_9;
                    v49 = new Object[2];
                    v49[1] = var7_5;
                    v49[0] = var52_33.color();
                    v50 = new Object[6];
                    v50[5] = var31_18;
                    v50[4] = StringDecryptor.a("\u00fd", (Object)this, (Object)v49, (long)-9214406270950920017L, (long)var2_2);
                    v50[3] = (double)var45_28;
                    v50[2] = (double)var49_31;
                    v50[1] = var52_33.text();
                    v50[0] = var21_12;
                    q6.a(v48).i(v50);
                    v51 = new Object[1];
                    v51[0] = var15_9;
                    v52 = new Object[3];
                    v52[2] = var31_18;
                    v52[1] = var52_33.text();
                    v52[0] = var25_14;
                    var49_31 += q6.a(v51).e(v52) + var36_21;
                    v53 = var29_17;
                    if (var2_2 <= 0L) continue block54;
                    if (v53 == false) {
                        continue;
                    }
                    break block75;
                }
                var45_28 += var40_23;
            }
            v53 = var29_17;
        } while (v53 == false);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List c(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object[] v9 = new Object[0];
        Object var10_7 = null;
        Object var11_8 = null;
        Object var12_9 = null;
        Object var13_10 = null;
        Object var15_11 = null;
        Object var16_15 = null;
        Object var17_14 = null;
        Object var18_13 = null;
        Object var20_12 = null;
        Object var2_4 = null;
        long var3_2 = 0L;
        Object var5_3 = null;
        long var6_5 = 0L;
        long var8_6 = 0L;
        block21: {
            block22: {
                block20: {
                    var3_2 = (Long)var1_1[0];
                    var5_3 = (List)var1_1[1];
                    var2_4 = ((Boolean)var1_1[2]).booleanValue();
                    v0 = var3_2 = kg_.L ^ var3_2;
                    var6_5 = v0 ^ 42927504150154L;
                    var8_6 = v0 ^ 111762165495247L;
                    var10_7 = StringDecryptor.a("r", (long)-8247240864350533612L, (long)var3_2);
                    v1 = var2_4;
                    if (var10_7 != false) {
                        try {
                            if (v1 == 0) {
                                return var5_3;
                            }
                        }
                        catch (MatchException v2) {
                            throw v2;
                        }
                        catch (MatchException v3) {
                            throw v3;
                        }
                        v1 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8306541540179981707L, (long)var3_2);
                    }
                    v4 /* !! */  = var10_7;
                    if (var3_2 < 0L) { /* pseudo: GOTO lbl26 */ }
                    if (v4 /* !! */  == false) break block21;
                    try {
                        v4 /* !! */  = (CallSite)true;
lbl26:
                        // 2 sources

                        if (v1 == v4 /* !! */ ) break block20;
                    }
                    catch (MatchException v5) {
                        throw v5;
                    }
                    catch (MatchException v6) {
                        throw v6;
                    }
                    v1 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8306541540179981707L, (long)var3_2);
                    if (var10_7 == false) break block21;
                    if (v1 != 2) break block22;
                }
                v1 = 1;
                break block21;
            }
            v1 = 0;
        }
        var11_8 /* !! */  = v1;
        var12_9 = nM.x.M.a();
        v9 = new Object[1];
        v9[0] = var6_5;
        v10 = new Object[3];
        v10[2] = var12_9;
        v10[1] = " ";
        v10[0] = var8_6;
        var13_10 = q6.a(v9).e(v10);
        var15_11 = new ArrayList<HudLine>(var5_3);
        var20_12 /* !! */  = var11_8 /* !! */ ;
        var18_13 = var13_10;
        var17_14 = var12_9;
        var16_15 = this;
        // pseudo: var15_11.sort(Comparator.comparingDouble((ToDoubleFunction<HudLine>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$sortLines$0(boolean double boolean dev.boze.api.render.HudLine ), (Ldev/boze/api/render/HudLine;)D)((kg_)var16_15, (boolean)var17_14, (double)var18_13, (boolean)var20_12 /* !! */ )));
        return var15_11;
    }

    private double p(Object[] objectArray) {
        double d;
        block4: {
            HudLine hudLine = (HudLine)objectArray[0];
            boolean bl = (Boolean)objectArray[1];
            long l = (Long)objectArray[2];
            double d9 = (Double)objectArray[3];
            long l10 = l = L ^ l;
            long l11 = l10 ^ 0x343FC446744AL;
            long l12 = l10 ^ 0x7690BAC8CF0FL;
            double d10 = 0.0;
            List list = hudLine.texts();
            int n = 0;
            CallSite callSite = StringDecryptor.a("r", (long)4026330561606747882L, (long)l);
            block2: while (n < list.size()) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l11;
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = bl;
                objectArray3[1] = ((HudText)list.get(n)).text();
                objectArray3[0] = l12;
                d = d10 + q6.a(objectArray2).e(objectArray3);
                if (callSite != false) break block4;
                d10 = d;
                do {
                    CallSite callSite2;
                    block5: {
                        block6: {
                            block7: {
                                callSite2 = callSite;
                                if (l < 0L) break block5;
                                if (callSite2 != false) break block6;
                                if (n >= list.size() - 1) break block7;
                                d10 += d9;
                            }
                            ++n;
                        }
                        callSite2 = callSite;
                    }
                    if (callSite2 == false) continue block2;
                } while (l <= 0L);
            }
            d = d10;
        }
        return d;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private qv_ a(Object[] objectArray) {
        block6: {
            ClientColor clientColor = (ClientColor)objectArray[0];
            long l = (Long)objectArray[1];
            long l10 = (l = L ^ l) ^ 0x1EA8C9015C42L;
            CallSite callSite = StringDecryptor.a("r", (long)-2122663356094191851L, (long)l);
            ClientColor clientColor2 = clientColor;
            if (callSite != false) {
                try {
                    if (!(clientColor2 instanceof eg_)) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                clientColor2 = clientColor;
            }
            eg_ eg_2 = (eg_)clientColor2;
            return new qv_(eg_2.a(new Object[0]), 1.0f, l10, 1.0f);
        }
        return qx_.a;
    }

    private /* synthetic */ double lambda$sortLines$0(boolean bl, double d, boolean bl2, HudLine hudLine) {
        double d9;
        long l = L ^ 0x56E5F1C7E9FL;
        long l10 = l ^ 0x6B96D1F94C73L;
        Object[] objectArray = new Object[4];
        objectArray[3] = d;
        objectArray[2] = l10;
        objectArray[1] = bl;
        objectArray[0] = hudLine;
        double d10 = this.p(objectArray);
        try {
            d9 = bl2 ? -d10 : d10;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return d9;
    }
}

