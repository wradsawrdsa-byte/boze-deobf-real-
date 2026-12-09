/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.o6;
import dev.boze.client.o8;
import dev.boze.client.o_;
import dev.boze.client.vA;
import dev.boze.client.vB;
import dev.boze.client.vC;
import dev.boze.client.vD;
import dev.boze.client.vE;
import dev.boze.client.vF;
import dev.boze.client.vx_;
import dev.boze.client.vy_;
import dev.boze.client.vz_;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class o5 {
    private static final double[] a;
    private static final Vec3 b;
    public static final Comparator c;
    public static final Comparator d;
    private static final long e;
    private static final long i;

    public static vA a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        vD vD2 = (vD)objectArray[1];
        long l10 = (l = e ^ l) ^ 0x27420D5391B8L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = (vx_2, vx_3, n, n10) -> true;
        objectArray2[1] = l10;
        objectArray2[0] = vD2;
        return StringDecryptor.a("r", (Object)objectArray2, (long)4913399806253804274L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static vA b(Object[] var0) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object[] v2 = new Object[0];
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object[] v3 = new Object[0];
        Object[] v30 = new Object[0];
        Object v31 = null;
        Object v4 = null;
        Object[] v5 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var11_7 = 0L;
        long var13_8 = 0L;
        long var15_9 = 0L;
        Object var17_10 = null;
        Object var18_11 = null;
        Object var19_12 = null;
        Object var1_3 = null;
        Object var21_13 = null;
        Object var22_14 = null;
        Object var23_15 = null;
        Object var25_16 = null;
        Object var26_17 = null;
        Object var27_19 = null;
        Object var28_20 = null;
        Object var2_1 = null;
        Object var30_23 = null;
        Object var31_24 = null;
        Object var33_18 = null;
        Object var34_22 = null;
        Object var35_21 = null;
        long var3_2 = 0L;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block40: {
            block41: {
                block43: {
                    block44: {
                        block38: {
                            block39: {
                                block36: {
                                    block37: {
                                        block35: {
                                            block34: {
                                                block42: {
                                                    block32: {
                                                        block33: {
                                                            var2_1 = (vD)var0[0];
                                                            var3_2 = (Long)var0[1];
                                                            var1_3 = (o8)var0[2];
                                                            v0 = var3_2 = o5.e ^ var3_2;
                                                            var5_4 = v0 ^ 94256307205351L;
                                                            var7_5 = v0 ^ 61010657943528L;
                                                            var9_6 = v0 ^ 128012370680255L;
                                                            var11_7 = v0 ^ 68876111386765L;
                                                            var13_8 = v0 ^ 99693319462304L;
                                                            var15_9 = v0 ^ 135223207471336L;
                                                            v1 = StringDecryptor.a("r", (long)3546073404298105346L, (long)var3_2);
                                                            v2 = new Object[1];
                                                            v2[0] = var9_6;
                                                            StringDecryptor.a("r", (Object)v2, (long)3459659668087595544L, (long)var3_2);
                                                            var17_10 = v1;
                                                            try {
                                                                v3 = new Object[2];
                                                                v3[1] = var5_4;
                                                                v3[0] = var2_1;
                                                                if (StringDecryptor.a("r", (Object)v3, (long)3496751192071123428L, (long)var3_2) == false) {
                                                                    return null;
                                                                }
                                                            }
                                                            catch (CancellationException v4) {
                                                                throw StringDecryptor.a("r", (Object)v4, (long)3497021976608339037L, (long)var3_2);
                                                            }
                                                            var18_11 = StringDecryptor.a("r", (Object)new Object[0], (long)3746764147494325931L, (long)var3_2);
                                                            var19_12 = System.nanoTime();
                                                            v5 = new Object[2];
                                                            v5[1] = StringDecryptor.a("\u00fd", (Object)var2_1, (long)3650921391734917416L, (long)var3_2);
                                                            v5[0] = var7_5;
                                                            var21_13 = StringDecryptor.a("r", (Object)v5, (long)3648785562579340539L, (long)var3_2);
                                                            try {
                                                                v6 = var2_1;
                                                                if (var17_10 == false) break block32;
                                                            }
                                                            catch (CancellationException v7) {
                                                                try {
                                                                    throw StringDecryptor.a("r", (Object)v7, (long)3497021976608339037L, (long)var3_2);
                                                                }
                                                                catch (CancellationException v8) {
                                                                    throw StringDecryptor.a("r", (Object)v8, (long)3497021976608339037L, (long)var3_2);
                                                                }
                                                            }
                                                            {
                                                                if (StringDecryptor.a("\u00fd", (Object)v6, (long)3529168626087964687L, (long)var3_2) != null) break block33;
                                                            }
                                                            v9 = new Object[4];
                                                            v9[3] = var1_3;
                                                            v9[2] = var21_13;
                                                            v9[1] = var15_9;
                                                            v9[0] = var2_1;
                                                            v10 = StringDecryptor.a("r", (Object)v9, (long)3622874480233537373L, (long)var3_2);
                                                            break block42;
                                                        }
                                                        v6 = var2_1;
                                                    }
                                                    v11 = new Object[4];
                                                    v11[3] = var1_3;
                                                    v11[2] = var21_13;
                                                    v11[1] = var11_7;
                                                    v11[0] = v6;
                                                    v10 = StringDecryptor.a("r", (Object)v11, (long)3947924857083571262L, (long)var3_2);
                                                }
                                                var22_14 = v10;
                                                var23_15 = System.nanoTime();
                                                try {
                                                    v12 = var18_11;
                                                    if (var17_10 == false) break block34;
                                                }
                                                catch (CancellationException v13) {
                                                    try {
                                                        throw StringDecryptor.a("r", (Object)v13, (long)3497021976608339037L, (long)var3_2);
                                                    }
                                                    catch (CancellationException v14) {
                                                        throw StringDecryptor.a("r", (Object)v14, (long)3497021976608339037L, (long)var3_2);
                                                    }
                                                }
                                                {
                                                    if (v12 == null) break block35;
                                                }
                                                var18_11.c += var23_15 - var19_12;
                                                v12 = var18_11;
                                            }
                                            v12.B += (long)var22_14.size();
                                        }
                                        try {
                                            v15 /* !! */  = var22_14.isEmpty();
                                            if (var17_10 == false) break block36;
                                        }
                                        catch (CancellationException v16) {
                                            try {
                                                throw StringDecryptor.a("r", (Object)v16, (long)3497021976608339037L, (long)var3_2);
                                            }
                                            catch (CancellationException v17) {
                                                try {
                                                    throw StringDecryptor.a("r", (Object)v17, (long)3497021976608339037L, (long)var3_2);
                                                }
                                                catch (CancellationException v18) {
                                                    throw StringDecryptor.a("r", (Object)v18, (long)3497021976608339037L, (long)var3_2);
                                                }
                                            }
                                        }
                                        {
                                            if (v15 /* !! */  == 0) break block37;
                                            if (var18_11 == null) return null;
                                        }
                                        var18_11.b += var23_15 - var19_12;
                                        return null;
                                    }
                                    v15 /* !! */  = (int)StringDecryptor.a("\u00fd", (Object)var2_1, (long)3483350594639029610L, (long)var3_2);
                                }
                                var25_16 = v15 /* !! */ ;
                                var33_18 = var26_17 = Math.min(var25_16, 0);
                                // pseudo: var27_19 = var22_14.stream().map((Function<vy_, vy_>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$solve$1(int dev.boze.client.vy_ ), (Ldev/boze/client/vy_;)Ldev/boze/client/vy_;)((int)var33_18)).sorted(Comparator.comparingDouble((ToDoubleFunction<vy_>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, aD(), (Ldev/boze/client/vy_;)D)())).limit(o5.i).toList();
                                var28_20 = System.nanoTime();
                                var35_21 = var26_17;
                                var34_22 = var25_16;
                                // pseudo: var30_23 = var27_19.stream().map((Function<vy_, vy_>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$solve$2(int int dev.boze.client.vy_ ), (Ldev/boze/client/vy_;)Ldev/boze/client/vy_;)((int)var34_22, (int)var35_21)).min(Comparator.comparingDouble((ToDoubleFunction<vy_>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, aD(), (Ldev/boze/client/vy_;)D)())).orElse(null);
                                if (var3_2 <= 0L || var18_11 == null) break block43;
                                var31_24 = System.nanoTime();
                                try {
                                    var18_11.d += var28_20 - var23_15;
                                    var18_11.e += var31_24 - var28_20;
                                    var18_11.b += var31_24 - var19_12;
                                    var18_11.L += (long)var22_14.size();
                                    var18_11.M = var26_17;
                                    v19 = var18_11;
                                    v20 = v19;
                                    v21 = v19.N;
                                    v22 = var25_16;
                                    v23 /* !! */  = var17_10;
                                    if (var3_2 > 0L) {
                                        if (v23 /* !! */  == false) break block38;
                                    }
                                    // pseudo: GOTO lbl132
                                }
                                catch (CancellationException v24) {
                                    try {
                                        throw StringDecryptor.a("r", (Object)v24, (long)3497021976608339037L, (long)var3_2);
                                    }
                                    catch (CancellationException v25) {
                                        throw StringDecryptor.a("r", (Object)v25, (long)3497021976608339037L, (long)var3_2);
                                    }
                                }
                                {
                                    v23 /* !! */  = (CallSite)var26_17;
lbl132:
                                    // 2 sources

                                    if (v22 > v23 /* !! */ ) break block39;
                                }
                                v26 = 0L;
                                break block44;
                            }
                            v22 = var27_19.size();
                        }
                        v26 = v22;
                    }
                    v20.N = v21 + v26;
                    var18_11.O = var25_16;
                }
                try {
                    v27 = var30_23;
                    if (var17_10 == false) break block40;
                }
                catch (CancellationException v28) {
                    try {
                        throw StringDecryptor.a("r", (Object)v28, (long)3497021976608339037L, (long)var3_2);
                    }
                    catch (CancellationException v29) {
                        throw StringDecryptor.a("r", (Object)v29, (long)3497021976608339037L, (long)var3_2);
                    }
                }
                {
                    if (v27 != null) break block41;
                }
                return null;
            }
            v27 = var30_23;
        }
        v30 = new Object[2];
        v30[1] = var13_8;
        v30[0] = v27;
        v31 = StringDecryptor.a("r", (Object)v30, (long)3505557857491427713L, (long)var3_2);
        return v31;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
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
    // removed duplicate method

    // removed duplicate method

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
    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Exception decompiling
     */
    private static List c(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [12[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static List d(Object[] objectArray) {
        Object v5826988 = null;
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        l = e ^ l;
        ArrayList<Vec3> arrayList = new ArrayList<Vec3>(0);
        arrayList.add(Vec3.ZERO);
        arrayList.add(new Vec3(d * 0.5, 0.0, 0.0));
        CallSite callSite = StringDecryptor.a("r", (long)-8431426927268085101L, (long)l);
        arrayList.add(new Vec3(-d * 0.5, 0.0, 0.0));
        CallSite callSite2 = callSite;
        arrayList.add(new Vec3(0.0, d9 * 0.5, 0.0));
        arrayList.add(new Vec3(0.0, -d9 * 0.5, 0.0));
        arrayList.add(new Vec3(0.0, 0.0, d * 0.5));
        arrayList.add(new Vec3(0.0, 0.0, -d * 0.5));
        double[] dArray = new double[]{-d, 0.0, d};
        double[] dArray2 = new double[]{-d9, 0.0, d9};
        double[] dArray3 = dArray;
        int n = dArray3.length;
        int n10 = 0;
        block14: while (true) {
            Object object = n10;
            block15: while (object < n) {
                double d10 = dArray3[n10];
                double[] dArray4 = dArray2;
                int n11 = dArray4.length;
                int n12 = 0;
                block16: while (true) {
                    Object object2 = n12;
                    block17: while (object2 < n11) {
                        double d11 = dArray4[n12];
                        double[] dArray5 = dArray;
                        int n13 = dArray5.length;
                        object = 0;
                        CallSite callSite3 = callSite2;
                        block18: while (callSite3 == false) {
                            for (Object object3 = v5826988; object3 < n13; ++object3) {
                                double d12;
                                block20: {
                                    d12 = dArray5[object3];
                                    double d13 = Math.abs(d10) - 1.0E-12;
                                    object2 = d13 == 0.0 ? 0 : (d13 < 0.0 ? -1 : 1);
                                    if (callSite2 != false) continue block17;
                                    try {
                                        callSite3 = callSite2;
                                        if (l <= 0L) continue block18;
                                        if (callSite3 != false) continue;
                                    }
                                    catch (CancellationException cancellationException) {
                                        try {
                                            throw StringDecryptor.a("r", (Object)cancellationException, (long)-8526280433865732746L, (long)l);
                                        }
                                        catch (CancellationException cancellationException2) {
                                            try {
                                                throw StringDecryptor.a("r", (Object)cancellationException2, (long)-8526280433865732746L, (long)l);
                                            }
                                            catch (CancellationException cancellationException3) {
                                                try {
                                                    throw StringDecryptor.a("r", (Object)cancellationException3, (long)-8526280433865732746L, (long)l);
                                                }
                                                catch (CancellationException cancellationException4) {
                                                    try {
                                                        throw StringDecryptor.a("r", (Object)cancellationException4, (long)-8526280433865732746L, (long)l);
                                                    }
                                                    catch (CancellationException cancellationException5) {
                                                        throw StringDecryptor.a("r", (Object)cancellationException5, (long)-8526280433865732746L, (long)l);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    {
                                        if (object2 >= 0) break block20;
                                        double d14 = Math.abs(d11) - 1.0E-12;
                                        if ((d14 == 0.0 ? 0 : (d14 < 0.0 ? -1 : 1)) < 0 && Math.abs(d12) < 1.0E-12 && l > 0L) continue;
                                    }
                                }
                                arrayList.add(new Vec3(d10, d11, d12));
                            }
                            ++n12;
                            object2 = callSite2;
                            if (l <= 0L) continue block17;
                            if (object2 == 0) continue block16;
                        }
                        continue block15;
                    }
                    break;
                }
                {
                    ++n10;
                    object = callSite2;
                    if (l < 0L) continue block15;
                    if (object == 0) continue block14;
                    break;
                }
            }
            break;
        }
        return arrayList;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static List e(Object[] var0) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        Object var12_7 = null;
        Object var14_8 = null;
        Object var16_9 = null;
        Object var18_10 = null;
        Object var19_11 = null;
        long var1_1 = 0L;
        double var3_2 = 0.0;
        double var5_3 = 0.0;
        double var7_4 = 0.0;
        Object var9_5 = null;
        block65: {
            block66: {
                block63: {
                    block64: {
                        block62: {
                            block61: {
                                block60: {
                                    block59: {
                                        block58: {
                                            block57: {
                                                block54: {
                                                    block55: {
                                                        block56: {
                                                            block52: {
                                                                block53: {
                                                                    var1_1 = (Long)var0[0];
                                                                    var3_2 = (Double)var0[1];
                                                                    var5_3 = (Double)var0[2];
                                                                    var7_4 = (Double)var0[3];
                                                                    var1_1 = o5.e ^ var1_1;
                                                                    var9_5 = StringDecryptor.a("r", (long)-9074634999106789084L, (long)var1_1);
                                                                    try {
                                                                        v0 = var3_2;
                                                                        v1 = 1.0E-18;
                                                                        if (var9_5 == false) break block52;
                                                                    }
                                                                    catch (CancellationException v2) {
                                                                        try {
                                                                            throw StringDecryptor.a("r", (Object)v2, (long)-8961688816008640645L, (long)var1_1);
                                                                        }
                                                                        catch (CancellationException v3) {
                                                                            throw StringDecryptor.a("r", (Object)v3, (long)-8961688816008640645L, (long)var1_1);
                                                                        }
                                                                    }
                                                                    {
                                                                        if (!(v0 <= v1)) break block53;
                                                                        return List.of();
                                                                    }
                                                                }
                                                                v0 = var5_3 * var5_3;
                                                                v1 = 4.0 * var3_2 * var7_4;
                                                            }
                                                            var10_6 = v0 - v1;
                                                            try {
                                                                v4 = var10_6;
                                                                if (var1_1 <= 0L) break block54;
                                                                v5 = -1.0E-10;
                                                                if (var9_5 == false) break block55;
                                                            }
                                                            catch (CancellationException v6) {
                                                                try {
                                                                    throw StringDecryptor.a("r", (Object)v6, (long)-8961688816008640645L, (long)var1_1);
                                                                }
                                                                catch (CancellationException v7) {
                                                                    throw StringDecryptor.a("r", (Object)v7, (long)-8961688816008640645L, (long)var1_1);
                                                                }
                                                            }
                                                            {
                                                                if (!(v4 < v5)) break block56;
                                                                return List.of();
                                                            }
                                                        }
                                                        v8 = 0.0;
                                                        v5 = var10_6;
                                                    }
                                                    var10_6 = Math.max(v8, v5);
                                                    v4 = Math.sqrt(var10_6);
                                                }
                                                var12_7 = v4;
                                                var14_8 = (-var5_3 - var12_7) / (2.0 * var3_2);
                                                var16_9 = (-var5_3 + var12_7) / (2.0 * var3_2);
                                                try {
                                                    cfr_temp_0 = var14_8 - 1.0E-8;
                                                    v9 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                    v10 = var9_5;
                                                    if (var1_1 > 0L) {
                                                        if (v10 == false) break block57;
                                                    }
                                                    // pseudo: GOTO lbl67
                                                }
                                                catch (CancellationException v11) {
                                                    try {
                                                        throw StringDecryptor.a("r", (Object)v11, (long)-8961688816008640645L, (long)var1_1);
                                                    }
                                                    catch (CancellationException v12) {
                                                        throw StringDecryptor.a("r", (Object)v12, (long)-8961688816008640645L, (long)var1_1);
                                                    }
                                                }
                                                {
                                                    if (v9 <= 0) break block58;
                                                }
                                                cfr_temp_1 = var14_8 - 0.99999999;
                                                v9 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                            }
                                            try {
                                                v10 = var9_5;
lbl67:
                                                // 2 sources

                                                if (v10 == false) break block59;
                                                if (v9 >= 0) break block58;
                                            }
                                            catch (CancellationException v13) {
                                                throw StringDecryptor.a("r", (Object)v13, (long)-8961688816008640645L, (long)var1_1);
                                            }
                                            v9 = (double)true;
                                            break block59;
                                        }
                                        v9 = (double)false;
                                    }
                                    var18_10 = v9;
                                    try {
                                        cfr_temp_2 = var16_9 - 1.0E-8;
                                        v14 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                        v15 = var9_5;
                                        if (var1_1 >= 0L) {
                                            if (v15 == false) break block60;
                                        }
                                        // pseudo: GOTO lbl97
                                    }
                                    catch (CancellationException v16) {
                                        try {
                                            throw StringDecryptor.a("r", (Object)v16, (long)-8961688816008640645L, (long)var1_1);
                                        }
                                        catch (CancellationException v17) {
                                            throw StringDecryptor.a("r", (Object)v17, (long)-8961688816008640645L, (long)var1_1);
                                        }
                                    }
                                    {
                                        if (v14 <= 0) break block61;
                                    }
                                    cfr_temp_3 = var16_9 - 0.99999999;
                                    v14 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                }
                                try {
                                    v15 = var9_5;
lbl97:
                                    // 2 sources

                                    if (v15 == false) break block62;
                                    if (v14 >= 0) break block61;
                                }
                                catch (CancellationException v18) {
                                    throw StringDecryptor.a("r", (Object)v18, (long)-8961688816008640645L, (long)var1_1);
                                }
                                v14 = (double)true;
                                break block62;
                            }
                            v14 = (double)false;
                        }
                        var19_11 = v14;
                        try {
                            v19 = var18_10;
                            if (var9_5 == false) break block63;
                        }
                        catch (CancellationException v20) {
                            try {
                                throw StringDecryptor.a("r", (Object)v20, (long)-8961688816008640645L, (long)var1_1);
                            }
                            catch (CancellationException v21) {
                                try {
                                    throw StringDecryptor.a("r", (Object)v21, (long)-8961688816008640645L, (long)var1_1);
                                }
                                catch (CancellationException v22) {
                                    try {
                                        throw StringDecryptor.a("r", (Object)v22, (long)-8961688816008640645L, (long)var1_1);
                                    }
                                    catch (CancellationException v23) {
                                        try {
                                            throw StringDecryptor.a("r", (Object)v23, (long)-8961688816008640645L, (long)var1_1);
                                        }
                                        catch (CancellationException v24) {
                                            try {
                                                throw StringDecryptor.a("r", (Object)v24, (long)-8961688816008640645L, (long)var1_1);
                                            }
                                            catch (CancellationException v25) {
                                                throw StringDecryptor.a("r", (Object)v25, (long)-8961688816008640645L, (long)var1_1);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        {
                            if (v19 == false) break block64;
                            if (var19_11 == false) break block64;
                        }
                        cfr_temp_4 = Math.abs(var14_8 - var16_9) - 1.0E-9;
                        v19 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                        v26 = var9_5;
                        if (var1_1 < 0L) { /* pseudo: GOTO lbl145 */ }
                        if (v26 != false) {
                            if (v19 > 0) {
                                return List.of(Double.valueOf(var14_8), Double.valueOf(var16_9));
                            } else {
                                // pseudo: GOTO lbl139
                            }
                        }
                        break block63;
                    }
                    v19 = var18_10;
                }
                try {
                    if (var1_1 < 0L) break block65;
                    v26 = var9_5;
lbl145:
                    // 2 sources

                    if (v26 == false) break block65;
                }
                catch (CancellationException v27) {
                    try {
                        throw StringDecryptor.a("r", (Object)v27, (long)-8961688816008640645L, (long)var1_1);
                    }
                    catch (CancellationException v28) {
                        throw StringDecryptor.a("r", (Object)v28, (long)-8961688816008640645L, (long)var1_1);
                    }
                }
                {
                    if (v19 == false) break block66;
                    return List.of(Double.valueOf(var14_8));
                }
            }
            v19 = var19_11;
        }
        try {
            if (v19 == false) return List.of();
            return List.of(Double.valueOf(var16_9));
        }
        catch (CancellationException v29) {
            throw StringDecryptor.a("r", (Object)v29, (long)-8961688816008640645L, (long)var1_1);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static List f(Object[] var0) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_7 = null;
        Object var11_8 = null;
        Object var12_9 = null;
        Object var14_10 = null;
        Object var16_11 = null;
        Object var18_13 = null;
        Object var1_3 = null;
        Object var20_14 = null;
        Object var22_15 = null;
        Object var24_16 = null;
        Object var2_1 = null;
        Object var3_5 = null;
        long var4_2 = 0L;
        Object var6_4 = null;
        Object var7_12 = null;
        Object var8_6 = null;
        block41: {
            block42: {
                block39: {
                    block40: {
                        block38: {
                            block37: {
                                var2_1 = (vD)var0[0];
                                var4_2 = (Long)var0[1];
                                var1_3 = (Vec3)var0[2];
                                var6_4 = (Vec3)var0[3];
                                var3_5 = (vB)var0[4];
                                var4_2 = o5.e ^ var4_2;
                                var8_6 = StringDecryptor.a("\u00fd", (Object)var3_5, (long)-7002999574610682522L, (long)var4_2);
                                var10_7 = var6_4.subtract((Vec3)StringDecryptor.a("\u00fd", (Object)var2_1, (long)-7361536435949864342L, (long)var4_2)).subtract((Vec3)StringDecryptor.a("\u00fd", (Object)var3_5, (long)-7452882540798475590L, (long)var4_2)).scale(1.0 / var8_6).subtract((Vec3)StringDecryptor.a("\u00fd", (Object)var2_1, (long)-7339085439241782308L, (long)var4_2));
                                var11_8 = var1_3.scale(1.0 / var8_6);
                                var12_9 = var11_8.dot(var11_8);
                                var14_10 = 2.0 * var10_7.dot(var11_8);
                                var16_11 = var10_7.dot(var10_7) - 2.25;
                                var7_12 = StringDecryptor.a("r", (long)-7223273642689440849L, (long)var4_2);
                                var18_13 = var14_10 * var14_10 - 4.0 * var12_9 * var16_11;
                                try {
                                    cfr_temp_0 = var18_13 - -1.0E-10;
                                    v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                    if (var7_12 != false) break block37;
                                }
                                catch (CancellationException v1) {
                                    try {
                                        throw StringDecryptor.a("r", (Object)v1, (long)-7453217571742294966L, (long)var4_2);
                                    }
                                    catch (CancellationException v2) {
                                        try {
                                            throw StringDecryptor.a("r", (Object)v2, (long)-7453217571742294966L, (long)var4_2);
                                        }
                                        catch (CancellationException v3) {
                                            throw StringDecryptor.a("r", (Object)v3, (long)-7453217571742294966L, (long)var4_2);
                                        }
                                    }
                                }
                                {
                                    if (v0 < 0) return List.of();
                                    v4 = var12_9;
                                    if (var4_2 < 0L) break block38;
                                    cfr_temp_1 = v4 - 1.0E-18;
                                    v0 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                }
                            }
                            try {
                                if (v0 <= 0) {
                                    return List.of();
                                }
                            }
                            catch (CancellationException v5) {
                                throw StringDecryptor.a("r", (Object)v5, (long)-7453217571742294966L, (long)var4_2);
                            }
                            var18_13 = Math.max(0.0, var18_13);
                            v4 = Math.sqrt(var18_13);
                        }
                        var20_14 = v4;
                        var22_15 = (-var14_10 + var20_14) / (2.0 * var12_9);
                        var24_16 = (-var14_10 - var20_14) / (2.0 * var12_9);
                        try {
                            cfr_temp_2 = var22_15 - 0.0;
                            v6 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                            if (var7_12 != false) break block39;
                        }
                        catch (CancellationException v7) {
                            try {
                                throw StringDecryptor.a("r", (Object)v7, (long)-7453217571742294966L, (long)var4_2);
                            }
                            catch (CancellationException v8) {
                                try {
                                    throw StringDecryptor.a("r", (Object)v8, (long)-7453217571742294966L, (long)var4_2);
                                }
                                catch (CancellationException v9) {
                                    try {
                                        throw StringDecryptor.a("r", (Object)v9, (long)-7453217571742294966L, (long)var4_2);
                                    }
                                    catch (CancellationException v10) {
                                        try {
                                            throw StringDecryptor.a("r", (Object)v10, (long)-7453217571742294966L, (long)var4_2);
                                        }
                                        catch (CancellationException v11) {
                                            try {
                                                throw StringDecryptor.a("r", (Object)v11, (long)-7453217571742294966L, (long)var4_2);
                                            }
                                            catch (CancellationException v12) {
                                                throw StringDecryptor.a("r", (Object)v12, (long)-7453217571742294966L, (long)var4_2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        {
                            if (v6 <= 0) break block40;
                            cfr_temp_3 = var24_16 - 0.0;
                            if ((cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1)) <= 0) break block40;
                        }
                        cfr_temp_4 = Math.abs(var22_15 - var24_16) - 1.0E-9;
                        v6 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                        v13 = var7_12;
                        if (var4_2 < 0L) { /* pseudo: GOTO lbl85 */ }
                        if (v13 == false) {
                            if (v6 > 0) {
                                return List.of(Double.valueOf(var22_15), Double.valueOf(var24_16));
                            } else {
                                // pseudo: GOTO lbl80
                            }
                        }
                        break block39;
                    }
                    v6 = (cfr_temp_5 = var22_15 - 0.0) == 0.0 ? 0 : (cfr_temp_5 > 0.0 ? 1 : -1);
                }
                try {
                    v13 = var7_12;
lbl85:
                    // 2 sources

                    if (v13 != false) break block41;
                }
                catch (CancellationException v14) {
                    try {
                        throw StringDecryptor.a("r", (Object)v14, (long)-7453217571742294966L, (long)var4_2);
                    }
                    catch (CancellationException v15) {
                        throw StringDecryptor.a("r", (Object)v15, (long)-7453217571742294966L, (long)var4_2);
                    }
                }
                {
                    if (v6 <= 0) break block42;
                    return List.of(Double.valueOf(var22_15));
                }
            }
            try {
                v16 = var24_16;
                if (var7_12 != false) return List.of(Double.valueOf(v16));
                cfr_temp_6 = v16 - 0.0;
                v6 = cfr_temp_6 == 0.0 ? 0 : (cfr_temp_6 > 0.0 ? 1 : -1);
            }
            catch (CancellationException v17) {
                throw StringDecryptor.a("r", (Object)v17, (long)-7453217571742294966L, (long)var4_2);
            }
        }
        if (v6 <= 0) return List.of();
        v16 = var24_16;
        return List.of(Double.valueOf(v16));
    }

    /*
     * Exception decompiling
     */
    private static List g(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [7[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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

    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private static List h(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        Vec3 vec32 = (Vec3)objectArray[1];
        long l = (Long)objectArray[2];
        int n = (Integer)objectArray[3];
        long l10 = (l = e ^ l) ^ 0xFC11F063B86L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = n;
        objectArray2[2] = l10;
        objectArray2[1] = vec32;
        objectArray2[0] = vec3;
        return StringDecryptor.a("r", (Object)objectArray2, (long)2785437303083338262L, (long)l);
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
    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    private static /* synthetic */ vy_ lambda$solve$2(int n, int n10, vy_ vy_2) {
        vy_ vy_3;
        block3: {
            long l;
            block2: {
                long l10 = e ^ 0xF1A6256D119L;
                l = l10 ^ 0x702767087448L;
                try {
                    if (n > n10) break block2;
                    vy_3 = vy_2;
                    break block3;
                }
                catch (CancellationException cancellationException) {
                    throw o5.a((CancellationException)cancellationException);
                }
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = n;
            objectArray[1] = vy_2;
            objectArray[0] = l;
            vy_3 = o5.a(objectArray);
        }
        return vy_3;
    }

    private static /* synthetic */ vy_ lambda$solve$1(int n, vy_ vy_2) {
        long l = e ^ 0x6FE14486C1C3L;
        long l10 = l ^ 0x10DC41D86492L;
        Object[] objectArray = new Object[3];
        objectArray[2] = n;
        objectArray[1] = vy_2;
        objectArray[0] = l10;
        return o5.a(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        e = 41198510269655L;
        long l = e ^ 0x37E1391ED757L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 7381223311968845676L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                i = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = new double[]{0.125, 0.25, 0.375, 0.5, 0.625, 0.75, 0.875, 1.0};
                b = new Vec3(0.0, 0.0062500000000000056, 0.0);
                c = Comparator.comparingDouble(vy_::az);
                d = Comparator.comparingDouble(vy_::ay).reversed().thenComparingDouble(vy_::az);
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

