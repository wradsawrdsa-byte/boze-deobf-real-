/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.kf_;
import dev.boze.client.nM;
import dev.boze.client.oO;
import dev.boze.client.od_;
import dev.boze.client.q6;
import dev.boze.client.qb_;
import dev.boze.client.qj_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import java.lang.invoke.CallSite;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class kK
extends kf_ {
    private final BooleanOption K;
    private final rt_ L;
    private final rt_ M;
    private final rt_ N;
    private final rt_ O;
    private final rt_ P;
    private final rt_ Q;
    private final BooleanOption R;
    private final DoubleOption S;
    public static final kK T;
    public float U;
    private static final long V;
    private static final Map Y;

    public kK() {
        long l;
        long l10 = l = V ^ 0x470828492280L;
        long l11 = l10 ^ 0x19313E0D6B55L;
        long l12 = l10 ^ 0x6068E5A2F080L;
        long l13 = l10 ^ 0x59FB8E20E876L;
        long l14 = l10 ^ 0x7FF76F0E6696L;
        int n = (int)(l14 >>> 48);
        int n10 = (int)(l14 << 16 >>> 32);
        int n11 = (int)(l14 << 48 >>> 48);
        long l15 = l10 ^ 0x5971DACA1CC9L;
        super("Binds", "Shows a list of module binds", ModuleCategory.Hud, 0.0, 0.0, (short)n, 1, n10, 40.0, (short)n11, 40.0);
        this.K = new BooleanOption("Custom", false, "Use custom theme settings");
        this.L = new rt_(l11, "OffText", qx_.f, "Text color for enabled modules", (Option)this.K);
        this.M = new rt_(l11, "OffBind", qx_.f, "Bind color for enabled modules", (Option)this.K);
        this.N = new rt_(l11, "OffBrackets", qx_.O, "Info color for enabled modules", (Option)this.K);
        this.O = new rt_(l11, "OnText", qx_.g, "Text color for disabled modules", (Option)this.K);
        this.P = new rt_(l11, "OnBind", qx_.g, "Bind color for disabled modules", (Option)this.K);
        this.Q = new rt_(l11, "OnBrackets", qx_.O, "Info color for disabled modules", (Option)this.K);
        this.R = new BooleanOption("Shadow", false, l13, "Text shadow", (Option)this.K);
        this.S = new DoubleOption("Spacing", 1.5, 0.0, 3.0, 0.1, "Spacing between lines", l15, this.K);
        this.U = 0.0f;
        Object[] objectArray = new Object[2];
        objectArray[1] = l12;
        objectArray[0] = true;
        this.n(objectArray);
        this.C(new Object[]{true});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        Object object;
        CallSite callSite;
        int[] nArray;
        int[] nArray2;
        long l;
        block29: {
            Object object2;
            CallSite callSite2;
            block28: {
                l = (Long)objectArray[0];
                GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                nArray2 = new int[]{0};
                nArray = new int[]{1};
                callSite2 = StringDecryptor.a("r", (long)-8943191425606346266L, (long)l);
                object2 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l);
                if (callSite2 != null) {
                    block25: {
                        block24: {
                            try {
                                if (object2 == true) break block24;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            CallSite callSite3 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l);
                            if (callSite3 != 2) break block25;
                        }
                        object2 = true;
                        break block28;
                    }
                    object2 = false;
                }
            }
            callSite = object2;
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l);
            if (callSite2 != null) {
                block27: {
                    block26: {
                        try {
                            if (object == 2) break block26;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        CallSite callSite4 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l);
                        if (callSite4 != 4) break block27;
                    }
                    object = true;
                    break block29;
                }
                object = false;
            }
        }
        CallSite callSite5 = object;
        List list = ((od_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-8974996175908465132L, (long)l))).a.stream().filter(module -> {
            long l = V ^ 0x6ECDC7401DA4L;
            long l10 = l ^ 0x7DA31EAA9DFBL;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            return module.i.a(objectArray);
        }).filter(module -> {
            boolean bl;
            block3: {
                block2: {
                    long l = V ^ 0x2D06ACC5E484L;
                    String string = oO.b();
                    if (module.s(new Object[0])) break block2;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            return bl;
        }).collect(Collectors.toList());
        this.U = (float)list.stream().mapToDouble(module -> {
            Boolean bl;
            CallSite callSite;
            q6 q62;
            long l;
            block6: {
                block5: {
                    long l10;
                    long l11 = l10 = V ^ 0x3F827E86C42BL;
                    long l12 = l11 ^ 0x6B49802CCD9L;
                    long l13 = l11 ^ 0x4E34E2C452A7L;
                    l = l11 ^ 0xC9B9C4AE9E2L;
                    String string = oO.b();
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l13;
                    q62 = q6.a(objectArray);
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = module;
                    objectArray2[0] = l12;
                    callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)1288349348797586795L, (long)l10);
                    try {
                        if (!this.K.a().booleanValue()) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = this.R.a();
                    break block6;
                }
                bl = nM.x.M.a();
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = (boolean)bl;
            objectArray[1] = callSite;
            objectArray[0] = l;
            return q62.e(objectArray);
        }).max().orElse(0.0);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = (double)this.U;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-9086459215521021660L, (long)l);
        CallSite callSite6 = callSite;
        kK kK2 = this;
        int[] nArray3 = nArray;
        CallSite callSite7 = callSite5;
        int[] nArray4 = nArray2;
        kK kK3 = this;
        list.stream().sorted(Comparator.comparingDouble(arg_0 -> kK2.lambda$onRender$3((boolean)callSite6, arg_0))).forEach(arg_0 -> kK3.lambda$onRender$4(nArray4, (boolean)callSite7, nArray3, arg_0));
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = (double)nArray2[0];
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-8998889138698315926L, (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private String a(Object[] objectArray) {
        Module module;
        long l;
        block5: {
            Module module2;
            block6: {
                module2 = (Module)objectArray[0];
                l = (Long)objectArray[1];
                l = V ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)-3488310343990159982L, (long)l);
                module = module2;
                if (callSite == null) break block5;
                if (module != nM.x) break block6;
                return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kK.a>";
            }
            module = module2;
        }
        CallSite callSite = StringDecryptor.a("\u00fd", (Object)module, (long)-3668079492462731400L, (long)l);
        return callSite;
    }

    private String c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Module module = (Module)objectArray[1];
        long l10 = (l = V ^ l) ^ 0x5A6B91B912CBL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = module;
        return (String)((Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)1019940380315342139L, (long)l)) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/kK.c>" + module.i.toString() + "]";
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$onRender$4(int[] nArray, boolean bl, int[] nArray2, Module module) {
        Double d;
        double d9;
        int n;
        block135: {
            block118: {
                Boolean bl2;
                q6 q62;
                long l;
                block134: {
                    block117: {
                        long l10;
                        block126: {
                            Boolean bl3;
                            qv_ qv_2;
                            double d10;
                            double d11;
                            q6 q63;
                            Object object;
                            double d12;
                            double d13;
                            qv_ qv_3;
                            boolean bl4;
                            long l11;
                            block133: {
                                block116: {
                                    Boolean bl5;
                                    String string;
                                    q6 q64;
                                    double d14;
                                    boolean bl6;
                                    long l12;
                                    long l13;
                                    block132: {
                                        block115: {
                                            Boolean bl7;
                                            qv_ qv_4;
                                            double d15;
                                            double d16;
                                            String string2;
                                            q6 q65;
                                            double d17;
                                            long l14;
                                            long l15;
                                            long l16;
                                            block131: {
                                                block114: {
                                                    Boolean bl8;
                                                    String string3;
                                                    q6 q66;
                                                    double d18;
                                                    block130: {
                                                        block113: {
                                                            Boolean bl9;
                                                            qv_ qv_5;
                                                            double d19;
                                                            double d20;
                                                            String string4;
                                                            q6 q67;
                                                            block129: {
                                                                block112: {
                                                                    Boolean bl10;
                                                                    String string5;
                                                                    q6 q68;
                                                                    double d21;
                                                                    block128: {
                                                                        block111: {
                                                                            double d22;
                                                                            double d23;
                                                                            block127: {
                                                                                block110: {
                                                                                    Boolean bl11;
                                                                                    qv_ qv_6;
                                                                                    double d24;
                                                                                    double d25;
                                                                                    CallSite callSite;
                                                                                    q6 q69;
                                                                                    block125: {
                                                                                        block109: {
                                                                                            block123: {
                                                                                                double d26;
                                                                                                double d27;
                                                                                                int n10;
                                                                                                int n11;
                                                                                                long l17;
                                                                                                block124: {
                                                                                                    block108: {
                                                                                                        block106: {
                                                                                                            double d28;
                                                                                                            double d29;
                                                                                                            qj_ qj_2;
                                                                                                            long l18;
                                                                                                            long l19;
                                                                                                            block122: {
                                                                                                                block107: {
                                                                                                                    Double d30;
                                                                                                                    double d31;
                                                                                                                    block121: {
                                                                                                                        block105: {
                                                                                                                            Boolean bl12;
                                                                                                                            q6 q610;
                                                                                                                            block120: {
                                                                                                                                block104: {
                                                                                                                                    Boolean bl13;
                                                                                                                                    q6 q611;
                                                                                                                                    CallSite callSite2;
                                                                                                                                    block119: {
                                                                                                                                        block103: {
                                                                                                                                            long l20 = l16 = V ^ 0x7ADD9B857F8DL;
                                                                                                                                            long l21 = l20 ^ 0x43EB7D01777FL;
                                                                                                                                            l15 = l20 ^ 0x32F13A59B59EL;
                                                                                                                                            l19 = l20 ^ 0x6F74CA7F138CL;
                                                                                                                                            l17 = l20 ^ 0x2414419FB79CL;
                                                                                                                                            l13 = l20 ^ 0x4671BE88B221L;
                                                                                                                                            l10 = l20 ^ 0xB6B07C7E901L;
                                                                                                                                            l14 = l20 ^ 0x63C1F6F9FA93L;
                                                                                                                                            l11 = l20 ^ 0x4ED58FA12382L;
                                                                                                                                            l18 = l20 ^ 0x78E89B08967CL;
                                                                                                                                            l12 = l20 ^ 0x49C479495244L;
                                                                                                                                            l = l20 ^ 0x3244A91F6575L;
                                                                                                                                            bl6 = module.m(new Object[0]);
                                                                                                                                            String string6 = oO.b();
                                                                                                                                            Object[] objectArray = new Object[2];
                                                                                                                                            objectArray[1] = module;
                                                                                                                                            objectArray[0] = l21;
                                                                                                                                            callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-6176854324939053363L, (long)l16);
                                                                                                                                            Object[] objectArray2 = new Object[1];
                                                                                                                                            objectArray2[0] = l10;
                                                                                                                                            q611 = q6.a(objectArray2);
                                                                                                                                            try {
                                                                                                                                                if (!this.K.a().booleanValue()) break block103;
                                                                                                                                            }
                                                                                                                                            catch (MatchException matchException) {
                                                                                                                                                throw matchException;
                                                                                                                                            }
                                                                                                                                            catch (MatchException matchException) {
                                                                                                                                                throw matchException;
                                                                                                                                            }
                                                                                                                                            bl13 = this.R.a();
                                                                                                                                            break block119;
                                                                                                                                        }
                                                                                                                                        bl13 = nM.x.M.a();
                                                                                                                                    }
                                                                                                                                    Object[] objectArray = new Object[3];
                                                                                                                                    objectArray[2] = (boolean)bl13;
                                                                                                                                    objectArray[1] = callSite2;
                                                                                                                                    objectArray[0] = l12;
                                                                                                                                    d17 = q611.e(objectArray);
                                                                                                                                    Object[] objectArray3 = new Object[1];
                                                                                                                                    objectArray3[0] = l13;
                                                                                                                                    n11 = (int)this.g(objectArray3) + nArray[0];
                                                                                                                                    Object[] objectArray4 = new Object[1];
                                                                                                                                    objectArray4[0] = l10;
                                                                                                                                    q610 = q6.a(objectArray4);
                                                                                                                                    try {
                                                                                                                                        if (!this.K.a().booleanValue()) break block104;
                                                                                                                                    }
                                                                                                                                    catch (MatchException matchException) {
                                                                                                                                        throw matchException;
                                                                                                                                    }
                                                                                                                                    catch (MatchException matchException) {
                                                                                                                                        throw matchException;
                                                                                                                                    }
                                                                                                                                    bl12 = this.R.a();
                                                                                                                                    break block120;
                                                                                                                                }
                                                                                                                                bl12 = nM.x.M.a();
                                                                                                                            }
                                                                                                                            Object[] objectArray = new Object[2];
                                                                                                                            objectArray[1] = l;
                                                                                                                            objectArray[0] = (boolean)bl12;
                                                                                                                            d31 = q610.g(objectArray);
                                                                                                                            try {
                                                                                                                                if (!this.K.a().booleanValue()) break block105;
                                                                                                                            }
                                                                                                                            catch (MatchException matchException) {
                                                                                                                                throw matchException;
                                                                                                                            }
                                                                                                                            catch (MatchException matchException) {
                                                                                                                                throw matchException;
                                                                                                                            }
                                                                                                                            d30 = this.S.a(new Object[0]);
                                                                                                                            break block121;
                                                                                                                        }
                                                                                                                        d30 = nM.x.O.a(new Object[0]);
                                                                                                                    }
                                                                                                                    n10 = (int)(d31 + d30);
                                                                                                                    try {
                                                                                                                        if (!nM.x.ac.a().booleanValue()) break block106;
                                                                                                                    }
                                                                                                                    catch (MatchException matchException) {
                                                                                                                        throw matchException;
                                                                                                                    }
                                                                                                                    catch (MatchException matchException) {
                                                                                                                        throw matchException;
                                                                                                                    }
                                                                                                                    boolean bl14 = this.y.a();
                                                                                                                    if (!bl14) break block106;
                                                                                                                    boolean bl15 = nM.x.aa.a();
                                                                                                                    if (!bl15) break block106;
                                                                                                                    qj_2 = qb_.a;
                                                                                                                    Object[] objectArray = new Object[1];
                                                                                                                    objectArray[0] = l14;
                                                                                                                    d29 = this.d(objectArray);
                                                                                                                    if (!bl) break block107;
                                                                                                                    d28 = this.k(new Object[0]) - d17 - 4.0;
                                                                                                                    break block122;
                                                                                                                }
                                                                                                                d28 = 0.0;
                                                                                                            }
                                                                                                            Object[] objectArray = new Object[1];
                                                                                                            objectArray[0] = l19;
                                                                                                            Object[] objectArray5 = new Object[7];
                                                                                                            objectArray5[6] = l18;
                                                                                                            objectArray5[5] = Float.valueOf(1.0f);
                                                                                                            objectArray5[4] = qx_.a.b.a(objectArray);
                                                                                                            objectArray5[3] = (double)n10;
                                                                                                            objectArray5[2] = d17 + 4.0;
                                                                                                            objectArray5[1] = (double)n11;
                                                                                                            objectArray5[0] = d29 + d28;
                                                                                                            qj_2.r(objectArray5);
                                                                                                        }
                                                                                                        if (!this.y.a().booleanValue() || !nM.x.aa.a().booleanValue()) break block123;
                                                                                                        try {
                                                                                                            Object[] objectArray = new Object[1];
                                                                                                            objectArray[0] = l14;
                                                                                                            d27 = this.d(objectArray);
                                                                                                            if (!bl) break block108;
                                                                                                        }
                                                                                                        catch (MatchException matchException) {
                                                                                                            throw matchException;
                                                                                                        }
                                                                                                        catch (MatchException matchException) {
                                                                                                            throw matchException;
                                                                                                        }
                                                                                                        d26 = this.k(new Object[0]) - d17 - 4.0;
                                                                                                        break block124;
                                                                                                    }
                                                                                                    d26 = 0.0;
                                                                                                }
                                                                                                Object[] objectArray = new Object[6];
                                                                                                objectArray[5] = nM.x.ab.a(new Object[0]);
                                                                                                objectArray[4] = (double)n10;
                                                                                                objectArray[3] = d17 + 4.0;
                                                                                                objectArray[2] = (double)n11;
                                                                                                objectArray[1] = l17;
                                                                                                objectArray[0] = d27 + d26;
                                                                                                qj_.g(objectArray);
                                                                                            }
                                                                                            Object[] objectArray = new Object[1];
                                                                                            objectArray[0] = l10;
                                                                                            q69 = q6.a(objectArray);
                                                                                            Object[] objectArray6 = new Object[2];
                                                                                            objectArray6[1] = l15;
                                                                                            objectArray6[0] = module;
                                                                                            callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-6236668797635956114L, (long)l16);
                                                                                            Object[] objectArray7 = new Object[1];
                                                                                            objectArray7[0] = l14;
                                                                                            d25 = this.d(objectArray7) + (bl ? this.k(new Object[0]) - d17 - 2.0 : 2.0);
                                                                                            Object[] objectArray8 = new Object[1];
                                                                                            objectArray8[0] = l13;
                                                                                            d24 = this.g(objectArray8) + (double)nArray[0];
                                                                                            qv_6 = this.K.a().booleanValue() ? (bl6 ? this.O.a(new Object[0]) : this.L.a(new Object[0])) : nM.x.J.a(new Object[0]);
                                                                                            try {
                                                                                                if (!this.K.a().booleanValue()) break block109;
                                                                                            }
                                                                                            catch (MatchException matchException) {
                                                                                                throw matchException;
                                                                                            }
                                                                                            catch (MatchException matchException) {
                                                                                                throw matchException;
                                                                                            }
                                                                                            bl11 = this.R.a();
                                                                                            break block125;
                                                                                        }
                                                                                        bl11 = nM.x.M.a();
                                                                                    }
                                                                                    bl4 = bl11;
                                                                                    qv_3 = qv_6;
                                                                                    d13 = d24;
                                                                                    d12 = d25;
                                                                                    object = callSite;
                                                                                    Object[] objectArray = new Object[6];
                                                                                    objectArray[5] = bl4;
                                                                                    objectArray[4] = qv_3;
                                                                                    objectArray[3] = d13;
                                                                                    objectArray[2] = d12;
                                                                                    objectArray[1] = object;
                                                                                    objectArray[0] = l11;
                                                                                    q69.i(objectArray);
                                                                                    if (module.i.toString().isEmpty()) break block126;
                                                                                    try {
                                                                                        Object[] objectArray9 = new Object[1];
                                                                                        objectArray9[0] = l10;
                                                                                        q67 = q6.a(objectArray9);
                                                                                        string4 = "[";
                                                                                        Object[] objectArray10 = new Object[1];
                                                                                        objectArray10[0] = l14;
                                                                                        d23 = this.d(objectArray10);
                                                                                        if (!bl) break block110;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw matchException;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw matchException;
                                                                                    }
                                                                                    d22 = this.k(new Object[0]) - d17 - 2.0;
                                                                                    break block127;
                                                                                }
                                                                                d22 = 2.0;
                                                                            }
                                                                            d21 = d23 + d22;
                                                                            Object[] objectArray = new Object[1];
                                                                            objectArray[0] = l10;
                                                                            q68 = q6.a(objectArray);
                                                                            Object[] objectArray11 = new Object[2];
                                                                            objectArray11[1] = l15;
                                                                            objectArray11[0] = module;
                                                                            string5 = (String)((Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray11, (long)-6236668797635956114L, (long)l16)) + " ";
                                                                            try {
                                                                                if (!this.K.a().booleanValue()) break block111;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw matchException;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw matchException;
                                                                            }
                                                                            bl10 = this.R.a();
                                                                            break block128;
                                                                        }
                                                                        bl10 = nM.x.M.a();
                                                                    }
                                                                    Object[] objectArray = new Object[3];
                                                                    objectArray[2] = (boolean)bl10;
                                                                    objectArray[1] = string5;
                                                                    objectArray[0] = l12;
                                                                    d20 = d21 + q68.e(objectArray);
                                                                    Object[] objectArray12 = new Object[1];
                                                                    objectArray12[0] = l13;
                                                                    d19 = this.g(objectArray12) + (double)nArray[0];
                                                                    qv_5 = this.K.a().booleanValue() ? (bl6 ? this.Q.a(new Object[0]) : this.N.a(new Object[0])) : nM.x.L.a(new Object[0]);
                                                                    try {
                                                                        if (!this.K.a().booleanValue()) break block112;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw matchException;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw matchException;
                                                                    }
                                                                    bl9 = this.R.a();
                                                                    break block129;
                                                                }
                                                                bl9 = nM.x.M.a();
                                                            }
                                                            bl4 = bl9;
                                                            qv_3 = qv_5;
                                                            d13 = d19;
                                                            d12 = d20;
                                                            object = string4;
                                                            Object[] objectArray = new Object[6];
                                                            objectArray[5] = bl4;
                                                            objectArray[4] = qv_3;
                                                            objectArray[3] = d13;
                                                            objectArray[2] = d12;
                                                            objectArray[1] = object;
                                                            objectArray[0] = l11;
                                                            q67.i(objectArray);
                                                            Object[] objectArray13 = new Object[1];
                                                            objectArray13[0] = l10;
                                                            q65 = q6.a(objectArray13);
                                                            string2 = module.i.toString();
                                                            Object[] objectArray14 = new Object[1];
                                                            objectArray14[0] = l14;
                                                            d18 = this.d(objectArray14) + (bl ? this.k(new Object[0]) - d17 - 2.0 : 2.0);
                                                            Object[] objectArray15 = new Object[1];
                                                            objectArray15[0] = l10;
                                                            q66 = q6.a(objectArray15);
                                                            Object[] objectArray16 = new Object[2];
                                                            objectArray16[1] = l15;
                                                            objectArray16[0] = module;
                                                            string3 = (String)((Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray16, (long)-6236668797635956114L, (long)l16)) + " [";
                                                            try {
                                                                if (!this.K.a().booleanValue()) break block113;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            bl8 = this.R.a();
                                                            break block130;
                                                        }
                                                        bl8 = nM.x.M.a();
                                                    }
                                                    Object[] objectArray = new Object[3];
                                                    objectArray[2] = (boolean)bl8;
                                                    objectArray[1] = string3;
                                                    objectArray[0] = l12;
                                                    d16 = d18 + q66.e(objectArray);
                                                    Object[] objectArray17 = new Object[1];
                                                    objectArray17[0] = l13;
                                                    d15 = this.g(objectArray17) + (double)nArray[0];
                                                    qv_4 = this.K.a().booleanValue() ? (bl6 ? this.P.a(new Object[0]) : this.M.a(new Object[0])) : nM.x.K.a(new Object[0]);
                                                    try {
                                                        if (!this.K.a().booleanValue()) break block114;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    bl7 = this.R.a();
                                                    break block131;
                                                }
                                                bl7 = nM.x.M.a();
                                            }
                                            bl4 = bl7;
                                            qv_3 = qv_4;
                                            d13 = d15;
                                            d12 = d16;
                                            object = string2;
                                            Object[] objectArray = new Object[6];
                                            objectArray[5] = bl4;
                                            objectArray[4] = qv_3;
                                            objectArray[3] = d13;
                                            objectArray[2] = d12;
                                            objectArray[1] = object;
                                            objectArray[0] = l11;
                                            q65.i(objectArray);
                                            Object[] objectArray18 = new Object[1];
                                            objectArray18[0] = l10;
                                            q63 = q6.a(objectArray18);
                                            Object[] objectArray19 = new Object[1];
                                            objectArray19[0] = l14;
                                            d14 = this.d(objectArray19) + (bl ? this.k(new Object[0]) - d17 - 2.0 : 2.0);
                                            Object[] objectArray20 = new Object[1];
                                            objectArray20[0] = l10;
                                            q64 = q6.a(objectArray20);
                                            Object[] objectArray21 = new Object[2];
                                            objectArray21[1] = l15;
                                            objectArray21[0] = module;
                                            string = (String)((Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray21, (long)-6236668797635956114L, (long)l16)) + " [" + module.i.toString();
                                            try {
                                                if (!this.K.a().booleanValue()) break block115;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            bl5 = this.R.a();
                                            break block132;
                                        }
                                        bl5 = nM.x.M.a();
                                    }
                                    Object[] objectArray = new Object[3];
                                    objectArray[2] = (boolean)bl5;
                                    objectArray[1] = string;
                                    objectArray[0] = l12;
                                    d11 = d14 + q64.e(objectArray);
                                    Object[] objectArray22 = new Object[1];
                                    objectArray22[0] = l13;
                                    d10 = this.g(objectArray22) + (double)nArray[0];
                                    qv_2 = this.K.a().booleanValue() ? (bl6 ? this.Q.a(new Object[0]) : this.N.a(new Object[0])) : nM.x.L.a(new Object[0]);
                                    try {
                                        if (!this.K.a().booleanValue()) break block116;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    bl3 = this.R.a();
                                    break block133;
                                }
                                bl3 = nM.x.M.a();
                            }
                            bl4 = bl3;
                            qv_3 = qv_2;
                            d13 = d10;
                            d12 = d11;
                            object = "]";
                            Object[] objectArray = new Object[6];
                            objectArray[5] = bl4;
                            objectArray[4] = qv_3;
                            objectArray[3] = d13;
                            objectArray[2] = d12;
                            objectArray[1] = object;
                            objectArray[0] = l11;
                            q63.i(objectArray);
                        }
                        n = nArray[0];
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        q62 = q6.a(objectArray);
                        try {
                            if (!this.K.a().booleanValue()) break block117;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl2 = this.R.a();
                        break block134;
                    }
                    bl2 = nM.x.M.a();
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = (boolean)bl2;
                d9 = q62.g(objectArray);
                try {
                    if (!this.K.a().booleanValue()) break block118;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                d = this.S.a(new Object[0]);
                break block135;
            }
            d = nM.x.O.a(new Object[0]);
        }
        nArray[0] = n + (int)(d9 + d);
        nArray2[0] = nArray2[0] + 1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ double lambda$onRender$3(boolean bl, Module module) {
        Boolean bl2;
        CallSite callSite;
        q6 q62;
        double d;
        long l;
        block17: {
            block14: {
                long l10;
                long l11;
                long l12;
                block15: {
                    Boolean bl3;
                    CallSite callSite2;
                    q6 q63;
                    block16: {
                        block13: {
                            BooleanOption booleanOption;
                            long l13 = l12 = V ^ 0x1A85CD4DEBF7L;
                            l11 = l13 ^ 0x23B32BC9E305L;
                            l10 = l13 ^ 0x6B33510F7D7BL;
                            l = l13 ^ 0x299C2F81C63EL;
                            String string = oO.b();
                            if (!bl) break block15;
                            try {
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l10;
                                q63 = q6.a(objectArray);
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = module;
                                objectArray2[0] = l11;
                                callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)4484749529465533111L, (long)l12);
                                booleanOption = this.K;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (!booleanOption.a().booleanValue()) break block13;
                            bl3 = this.R.a();
                            break block16;
                        }
                        bl3 = nM.x.M.a();
                    }
                    Object[] objectArray = new Object[3];
                    objectArray[2] = (boolean)bl3;
                    objectArray[1] = callSite2;
                    objectArray[0] = l;
                    d = -q63.e(objectArray);
                    return d;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                q62 = q6.a(objectArray);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = module;
                objectArray3[0] = l11;
                callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)4484749529465533111L, (long)l12);
                try {
                    if (!this.K.a().booleanValue()) break block14;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl2 = this.R.a();
                break block17;
            }
            bl2 = nM.x.M.a();
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = (boolean)bl2;
        objectArray[1] = callSite;
        objectArray[0] = l;
        d = q62.e(objectArray);
        return d;
    }

    static {
        V = 47767936421930L;
        Y = new HashMap(13);
        T = new kK();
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

