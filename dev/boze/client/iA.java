/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.dI;
import dev.boze.client.hS;
import dev.boze.client.iM;
import dev.boze.client.iw_;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.qt_;
import dev.boze.client.qx_;
import dev.boze.client.r4;
import dev.boze.client.ro_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class iA
extends iw_ {
    private final ro_ g;
    private String h;
    private static final long i = 98623769854073L;
    private static final Map m = new HashMap(13);

    public iA(ro_ ro_2, long l) {
        long l10 = (l = i ^ l) ^ 0x203EA725AA0EL;
        super(l10, ro_2.a, 0.2, 0.2);
        this.g = ro_2;
        this.h = "";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        double d;
        double d9;
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        long l16;
        long l17;
        int n;
        int n10;
        block21: {
            block22: {
                double d10;
                int n11;
                double d11;
                double d12;
                double d13;
                double d14;
                qj_ qj_2;
                long l18;
                long l19;
                block23: {
                    block20: {
                        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                        n10 = (Integer)objectArray[1];
                        n = (Integer)objectArray[2];
                        l17 = (Long)objectArray[3];
                        float f = ((Float)objectArray[4]).floatValue();
                        long l20 = l17;
                        l16 = l20 ^ 0x4F326EE050EAL;
                        l19 = l20 ^ 0x3EC8A7D10952L;
                        l15 = l20 ^ 0x574CC2314908L;
                        l14 = l20 ^ 0x3CD2C4A545FL;
                        l13 = l20 ^ 0x50A30B00042AL;
                        l18 = l20 ^ 0x7B5EB17725E0L;
                        l12 = l20 ^ 0x1991B774FED2L;
                        l11 = l20 ^ 0x2E8ACB8F492EL;
                        l10 = l20 ^ 0x1F417CCFDF6DL;
                        l = l20 ^ 0x504FBD5D2AFCL;
                        long l21 = l20 ^ 0x2681D3380906L;
                        CallSite callSite = StringDecryptor.a("r", (long)-7138452083972944744L, (long)l17);
                        qj_.c(new Object[0]);
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l10;
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = l21;
                        objectArray3[0] = hS.a * 0.834;
                        q6.a(objectArray2).k(objectArray3);
                        CallSite callSite2 = callSite;
                        Object[] objectArray4 = new Object[8];
                        objectArray4[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-7078939438845498248L, (long)l17);
                        objectArray4[6] = l13;
                        objectArray4[5] = StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l17) != false ? hS.a * 6.0 : 0.0;
                        objectArray4[4] = 15;
                        objectArray4[3] = this.e;
                        objectArray4[2] = this.d;
                        objectArray4[1] = this.c;
                        objectArray4[0] = this.b;
                        qj_.n(objectArray4);
                        if (StringDecryptor.a("r", (Object)new Object[0], (long)-7117154109831452222L, (long)l17) == false) break block22;
                        try {
                            qj_2 = wo.j.b;
                            d14 = this.b;
                            d13 = this.c;
                            d12 = this.d;
                            d11 = this.e;
                            n11 = 15;
                            if (StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l17) == false) break block20;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        d10 = hS.a * 6.0;
                        break block23;
                    }
                    d10 = 0.0;
                }
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l18;
                float f = 1.0f;
                qt_ qt_2 = qx_.a.b.a(objectArray5);
                d9 = d10;
                int n12 = n11;
                double d15 = d11;
                double d16 = d12;
                Object[] objectArray6 = new Object[9];
                objectArray6[8] = Float.valueOf(f);
                objectArray6[7] = qt_2;
                objectArray6[6] = d9;
                objectArray6[5] = n12;
                objectArray6[4] = d15;
                objectArray6[3] = d16;
                objectArray6[2] = l19;
                objectArray6[1] = d13;
                objectArray6[0] = d14;
                qj_2.o(objectArray6);
            }
            String string = "Add cracked account";
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l10;
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l10;
            Object[] objectArray9 = new Object[2];
            objectArray9[1] = string;
            objectArray9[0] = l12;
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l10;
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l16;
            Object[] objectArray12 = new Object[5];
            objectArray12[4] = l;
            objectArray12[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l17);
            objectArray12[2] = this.c + this.e * 0.15 - q6.a(objectArray10).h(objectArray11) / 2.0;
            objectArray12[1] = this.b + this.d * 0.5 - q6.a(objectArray8).f(objectArray9) * 0.5;
            objectArray12[0] = string;
            q6.a(objectArray7).j(objectArray12);
            Object[] objectArray13 = new Object[1];
            objectArray13[0] = l10;
            Object[] objectArray14 = new Object[2];
            objectArray14[1] = "Cancel";
            objectArray14[0] = l12;
            d = this.b + this.d * 0.25 - q6.a(objectArray13).f(objectArray14) * 0.5;
            String string2 = this.h + (System.currentTimeMillis() % 1500L < 750L ? "|" : "");
            Object[] objectArray15 = new Object[1];
            objectArray15[0] = l10;
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l16;
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = l10;
            Object[] objectArray18 = new Object[2];
            objectArray18[1] = "Cancel";
            objectArray18[0] = l12;
            Object[] objectArray19 = new Object[1];
            objectArray19[0] = l10;
            Object[] objectArray20 = new Object[1];
            objectArray20[0] = l16;
            Object[] objectArray21 = new Object[8];
            objectArray21[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-6934048175616649124L, (long)l17);
            objectArray21[6] = l13;
            objectArray21[5] = StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l17) != false ? hS.a * 6.0 : 0.0;
            objectArray21[4] = 15;
            objectArray21[3] = q6.a(objectArray19).h(objectArray20) + hS.a * 6.0;
            objectArray21[2] = this.d - (this.d * 0.25 - q6.a(objectArray17).f(objectArray18) * 0.5 - hS.a * 3.0) * 2.0;
            objectArray21[1] = this.c + this.e * 0.5 - q6.a(objectArray15).h(objectArray16) - hS.a * 3.0;
            objectArray21[0] = d - hS.a * 3.0;
            qj_.n(objectArray21);
            Object[] objectArray22 = new Object[1];
            objectArray22[0] = l10;
            Object[] objectArray23 = new Object[1];
            objectArray23[0] = l10;
            Object[] objectArray24 = new Object[1];
            objectArray24[0] = l16;
            Object[] objectArray25 = new Object[5];
            objectArray25[4] = l;
            objectArray25[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l17);
            objectArray25[2] = this.c + this.e * 0.5 - q6.a(objectArray23).h(objectArray24);
            objectArray25[1] = d;
            objectArray25[0] = string2;
            q6.a(objectArray22).j(objectArray25);
            try {
                if (!this.h.isEmpty()) break block21;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray26 = new Object[1];
            objectArray26[0] = l10;
            Object[] objectArray27 = new Object[1];
            objectArray27[0] = l10;
            Object[] objectArray28 = new Object[1];
            objectArray28[0] = l16;
            Object[] objectArray29 = new Object[5];
            objectArray29[4] = l;
            objectArray29[3] = qx_.L;
            objectArray29[2] = this.c + this.e * 0.5 - q6.a(objectArray27).h(objectArray28);
            objectArray29[1] = d;
            objectArray29[0] = "Username";
            q6.a(objectArray26).j(objectArray29);
        }
        Object[] objectArray30 = new Object[1];
        objectArray30[0] = l10;
        Object[] objectArray31 = new Object[1];
        objectArray31[0] = l16;
        Object[] objectArray32 = new Object[1];
        objectArray32[0] = l10;
        Object[] objectArray33 = new Object[2];
        objectArray33[1] = "Cancel";
        objectArray33[0] = l12;
        Object[] objectArray34 = new Object[1];
        objectArray34[0] = l10;
        Object[] objectArray35 = new Object[1];
        objectArray35[0] = l16;
        double d17 = q6.a(objectArray34).h(objectArray35) + hS.a * 6.0;
        d9 = this.d - (this.d * 0.25 - q6.a(objectArray32).f(objectArray33) * 0.5 - hS.a * 3.0) * 2.0;
        Object[] objectArray36 = new Object[7];
        objectArray36[6] = d17;
        objectArray36[5] = d9;
        objectArray36[4] = l14;
        objectArray36[3] = this.c + this.e * 0.5 - q6.a(objectArray30).h(objectArray31) - hS.a * 3.0;
        objectArray36[2] = d - hS.a * 3.0;
        objectArray36[1] = (double)n;
        objectArray36[0] = (double)n10;
        if (iA.e(objectArray36)) {
            wo.j.o = dI.IBeam;
        }
        Object[] objectArray37 = new Object[1];
        objectArray37[0] = l10;
        Object[] objectArray38 = new Object[1];
        objectArray38[0] = l16;
        Object[] objectArray39 = new Object[1];
        objectArray39[0] = l10;
        Object[] objectArray40 = new Object[2];
        objectArray40[1] = "Cancel";
        objectArray40[0] = l12;
        Object[] objectArray41 = new Object[1];
        objectArray41[0] = l10;
        Object[] objectArray42 = new Object[1];
        objectArray42[0] = l16;
        Object[] objectArray43 = new Object[8];
        objectArray43[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l17);
        objectArray43[6] = l13;
        objectArray43[5] = StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l17) != false ? hS.a * 6.0 : 0.0;
        objectArray43[4] = 15;
        objectArray43[3] = q6.a(objectArray41).h(objectArray42) + hS.a * 6.0;
        objectArray43[2] = q6.a(objectArray39).f(objectArray40) + hS.a * 6.0;
        objectArray43[1] = this.c + this.e * 0.75 - q6.a(objectArray37).h(objectArray38) / 2.0 - hS.a * 3.0;
        objectArray43[0] = d - hS.a * 3.0;
        qj_.n(objectArray43);
        Object[] objectArray44 = new Object[1];
        objectArray44[0] = l10;
        Object[] objectArray45 = new Object[2];
        objectArray45[1] = "Cancel";
        objectArray45[0] = l12;
        Object[] objectArray46 = new Object[1];
        objectArray46[0] = l10;
        Object[] objectArray47 = new Object[1];
        objectArray47[0] = l16;
        Object[] objectArray48 = new Object[1];
        objectArray48[0] = l10;
        Object[] objectArray49 = new Object[2];
        objectArray49[1] = "Cancel";
        objectArray49[0] = l12;
        Object[] objectArray50 = new Object[1];
        objectArray50[0] = l10;
        Object[] objectArray51 = new Object[1];
        objectArray51[0] = l16;
        Object[] objectArray52 = new Object[8];
        objectArray52[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)l17);
        objectArray52[6] = l13;
        objectArray52[5] = StringDecryptor.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l17) != false ? hS.a * 6.0 : 0.0;
        objectArray52[4] = 15;
        objectArray52[3] = q6.a(objectArray50).h(objectArray51) + hS.a * 6.0;
        objectArray52[2] = q6.a(objectArray48).f(objectArray49) + hS.a * 6.0;
        objectArray52[1] = this.c + this.e * 0.75 - q6.a(objectArray46).h(objectArray47) / 2.0 - hS.a * 3.0;
        objectArray52[0] = this.b + this.d * 0.75 - q6.a(objectArray44).f(objectArray45) * 0.5 - hS.a * 3.0;
        qj_.n(objectArray52);
        Object[] objectArray53 = new Object[1];
        objectArray53[0] = l10;
        Object[] objectArray54 = new Object[1];
        objectArray54[0] = l10;
        Object[] objectArray55 = new Object[2];
        objectArray55[1] = "Cancel";
        objectArray55[0] = l12;
        Object[] objectArray56 = new Object[1];
        objectArray56[0] = l10;
        Object[] objectArray57 = new Object[1];
        objectArray57[0] = l16;
        Object[] objectArray58 = new Object[5];
        objectArray58[4] = l;
        objectArray58[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l17);
        objectArray58[2] = this.c + this.e * 0.75 - q6.a(objectArray56).h(objectArray57) / 2.0;
        objectArray58[1] = this.b + this.d * 0.25 - q6.a(objectArray54).f(objectArray55) * 0.5;
        objectArray58[0] = "Cancel";
        q6.a(objectArray53).j(objectArray58);
        Object[] objectArray59 = new Object[1];
        objectArray59[0] = l10;
        Object[] objectArray60 = new Object[1];
        objectArray60[0] = l10;
        Object[] objectArray61 = new Object[2];
        objectArray61[1] = "Add";
        objectArray61[0] = l12;
        Object[] objectArray62 = new Object[1];
        objectArray62[0] = l10;
        Object[] objectArray63 = new Object[1];
        objectArray63[0] = l16;
        Object[] objectArray64 = new Object[5];
        objectArray64[4] = l;
        objectArray64[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l17);
        objectArray64[2] = this.c + this.e * 0.75 - q6.a(objectArray62).h(objectArray63) / 2.0;
        objectArray64[1] = this.b + this.d * 0.75 - q6.a(objectArray60).f(objectArray61) * 0.5;
        objectArray64[0] = "Add";
        q6.a(objectArray59).j(objectArray64);
        Object[] objectArray65 = new Object[1];
        objectArray65[0] = l15;
        qj_.d(objectArray65);
        Object[] objectArray66 = new Object[1];
        objectArray66[0] = l10;
        Object[] objectArray67 = new Object[1];
        objectArray67[0] = l11;
        q6.a(objectArray66).n(objectArray67);
        if (StringDecryptor.a("r", (long)-7136042153865744829L, (long)l17) == false) {
            StringDecryptor.a("r", (boolean)true, (long)-7022598484747734674L, (long)l17);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Exception decompiling
     */
    @Override
    public boolean d(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Backjump on non jumping statement @NONE, blocks:[20, 12, 13] lbl90 : CommentStatement: empty catch block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Cleaner$1.call(Cleaner.java:44)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Cleaner$1.call(Cleaner.java:22)
         *     at org.benf.cfr.reader.util.graph.GraphVisitorDFS.process(GraphVisitorDFS.java:68)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Cleaner.removeUnreachableCode(Cleaner.java:54)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:718)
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

    private /* synthetic */ void lambda$keyPressed$0(int n) {
        long l = i ^ 0x7B371721DD9L;
        long l10 = l ^ 0x44B117020A5L;
        Object[] objectArray = new Object[2];
        objectArray[1] = (int)((char)n);
        objectArray[0] = l10;
        this.d(objectArray);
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

