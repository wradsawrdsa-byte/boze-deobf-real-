/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Boze;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dF;
import dev.boze.client.le_;
import dev.boze.client.rR;
import dev.boze.client.sQ;
import dev.boze.client.sT;
import dev.boze.client.sV;
import dev.boze.client.ub_;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class sY {
    public static final HashSet a;
    public static final HashSet b;
    public static final HashSet c;
    public static final HashSet d;
    public static final HashSet e;
    private static boolean f;
    private static final long g;
    private static final Map j;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        long l;
        block61: {
            long l10;
            long l11;
            long l12;
            block60: {
                l12 = (Long)objectArray[0];
                long l13 = l12 = g ^ l12;
                l11 = l13 ^ 0x2B7CA861F9E8L;
                l = l13 ^ 0x430EAE16A218L;
                long l14 = l13 ^ 0x67D7CA20DFC2L;
                long l15 = l13 ^ 0x18E3087EA28DL;
                l10 = l13 ^ 0x3D234C943F05L;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l14;
                objectArray2[0] = dF.PROFILE;
                ArrayList<String> arrayList = new ArrayList<String>(Arrays.asList(sQ.a(objectArray2)));
                CallSite callSite = StringDecryptor.a("r", (long)7027414219193116625L, (long)l12);
                for (String string : arrayList) {
                    block59: {
                        block58: {
                            block57: {
                                block56: {
                                    block55: {
                                        boolean bl;
                                        try {
                                            try {
                                                bl = string.equals("v2.special.selection");
                                            }
                                            catch (IllegalStateException illegalStateException) {
                                                throw StringDecryptor.a("r", (Object)illegalStateException, (long)7005878036018818933L, (long)l12);
                                            }
                                        }
                                        catch (IllegalStateException illegalStateException) {
                                            try {
                                                throw StringDecryptor.a("r", (Object)illegalStateException, (long)7005878036018818933L, (long)l12);
                                            }
                                            catch (IllegalStateException illegalStateException2) {
                                                try {
                                                    throw StringDecryptor.a("r", (Object)illegalStateException2, (long)7005878036018818933L, (long)l12);
                                                }
                                                catch (IllegalStateException illegalStateException3) {
                                                    throw StringDecryptor.a("r", (Object)illegalStateException3, (long)7005878036018818933L, (long)l12);
                                                }
                                            }
                                        }
                                        {
                                            if (!bl) break block55;
                                        }
                                        f = true;
                                        continue;
                                    }
                                    try {
                                        try {
                                            if (string.startsWith("v2.")) break block56;
                                        }
                                        catch (IllegalStateException illegalStateException) {
                                            throw StringDecryptor.a("r", (Object)illegalStateException, (long)7005878036018818933L, (long)l12);
                                        }
                                        a.add(string);
                                        continue;
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        try {
                                            throw StringDecryptor.a("r", (Object)illegalStateException, (long)7005878036018818933L, (long)l12);
                                        }
                                        catch (IllegalStateException illegalStateException4) {
                                            throw StringDecryptor.a("r", (Object)illegalStateException4, (long)7005878036018818933L, (long)l12);
                                        }
                                    }
                                }
                                boolean bl = string.contains(".main.");
                                try {
                                    try {
                                        if (!bl) break block57;
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        throw StringDecryptor.a("r", (Object)illegalStateException, (long)7005878036018818933L, (long)l12);
                                    }
                                    b.add(string);
                                    continue;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    try {
                                        throw StringDecryptor.a("r", (Object)illegalStateException, (long)7005878036018818933L, (long)l12);
                                    }
                                    catch (IllegalStateException illegalStateException5) {
                                        throw StringDecryptor.a("r", (Object)illegalStateException5, (long)7005878036018818933L, (long)l12);
                                    }
                                }
                            }
                            boolean bl = string.contains(".visuals.");
                            try {
                                try {
                                    if (!bl) break block58;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw StringDecryptor.a("r", (Object)illegalStateException, (long)7005878036018818933L, (long)l12);
                                }
                                c.add(string);
                                continue;
                            }
                            catch (IllegalStateException illegalStateException) {
                                try {
                                    throw StringDecryptor.a("r", (Object)illegalStateException, (long)7005878036018818933L, (long)l12);
                                }
                                catch (IllegalStateException illegalStateException6) {
                                    throw StringDecryptor.a("r", (Object)illegalStateException6, (long)7005878036018818933L, (long)l12);
                                }
                            }
                        }
                        boolean bl = string.contains(".binds.");
                        try {
                            try {
                                if (!bl) break block59;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw StringDecryptor.a("r", (Object)illegalStateException, (long)7005878036018818933L, (long)l12);
                            }
                            d.add(string);
                            continue;
                        }
                        catch (IllegalStateException illegalStateException) {
                            try {
                                throw StringDecryptor.a("r", (Object)illegalStateException, (long)7005878036018818933L, (long)l12);
                            }
                            catch (IllegalStateException illegalStateException7) {
                                throw StringDecryptor.a("r", (Object)illegalStateException7, (long)7005878036018818933L, (long)l12);
                            }
                        }
                    }
                    boolean bl = string.contains(".client.");
                    try {
                        try {
                            if (!bl) continue;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw StringDecryptor.a("r", (Object)illegalStateException, (long)7005878036018818933L, (long)l12);
                        }
                        e.add(string);
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw StringDecryptor.a("r", (Object)illegalStateException, (long)7005878036018818933L, (long)l12);
                    }
                }
                try {
                    try {
                        if (!f) break block60;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw StringDecryptor.a("r", (Object)illegalStateException, (long)7005878036018818933L, (long)l12);
                    }
                    Boze.a.info("Loading selected configs");
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l15;
                    sY.i(objectArray3);
                    return;
                }
                catch (IllegalStateException illegalStateException) {
                    try {
                        throw StringDecryptor.a("r", (Object)illegalStateException, (long)7005878036018818933L, (long)l12);
                    }
                    catch (IllegalStateException illegalStateException8) {
                        throw StringDecryptor.a("r", (Object)illegalStateException8, (long)7005878036018818933L, (long)l12);
                    }
                }
            }
            boolean bl = b.isEmpty();
            try {
                try {
                    if (!bl) break block61;
                }
                catch (IllegalStateException illegalStateException) {
                    throw StringDecryptor.a("r", (Object)illegalStateException, (long)7005878036018818933L, (long)l12);
                }
            }
            catch (IllegalStateException illegalStateException) {
                try {
                    throw StringDecryptor.a("r", (Object)illegalStateException, (long)7005878036018818933L, (long)l12);
                }
                catch (IllegalStateException illegalStateException9) {
                    throw StringDecryptor.a("r", (Object)illegalStateException9, (long)7005878036018818933L, (long)l12);
                }
            }
            {
                if (a.isEmpty()) break block61;
            }
            Boze.a.info("No 2.0 selected configs, loading 1.0 legacy main config");
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = "MAIN_PROFILE";
            objectArray4[0] = l11;
            CompoundTag compoundTag = sY.b(objectArray4);
            try {
                try {
                    if (compoundTag == null) break block61;
                }
                catch (IllegalStateException illegalStateException) {
                    throw StringDecryptor.a("r", (Object)illegalStateException, (long)7005878036018818933L, (long)l12);
                }
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = compoundTag;
                objectArray5[0] = l10;
                StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("r", (Object)new Object[0], (long)7063687889172199265L, (long)l12), (Object)objectArray5, (long)6924847770296360449L, (long)l12);
            }
            catch (IllegalStateException illegalStateException) {
                throw StringDecryptor.a("r", (Object)illegalStateException, (long)7005878036018818933L, (long)l12);
            }
        }
        Boze.a.info("Saving default configs");
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l;
        objectArray6[0] = false;
        sY.e(objectArray6);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * Exception decompiling
     */
    public static void b(Object[] var0) {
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void c(Object[] var0) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object[] v6 = new Object[0];
        Object v7 = null;
        Object var10_8 = null;
        Object var11_7 = null;
        Object var12_10 = null;
        Object var13_9 = null;
        boolean var1_1 = false;
        Object var2_3 = null;
        long var3_2 = 0L;
        String var5_4 = null;
        long var6_5 = 0L;
        long var8_6 = 0L;
        block14: {
            block12: {
                block13: {
                    var1_1 = (Boolean)var0[0];
                    var3_2 = (Long)var0[1];
                    var2_3 = (rR)var0[2];
                    var5_4 = (String)var0[3];
                    v0 = var3_2 = sY.g ^ var3_2;
                    var6_5 = v0 ^ 67955140659148L;
                    var8_6 = v0 ^ 111062369620566L;
                    v1 = new Object[2];
                    v1[1] = var2_3.o;
                    v1[0] = var8_6;
                    var11_7 = sY.a(v1);
                    var10_8 = StringDecryptor.a("r", (long)9145796995425237179L, (long)var3_2);
                    try {
                        if (var10_8 != false) break block12;
                    }
                    catch (IllegalStateException v2) {
                        try {
                            throw StringDecryptor.a("r", (Object)v2, (long)9102873133139095583L, (long)var3_2);
                        }
                        catch (IllegalStateException v3) {
                            throw StringDecryptor.a("r", (Object)v3, (long)9102873133139095583L, (long)var3_2);
                        }
                    }
                    {
                        if (var11_7 != null) break block13;
                        return;
                    }
                }
                var2_3.n.add(var5_4);
            }
            try {
                if (var10_8 != false) break block14;
            }
            catch (IllegalStateException v4) {
                try {
                    throw StringDecryptor.a("r", (Object)v4, (long)9102873133139095583L, (long)var3_2);
                }
                catch (IllegalStateException v5) {
                    throw StringDecryptor.a("r", (Object)v5, (long)9102873133139095583L, (long)var3_2);
                }
            }
            {
                if (!var1_1) { /* pseudo: GOTO lbl46 */ }
            }
            var13_9 = var11_7;
            var12_10 = var5_4;
            // pseudo: ub_.b(new Object[]{(Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$save$0(java.lang.String net.minecraft.nbt.CompoundTag ), ()V)((String)var12_10, (CompoundTag)var13_9)});
        }
        try {
            if (var10_8 == false) return;
lbl46:
            // 2 sources

            v6 = new Object[3];
            v6[2] = var11_7;
            v6[1] = var6_5;
            v6[0] = var5_4;
            sY.h(v6);
            return;
        }
        catch (IllegalStateException v7) {
            throw StringDecryptor.a("r", (Object)v7, (long)9102873133139095583L, (long)var3_2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void d(Object[] var0) {
        Object[] v0 = new Object[0];
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object var10_8 = null;
        Object var11_12 = null;
        Object var12_11 = null;
        Object var13_10 = null;
        Object var14_9 = null;
        boolean var1_1 = false;
        long var2_3 = 0L;
        Object var4_2 = null;
        long var5_4 = 0L;
        Object var7_6 = null;
        Object var8_5 = null;
        Object var9_7 = null;
        block18: {
            var1_1 = (Boolean)var0[0];
            var4_2 = (Module)var0[1];
            var2_3 = (Long)var0[2];
            var5_4 = (var2_3 = sY.g ^ var2_3) ^ 68945457485966L;
            v0 = new Object[1];
            v0[0] = var5_4;
            var8_5 = StringDecryptor.a("\u00fd", (Object)var4_2, (Object)v0, (long)7268992899723264498L, (long)var2_3);
            var7_6 = StringDecryptor.a("r", (long)7308937409985013866L, (long)var2_3);
            try {
                if (var8_5 == null) {
                    return;
                }
            }
            catch (IllegalStateException v1) {
                throw StringDecryptor.a("r", (Object)v1, (long)7297778005721934602L, (long)var2_3);
            }
            var9_7 = le_.x.y.b(new Object[0]);
            try {
                v2 = var9_7;
            }
            catch (IllegalStateException v3) {
                try {
                    throw StringDecryptor.a("r", (Object)v3, (long)7297778005721934602L, (long)var2_3);
                }
                catch (IllegalStateException v4) {
                    try {
                        throw StringDecryptor.a("r", (Object)v4, (long)7297778005721934602L, (long)var2_3);
                    }
                    catch (IllegalStateException v5) {
                        throw StringDecryptor.a("r", (Object)v5, (long)7297778005721934602L, (long)var2_3);
                    }
                }
            }
            {
                if (v2 != null && !var9_7.isEmpty()) break block18;
            }
            var9_7 = "v2.main.default";
            le_.x.y.d(new Object[]{var9_7});
        }
        var10_8 = var9_7;
        var14_9 = var8_5;
        var13_10 = var4_2;
        var12_11 = var10_8;
        // pseudo: var11_12 = (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$save$1(java.lang.String dev.boze.client.Module net.minecraft.nbt.CompoundTag ), ()V)((String)var12_11, (Module)var13_10, (CompoundTag)var14_9);
        try {
            try {
                if (var1_1) {
                }
                // pseudo: GOTO lbl53
            }
            catch (IllegalStateException v6) {
                throw StringDecryptor.a("r", (Object)v6, (long)7297778005721934602L, (long)var2_3);
            }
            ub_.b(new Object[]{var11_12});
        }
        catch (IllegalStateException v7) {
            throw StringDecryptor.a("r", (Object)v7, (long)7297778005721934602L, (long)var2_3);
        }
        try {
            return;
lbl53:
            // 1 sources

            var11_12.run();
            return;
        }
        catch (IllegalStateException v8) {
            throw StringDecryptor.a("r", (Object)v8, (long)7297778005721934602L, (long)var2_3);
        }
    }

    public static void e(Object[] objectArray) {
        boolean bl;
        String string;
        String string2;
        String string3;
        String string4;
        long l;
        block14: {
            boolean bl2;
            block15: {
                CallSite callSite;
                long l10;
                block12: {
                    block13: {
                        block10: {
                            block11: {
                                block8: {
                                    block9: {
                                        bl2 = (Boolean)objectArray[0];
                                        l10 = (Long)objectArray[1];
                                        l = (l10 = g ^ l10) ^ 0x46D39DEAB997L;
                                        string4 = le_.x.y.b(new Object[0]);
                                        string3 = le_.x.z.b(new Object[0]);
                                        string2 = le_.x.A.b(new Object[0]);
                                        callSite = StringDecryptor.a("r", (long)2193186177182339947L, (long)l10);
                                        string = le_.x.B.b(new Object[0]);
                                        try {
                                            bl = string4.isEmpty();
                                            if (callSite == false) break block8;
                                            if (!bl) break block9;
                                        }
                                        catch (IllegalStateException illegalStateException) {
                                            throw StringDecryptor.a("r", (Object)illegalStateException, (long)2181895624147767307L, (long)l10);
                                        }
                                        string4 = "v2.main.default";
                                        le_.x.y.d(new Object[]{string4});
                                    }
                                    bl = string3.isEmpty();
                                }
                                try {
                                    if (callSite == false) break block10;
                                    if (!bl) break block11;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw StringDecryptor.a("r", (Object)illegalStateException, (long)2181895624147767307L, (long)l10);
                                }
                                string3 = "v2.visuals.default";
                                le_.x.z.d(new Object[]{string3});
                            }
                            bl = string2.isEmpty();
                        }
                        try {
                            if (callSite == false) break block12;
                            if (!bl) break block13;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw StringDecryptor.a("r", (Object)illegalStateException, (long)2181895624147767307L, (long)l10);
                        }
                        string2 = "v2.binds.default";
                        le_.x.A.d(new Object[]{string2});
                    }
                    bl = string.isEmpty();
                }
                try {
                    if (callSite == false) break block14;
                    if (!bl) break block15;
                }
                catch (IllegalStateException illegalStateException) {
                    throw StringDecryptor.a("r", (Object)illegalStateException, (long)2181895624147767307L, (long)l10);
                }
                string = "v2.client.default";
                le_.x.B.d(new Object[]{string});
            }
            bl = bl2;
        }
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = string;
        objectArray2[4] = string2;
        objectArray2[3] = l;
        objectArray2[2] = string3;
        objectArray2[1] = string4;
        objectArray2[0] = bl;
        sY.f(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void f(Object[] var0) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object[] v2 = new Object[0];
        Object[] v3 = new Object[0];
        Object[] v4 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object[] v8 = new Object[0];
        Object v9 = null;
        long var10_8 = 0L;
        long var12_9 = 0L;
        long var14_10 = 0L;
        long var16_11 = 0L;
        Object var18_16 = null;
        Object var19_12 = null;
        long var1_4 = 0L;
        Object var20_13 = null;
        Object var21_14 = null;
        Object var22_15 = null;
        Object var23_24 = null;
        Object var24_23 = null;
        Object var25_22 = null;
        Object var26_21 = null;
        Object var27_20 = null;
        Object var28_19 = null;
        Object var29_18 = null;
        Object var30_17 = null;
        String var3_3 = null;
        String var4_5 = null;
        String var5_6 = null;
        String var6_2 = null;
        boolean var7_1 = false;
        long var8_7 = 0L;
        block7: {
            var7_1 = (Boolean)var0[0];
            var6_2 = (String)var0[1];
            var3_3 = (String)var0[2];
            var1_4 = (Long)var0[3];
            var4_5 = (String)var0[4];
            var5_6 = (String)var0[5];
            v0 = var1_4 = sY.g ^ var1_4;
            var8_7 = v0 ^ 54921933522814L;
            var10_8 = v0 ^ 96022900765208L;
            var12_9 = v0 ^ 24268609167581L;
            var14_10 = v0 ^ 15228194603378L;
            var16_11 = v0 ^ 73608530099601L;
            v1 = new Object[1];
            v1[0] = var8_7;
            var19_12 = StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("r", (Object)new Object[0], (long)8757327991679905006L, (long)var1_4), (Object)v1, (long)8653102994626770492L, (long)var1_4);
            v2 = new Object[1];
            v2[0] = var16_11;
            var20_13 = StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("r", (Object)new Object[0], (long)8757327991679905006L, (long)var1_4), (Object)v2, (long)8831798571103247934L, (long)var1_4);
            v3 = new Object[1];
            v3[0] = var12_9;
            var21_14 = StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("r", (Object)new Object[0], (long)8757327991679905006L, (long)var1_4), (Object)v3, (long)8742576840061273491L, (long)var1_4);
            v4 = new Object[1];
            v4[0] = var10_8;
            var22_15 = StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("r", (Object)new Object[0], (long)8757327991679905006L, (long)var1_4), (Object)v4, (long)8822891828080028539L, (long)var1_4);
            v5 = StringDecryptor.a("r", (long)8793672047180184670L, (long)var1_4);
            sY.b.add(var6_2);
            sY.c.add(var3_3);
            var18_16 = v5;
            try {
                sY.d.add(var4_5);
                sY.e.add(var5_6);
                if (var18_16 != false) break block7;
            }
            catch (IllegalStateException v6) {
                try {
                    throw StringDecryptor.a("r", (Object)v6, (long)8842506883976721658L, (long)var1_4);
                }
                catch (IllegalStateException v7) {
                    throw StringDecryptor.a("r", (Object)v7, (long)8842506883976721658L, (long)var1_4);
                }
            }
            {
                if (!var7_1) { /* pseudo: GOTO lbl62 */ }
            }
            var30_17 = var22_15;
            var29_18 = var21_14;
            var28_19 = var20_13;
            var27_20 = var19_12;
            var26_21 = var5_6;
            var25_22 = var4_5;
            var24_23 = var3_3;
            var23_24 = var6_2;
            // pseudo: ub_.b(new Object[]{(Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$save$2(java.lang.String java.lang.String java.lang.String java.lang.String net.minecraft.nbt.CompoundTag net.minecraft.nbt.CompoundTag net.minecraft.nbt.CompoundTag net.minecraft.nbt.CompoundTag ), ()V)((String)var23_24, (String)var24_23, (String)var25_22, (String)var26_21, (CompoundTag)var27_20, (CompoundTag)var28_19, (CompoundTag)var29_18, (CompoundTag)var30_17)});
        }
        try {
            if (var18_16 == false) return;
lbl62:
            // 2 sources

            v8 = new Object[9];
            v8[8] = var22_15;
            v8[7] = var21_14;
            v8[6] = var20_13;
            v8[5] = var19_12;
            v8[4] = var5_6;
            v8[3] = var4_5;
            v8[2] = var3_3;
            v8[1] = var6_2;
            v8[0] = var14_10;
            sY.g(v8);
            return;
        }
        catch (IllegalStateException v9) {
            throw StringDecryptor.a("r", (Object)v9, (long)8842506883976721658L, (long)var1_4);
        }
    }

    private static void g(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        String string = (String)objectArray[1];
        String string2 = (String)objectArray[2];
        String string3 = (String)objectArray[3];
        String string4 = (String)objectArray[4];
        CompoundTag compoundTag = (CompoundTag)objectArray[5];
        CompoundTag compoundTag2 = (CompoundTag)objectArray[6];
        CompoundTag compoundTag3 = (CompoundTag)objectArray[7];
        CompoundTag compoundTag4 = (CompoundTag)objectArray[8];
        CompoundTag compoundTag5 = new CompoundTag();
        compoundTag5.putString("main", string);
        compoundTag5.putString("visuals", string2);
        compoundTag5.putString("binds", string3);
        compoundTag5.putString("client", string4);
        CompoundTag compoundTag6 = compoundTag5;
        CompletableFuture<Void> completableFuture = CompletableFuture.runAsync(() -> {
            long l = g ^ 0x638F2F51C0C7L;
            long l10 = l ^ 0x51C01E866215L;
            Object[] objectArray = new Object[3];
            objectArray[2] = compoundTag6;
            objectArray[1] = l10;
            objectArray[0] = "v2.special.selection";
            sY.h(objectArray);
        }, ub_.a);
        CompoundTag compoundTag7 = compoundTag;
        String string5 = string;
        CompletableFuture<Void> completableFuture2 = CompletableFuture.runAsync(() -> {
            long l = g ^ 0x19BF8A9313A6L;
            long l10 = l ^ 0x2BF0BB44B174L;
            Object[] objectArray = new Object[3];
            objectArray[2] = compoundTag7;
            objectArray[1] = l10;
            objectArray[0] = string5;
            sY.h(objectArray);
        }, ub_.a);
        CompoundTag compoundTag8 = compoundTag2;
        String string6 = string2;
        CompletableFuture<Void> completableFuture3 = CompletableFuture.runAsync(() -> {
            long l = g ^ 0x207F6680DE07L;
            long l10 = l ^ 0x123057577CD5L;
            Object[] objectArray = new Object[3];
            objectArray[2] = compoundTag8;
            objectArray[1] = l10;
            objectArray[0] = string6;
            sY.h(objectArray);
        }, ub_.a);
        CompoundTag compoundTag9 = compoundTag3;
        String string7 = string3;
        CompletableFuture<Void> completableFuture4 = CompletableFuture.runAsync(() -> {
            long l = g ^ 0x29BED0FE6C90L;
            long l10 = l ^ 0x1BF1E129CE42L;
            Object[] objectArray = new Object[3];
            objectArray[2] = compoundTag9;
            objectArray[1] = l10;
            objectArray[0] = string7;
            sY.h(objectArray);
        }, ub_.a);
        CompoundTag compoundTag10 = compoundTag4;
        String string8 = string4;
        CompletableFuture<Void> completableFuture5 = CompletableFuture.runAsync(() -> {
            long l = g ^ 0x7A1A7C374C0EL;
            long l10 = l ^ 0x48554DE0EEDCL;
            Object[] objectArray = new Object[3];
            objectArray[2] = compoundTag10;
            objectArray[1] = l10;
            objectArray[0] = string8;
            sY.h(objectArray);
        }, ub_.a);
        CompletableFuture.allOf(completableFuture, completableFuture2, completableFuture3, completableFuture4, completableFuture5).join();
    }

    public static void h(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        CompoundTag compoundTag = (CompoundTag)objectArray[2];
        long l10 = (l = g ^ l) ^ 0x48F947B905E4L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = dF.PROFILE;
        objectArray2[2] = compoundTag;
        objectArray2[1] = l10;
        objectArray2[0] = string;
        sQ.f(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void i(Object[] objectArray) {
        block33: {
            String string;
            CallSite callSite;
            String string2;
            String string3;
            String string4;
            long l;
            long l10;
            block37: {
                block32: {
                    Object object;
                    block31: {
                        CompoundTag compoundTag;
                        block36: {
                            block30: {
                                Object object2;
                                block29: {
                                    block35: {
                                        block28: {
                                            Object object3;
                                            block27: {
                                                block34: {
                                                    block26: {
                                                        Object object4;
                                                        block25: {
                                                            l10 = (Long)objectArray[0];
                                                            long l11 = l10 = g ^ l10;
                                                            long l12 = l11 ^ 0x36E7FCDB8603L;
                                                            l = l11 ^ 0x774D61D0996FL;
                                                            Object[] objectArray2 = new Object[2];
                                                            objectArray2[1] = "v2.special.selection";
                                                            objectArray2[0] = l12;
                                                            compoundTag = sY.b(objectArray2);
                                                            string4 = null;
                                                            string3 = null;
                                                            string2 = null;
                                                            callSite = StringDecryptor.a("r", (long)2232264622808241150L, (long)l10);
                                                            string = null;
                                                            try {
                                                                object4 = compoundTag.getString("main");
                                                                if (callSite == false) break block25;
                                                            }
                                                            catch (IllegalStateException illegalStateException) {
                                                                try {
                                                                    throw StringDecryptor.a("r", (Object)illegalStateException, (long)2221116220103889054L, (long)l10);
                                                                }
                                                                catch (IllegalStateException illegalStateException2) {
                                                                    throw StringDecryptor.a("r", (Object)illegalStateException2, (long)2221116220103889054L, (long)l10);
                                                                }
                                                            }
                                                            {
                                                                if (!((Optional)object4).isPresent()) break block26;
                                                            }
                                                            object4 = compoundTag.getString("main").get();
                                                        }
                                                        string4 = (String)object4;
                                                        le_.x.y.d(new Object[]{string4});
                                                        break block34;
                                                    }
                                                    le_.x.y.d(new Object[]{"v2.main.default"});
                                                }
                                                try {
                                                    object3 = compoundTag.getString("visuals");
                                                    if (callSite == false) break block27;
                                                }
                                                catch (IllegalStateException illegalStateException) {
                                                    try {
                                                        throw StringDecryptor.a("r", (Object)illegalStateException, (long)2221116220103889054L, (long)l10);
                                                    }
                                                    catch (IllegalStateException illegalStateException3) {
                                                        throw StringDecryptor.a("r", (Object)illegalStateException3, (long)2221116220103889054L, (long)l10);
                                                    }
                                                }
                                                {
                                                    if (!((Optional)object3).isPresent()) break block28;
                                                }
                                                object3 = compoundTag.getString("visuals").get();
                                            }
                                            string3 = (String)object3;
                                            le_.x.z.d(new Object[]{string3});
                                            break block35;
                                        }
                                        le_.x.z.d(new Object[]{"v2.visuals.default"});
                                    }
                                    try {
                                        object2 = compoundTag.getString("binds");
                                        if (callSite == false) break block29;
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        try {
                                            throw StringDecryptor.a("r", (Object)illegalStateException, (long)2221116220103889054L, (long)l10);
                                        }
                                        catch (IllegalStateException illegalStateException4) {
                                            throw StringDecryptor.a("r", (Object)illegalStateException4, (long)2221116220103889054L, (long)l10);
                                        }
                                    }
                                    {
                                        if (!((Optional)object2).isPresent()) break block30;
                                    }
                                    object2 = compoundTag.getString("binds").get();
                                }
                                string2 = (String)object2;
                                le_.x.A.d(new Object[]{string2});
                                break block36;
                            }
                            le_.x.A.d(new Object[]{"v2.binds.default"});
                        }
                        try {
                            object = compoundTag.getString("client");
                            if (callSite == false) break block31;
                        }
                        catch (IllegalStateException illegalStateException) {
                            try {
                                throw StringDecryptor.a("r", (Object)illegalStateException, (long)2221116220103889054L, (long)l10);
                            }
                            catch (IllegalStateException illegalStateException5) {
                                throw StringDecryptor.a("r", (Object)illegalStateException5, (long)2221116220103889054L, (long)l10);
                            }
                        }
                        {
                            if (!((Optional)object).isPresent()) break block32;
                        }
                        object = compoundTag.getString("client").get();
                    }
                    string = (String)object;
                    le_.x.B.d(new Object[]{string});
                    break block37;
                }
                le_.x.B.d(new Object[]{"v2.client.default"});
            }
            try {
                Object[] objectArray3 = new Object[5];
                objectArray3[4] = l;
                objectArray3[3] = string;
                objectArray3[2] = string2;
                objectArray3[1] = string3;
                objectArray3[0] = string4;
                sY.j(objectArray3);
                if (StringDecryptor.a("r", (long)2088083077391959922L, (long)l10) == false) break block33;
            }
            catch (IllegalStateException illegalStateException) {
                try {
                    throw StringDecryptor.a("r", (Object)illegalStateException, (long)2221116220103889054L, (long)l10);
                }
                catch (IllegalStateException illegalStateException6) {
                    throw StringDecryptor.a("r", (Object)illegalStateException6, (long)2221116220103889054L, (long)l10);
                }
            }
            {
                StringDecryptor.a("r", (callSite == false ? 1 : 0) != 0, (long)2213809068268570396L, (long)l10);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void j(Object[] objectArray) {
        CompoundTag compoundTag;
        long l;
        String string;
        block25: {
            CompoundTag compoundTag2;
            String string2;
            block24: {
                CompoundTag compoundTag3;
                String string3;
                block23: {
                    CompoundTag compoundTag4;
                    String string4 = (String)objectArray[0];
                    string3 = (String)objectArray[1];
                    string2 = (String)objectArray[2];
                    string = (String)objectArray[3];
                    l = (Long)objectArray[4];
                    long l10 = (l = g ^ l) ^ 0x7FB1B9E408CFL;
                    String string5 = string4;
                    CompletableFuture<CompoundTag> completableFuture = CompletableFuture.supplyAsync(() -> {
                        long l = g ^ 0x4DDC52776D2AL;
                        long l10 = l ^ 0x6F370D6B2EB6L;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = string5;
                        objectArray[0] = l10;
                        return sY.b(objectArray);
                    }, ub_.a);
                    CallSite callSite = StringDecryptor.a("r", (long)6553840189909522423L, (long)l);
                    String string6 = string3;
                    CompletableFuture<CompoundTag> completableFuture2 = CompletableFuture.supplyAsync(() -> {
                        long l = g ^ 0x3432475E4662L;
                        long l10 = l ^ 0x16D9184205FEL;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = string6;
                        objectArray[0] = l10;
                        return sY.b(objectArray);
                    }, ub_.a);
                    String string7 = string2;
                    CompletableFuture<CompoundTag> completableFuture3 = CompletableFuture.supplyAsync(() -> {
                        long l = g ^ 0xCA7EDEE723DL;
                        long l10 = l ^ 0x2E4CB2F231A1L;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = string7;
                        objectArray[0] = l10;
                        return sY.b(objectArray);
                    }, ub_.a);
                    String string8 = string;
                    CompletableFuture<CompoundTag> completableFuture4 = CompletableFuture.supplyAsync(() -> {
                        long l = g ^ 0x140C63660473L;
                        long l10 = l ^ 0x36E73C7A47EFL;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = string8;
                        objectArray[0] = l10;
                        return sY.b(objectArray);
                    }, ub_.a);
                    CompletableFuture.allOf(completableFuture, completableFuture2, completableFuture3, completableFuture4).join();
                    CompoundTag compoundTag5 = completableFuture.join();
                    compoundTag3 = completableFuture2.join();
                    compoundTag2 = completableFuture3.join();
                    compoundTag = completableFuture4.join();
                    try {
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = l10;
                        objectArray2[1] = compoundTag5;
                        objectArray2[0] = string4;
                        if (!sV.c(objectArray2)) {
                            return;
                        }
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw StringDecryptor.a("r", (Object)illegalStateException, (long)6546984100378629271L, (long)l);
                    }
                    try {
                        compoundTag4 = compoundTag5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        try {
                            throw StringDecryptor.a("r", (Object)illegalStateException, (long)6546984100378629271L, (long)l);
                        }
                        catch (IllegalStateException illegalStateException2) {
                            throw StringDecryptor.a("r", (Object)illegalStateException2, (long)6546984100378629271L, (long)l);
                        }
                    }
                    {
                        if (compoundTag4 == null) break block23;
                    }
                    StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("r", (Object)new Object[0], (long)6477633235847761027L, (long)l), (Object)compoundTag5, (long)6451671363883124388L, (long)l);
                    b.add(string4);
                }
                try {
                    try {
                        if (compoundTag3 == null) break block24;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw StringDecryptor.a("r", (Object)illegalStateException, (long)6546984100378629271L, (long)l);
                    }
                    StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("r", (Object)new Object[0], (long)6477633235847761027L, (long)l), (Object)compoundTag3, (long)6386482992690027090L, (long)l);
                    c.add(string3);
                }
                catch (IllegalStateException illegalStateException) {
                    throw StringDecryptor.a("r", (Object)illegalStateException, (long)6546984100378629271L, (long)l);
                }
            }
            try {
                try {
                    if (compoundTag2 == null) break block25;
                }
                catch (IllegalStateException illegalStateException) {
                    throw StringDecryptor.a("r", (Object)illegalStateException, (long)6546984100378629271L, (long)l);
                }
                StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("r", (Object)new Object[0], (long)6477633235847761027L, (long)l), (Object)compoundTag2, (long)6392286913950263454L, (long)l);
                d.add(string2);
            }
            catch (IllegalStateException illegalStateException) {
                throw StringDecryptor.a("r", (Object)illegalStateException, (long)6546984100378629271L, (long)l);
            }
        }
        try {
            if (compoundTag != null) {
                StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("r", (Object)new Object[0], (long)6477633235847761027L, (long)l), (Object)compoundTag, (long)6497704046631108430L, (long)l);
                e.add(string);
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw StringDecryptor.a("r", (Object)illegalStateException, (long)6546984100378629271L, (long)l);
        }
        try {
            return;
        }
        catch (IllegalStateException illegalStateException) {
            try {
                throw StringDecryptor.a("r", (Object)illegalStateException, (long)6546984100378629271L, (long)l);
            }
            catch (IllegalStateException illegalStateException3) {
                throw StringDecryptor.a("r", (Object)illegalStateException3, (long)6546984100378629271L, (long)l);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    public static boolean a() {
        boolean bl;
        block2: {
            block3: {
                long l = g ^ 0x228C5232DC8DL;
                boolean bl2 = sQ.b();
                try {
                    bl = a.isEmpty();
                    if (bl2) break block2;
                    if (bl) break block3;
                }
                catch (IllegalStateException illegalStateException) {
                    throw sY.a((IllegalStateException)illegalStateException);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    private static /* synthetic */ void lambda$save$2(String string, String string2, String string3, String string4, CompoundTag compoundTag, CompoundTag compoundTag2, CompoundTag compoundTag3, CompoundTag compoundTag4) {
        long l = g ^ 0x38188E4B32A8L;
        long l10 = l ^ 0x398BDDEBD221L;
        Object[] objectArray = new Object[9];
        objectArray[8] = compoundTag4;
        objectArray[7] = compoundTag3;
        objectArray[6] = compoundTag2;
        objectArray[5] = compoundTag;
        objectArray[4] = string4;
        objectArray[3] = string3;
        objectArray[2] = string2;
        objectArray[1] = string;
        objectArray[0] = l10;
        sY.g(objectArray);
    }

    private static /* synthetic */ void lambda$save$1(String string, Module module, CompoundTag compoundTag) {
        CompoundTag compoundTag2;
        long l;
        block2: {
            Tag tag;
            block3: {
                long l10;
                long l11 = l10 = g ^ 0x603057FAA341L;
                long l12 = l11 ^ 0x42DB08E6E0DDL;
                l = l11 ^ 0x527F662D0193L;
                Object[] objectArray = new Object[2];
                objectArray[1] = string;
                objectArray[0] = l12;
                compoundTag2 = sY.b(objectArray);
                boolean bl = sQ.b();
                try {
                    tag = compoundTag2;
                    if (bl) break block2;
                    if (tag != null) break block3;
                }
                catch (IllegalStateException illegalStateException) {
                    throw sY.a((IllegalStateException)illegalStateException);
                }
                compoundTag2 = new CompoundTag();
            }
            tag = compoundTag2.put(module.c, compoundTag);
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = compoundTag2;
        objectArray[1] = l;
        objectArray[0] = string;
        sY.h(objectArray);
    }

    private static /* synthetic */ void lambda$save$0(String string, CompoundTag compoundTag) {
        long l = g ^ 0x1EAD21487ED7L;
        long l10 = l ^ 0x2CE2109FDC05L;
        Object[] objectArray = new Object[3];
        objectArray[2] = compoundTag;
        objectArray[1] = l10;
        objectArray[0] = string;
        sY.h(objectArray);
    }

    static {
        g = 6014510620006L;
        j = new HashMap(13);
        a = new HashSet();
        b = new HashSet();
        c = new HashSet();
        d = new HashSet();
        e = new HashSet();
        f = false;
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

