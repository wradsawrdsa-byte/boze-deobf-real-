/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.hS;
import dev.boze.client.i__;
import dev.boze.client.iw_;
import dev.boze.client.q6;
import dev.boze.client.qc_;
import dev.boze.client.qj_;
import dev.boze.client.ql_;
import dev.boze.client.qt_;
import dev.boze.client.qx_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class iK
extends iw_ {
    private double g;
    private double h;
    private double i;
    private int j;
    private i__ k;
    private final int m;
    private Runnable n;
    private final boolean o;
    public String p;
    private static final long B = 56568863848821L;
    private static final Map E;

    public iK(long l, String string, i__ i__2, double d, double d9) {
        long l10 = (l = B ^ l) ^ 0x272A3256832BL;
        int n = (int)(l10 >>> 48);
        long l11 = l10 << 16 >>> 16;
        this((char)n, string, i__2, d, d9, 0, l11);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public iK(char var1_1, String var2_2, i__ var3_3, double var4_4, double var6_5, int var8_6, long var9_7) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        long var11_8 = 0L;
        long var13_9 = 0L;
        Object var15_10 = null;
        Object var16_11 = null;
        Object var18_12 = null;
        block10: {
            var11_8 = ((long)var1_1 << 48 | var9_7 << 16 >>> 16) ^ iK.B;
            var13_9 = var11_8 ^ 86258826115686L;
            v0 = StringDecryptor.a("r", (long)-1085598550269878120L, (long)var11_8);
            super(var13_9, var2_2, 0.0, 0.0);
            var15_10 = v0;
            v1 = this;
            v2 = 0;
            if (var15_10 == false) {
                block9: {
                    try {
                        v1.j = v2;
                        this.n = null;
                        this.p = "";
                        this.k = var3_3;
                        v1 = this;
                        if (var3_3 != i__.TextAddClose) break block9;
                    }
                    catch (MatchException v3) {
                        throw v3;
                    }
                    catch (MatchException v4) {
                        throw v4;
                    }
                    v2 = 1;
                    break block10;
                }
                v2 = 0;
            }
        }
        v1.o = v2;
        this.m = var8_6;
        var16_11 = var6_5 * 720.0 * hS.a;
        v5 = var8_6;
        if (var15_10 != false) { /* pseudo: GOTO lbl34 */ }
        if (v5 > 0) {
            v5 = var8_6;
lbl34:
            // 2 sources

            v6 = (double)v5 * ((double)StringDecryptor.a("r", (Object)new Object[0], (long)-1141085496679979570L, (long)var11_8) * hS.a + hS.a * 6.0) + hS.a * 6.0 * (double)var8_6;
        } else {
            v6 = 0.0;
        }
        var18_12 = v6;
        this.d = Math.min(var4_4 * 1280.0 * hS.a, (double)iK.l.getWindow().getGuiScaledWidth());
        this.e = Math.min(var16_11 + var18_12, (double)iK.l.getWindow().getGuiScaledHeight());
        this.b = (double)iK.l.getWindow().getGuiScaledWidth() * 0.5 - this.d * 0.5;
        this.c = (double)iK.l.getWindow().getGuiScaledHeight() * 0.5 - this.e * 0.5;
    }

    public void f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = B ^ l) ^ 0x2D1178D5250AL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l10;
        this.j = Mth.clamp(this.j, 0, Mth.clamp(this.a(objectArray2) - 12, 0, this.a(objectArray3)));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        block29: {
            double d;
            int n;
            double d9;
            double d10;
            long l;
            long l10;
            long l11;
            long l12;
            long l13;
            long l14;
            long l15;
            long l16;
            long l17;
            long l18;
            long l19;
            long l20;
            long l21;
            int n10;
            int n11;
            GuiGraphicsExtractor guiGraphicsExtractor;
            block31: {
                block28: {
                    long l22;
                    long l23;
                    long l24;
                    block26: {
                        double d11;
                        int n12;
                        double d12;
                        double d13;
                        double d14;
                        double d15;
                        qj_ qj_2;
                        long l25;
                        long l26;
                        block30: {
                            block27: {
                                guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                                n11 = (Integer)objectArray[1];
                                n10 = (Integer)objectArray[2];
                                l21 = (Long)objectArray[3];
                                float f = ((Float)objectArray[4]).floatValue();
                                long l27 = l21;
                                l24 = l27 ^ 0x4F326EE050EAL;
                                l20 = l27 ^ 0x7CC4D7FB980L;
                                l19 = l27 ^ 0x465F210FEFBFL;
                                l18 = l27 ^ 0x2E8ACB8F492EL;
                                long l28 = l27 ^ 0x2681D3380906L;
                                long l29 = l27 ^ 0x551E3F764941L;
                                l17 = l27 ^ 0x10578107017L;
                                l26 = l27 ^ 0x3EC8A7D10952L;
                                l16 = l27 ^ 0x133049FA9D87L;
                                l15 = l27 ^ 0x574CC2314908L;
                                l14 = l27 ^ 0x50A30B00042AL;
                                l25 = l27 ^ 0x7B5EB17725E0L;
                                l23 = l27 ^ 0x1991B774FED2L;
                                l13 = l27 ^ 0x2F68ECF0F4DBL;
                                l12 = l27 ^ 0x1F417CCFDF6DL;
                                l22 = l27 ^ 0x504FBD5D2AFCL;
                                l11 = l27 ^ 0x26E48448FAC2L;
                                l10 = l27 ^ 0xD53C62741F8L;
                                l = l27 ^ 0x96E6D45D397L;
                                qj_.c(new Object[0]);
                                CallSite callSite = StringDecryptor.a("r", (long)-7193484465685790997L, (long)l21);
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l12;
                                Object[] objectArray3 = new Object[2];
                                objectArray3[1] = l28;
                                objectArray3[0] = hS.a * 0.5;
                                q6.a(objectArray2).k(objectArray3);
                                CallSite callSite2 = callSite;
                                Object[] objectArray4 = new Object[2];
                                objectArray4[1] = l29;
                                objectArray4[0] = hS.a * 0.4;
                                qc_.b(objectArray4);
                                Object[] objectArray5 = new Object[8];
                                objectArray5[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-7078939438845498248L, (long)l21);
                                objectArray5[6] = l14;
                                objectArray5[5] = StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l21) != false ? hS.a * 6.0 : 0.0;
                                objectArray5[4] = 15;
                                objectArray5[3] = this.e;
                                objectArray5[2] = this.d;
                                objectArray5[1] = this.c;
                                objectArray5[0] = this.b;
                                qj_.n(objectArray5);
                                try {
                                    if (StringDecryptor.a("r", (Object)new Object[0], (long)-7117154109831452222L, (long)l21) == false) break block26;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                qj_2 = wo.j.b;
                                d15 = this.b;
                                d14 = this.c;
                                d13 = this.d;
                                d12 = this.e;
                                n12 = 15;
                                if (StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l21) == false) break block27;
                                d11 = hS.a * 6.0;
                                break block30;
                            }
                            d11 = 0.0;
                        }
                        Object[] objectArray6 = new Object[1];
                        objectArray6[0] = l25;
                        float f = 1.0f;
                        qt_ qt_2 = qx_.a.b.a(objectArray6);
                        double d16 = d11;
                        int n13 = n12;
                        double d17 = d12;
                        double d18 = d13;
                        Object[] objectArray7 = new Object[9];
                        objectArray7[8] = Float.valueOf(f);
                        objectArray7[7] = qt_2;
                        objectArray7[6] = d16;
                        objectArray7[5] = n13;
                        objectArray7[4] = d17;
                        objectArray7[3] = d18;
                        objectArray7[2] = l26;
                        objectArray7[1] = d14;
                        objectArray7[0] = d15;
                        qj_2.o(objectArray7);
                    }
                    Object[] objectArray8 = new Object[1];
                    objectArray8[0] = l12;
                    Object[] objectArray9 = new Object[1];
                    objectArray9[0] = l12;
                    Object[] objectArray10 = new Object[2];
                    objectArray10[1] = this.a;
                    objectArray10[0] = l23;
                    Object[] objectArray11 = new Object[5];
                    objectArray11[4] = l22;
                    objectArray11[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l21);
                    objectArray11[2] = this.c + hS.a * 6.0;
                    objectArray11[1] = this.b + this.d * 0.5 - q6.a(objectArray9).f(objectArray10) * 0.5;
                    objectArray11[0] = this.a;
                    q6.a(objectArray8).j(objectArray11);
                    Object[] objectArray12 = new Object[1];
                    objectArray12[0] = l12;
                    Object[] objectArray13 = new Object[1];
                    objectArray13[0] = l24;
                    this.g = this.c + hS.a * 12.0 + q6.a(objectArray12).h(objectArray13);
                    Object[] objectArray14 = new Object[1];
                    objectArray14[0] = l12;
                    Object[] objectArray15 = new Object[1];
                    objectArray15[0] = l24;
                    d10 = this.e - q6.a(objectArray14).h(objectArray15) * 2.0 - hS.a * 30.0;
                    try {
                        if (this.m <= 0) break block28;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    d9 = (double)this.m * ((double)StringDecryptor.a("r", (Object)new Object[0], (long)-7193868524659193394L, (long)l21) * hS.a) + hS.a * 6.0 * (double)this.m;
                    break block31;
                }
                d9 = 0.0;
            }
            this.h = d10 - d9;
            this.i = (this.h - hS.a * 34.0) / 12.0;
            Object[] objectArray16 = new Object[8];
            objectArray16[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-6934048175616649124L, (long)l21);
            objectArray16[6] = l14;
            objectArray16[5] = StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l21) != false ? hS.a * 6.0 : 0.0;
            objectArray16[4] = 15;
            objectArray16[3] = this.h;
            objectArray16[2] = this.d - hS.a * 24.0;
            objectArray16[1] = this.g;
            objectArray16[0] = this.b + hS.a * 12.0;
            qj_.n(objectArray16);
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = l16;
            this.f(objectArray17);
            Object[] objectArray18 = new Object[1];
            objectArray18[0] = l10;
            int n14 = this.a(objectArray18);
            for (n = 0; n < Math.min(n14, 12); ++n) {
                d = this.g + (double)n * (this.i + hS.a * 2.0) + hS.a * 6.0;
                Object[] objectArray19 = new Object[7];
                objectArray19[6] = this.i;
                objectArray19[5] = this.d - hS.a * 36.0;
                objectArray19[4] = l;
                objectArray19[3] = d;
                objectArray19[2] = this.b + hS.a * 18.0;
                objectArray19[1] = n + this.j;
                objectArray19[0] = guiGraphicsExtractor;
                this.p(objectArray19);
            }
            if (this.m > 0) {
                double d19 = this.g + this.h + hS.a * 6.0;
                Object[] objectArray20 = new Object[4];
                objectArray20[3] = l11;
                objectArray20[2] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-7193868524659193394L, (long)l21) * hS.a;
                objectArray20[1] = d19;
                objectArray20[0] = guiGraphicsExtractor;
                this.s(objectArray20);
            }
            Object[] objectArray21 = new Object[3];
            objectArray21[2] = n10;
            objectArray21[1] = n11;
            objectArray21[0] = l20;
            this.h(objectArray21);
            Object[] objectArray22 = new Object[1];
            objectArray22[0] = l15;
            qj_.d(objectArray22);
            Object[] objectArray23 = new Object[1];
            objectArray23[0] = l12;
            Object[] objectArray24 = new Object[1];
            objectArray24[0] = l18;
            q6.a(objectArray23).n(objectArray24);
            Object[] objectArray25 = new Object[1];
            objectArray25[0] = l17;
            qc_.d(objectArray25);
            for (n = 0; n < Math.min(n14, 12); ++n) {
                d = this.g + (double)n * (this.i + hS.a * 2.0) + hS.a * 6.0;
                Object[] objectArray26 = new Object[7];
                objectArray26[6] = this.i;
                objectArray26[5] = l13;
                objectArray26[4] = this.d - hS.a * 36.0;
                objectArray26[3] = d;
                objectArray26[2] = this.b + hS.a * 18.0;
                objectArray26[1] = n + this.j;
                objectArray26[0] = guiGraphicsExtractor;
                this.q(objectArray26);
            }
            Object[] objectArray27 = new Object[2];
            objectArray27[1] = guiGraphicsExtractor;
            objectArray27[0] = l19;
            this.i(objectArray27);
            try {
                if (this.n == null) break block29;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            this.n.run();
            this.n = null;
        }
    }

    public void g(Object[] objectArray) {
        Runnable runnable = (Runnable)objectArray[0];
        this.n = runnable;
    }

    /*
     * Exception decompiling
     */
    private void h(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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
     * Exception decompiling
     */
    private void i(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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

    public void j(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x1C6224A18E3CL;
        long l12 = l10 ^ 0x3F34141DAFCL;
        long l13 = l10 ^ 0x4AC1FD352004L;
        long l14 = l10 ^ 0x4C11368E01BBL;
        long l15 = l10 ^ 0x31FF71CF42AL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l14;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = "Add";
        objectArray3[0] = l13;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l14;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = "Close";
        objectArray5[0] = l13;
        double d = Math.max(q6.a(objectArray2).f(objectArray3), q6.a(objectArray4).f(objectArray5)) + hS.a * 6.0;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l14;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l11;
        double d9 = q6.a(objectArray6).h(objectArray7) + hS.a * 6.0;
        double d10 = this.c + this.e - d9 - hS.a * 6.0;
        double d11 = this.b + this.d * 0.25 - d * 0.5;
        double d12 = d11;
        double d13 = d10;
        double d14 = d;
        double d15 = d9;
        int n = 15;
        double d16 = StringDecryptor.a("r", (Object)new Object[0], (long)4627085698171708097L, (long)l) != false ? hS.a * 6.0 : 0.0;
        Object[] objectArray8 = new Object[8];
        objectArray8[7] = StringDecryptor.a("r", (Object)new Object[0], (long)4761026094717250809L, (long)l);
        objectArray8[6] = l12;
        objectArray8[5] = d16;
        objectArray8[4] = n;
        objectArray8[3] = d15;
        objectArray8[2] = d14;
        objectArray8[1] = d13;
        objectArray8[0] = d12;
        qj_.n(objectArray8);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l14;
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l14;
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = "Add";
        objectArray11[0] = l13;
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l14;
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l11;
        Object[] objectArray14 = new Object[5];
        objectArray14[4] = l15;
        objectArray14[3] = StringDecryptor.a("r", (Object)new Object[0], (long)4899286209370339124L, (long)l);
        objectArray14[2] = d10 + d9 * 0.5 - q6.a(objectArray12).h(objectArray13) * 0.5;
        objectArray14[1] = d11 + d * 0.5 - q6.a(objectArray10).f(objectArray11) * 0.5;
        objectArray14[0] = "Add";
        q6.a(objectArray9).j(objectArray14);
        double d17 = this.b + this.d * 0.75 - d * 0.5;
        double d18 = d17;
        double d19 = d10;
        double d20 = d;
        double d21 = d9;
        int n10 = 15;
        double d22 = StringDecryptor.a("r", (Object)new Object[0], (long)4627085698171708097L, (long)l) != false ? hS.a * 6.0 : 0.0;
        Object[] objectArray15 = new Object[8];
        objectArray15[7] = StringDecryptor.a("r", (Object)new Object[0], (long)4761026094717250809L, (long)l);
        objectArray15[6] = l12;
        objectArray15[5] = d22;
        objectArray15[4] = n10;
        objectArray15[3] = d21;
        objectArray15[2] = d20;
        objectArray15[1] = d19;
        objectArray15[0] = d18;
        qj_.n(objectArray15);
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l14;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l14;
        Object[] objectArray18 = new Object[2];
        objectArray18[1] = "Close";
        objectArray18[0] = l13;
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l14;
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l11;
        Object[] objectArray21 = new Object[5];
        objectArray21[4] = l15;
        objectArray21[3] = StringDecryptor.a("r", (Object)new Object[0], (long)4899286209370339124L, (long)l);
        objectArray21[2] = d10 + d9 * 0.5 - q6.a(objectArray19).h(objectArray20) * 0.5;
        objectArray21[1] = d17 + d * 0.5 - q6.a(objectArray17).f(objectArray18) * 0.5;
        objectArray21[0] = "Close";
        q6.a(objectArray16).j(objectArray21);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void k(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = l;
        long l11 = l10 ^ 0x4DE65F0EF8D8L;
        long l12 = l10 ^ 0x1191DA4FC6DL;
        long l13 = l10 ^ 0x1B45869A56E0L;
        long l14 = l10 ^ 0x1D954D21775FL;
        long l15 = l10 ^ 0x7911A8EB0BA0L;
        long l16 = l10 ^ 0x35A1CA32E0EFL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l14;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = "Add";
        objectArray3[0] = l13;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l14;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = "Close";
        objectArray5[0] = l13;
        double d10 = Math.max(q6.a(objectArray2).f(objectArray3), q6.a(objectArray4).f(objectArray5)) + hS.a * 6.0;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l14;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l11;
        double d11 = q6.a(objectArray6).h(objectArray7) + hS.a * 6.0;
        double d12 = this.c + this.e - d11 - hS.a * 6.0;
        double d13 = this.b + this.d * 0.25 - d10 * 0.5;
        CallSite callSite = StringDecryptor.a("r", (long)3754200168118834905L, (long)l);
        double d14 = d;
        double d15 = d9;
        double d16 = d13;
        if (callSite != false) {
            block11: {
                try {
                    Object[] objectArray8 = new Object[7];
                    objectArray8[6] = d11;
                    objectArray8[5] = d10;
                    objectArray8[4] = l12;
                    objectArray8[3] = d12;
                    objectArray8[2] = d16;
                    objectArray8[1] = d15;
                    objectArray8[0] = d14;
                    if (!iK.e(objectArray8)) break block11;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                iK.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = l15;
                this.r(objectArray9);
                return;
            }
            d14 = this.b + this.d * 0.75;
            d15 = d10;
            d16 = 0.5;
        }
        double d17 = d14 - d15 * d16;
        if (callSite == false) return;
        try {
            Object[] objectArray10 = new Object[7];
            objectArray10[6] = d11;
            objectArray10[5] = d10;
            objectArray10[4] = l12;
            objectArray10[3] = d12;
            objectArray10[2] = d17;
            objectArray10[1] = d9;
            objectArray10[0] = d;
            if (!iK.e(objectArray10)) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        iK.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = l16;
        objectArray11[0] = null;
        wo.j.a(objectArray11);
    }

    private void l(Object[] objectArray) {
        double d;
        double d9;
        Object object;
        double d10;
        double d11;
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        block5: {
            long l15;
            block6: {
                l14 = (Long)objectArray[0];
                GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                long l16 = l14 = B ^ l14;
                l13 = l16 ^ 0x1C1DF89CC13FL;
                l12 = l16 ^ 0x463544DD8DDL;
                long l17 = l16 ^ 0x38C9D7C95FFL;
                long l18 = l16 ^ 0x4ABE21086F07L;
                l11 = l16 ^ 0x7DA55DF3D8FBL;
                l10 = l16 ^ 0x4C6EEAB34EB8L;
                l = l16 ^ 0x3602B21BB29L;
                long l19 = l16 ^ 0x75AE454498D3L;
                qj_.c(new Object[0]);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l19;
                objectArray3[0] = hS.a * 0.5;
                q6.a(objectArray2).k(objectArray3);
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l10;
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = "Add";
                objectArray5[0] = l18;
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l10;
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = "Close";
                objectArray7[0] = l18;
                double d12 = Math.max(q6.a(objectArray4).f(objectArray5), q6.a(objectArray6).f(objectArray7)) + hS.a * 6.0;
                Object[] objectArray8 = new Object[1];
                objectArray8[0] = l10;
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = l13;
                d11 = q6.a(objectArray8).h(objectArray9) + hS.a * 6.0;
                CallSite callSite = StringDecryptor.a("r", (long)953158422685670733L, (long)l14);
                d10 = this.c + this.e - d11 - hS.a * 6.0;
                double d13 = this.b + hS.a * 12.0;
                double d14 = this.d - d12 * 2.0 - hS.a * 36.0;
                Object[] objectArray10 = new Object[4];
                objectArray10[3] = d11;
                objectArray10[2] = d14;
                objectArray10[1] = d10;
                objectArray10[0] = d13;
                ql_.a(objectArray10);
                double d15 = d13;
                double d16 = d10;
                double d17 = d14;
                double d18 = d11;
                int n = 15;
                double d19 = StringDecryptor.a("r", (Object)new Object[0], (long)1095981725234621890L, (long)l14) != false ? hS.a * 6.0 : 0.0;
                Object[] objectArray11 = new Object[8];
                objectArray11[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1013341542998346121L, (long)l14);
                objectArray11[6] = l17;
                objectArray11[5] = d19;
                objectArray11[4] = n;
                objectArray11[3] = d18;
                objectArray11[2] = d17;
                objectArray11[1] = d16;
                objectArray11[0] = d15;
                qj_.n(objectArray11);
                object = this.p + "|";
                d9 = d13 + hS.a * 4.0;
                Object[] objectArray12 = new Object[1];
                objectArray12[0] = l10;
                Object[] objectArray13 = new Object[2];
                objectArray13[1] = object;
                objectArray13[0] = l18;
                double d20 = q6.a(objectArray12).f(objectArray13);
                double d21 = d20 - (d14 - hS.a * 4.0);
                d = d21 == 0.0 ? 0 : (d21 > 0.0 ? 1 : -1);
                if (callSite != false) break block5;
                if (d <= 0) break block6;
                double d22 = d20 - (d14 - hS.a * 4.0);
                d9 -= d22;
            }
            d = (l15 = System.currentTimeMillis() % 1000L - 500L) == 0L ? 0 : (l15 < 0L ? -1 : 1);
        }
        if (d >= 0) {
            object = ((String)object).substring(0, ((String)object).length() - 1);
        }
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l10;
        Object[] objectArray15 = new Object[1];
        objectArray15[0] = l10;
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l13;
        Object[] objectArray17 = new Object[5];
        objectArray17[4] = l;
        objectArray17[3] = StringDecryptor.a("r", (Object)new Object[0], (long)936399792072849463L, (long)l14);
        objectArray17[2] = d10 + d11 * 0.5 - q6.a(objectArray15).h(objectArray16) * 0.5;
        objectArray17[1] = d9;
        objectArray17[0] = object;
        q6.a(objectArray14).j(objectArray17);
        Object[] objectArray18 = new Object[1];
        objectArray18[0] = l12;
        qj_.d(objectArray18);
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l10;
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l11;
        q6.a(objectArray19).n(objectArray20);
        ql_.b(new Object[0]);
    }

    private void m(Object[] objectArray) {
        ((Integer)objectArray[0]).intValue();
        long l = (Long)objectArray[1];
        ((Integer)objectArray[2]).intValue();
        long l10 = l = B ^ l;
        long l11 = l10 ^ 0x23C728EDDE1FL;
        long l12 = l10 ^ 0x3C564D0D8ADFL;
        long l13 = l10 ^ 0x7564F1797027L;
        long l14 = l10 ^ 0x73B43AC25198L;
        long l15 = l10 ^ 0x3CBAFB50A409L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l14;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = "Add";
        objectArray3[0] = l13;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l14;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = "Close";
        objectArray5[0] = l13;
        double d = Math.max(q6.a(objectArray2).f(objectArray3), q6.a(objectArray4).f(objectArray5)) + hS.a * 6.0;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l14;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l11;
        double d9 = q6.a(objectArray6).h(objectArray7) + hS.a * 6.0;
        double d10 = this.c + this.e - d9 - hS.a * 6.0;
        double d11 = this.b + hS.a * 12.0;
        double d12 = this.d - d * 2.0 - hS.a * 36.0;
        double d13 = d11 + d12 + hS.a * 6.0;
        double d14 = d13;
        double d15 = d10;
        double d16 = d;
        double d17 = d9;
        int n = 15;
        double d18 = StringDecryptor.a("r", (Object)new Object[0], (long)1158984522379621090L, (long)l) != false ? hS.a * 6.0 : 0.0;
        Object[] objectArray8 = new Object[8];
        objectArray8[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1311022098766953690L, (long)l);
        objectArray8[6] = l12;
        objectArray8[5] = d18;
        objectArray8[4] = n;
        objectArray8[3] = d17;
        objectArray8[2] = d16;
        objectArray8[1] = d15;
        objectArray8[0] = d14;
        qj_.n(objectArray8);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l14;
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l14;
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = "Add";
        objectArray11[0] = l13;
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l14;
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l11;
        Object[] objectArray14 = new Object[5];
        objectArray14[4] = l15;
        objectArray14[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1431860443222206231L, (long)l);
        objectArray14[2] = d10 + d9 * 0.5 - q6.a(objectArray12).h(objectArray13) * 0.5;
        objectArray14[1] = d13 + d * 0.5 - q6.a(objectArray10).f(objectArray11) * 0.5;
        objectArray14[0] = "Add";
        q6.a(objectArray9).j(objectArray14);
        double d19 = d13 + d + hS.a * 6.0;
        double d20 = d19;
        double d21 = d10;
        double d22 = d;
        double d23 = d9;
        int n10 = 15;
        double d24 = StringDecryptor.a("r", (Object)new Object[0], (long)1158984522379621090L, (long)l) != false ? hS.a * 6.0 : 0.0;
        Object[] objectArray15 = new Object[8];
        objectArray15[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1311022098766953690L, (long)l);
        objectArray15[6] = l12;
        objectArray15[5] = d24;
        objectArray15[4] = n10;
        objectArray15[3] = d23;
        objectArray15[2] = d22;
        objectArray15[1] = d21;
        objectArray15[0] = d20;
        qj_.n(objectArray15);
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l14;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l14;
        Object[] objectArray18 = new Object[2];
        objectArray18[1] = "Close";
        objectArray18[0] = l13;
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l14;
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l11;
        Object[] objectArray21 = new Object[5];
        objectArray21[4] = l15;
        objectArray21[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1431860443222206231L, (long)l);
        objectArray21[2] = d10 + d9 * 0.5 - q6.a(objectArray19).h(objectArray20) * 0.5;
        objectArray21[1] = d19 + d * 0.5 - q6.a(objectArray17).f(objectArray18) * 0.5;
        objectArray21[0] = "Close";
        q6.a(objectArray16).j(objectArray21);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void n(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = l = B ^ l;
        long l11 = l10 ^ 0x41F4F31609ADL;
        long l12 = l10 ^ 0xD0BB1BC0D18L;
        long l13 = l10 ^ 0x17572A82A795L;
        long l14 = l10 ^ 0x1187E139862AL;
        long l15 = l10 ^ 0x750304F3FAD5L;
        long l16 = l10 ^ 0x39B3662A119AL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l14;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = "Add";
        objectArray3[0] = l13;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l14;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = "Close";
        objectArray5[0] = l13;
        double d10 = Math.max(q6.a(objectArray2).f(objectArray3), q6.a(objectArray4).f(objectArray5)) + hS.a * 6.0;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l14;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l11;
        double d11 = q6.a(objectArray6).h(objectArray7) + hS.a * 6.0;
        CallSite callSite = StringDecryptor.a("r", (long)-4220834669572675668L, (long)l);
        double d12 = this.c + this.e - d11 - hS.a * 6.0;
        double d13 = this.b + hS.a * 12.0;
        double d14 = this.d - d10 * 2.0 - hS.a * 36.0;
        double d15 = d13 + d14 + hS.a * 6.0;
        double d16 = d;
        double d17 = d9;
        double d18 = d15;
        if (callSite != false) {
            block11: {
                try {
                    Object[] objectArray8 = new Object[7];
                    objectArray8[6] = d11;
                    objectArray8[5] = d10;
                    objectArray8[4] = l12;
                    objectArray8[3] = d12;
                    objectArray8[2] = d18;
                    objectArray8[1] = d17;
                    objectArray8[0] = d16;
                    if (!iK.e(objectArray8)) break block11;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = l15;
                this.r(objectArray9);
                iK.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
                return;
            }
            d16 = d15 + d10;
            d17 = hS.a;
            d18 = 6.0;
        }
        double d19 = d16 + d17 * d18;
        if (callSite == false) return;
        try {
            Object[] objectArray10 = new Object[7];
            objectArray10[6] = d11;
            objectArray10[5] = d10;
            objectArray10[4] = l12;
            objectArray10[3] = d12;
            objectArray10[2] = d19;
            objectArray10[1] = d9;
            objectArray10[0] = d;
            if (!iK.e(objectArray10)) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        iK.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = l16;
        objectArray11[0] = null;
        wo.j.a(objectArray11);
    }

    @Override
    // removed duplicate method

    /*
     * Exception decompiling
     */
    public void o(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean c(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        double d9 = (Double)objectArray[2];
        double d10 = (Double)objectArray[3];
        long l10 = l;
        long l11 = l10 ^ 0x10EB98212FDAL;
        long l12 = l10 ^ 0L;
        long l13 = l10 ^ 0x1E75724C3A7DL;
        CallSite callSite = StringDecryptor.a("r", (long)-1771589758769809635L, (long)l);
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = this.h;
        objectArray2[5] = this.d - hS.a * 24.0;
        objectArray2[4] = l11;
        objectArray2[3] = this.g;
        objectArray2[2] = this.b + hS.a * 12.0;
        objectArray2[1] = d9;
        objectArray2[0] = d;
        boolean bl = iK.e(objectArray2);
        if (callSite == false) {
            block6: {
                try {
                    if (!bl) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l13;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l13;
                this.j = (int)Mth.clamp((double)this.j - d10, 0.0, (double)Mth.clamp(this.a(objectArray3) - 12, 0, this.a(objectArray4)));
                return true;
            }
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = d10;
            objectArray5[2] = d9;
            objectArray5[1] = l12;
            objectArray5[0] = d;
            bl = super.c(objectArray5);
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        int n10 = (Integer)objectArray[2];
        int n11 = (Integer)objectArray[3];
        long l10 = l;
        long l11 = l10 ^ 0x7E09F840DFD3L;
        long l12 = l10 ^ 0L;
        CallSite callSite = StringDecryptor.a("r", (long)-5432875402791823782L, (long)l);
        boolean bl = this.o;
        if (callSite != false) {
            block6: {
                try {
                    if (!bl) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = n11;
                objectArray2[2] = n10;
                objectArray2[1] = l11;
                objectArray2[0] = n;
                return this.f(objectArray2);
            }
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = n11;
            objectArray3[2] = n10;
            objectArray3[1] = n;
            objectArray3[0] = l12;
            bl = super.d(objectArray3);
        }
        return bl;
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
    // removed duplicate method

    public abstract int a(Object[] var1);

    public abstract void p(Object[] var1);

    public void q(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        ((Integer)objectArray[1]).intValue();
        double d = (Double)objectArray[2];
        double d9 = (Double)objectArray[3];
        double d10 = (Double)objectArray[4];
        ((Long)objectArray[5]).longValue();
        double d11 = (Double)objectArray[6];
    }

    public abstract boolean g(Object[] var1);

    public abstract void r(Object[] var1);

    public void s(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        double d = (Double)objectArray[1];
        double d9 = (Double)objectArray[2];
        ((Long)objectArray[3]).longValue();
    }

    static {
        long l = B ^ 0x1FFE89D325B1L;
        E = new HashMap(13);
        iK.b((boolean)false);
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

