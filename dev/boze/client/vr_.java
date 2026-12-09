/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.vs_;
import dev.boze.client.vx_;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class vr_
extends Record {
    private final double a;
    private final double b;
    private final double c;
    private final double d;
    private final double e;
    private final double f;
    private static final long g = 10683944724674L;
    private static final Map j = new HashMap(13);

    public vr_(double d, double d9, double d10, double d11, double d12, double d13) {
        this.a = d;
        this.b = d9;
        this.c = d10;
        this.d = d11;
        this.e = d12;
        this.f = d13;
    }

    public vr_ a(double d) {
        return new vr_(this.a - d, this.b - d, this.c - d, this.d + d, this.e + d, this.f + d);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public double a(Vec3 vec3, Vec3 vec32) {
        long l = g ^ 0x590D4E86181DL;
        double d = vec32.x - vec3.x;
        boolean bl = vx_.b();
        double d9 = vec32.y - vec3.y;
        double d10 = vec32.z - vec3.z;
        double[] dArray = new double[]{vec3.x - this.a, this.d - vec3.x, vec3.y - this.b, this.e - vec3.y, vec3.z - this.c, this.f - vec3.z};
        double[] dArray2 = new double[]{d, -d, d9, -d9, d10, -d10};
        double d11 = Math.max(vr_.a(dArray, dArray2, 0.0), vr_.a(dArray, dArray2, 1.0));
        int i = 0;
        while (i < dArray.length) {
            for (int j = i + 1; j < dArray.length; ++j) {
                double d12;
                double d16 = dArray2[i] - dArray2[j];
                try {
                    double d13 = Math.abs(d16) - 1.0E-15;
                    d12 = d13 == 0.0 ? 0 : (d13 < 0.0 ? -1 : 1);
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                if (d12 <= 0) continue;
                double d122 = (dArray[j] - dArray[i]) / d16;
                try {
                    try {
                        if (d122 < 0.0) continue;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        try {
                            throw new RuntimeException(matchException2);
                        }
                        catch (MatchException matchException3) {
                            throw new RuntimeException(matchException3);
                        }
                    }
                }
                {
                    if (d122 > 1.0) continue;
                }
                d11 = Math.max(d11, vr_.a(dArray, dArray2, d122));
            }
            ++i;
        }
        return Math.max(0.0, d11);
    }

    private static double a(double[] dArray, double[] dArray2, double d) {
        double d9;
        block2: {
            long l = g ^ 0x4C8C551B3E6CL;
            double d10 = Double.POSITIVE_INFINITY;
            boolean bl = vx_.c();
            for (int i = 0; i < dArray.length; ++i) {
                d9 = Math.min(d10, dArray[i] + dArray2[i] * d);
                if (!bl) {
                    d10 = d9;
                    continue;
                }
                break block2;
            }
            d9 = d10;
        }
        return d9;
    }

    /*
     * Unable to fully structure code
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private vs_ a(Vec3 var1_1, double var2_2, double var4_3, double var6_4, double var8_5, int var10_6, double var11_7) {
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
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var13_8 = 0L;
        Object var15_9 = null;
        Object var16_10 = null;
        Object var18_11 = null;
        Object var20_12 = null;
        Object var22_13 = null;
        Object var24_14 = null;
        Object var26_15 = null;
        Object var28_16 = null;
        Object var30_17 = null;
        Object var32_18 = null;
        Object var34_19 = null;
        block33: {
            var13_8 = vr_.g ^ 76173520335828L;
            var15_9 = vx_.b();
            try {
                if (var10_6 == 0) {
                }
                // pseudo: GOTO lbl22
            }
            catch (MatchException v0) {
                throw new RuntimeException(v0);
            }
            var16_10 = var1_1.x;
            var18_11 = var1_1.y;
            var20_12 = var1_1.z;
            var22_13 = this.b;
            var24_14 = this.e;
            var26_15 = this.c;
            var28_16 = this.f;
            try {
                break block33;
lbl22:
                // 1 sources

                v1 = var10_6;
            }
            catch (MatchException v2) {
                throw new RuntimeException(v2);
            }
            if (v1 == 1) {
                var16_10 = var1_1.y;
                var18_11 = var1_1.z;
                var20_12 = var1_1.x;
                var22_13 = this.c;
                var24_14 = this.f;
                var26_15 = this.a;
                var28_16 = this.d;
            } else {
                var16_10 = var1_1.z;
                var18_11 = var1_1.x;
                var20_12 = var1_1.y;
                var22_13 = this.a;
                var24_14 = this.d;
                var26_15 = this.b;
                var28_16 = this.e;
            }
        }
        var30_17 = (var8_5 - var16_10) / var2_2;
        try {
            cfr_temp_0 = 0.0 - var30_17;
            v3 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
        }
        catch (MatchException v4) {
            try {
                throw new RuntimeException(v4);
            }
            catch (MatchException v5) {
                try {
                    throw new RuntimeException(v5);
                }
                catch (MatchException v6) {
                    throw new RuntimeException(v6);
                }
            }
        }
        {
            if (v3 >= 0) return vs_.a;
            cfr_temp_1 = var30_17 - var11_7;
            v7 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
        }
        try {
            if (v7 >= 0) {
                return vs_.a;
            }
        }
        catch (MatchException v8) {
            throw new RuntimeException(v8);
        }
        var32_18 = var18_11 + var30_17 * var4_3;
        var34_19 = var20_12 + var30_17 * var6_4;
        try {
            cfr_temp_2 = var22_13 - 1.0E-7 - var32_18;
            v9 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
        }
        catch (MatchException v10) {
            try {
                throw new RuntimeException(v10);
            }
            catch (MatchException v11) {
                throw new RuntimeException(v11);
            }
        }
        {
            if (v9 >= 0) return vs_.a;
        }
        try {
            try {
                cfr_temp_3 = var32_18 - (var24_14 + 1.0E-7);
                if ((cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1)) >= 0) return vs_.a;
            }
            catch (MatchException v12) {
                throw new RuntimeException(v12);
            }
            cfr_temp_4 = var26_15 - 1.0E-7 - var34_19;
            v13 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 < 0.0 ? -1 : 1);
        }
        catch (MatchException v14) {
            throw new RuntimeException(v14);
        }
        try {
            try {
                if (v13 >= 0) return vs_.a;
            }
            catch (MatchException v15) {
                throw new RuntimeException(v15);
            }
            cfr_temp_5 = var34_19 - (var28_16 + 1.0E-7);
            v16 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
        }
        catch (MatchException v17) {
            throw new RuntimeException(v17);
        }
        try {
            if (v16 < 0) return new vs_(true, var30_17, var1_1.add(vr_.a(var10_6, var2_2, var4_3, var6_4).scale(var30_17)));
            return vs_.a;
        }
        catch (MatchException v18) {
            throw new RuntimeException(v18);
        }
    }

    /*
     * Exception decompiling
     */
    private static Vec3 a(int var0, double var1_1, double var3_2, double var5_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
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

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{vr_.class, "a;b;c;d;e;f", "a", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{vr_.class, "a;b;c;d;e;f", "a", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{vr_.class, "a;b;c;d;e;f", "a", "b", "c", "d", "e", "f"}, this, object);
    }
}

