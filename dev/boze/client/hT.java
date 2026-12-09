/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.addon.AddonModule;
import dev.boze.api.option.BindOption;
import dev.boze.api.option.ColorOption;
import dev.boze.api.option.ModeOption;
import dev.boze.api.option.Option;
import dev.boze.api.option.PageOption;
import dev.boze.api.option.ParentOption;
import dev.boze.api.option.RangeSliderOption;
import dev.boze.api.option.SliderOption;
import dev.boze.api.option.ToggleOption;
import dev.boze.api.utility.input.Bind;
import dev.boze.client.BooleanOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.df_;
import dev.boze.client.dv_;
import dev.boze.client.h0;
import dev.boze.client.h1;
import dev.boze.client.h2;
import dev.boze.client.h3;
import dev.boze.client.h9;
import dev.boze.client.hS;
import dev.boze.client.hU;
import dev.boze.client.hV;
import dev.boze.client.hW;
import dev.boze.client.hX;
import dev.boze.client.hY;
import dev.boze.client.hZ;
import dev.boze.client.i7;
import dev.boze.client.iD;
import dev.boze.client.nL;
import dev.boze.client.ti_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class hT
extends hS
implements MinecraftAccess {
    public final AddonModule i;
    private final double j;
    private final ArrayList k;
    private final Map m;
    private final i7[] n;
    public boolean o;
    public PageOption p;
    private boolean q;
    private Timer r;
    private double s;
    private double t;
    private double u;
    private double v;
    private double w;
    private double x;
    private static final long y = 101609667028654L;
    private static final Map C = new HashMap(13);

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public hT(AddonModule addonModule, hS hS2, double d, long l, double d9, double d10) {
        l = y ^ l;
        Object[] objectArray = new Object[1];
        objectArray[0] = (double)nL.d(new Object[0]);
        super(addonModule.getTitle(), hS2, d, d9, d10, hT.a(objectArray));
        this.k = new ArrayList();
        this.m = new HashMap();
        this.n = new i7[3];
        this.p = null;
        this.q = false;
        this.r = new Timer();
        this.i = addonModule;
        CallSite callSite = StringDecryptor.a("r", (long)8652428115247427459L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)8801396021445745677L, (long)l);
        double d11 = this.j = hT.a(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)l);
        hY hY2 = new hY(addonModule, (hS)this, d, d11, d10, hT.a(objectArray3));
        this.k.add(hY2);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)l);
        d11 += hT.a(objectArray4);
        for (Option option : addonModule.options) {
            Option option2;
            hU hU2;
            double d12 = a * 3.0;
            double d13 = d + d12;
            double d14 = d10 - d12;
            if (option instanceof ToggleOption) {
                ToggleOption toggleOption = (ToggleOption)option;
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)l);
                hU2 = new h3(toggleOption, (hS)this, d13, d11, d14, hT.a(objectArray5));
                this.k.add(hU2);
                this.m.put(toggleOption, hU2);
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)l);
                d11 += hT.a(objectArray6);
                continue;
            }
            if (option instanceof SliderOption) {
                SliderOption sliderOption = (SliderOption)option;
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = (double)(StringDecryptor.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)l) + 4);
                hU2 = new h2(sliderOption, (hS)this, d13, d11, d14, hT.a(objectArray7));
                this.k.add(hU2);
                this.m.put(sliderOption, hU2);
                Object[] objectArray8 = new Object[1];
                objectArray8[0] = (double)(StringDecryptor.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)l) + 4);
                d11 += hT.a(objectArray8);
                continue;
            }
            if (option instanceof RangeSliderOption) {
                RangeSliderOption rangeSliderOption = (RangeSliderOption)option;
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = (double)(StringDecryptor.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)l) + 4);
                hU2 = new h1(rangeSliderOption, (hS)this, d13, d11, d14, hT.a(objectArray9));
                this.k.add(hU2);
                this.m.put(rangeSliderOption, hU2);
                Object[] objectArray10 = new Object[1];
                objectArray10[0] = (double)(StringDecryptor.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)l) + 4);
                d11 += hT.a(objectArray10);
                continue;
            }
            if (option instanceof ModeOption) {
                ModeOption modeOption = (ModeOption)option;
                Object[] objectArray11 = new Object[1];
                objectArray11[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)l);
                hU2 = new hX(modeOption, (hS)this, d13, d11, d14, hT.a(objectArray11));
                this.k.add(hU2);
                this.m.put(modeOption, hU2);
                Object[] objectArray12 = new Object[1];
                objectArray12[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)l);
                d11 += hT.a(objectArray12);
                continue;
            }
            if (option instanceof PageOption) {
                PageOption pageOption = (PageOption)option;
                Object[] objectArray13 = new Object[1];
                objectArray13[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)l);
                hU2 = new hZ(pageOption, (hS)this, d13, d11, d14, hT.a(objectArray13));
                this.k.add(hU2);
                this.m.put(pageOption, hU2);
                Object[] objectArray14 = new Object[1];
                objectArray14[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)l);
                d11 += hT.a(objectArray14);
                continue;
            }
            if (option instanceof ParentOption) {
                ParentOption parentOption = (ParentOption)option;
                Object[] objectArray15 = new Object[1];
                objectArray15[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)l);
                hU2 = new h0(parentOption, (hS)this, d13, d11, d14, hT.a(objectArray15));
                this.k.add(hU2);
                this.m.put(parentOption, hU2);
                Object[] objectArray16 = new Object[1];
                objectArray16[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)l);
                d11 += hT.a(objectArray16);
                continue;
            }
            if (option instanceof BindOption) {
                BindOption bindOption = (BindOption)option;
                if (!bindOption.name.equals("Bind")) {
                    Object[] objectArray17 = new Object[1];
                    objectArray17[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)l);
                    hU2 = new hV(bindOption, (hS)this, d13, d11, d14, hT.a(objectArray17));
                    this.k.add(hU2);
                    this.m.put(bindOption, hU2);
                    Object[] objectArray18 = new Object[1];
                    objectArray18[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)l);
                    d11 += hT.a(objectArray18);
                    continue;
                }
            }
            try {
                option2 = option;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!(option2 instanceof ColorOption)) continue;
            ColorOption colorOption = (ColorOption)option;
            Object[] objectArray19 = new Object[1];
            objectArray19[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)l);
            hU2 = new hW(colorOption, (hS)this, d13, d11, d14, hT.a(objectArray19));
            this.k.add(hU2);
            this.m.put(colorOption, hU2);
            Object[] objectArray20 = new Object[1];
            objectArray20[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)l);
            d11 += hT.a(objectArray20);
        }
        AddonModule addonModule2 = addonModule;
        this.n[0] = new i7(dv_.POWER, () -> {
            boolean bl;
            AddonModule addonModule2;
            block3: {
                block2: {
                    long l = y ^ 0x7738F68CEED1L;
                    int[] nArray = h9.a();
                    try {
                        addonModule2 = addonModule2;
                        if (addonModule2.getState()) break block2;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            addonModule2.setState(bl);
            l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
        }, (BooleanOption)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)8659201576858681644L, (long)l)));
        AddonModule addonModule3 = addonModule;
        this.n[1] = new i7(dv_.TUNE, () -> {
            long l;
            long l10 = l = y ^ 0x9B16C8D671AL;
            long l11 = l10 ^ 0x57623A90B917L;
            long l12 = l10 ^ 0x272B792650A2L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l12;
            objectArray[0] = new iD(addonModule3, l11);
            wo.j.a(objectArray);
            hT.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
        }, (BooleanOption)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)8769775443716139516L, (long)l)));
        this.n[2] = new i7(this.o ? dv_.EXPAND_LESS : dv_.EXPAND_MORE, () -> {
            dv_ dv_2;
            boolean bl;
            block5: {
                block4: {
                    long l = y ^ 0x346506989D8AL;
                    int[] nArray = h9.a();
                    try {
                        hT hT2 = this;
                        if (this.o) break block4;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block5;
                }
                bl = false;
            }
            try {
                hT2.o = bl;
                i7 i72 = this.n[2];
                dv_2 = this.o ? dv_.EXPAND_LESS : dv_.EXPAND_MORE;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            i72.a = dv_2;
        }, (BooleanOption)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)8676384156507662865L, (long)l)));
    }

    private boolean g(Object[] objectArray) {
        boolean bl;
        block28: {
            block29: {
                hU hU2;
                CallSite callSite;
                block26: {
                    block27: {
                        block24: {
                            block25: {
                                block22: {
                                    block23: {
                                        block20: {
                                            block21: {
                                                block18: {
                                                    block19: {
                                                        Option option;
                                                        block16: {
                                                            Option option2;
                                                            block17: {
                                                                option2 = (Option)objectArray[0];
                                                                long l = (Long)objectArray[1];
                                                                l = y ^ l;
                                                                callSite = StringDecryptor.a("r", (long)10611041464784821L, (long)l);
                                                                option = option2;
                                                                if (callSite == null) break block16;
                                                                if (!(option instanceof PageOption)) break block17;
                                                                PageOption pageOption = (PageOption)option2;
                                                                boolean bl2 = this.p == pageOption;
                                                                return bl2;
                                                            }
                                                            option = this.m.get(option2);
                                                        }
                                                        hU2 = (hU)((Object)option);
                                                        bl = hU2 instanceof h0;
                                                        if (callSite == null) break block18;
                                                        if (!bl) break block19;
                                                        h0 h02 = (h0)hU2;
                                                        return h02.n;
                                                    }
                                                    bl = hU2 instanceof h3;
                                                }
                                                if (callSite == null) break block20;
                                                if (!bl) break block21;
                                                h3 h32 = (h3)hU2;
                                                return h32.o;
                                            }
                                            bl = hU2 instanceof h2;
                                        }
                                        if (callSite == null) break block22;
                                        if (!bl) break block23;
                                        h2 h22 = (h2)hU2;
                                        return h22.o;
                                    }
                                    bl = hU2 instanceof h1;
                                }
                                if (callSite == null) break block24;
                                if (!bl) break block25;
                                h1 h12 = (h1)hU2;
                                return h12.p;
                            }
                            bl = hU2 instanceof hX;
                        }
                        if (callSite == null) break block26;
                        if (!bl) break block27;
                        hX hX2 = (hX)hU2;
                        return hX2.n;
                    }
                    bl = hU2 instanceof hV;
                }
                if (callSite == null) break block28;
                if (!bl) break block29;
                hV hV2 = (hV)hU2;
                return hV2.o;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object[] v15 = new Object[0];
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v2 = null;
        Object v3 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object var10_7 = null;
        Object var2_2 = null;
        long var3_3 = 0L;
        long var5_4 = 0L;
        Object var7_5 = null;
        Object var8_6 = null;
        boolean var9_8 = false;
        block51: {
            block50: {
                var2_2 = (hS)var1_1[0];
                var3_3 = (Long)var1_1[1];
                var5_4 = (var3_3 = hT.y ^ var3_3) ^ 35799578564198L;
                var7_5 = StringDecryptor.a("r", (long)3525700898242602877L, (long)var3_3);
                if (var2_2 instanceof hU == false) return false;
                var8_6 = (hU)var2_2;
                if (var2_2 instanceof hY) {
                    try {
                        v0 = StringDecryptor.a("r", (Object)new Object[0], (long)3739788384449304128L, (long)var3_3);
                        v1 = df_.Bind;
                    }
                    catch (MatchException v2) {
                        throw v2;
                    }
                    catch (MatchException v3) {
                        throw v3;
                    }
                    if (v0 == v1) return false;
                    if (StringDecryptor.a("r", (Object)new Object[0], (long)3739788384449304128L, (long)var3_3) == df_.Icons) {
                        return false;
                    }
                }
                try {
                    if (this.p == null) break block50;
                }
                catch (MatchException v5) {
                    throw v5;
                }
                catch (MatchException v6) {
                    throw v6;
                }
                v7 = var2_2;
                if (v7 instanceof hZ) {
                }
                // pseudo: GOTO lbl_1000
                var10_7 = (hZ)var2_2;
                if (var10_7.m == this.p) {
                    v10 = true;
                } else lbl_1000:
                // 2 sources

                {
                    v10 = var9_8 = false;
                }
                if (!var9_8) {
                    try {
                        if (var8_6.i.getParent() != this.p) {
                            return false;
                        }
                        break block51;
                    }
                    catch (MatchException v11) {
                        throw v11;
                    }
                    catch (MatchException v12) {
                        throw v12;
                    }
                }
                break block51;
            }
            try {
                if (var8_6.i.getParent() instanceof PageOption) {
                    return false;
                }
            }
            catch (MatchException v13) {
                throw v13;
            }
            catch (MatchException v14) {
                throw v14;
            }
        }
        if (!var8_6.i.isVisible()) {
            return false;
        }
        if (var8_6.i.getParent() == null) return true;
        try {
            v15 = new Object[2];
            v15[1] = var5_4;
            v15[0] = var8_6.i.getParent();
            v16 = this.g(v15);
        }
        catch (MatchException v17) {
            throw v17;
        }
        catch (MatchException v18) {
            throw v18;
        }
        if (v16 != false) return true;
        return false;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [112[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    @Override
    public void b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        int n = (Integer)objectArray[3];
        long l10 = l ^ 0L;
        Iterator iterator = this.k.iterator();
        CallSite callSite = StringDecryptor.a("r", (long)-2468597421543372243L, (long)l);
        while (iterator.hasNext()) {
            hS hS2 = (hS)iterator.next();
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = n;
            objectArray2[2] = l10;
            objectArray2[1] = d9;
            objectArray2[0] = d;
            hS2.b(objectArray2);
            if (callSite != null) continue;
        }
    }

    // removed duplicate method

    @Override
    public boolean c(Object[] objectArray) {
        long l;
        double d;
        double d9;
        double d10;
        block10: {
            d10 = (Double)objectArray[0];
            d9 = (Double)objectArray[1];
            d = (Double)objectArray[2];
            long l10 = (Long)objectArray[3];
            long l11 = l10;
            long l12 = l11 ^ 0x1D300E2A3A7BL;
            l = l11 ^ 0L;
            CallSite callSite = StringDecryptor.a("r", (long)-1425231980257641560L, (long)l10);
            if (!this.o) break block10;
            for (hS hS2 : this.k) {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l12;
                objectArray2[0] = hS2;
                boolean bl = this.h(objectArray2);
                if (!bl) {
                    continue;
                }
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = l;
                objectArray3[2] = d;
                objectArray3[1] = d9;
                objectArray3[0] = d10;
                if (!hS2.c(objectArray3)) continue;
                return true;
            }
        }
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = l;
        objectArray4[2] = d;
        objectArray4[1] = d9;
        objectArray4[0] = d10;
        return super.c(objectArray4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean d(Object[] objectArray) {
        long l;
        long l10;
        int n;
        int n10;
        int n11;
        block15: {
            block17: {
                block16: {
                    long l11 = (Long)objectArray[0];
                    n11 = (Integer)objectArray[1];
                    n10 = (Integer)objectArray[2];
                    n = (Integer)objectArray[3];
                    long l12 = l11;
                    l10 = l12 ^ 0L;
                    l = l12 ^ 0x692643150A25L;
                    CallSite callSite = StringDecryptor.a("r", (long)-2565086930743571466L, (long)l11);
                    try {
                        if (!this.q) break block15;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (n11 != 256) break block16;
                    this.i.setBind(new Bind(false, -1));
                    break block17;
                }
                this.i.setBind(new Bind(false, n11));
            }
            this.q = false;
            ti_.a = false;
            return true;
        }
        if (this.o) {
            for (hS hS2 : this.k) {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l;
                objectArray2[0] = hS2;
                if (!this.h(objectArray2)) continue;
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = n;
                objectArray3[2] = n10;
                objectArray3[1] = n11;
                objectArray3[0] = l10;
                if (!hS2.d(objectArray3)) continue;
                return true;
            }
        }
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = n;
        objectArray4[2] = n10;
        objectArray4[1] = n11;
        objectArray4[0] = l10;
        return super.d(objectArray4);
    }

    @Override
    public boolean e(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n10 = (Integer)objectArray[2];
        int n11 = (Integer)objectArray[3];
        long l10 = l ^ 0L;
        Iterator iterator = this.k.iterator();
        CallSite callSite = StringDecryptor.a("r", (long)1537000223768281796L, (long)l);
        while (iterator.hasNext()) {
            hS hS2 = (hS)iterator.next();
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = n11;
            objectArray2[2] = n10;
            objectArray2[1] = l10;
            objectArray2[0] = n;
            boolean bl = hS2.e(objectArray2);
            if (!bl) continue;
            return true;
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = n11;
        objectArray3[2] = n10;
        objectArray3[1] = l10;
        objectArray3[0] = n;
        return super.e(objectArray3);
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

