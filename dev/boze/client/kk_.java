/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.kf_;
import dev.boze.client.kt_;
import dev.boze.client.nM;
import dev.boze.client.q6;
import dev.boze.client.qb_;
import dev.boze.client.qj_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.util.Mth;

public abstract class kk_
extends kf_ {
    public final BooleanOption K;
    public final BooleanOption L;
    public final IntOption M;
    public final rt_ N;
    public final rt_ O;
    public final BooleanOption P;
    public final rt_ Q;
    public final rt_ R;
    public final BooleanOption S;
    private CopyOnWriteArrayList T;
    private static final long Z = 7332999712242L;
    private static final Map lb = new HashMap(13);

    public kk_(String string, long l, String string2) {
        long l10 = l = Z ^ l;
        long l11 = l10 ^ 0x286CE8D85619L;
        long l12 = l10 ^ 0x319A7C51827DL;
        long l13 = l10 ^ 0x6744DBF69642L;
        long l14 = l10 ^ 0x68A658F5D53AL;
        long l15 = l10 ^ 0x5CD163CBE2DFL;
        long l16 = l10 ^ 0x1D1A2380F27L;
        int n = (int)(l16 >>> 32);
        int n10 = (int)(l16 << 32 >>> 48);
        int n11 = (int)(l16 << 48 >>> 48);
        super(string, string2, l13, ModuleCategory.Graph, 100 + nM.x.C.a(new Object[0]) * 2, 60 + nM.x.D.a(new Object[0]) * 3);
        this.K = new BooleanOption("FromZero", false, "Start graph from zero");
        this.L = new BooleanOption("Custom", false, "Use custom theme settings");
        this.M = new IntOption(n, (short)n10, "Length", 100, (char)n11, 10, 1200, 1, "Scale modifier for this HUD module", this.L);
        this.N = new rt_(l11, "LineTop", qx_.a, "Line top color", (Option)this.L);
        this.O = new rt_(l11, "LineBottom", qx_.a, "Line bottom color", (Option)this.L);
        this.P = new BooleanOption("Minimalistic", false, l14, "No text, just draw the line", (Option)this.L);
        this.Q = new rt_(l12, "Header", qx_.a, "Header color", () -> {
            Boolean bl;
            int n;
            block9: {
                BooleanOption booleanOption;
                block7: {
                    block8: {
                        long l = Z ^ 0x5D337F705D12L;
                        n = kt_.b();
                        try {
                            booleanOption = this.L;
                            if (n == 0) break block7;
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException2) {
                                throw new RuntimeException(matchException2);
                            }
                        }
                        {
                            if (!booleanOption.a().booleanValue()) break block8;
                        }
                        bl = this.P.a();
                        break block9;
                    }
                    booleanOption = nM.x.W;
                }
                bl = booleanOption.a();
            }
            try {
                boolean bl2 = bl;
                if (n == 0) return bl2;
                if (bl2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, this.L);
        this.R = new rt_(l12, "Values", qx_.a, "Values color", () -> {
            Boolean bl;
            int n;
            block9: {
                BooleanOption booleanOption;
                block7: {
                    block8: {
                        long l = Z ^ 0x3C7E08C8E2A6L;
                        n = kt_.b();
                        try {
                            booleanOption = this.L;
                            if (n == 0) break block7;
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException2) {
                                throw new RuntimeException(matchException2);
                            }
                        }
                        {
                            if (!booleanOption.a().booleanValue()) break block8;
                        }
                        bl = this.P.a();
                        break block9;
                    }
                    booleanOption = nM.x.W;
                }
                bl = booleanOption.a();
            }
            try {
                boolean bl2 = bl;
                if (n == 0) return bl2;
                if (bl2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, this.L);
        this.S = new BooleanOption("Shadow", true, "Text shadow", l15, () -> {
            Boolean bl;
            int n;
            block9: {
                BooleanOption booleanOption;
                block7: {
                    block8: {
                        long l = Z ^ 0x6884B6F56E3AL;
                        n = kt_.b();
                        try {
                            booleanOption = this.L;
                            if (n == 0) break block7;
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException2) {
                                throw new RuntimeException(matchException2);
                            }
                        }
                        {
                            if (!booleanOption.a().booleanValue()) break block8;
                        }
                        bl = this.P.a();
                        break block9;
                    }
                    booleanOption = nM.x.W;
                }
                bl = booleanOption.a();
            }
            try {
                boolean bl2 = bl;
                if (n == 0) return bl2;
                if (bl2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, this.L);
        this.T = new CopyOnWriteArrayList();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        l = Z ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-3776508584821556579L, (long)l);
        this.T.add(d);
        CallSite callSite2 = callSite;
        do {
            Integer n;
            int n10 = this.T.size();
            if (this.L.a().booleanValue()) {
                n = this.M.a(new Object[0]);
                if (l > 0L && callSite2 == false) {
                    // empty if block
                }
            } else {
                n = nM.x.T.a(new Object[0]);
            }
            if (n10 <= n) return;
            this.T.remove(0);
        } while (callSite2 == false);
        if (l <= 0L) return;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        Object v123 = null;
        Object v20 = null;
        Object v22 = null;
        Object v32 = null;
        Object v34 = null;
        Object v55 = null;
        Object v56 = null;
        Object v65 = null;
        Object v66 = null;
        Object v73 = null;
        Object v80 = null;
        Object v81 = null;
        Object v88 = null;
        Object v89 = null;
        Object v96 = null;
        Object var32_25 = null;
        Object var34_26 = null;
        Object var36_28 = null;
        Object var38_27 = null;
        Object var44_20 = null;
        long l;
        long l10;
        long l11;
        long l12;
        block153: {
            long l13;
            long l14;
            block172: {
                kk_ kk_2;
                reference var36_28;
                reference var38_27;
                reference var34_26;
                reference var32_25;
                long l15;
                block149: {
                    double d;
                    reference var44_20;
                    CallSite callSite;
                    block170: {
                        block156: {
                            Boolean bl;
                            String string;
                            q6 q62;
                            double d9;
                            long l16;
                            long l17;
                            block169: {
                                block148: {
                                    Boolean bl2;
                                    String string2;
                                    q6 q63;
                                    block168: {
                                        block147: {
                                            CallSite callSite2;
                                            block164: {
                                                qv_ qv_2;
                                                reference v96;
                                                reference v88;
                                                q6 q64;
                                                long l18;
                                                block167: {
                                                    block146: {
                                                        Boolean bl3;
                                                        q6 q65;
                                                        reference v89;
                                                        long l19;
                                                        block166: {
                                                            block145: {
                                                                qv_ qv_3;
                                                                reference v81;
                                                                reference v80;
                                                                q6 q66;
                                                                block165: {
                                                                    block144: {
                                                                        block140: {
                                                                            qv_ qv_4;
                                                                            reference v73;
                                                                            reference v65;
                                                                            String string3;
                                                                            q6 q67;
                                                                            block163: {
                                                                                block143: {
                                                                                    Boolean bl4;
                                                                                    q6 q68;
                                                                                    reference v66;
                                                                                    block162: {
                                                                                        block142: {
                                                                                            qv_ qv_5;
                                                                                            reference v56;
                                                                                            reference v55;
                                                                                            String string4;
                                                                                            q6 q69;
                                                                                            block161: {
                                                                                                block141: {
                                                                                                    Boolean bl5;
                                                                                                    q6 q610;
                                                                                                    double d10;
                                                                                                    block160: {
                                                                                                        block139: {
                                                                                                            block158: {
                                                                                                                qv_ qv_6;
                                                                                                                reference v34;
                                                                                                                reference v32;
                                                                                                                q6 q611;
                                                                                                                String string5;
                                                                                                                block159: {
                                                                                                                    block138: {
                                                                                                                        qv_ qv_7;
                                                                                                                        reference v22;
                                                                                                                        reference v20;
                                                                                                                        CallSite callSite3;
                                                                                                                        q6 q612;
                                                                                                                        long l20;
                                                                                                                        block157: {
                                                                                                                            block137: {
                                                                                                                                Boolean bl6;
                                                                                                                                block155: {
                                                                                                                                    block136: {
                                                                                                                                        Boolean bl7;
                                                                                                                                        int n;
                                                                                                                                        long l21;
                                                                                                                                        long l22;
                                                                                                                                        block154: {
                                                                                                                                            block135: {
                                                                                                                                                l12 = (Long)objectArray[0];
                                                                                                                                                GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                                                                                                                                                long l23 = l12;
                                                                                                                                                l22 = l23 ^ 0x56483CA55395L;
                                                                                                                                                l19 = l23 ^ 0x453513E84CB5L;
                                                                                                                                                l15 = l23 ^ 0x7A06FB68A856L;
                                                                                                                                                l20 = l23 ^ 0x7ACA768BE17EL;
                                                                                                                                                l14 = l23 ^ 0x180570883A4CL;
                                                                                                                                                l11 = l23 ^ 0x5365FB689E5CL;
                                                                                                                                                l10 = l23 ^ 0x3100047F9BE1L;
                                                                                                                                                l17 = l23 ^ 0x7C1ABD30C0C1L;
                                                                                                                                                l18 = l23 ^ 0x33147CA23550L;
                                                                                                                                                l = l23 ^ 0x14B04C0ED353L;
                                                                                                                                                l13 = l23 ^ 0xF9921FFBFBCL;
                                                                                                                                                l21 = l23 ^ 0x2122EE0EC6F8L;
                                                                                                                                                l16 = l23 ^ 0x3EB5C3BE7B84L;
                                                                                                                                                CallSite callSite4 = StringDecryptor.a("r", (long)-8977030351085358495L, (long)l12);
                                                                                                                                                Object[] objectArray2 = new Object[1];
                                                                                                                                                objectArray2[0] = (double)(100 + nM.x.C.a(new Object[0]) * 2) * StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12);
                                                                                                                                                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-9086459215521021660L, (long)l12);
                                                                                                                                                CallSite callSite5 = callSite4;
                                                                                                                                                n = nM.x.D.a(new Object[0]);
                                                                                                                                                try {
                                                                                                                                                    if (!this.L.a().booleanValue()) break block135;
                                                                                                                                                }
                                                                                                                                                catch (MatchException matchException) {
                                                                                                                                                    throw matchException;
                                                                                                                                                }
                                                                                                                                                catch (MatchException matchException) {
                                                                                                                                                    throw matchException;
                                                                                                                                                }
                                                                                                                                                bl7 = this.P.a();
                                                                                                                                                break block154;
                                                                                                                                            }
                                                                                                                                            bl7 = nM.x.W.a();
                                                                                                                                        }
                                                                                                                                        Object[] objectArray3 = new Object[1];
                                                                                                                                        objectArray3[0] = (double)(60 + n * (bl7 != false ? 2 : 3)) * StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12);
                                                                                                                                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-8998889138698315926L, (long)l12);
                                                                                                                                        Object[] objectArray4 = new Object[1];
                                                                                                                                        objectArray4[0] = l22;
                                                                                                                                        callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-9173908541513366722L, (long)l12);
                                                                                                                                        Object[] objectArray5 = new Object[1];
                                                                                                                                        objectArray5[0] = l21;
                                                                                                                                        callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-9033993588794354907L, (long)l12);
                                                                                                                                        var44_20 = callSite2 - callSite;
                                                                                                                                        try {
                                                                                                                                            if (!this.L.a().booleanValue()) break block136;
                                                                                                                                        }
                                                                                                                                        catch (MatchException matchException) {
                                                                                                                                            throw matchException;
                                                                                                                                        }
                                                                                                                                        catch (MatchException matchException) {
                                                                                                                                            throw matchException;
                                                                                                                                        }
                                                                                                                                        bl6 = this.P.a();
                                                                                                                                        break block155;
                                                                                                                                    }
                                                                                                                                    bl6 = nM.x.W.a();
                                                                                                                                }
                                                                                                                                if (bl6.booleanValue()) break block156;
                                                                                                                                Object[] objectArray6 = new Object[1];
                                                                                                                                objectArray6[0] = l17;
                                                                                                                                d = q6.a(objectArray6).c(new Object[0]);
                                                                                                                                Object[] objectArray7 = new Object[1];
                                                                                                                                objectArray7[0] = l17;
                                                                                                                                Object[] objectArray8 = new Object[1];
                                                                                                                                objectArray8[0] = d * 0.5;
                                                                                                                                q6.a(objectArray7).m(objectArray8);
                                                                                                                                Object[] objectArray9 = new Object[1];
                                                                                                                                objectArray9[0] = l17;
                                                                                                                                q612 = q6.a(objectArray9);
                                                                                                                                callSite3 = StringDecryptor.a("\u00fd", (Object)this, (long)-9120858161357368564L, (long)l12);
                                                                                                                                Object[] objectArray10 = new Object[1];
                                                                                                                                objectArray10[0] = l;
                                                                                                                                v20 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray10, (long)-9129062782000685416L, (long)l12) + (double)nM.x.C.a(new Object[0]).intValue() * StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12);
                                                                                                                                Object[] objectArray11 = new Object[1];
                                                                                                                                objectArray11[0] = l10;
                                                                                                                                try {
                                                                                                                                    v22 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray11, (long)-9061550572622596681L, (long)l12) + (double)nM.x.D.a(new Object[0]).intValue() * StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12);
                                                                                                                                    if (!this.L.a().booleanValue()) break block137;
                                                                                                                                }
                                                                                                                                catch (MatchException matchException) {
                                                                                                                                    throw matchException;
                                                                                                                                }
                                                                                                                                catch (MatchException matchException) {
                                                                                                                                    throw matchException;
                                                                                                                                }
                                                                                                                                qv_7 = this.Q.a(new Object[0]);
                                                                                                                                break block157;
                                                                                                                            }
                                                                                                                            qv_7 = nM.x.X.a(new Object[0]);
                                                                                                                        }
                                                                                                                        Object[] objectArray12 = new Object[5];
                                                                                                                        objectArray12[4] = l18;
                                                                                                                        objectArray12[3] = qv_7;
                                                                                                                        objectArray12[2] = (double)v22;
                                                                                                                        objectArray12[1] = (double)v20;
                                                                                                                        objectArray12[0] = callSite3;
                                                                                                                        q612.j(objectArray12);
                                                                                                                        if (this.T.isEmpty()) break block158;
                                                                                                                        string5 = String.format("%.1f", this.T.get(this.T.size() - 1));
                                                                                                                        Object[] objectArray13 = new Object[1];
                                                                                                                        objectArray13[0] = l17;
                                                                                                                        q611 = q6.a(objectArray13);
                                                                                                                        Object[] objectArray14 = new Object[1];
                                                                                                                        objectArray14[0] = l;
                                                                                                                        Object[] objectArray15 = new Object[1];
                                                                                                                        objectArray15[0] = l17;
                                                                                                                        Object[] objectArray16 = new Object[2];
                                                                                                                        objectArray16[1] = string5;
                                                                                                                        objectArray16[0] = l20;
                                                                                                                        v32 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray14, (long)-9129062782000685416L, (long)l12) + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l12) - (double)nM.x.C.a(new Object[0]).intValue() * StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12) - q6.a(objectArray15).f(objectArray16);
                                                                                                                        Object[] objectArray17 = new Object[1];
                                                                                                                        objectArray17[0] = l10;
                                                                                                                        try {
                                                                                                                            v34 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray17, (long)-9061550572622596681L, (long)l12) + (double)nM.x.D.a(new Object[0]).intValue() * StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12);
                                                                                                                            if (!this.L.a().booleanValue()) break block138;
                                                                                                                        }
                                                                                                                        catch (MatchException matchException) {
                                                                                                                            throw matchException;
                                                                                                                        }
                                                                                                                        catch (MatchException matchException) {
                                                                                                                            throw matchException;
                                                                                                                        }
                                                                                                                        qv_6 = this.Q.a(new Object[0]);
                                                                                                                        break block159;
                                                                                                                    }
                                                                                                                    qv_6 = nM.x.X.a(new Object[0]);
                                                                                                                }
                                                                                                                Object[] objectArray18 = new Object[5];
                                                                                                                objectArray18[4] = l18;
                                                                                                                objectArray18[3] = qv_6;
                                                                                                                objectArray18[2] = (double)v34;
                                                                                                                objectArray18[1] = (double)v32;
                                                                                                                objectArray18[0] = string5;
                                                                                                                q611.j(objectArray18);
                                                                                                            }
                                                                                                            Object[] objectArray19 = new Object[1];
                                                                                                            objectArray19[0] = l;
                                                                                                            var32_25 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray19, (long)-9129062782000685416L, (long)l12) + (double)nM.x.C.a(new Object[0]).intValue() * StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12);
                                                                                                            d10 = (double)(nM.x.D.a(new Object[0]) * 2) * StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12);
                                                                                                            Object[] objectArray20 = new Object[1];
                                                                                                            objectArray20[0] = l17;
                                                                                                            q610 = q6.a(objectArray20);
                                                                                                            try {
                                                                                                                if (!this.L.a().booleanValue()) break block139;
                                                                                                            }
                                                                                                            catch (MatchException matchException) {
                                                                                                                throw matchException;
                                                                                                            }
                                                                                                            catch (MatchException matchException) {
                                                                                                                throw matchException;
                                                                                                            }
                                                                                                            bl5 = this.S.a();
                                                                                                            break block160;
                                                                                                        }
                                                                                                        bl5 = nM.x.Z.a();
                                                                                                    }
                                                                                                    Object[] objectArray21 = new Object[2];
                                                                                                    objectArray21[1] = l19;
                                                                                                    objectArray21[0] = (boolean)bl5;
                                                                                                    var34_26 = (reference)(d10 + q610.g(objectArray21));
                                                                                                    var38_27 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)l12) - var34_26 - (double)nM.x.D.a(new Object[0]).intValue() * StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12);
                                                                                                    Object[] objectArray22 = new Object[1];
                                                                                                    objectArray22[0] = l10;
                                                                                                    var34_26 += StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray22, (long)-9061550572622596681L, (long)l12);
                                                                                                    Object[] objectArray23 = new Object[1];
                                                                                                    objectArray23[0] = l17;
                                                                                                    try {
                                                                                                        Object[] objectArray24 = new Object[1];
                                                                                                        objectArray24[0] = d * 0.3;
                                                                                                        q6.a(objectArray23).m(objectArray24);
                                                                                                        if (this.T.isEmpty()) break block140;
                                                                                                    }
                                                                                                    catch (MatchException matchException) {
                                                                                                        throw matchException;
                                                                                                    }
                                                                                                    catch (MatchException matchException) {
                                                                                                        throw matchException;
                                                                                                    }
                                                                                                    Object[] objectArray25 = new Object[1];
                                                                                                    objectArray25[0] = l17;
                                                                                                    q69 = q6.a(objectArray25);
                                                                                                    string4 = String.format("%.1f", (double)callSite2);
                                                                                                    v55 = var32_25 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12);
                                                                                                    v56 = var34_26 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12);
                                                                                                    kk_ kk_3 = this;
                                                                                                    if (!kk_3.L.a().booleanValue()) break block141;
                                                                                                    qv_5 = this.R.a(new Object[0]);
                                                                                                    break block161;
                                                                                                }
                                                                                                qv_5 = nM.x.Y.a(new Object[0]);
                                                                                            }
                                                                                            Object[] objectArray26 = new Object[5];
                                                                                            objectArray26[4] = l18;
                                                                                            objectArray26[3] = qv_5;
                                                                                            objectArray26[2] = (double)v56;
                                                                                            objectArray26[1] = (double)v55;
                                                                                            objectArray26[0] = string4;
                                                                                            q69.j(objectArray26);
                                                                                            Object[] objectArray27 = new Object[1];
                                                                                            objectArray27[0] = l17;
                                                                                            q67 = q6.a(objectArray27);
                                                                                            string3 = String.format("%.1f", (double)callSite);
                                                                                            v65 = var32_25 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12);
                                                                                            v66 = var34_26 + var38_27 - StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12);
                                                                                            Object[] objectArray28 = new Object[1];
                                                                                            objectArray28[0] = l17;
                                                                                            q68 = q6.a(objectArray28);
                                                                                            try {
                                                                                                if (!this.L.a().booleanValue()) break block142;
                                                                                            }
                                                                                            catch (MatchException matchException) {
                                                                                                throw matchException;
                                                                                            }
                                                                                            catch (MatchException matchException) {
                                                                                                throw matchException;
                                                                                            }
                                                                                            bl4 = this.S.a();
                                                                                            break block162;
                                                                                        }
                                                                                        bl4 = nM.x.Z.a();
                                                                                    }
                                                                                    Object[] objectArray29 = new Object[2];
                                                                                    objectArray29[1] = l19;
                                                                                    objectArray29[0] = (boolean)bl4;
                                                                                    v73 = v66 - q68.g(objectArray29);
                                                                                    try {
                                                                                        if (!this.L.a().booleanValue()) break block143;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw matchException;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw matchException;
                                                                                    }
                                                                                    qv_4 = this.R.a(new Object[0]);
                                                                                    break block163;
                                                                                }
                                                                                qv_4 = nM.x.Y.a(new Object[0]);
                                                                            }
                                                                            Object[] objectArray30 = new Object[5];
                                                                            objectArray30[4] = l18;
                                                                            objectArray30[3] = qv_4;
                                                                            objectArray30[2] = (double)v73;
                                                                            objectArray30[1] = (double)v65;
                                                                            objectArray30[0] = string3;
                                                                            q67.j(objectArray30);
                                                                            break block164;
                                                                        }
                                                                        Object[] objectArray31 = new Object[1];
                                                                        objectArray31[0] = l17;
                                                                        q66 = q6.a(objectArray31);
                                                                        v80 = var32_25 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12);
                                                                        v81 = var34_26 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12);
                                                                        try {
                                                                            if (!this.L.a().booleanValue()) break block144;
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw matchException;
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw matchException;
                                                                        }
                                                                        qv_3 = this.R.a(new Object[0]);
                                                                        break block165;
                                                                    }
                                                                    qv_3 = nM.x.Y.a(new Object[0]);
                                                                }
                                                                Object[] objectArray32 = new Object[5];
                                                                objectArray32[4] = l18;
                                                                objectArray32[3] = qv_3;
                                                                objectArray32[2] = (double)v81;
                                                                objectArray32[1] = (double)v80;
                                                                objectArray32[0] = "0";
                                                                q66.j(objectArray32);
                                                                Object[] objectArray33 = new Object[1];
                                                                objectArray33[0] = l17;
                                                                q64 = q6.a(objectArray33);
                                                                v88 = var32_25 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12);
                                                                v89 = var34_26 + var38_27 - StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12);
                                                                Object[] objectArray34 = new Object[1];
                                                                objectArray34[0] = l17;
                                                                q65 = q6.a(objectArray34);
                                                                try {
                                                                    if (!this.L.a().booleanValue()) break block145;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw matchException;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw matchException;
                                                                }
                                                                bl3 = this.S.a();
                                                                break block166;
                                                            }
                                                            bl3 = nM.x.Z.a();
                                                        }
                                                        Object[] objectArray35 = new Object[2];
                                                        objectArray35[1] = l19;
                                                        objectArray35[0] = (boolean)bl3;
                                                        v96 = v89 - q65.g(objectArray35);
                                                        try {
                                                            if (!this.L.a().booleanValue()) break block146;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        qv_2 = this.R.a(new Object[0]);
                                                        break block167;
                                                    }
                                                    qv_2 = nM.x.Y.a(new Object[0]);
                                                }
                                                Object[] objectArray36 = new Object[5];
                                                objectArray36[4] = l18;
                                                objectArray36[3] = qv_2;
                                                objectArray36[2] = (double)v96;
                                                objectArray36[1] = (double)v88;
                                                objectArray36[0] = "0";
                                                q64.j(objectArray36);
                                            }
                                            Object[] objectArray37 = new Object[1];
                                            objectArray37[0] = l17;
                                            q63 = q6.a(objectArray37);
                                            string2 = String.format("%.1f", (double)callSite2);
                                            try {
                                                if (!this.L.a().booleanValue()) break block147;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            bl2 = this.S.a();
                                            break block168;
                                        }
                                        bl2 = nM.x.Z.a();
                                    }
                                    Object[] objectArray38 = new Object[3];
                                    objectArray38[2] = (boolean)bl2;
                                    objectArray38[1] = string2;
                                    objectArray38[0] = l16;
                                    d9 = q63.e(objectArray38);
                                    Object[] objectArray39 = new Object[1];
                                    objectArray39[0] = l17;
                                    q62 = q6.a(objectArray39);
                                    string = String.format("%.1f", (double)callSite);
                                    try {
                                        if (!this.L.a().booleanValue()) break block148;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    bl = this.S.a();
                                    break block169;
                                }
                                bl = nM.x.Z.a();
                            }
                            Object[] objectArray40 = new Object[3];
                            objectArray40[2] = (boolean)bl;
                            objectArray40[1] = string;
                            objectArray40[0] = l16;
                            var32_25 += Math.max(d9, q62.e(objectArray40)) + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12) * 2.0;
                            Object[] objectArray41 = new Object[1];
                            objectArray41[0] = l17;
                            Object[] objectArray42 = new Object[1];
                            objectArray42[0] = d;
                            q6.a(objectArray41).m(objectArray42);
                            Object[] objectArray43 = new Object[1];
                            objectArray43[0] = l;
                            var36_28 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l12) - (var32_25 - StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray43, (long)-9129062782000685416L, (long)l12)) - (double)nM.x.C.a(new Object[0]).intValue() * StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12);
                            break block170;
                        }
                        Object[] objectArray44 = new Object[1];
                        objectArray44[0] = l;
                        var32_25 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray44, (long)-9129062782000685416L, (long)l12) + (double)nM.x.C.a(new Object[0]).intValue() * StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12);
                        Object[] objectArray45 = new Object[1];
                        objectArray45[0] = l10;
                        var34_26 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray45, (long)-9061550572622596681L, (long)l12) + (double)nM.x.D.a(new Object[0]).intValue() * StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12);
                        var36_28 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l12) - (double)nM.x.C.a(new Object[0]).intValue() * StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12) * 2.0;
                        var38_27 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)l12) - (double)nM.x.D.a(new Object[0]).intValue() * StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l12) * 2.0;
                    }
                    try {
                        if (this.T.size() < 2) break block149;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    reference cfr_temp_0 = var44_20 - 0.0;
                    reference v123 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
                    if (v123 <= 0) break block149;
                    d = -1.0;
                    Object object = -1.0;
                    double d11 = -1.0;
                    for (int i = 0; i < this.T.size(); ++i) {
                        Object object2;
                        double d12;
                        double d13;
                        block150: {
                            qv_ qv_8;
                            block171: {
                                block151: {
                                    block152: {
                                        double d14;
                                        d13 = (Double)this.T.get(i);
                                        d12 = (double)i / (double)(this.T.size() - 1) * var36_28 + var32_25;
                                        object2 = var34_26 + var38_27 - (d13 - callSite) / var44_20 * var38_27;
                                        d12 = Mth.clamp(d12, (double)var32_25, (double)(var32_25 + var36_28));
                                        object2 = Mth.clamp((double)object2, (double)var34_26, (double)(var34_26 + var38_27));
                                        try {
                                            double d15 = d - -1.0;
                                            d14 = d15 == 0.0 ? 0 : (d15 > 0.0 ? 1 : -1);
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        if (d14 == false) break block150;
                                        double d16 = object;
                                        if (d16 == -1.0) break block150;
                                        double d17 = (d13 - callSite) / var44_20 - 0.5;
                                        double d18 = d17 == 0.0 ? 0 : (d17 > 0.0 ? 1 : -1);
                                        if (d18 <= 0) break block151;
                                        kk_ kk_4 = this;
                                        if (!kk_4.L.a().booleanValue()) break block152;
                                        qv_8 = this.N.a(new Object[0]);
                                        break block171;
                                    }
                                    qv_8 = nM.x.U.a(new Object[0]);
                                    break block171;
                                }
                                qv_8 = this.L.a() != false ? this.O.a(new Object[0]) : nM.x.V.a(new Object[0]);
                            }
                            qv_ qv_9 = qv_8;
                            Object[] objectArray46 = new Object[6];
                            objectArray46[5] = qv_9;
                            objectArray46[4] = (double)object2;
                            objectArray46[3] = d12;
                            objectArray46[2] = object;
                            objectArray46[1] = l15;
                            objectArray46[0] = d;
                            qj_.l(objectArray46);
                        }
                        d = d12;
                        object = object2;
                        d11 = d13;
                    }
                    break block172;
                }
                try {
                    kk_2 = this;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                qv_ qv_10 = kk_2.L.a() != false ? this.O.a(new Object[0]) : nM.x.V.a(new Object[0]);
                Object[] objectArray47 = new Object[6];
                objectArray47[5] = qv_10;
                objectArray47[4] = (double)(var34_26 + var38_27);
                objectArray47[3] = (double)(var32_25 + var36_28);
                objectArray47[2] = (double)(var34_26 + var38_27);
                objectArray47[1] = l15;
                objectArray47[0] = (double)var32_25;
                qj_.l(objectArray47);
            }
            if (nM.x.ac.a().booleanValue()) {
                boolean bl;
                try {
                    bl = this.y.a();
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (!bl) break block153;
                boolean bl8 = nM.x.aa.a();
                if (!bl8) break block153;
                Object[] objectArray48 = new Object[1];
                objectArray48[0] = l;
                Object[] objectArray49 = new Object[1];
                objectArray49[0] = l10;
                Object[] objectArray50 = new Object[1];
                objectArray50[0] = l14;
                Object[] objectArray51 = new Object[7];
                objectArray51[6] = l13;
                objectArray51[5] = Float.valueOf(1.0f);
                objectArray51[4] = qx_.a.b.a(objectArray50);
                objectArray51[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)l12);
                objectArray51[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l12);
                objectArray51[1] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray49, (long)-9061550572622596681L, (long)l12);
                objectArray51[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray48, (long)-9129062782000685416L, (long)l12);
                qb_.a.r(objectArray51);
            }
        }
        if (this.y.a() == false) return;
        if (nM.x.aa.a() == false) return;
        Object[] objectArray52 = new Object[1];
        objectArray52[0] = l;
        Object[] objectArray53 = new Object[1];
        objectArray53[0] = l10;
        Object[] objectArray54 = new Object[6];
        objectArray54[5] = nM.x.ab.a(new Object[0]);
        objectArray54[4] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)l12);
        objectArray54[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l12);
        objectArray54[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray53, (long)-9061550572622596681L, (long)l12);
        objectArray54[1] = l11;
        objectArray54[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray52, (long)-9129062782000685416L, (long)l12);
        qj_.g(objectArray54);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double p(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v6 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        Object var5_4 = null;
        Object var7_5 = null;
        Object var8_6 = null;
        block11: {
            var2_2 = (Long)var1_1[0];
            var2_2 = kk_.Z ^ var2_2;
            var4_3 = StringDecryptor.a("r", (long)2136924840818219064L, (long)var2_2);
            if (this.K.a().booleanValue()) {
                return 0.0;
            }
            var5_4 = 1.7976931348623157E308;
            var7_5 = this.T.iterator();
            while (var7_5.hasNext()) {
                block13: {
                    block14: {
                        block12: {
                            v0 = var8_6 = ((Double)var7_5.next()).doubleValue();
                            v1 = var4_3;
                            if (var2_2 <= 0L) { /* pseudo: GOTO lbl16 */ }
                            if (v1 == false) break block11;
                            try {
                                v1 = var4_3;
lbl16:
                                // 2 sources

                                if (v1 == false) break block12;
                            }
                            catch (MatchException v2) {
                                throw v2;
                            }
                            catch (MatchException v3) {
                                throw v3;
                            }
                            cfr_temp_0 = v0 - var5_4;
                            v4 /* !! */  = (CallSite)(cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1));
                            if (var2_2 <= 0L) break block13;
                            if (v4 /* !! */  >= 0) break block14;
                            v6 = var8_6;
                        }
                        var5_4 = v6;
                    }
                    v4 /* !! */  = var4_3;
                }
                if (v4 /* !! */  != false) continue;
            }
            v0 = var5_4;
        }
        return v0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double q(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v6 = null;
        long var2_2 = 0L;
        Object var4_4 = null;
        Object var5_3 = null;
        Object var7_5 = null;
        Object var8_6 = null;
        block9: {
            var2_2 = (Long)var1_1[0];
            var2_2 = kk_.Z ^ var2_2;
            var5_3 = 0.0;
            var4_4 = StringDecryptor.a("r", (long)-8619597229722617493L, (long)var2_2);
            var7_5 = this.T.iterator();
            while (var7_5.hasNext()) {
                block11: {
                    block12: {
                        block10: {
                            v0 = var8_6 = ((Double)var7_5.next()).doubleValue();
                            v1 = var4_4;
                            if (var2_2 <= 0L) { /* pseudo: GOTO lbl14 */ }
                            if (v1 != false) break block9;
                            try {
                                v1 = var4_4;
lbl14:
                                // 2 sources

                                if (v1 != false) break block10;
                            }
                            catch (MatchException v2) {
                                throw v2;
                            }
                            catch (MatchException v3) {
                                throw v3;
                            }
                            cfr_temp_0 = v0 - var5_3;
                            v4 /* !! */  = (CallSite)(cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1));
                            if (var2_2 < 0L) break block11;
                            if (v4 /* !! */  <= 0) break block12;
                            v6 = var8_6;
                        }
                        var5_3 = v6;
                    }
                    v4 /* !! */  = var4_4;
                }
                if (v4 /* !! */  == false) continue;
            }
            v0 = var5_3;
        }
        return v0;
    }

    public double r(Object[] objectArray) {
        return nM.x.A.a(new Object[0]) * this.x.a(new Object[0]);
    }

    private static String c(byte[] byArray) {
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

