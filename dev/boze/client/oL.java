/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.d8;
import dev.boze.client.lL;
import dev.boze.client.ve_;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;

public class oL
implements MinecraftAccess {
    private static final long a = 41110107143773L;

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] var0) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object v13 = null;
        Object[] v14 = new Object[0];
        Object v2 = null;
        Object[] v3 = new Object[0];
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        Object var11_7 = null;
        Object var11_8 = null;
        Object var12_9 = null;
        Object var13_10 = null;
        long var1_1 = 0L;
        Object var3_2 = null;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block29: {
            block28: {
                var1_1 = (Long)var0[0];
                var3_2 = (BlockPos)var0[1];
                v0 = var1_1 = oL.a ^ var1_1;
                var4_3 = v0 ^ 125530045187059L;
                var6_4 = v0 ^ 17875830761307L;
                var8_5 = v0 ^ 108736893941887L;
                var10_6 = StringDecryptor.a("r", (long)-5990189180162508872L, (long)var1_1);
                try {
                    block27: {
                        block26: {
                            block25: {
                                block24: {
                                    block23: {
                                        var11_7 = lL.x;
                                        var12_9 = oL.l.level.getBlockState(var3_2);
                                        try {
                                            v1 /* !! */  = var12_9.isAir();
                                            if (var10_6 == null) break block23;
                                            if (v1 /* !! */ ) {
                                                return false;
                                            }
                                        }
                                        catch (NullPointerException v2) {
                                            throw StringDecryptor.a("r", (Object)v2, (long)-6047387458911098322L, (long)var1_1);
                                        }
                                        v3 = new Object[3];
                                        v3[2] = var12_9.getBlock();
                                        v3[1] = var11_7;
                                        v3[0] = var4_3;
                                        v1 /* !! */  = StringDecryptor.a("r", (Object)v3, (long)-6044944677636259387L, (long)var1_1);
                                    }
                                    try {
                                        v4 = var10_6;
                                        if (var1_1 > 0L) {
                                            if (v4 == null) break block24;
                                            if (!v1 /* !! */ ) {
                                                return false;
                                            }
                                        }
                                        // pseudo: GOTO lbl42
                                    }
                                    catch (NullPointerException v5) {
                                        throw StringDecryptor.a("r", (Object)v5, (long)-6047387458911098322L, (long)var1_1);
                                    }
                                    v1 /* !! */  = ve_.b(new Object[]{var12_9.getBlock()});
                                }
                                v4 = var10_6;
lbl42:
                                // 2 sources

                                if (var1_1 < 0L) { /* pseudo: GOTO lbl56 */ }
                                if (v4 == null) break block25;
                                {
                                    if (true) { // pseudo catch (NullPointerException v6)
                                        throw StringDecryptor.a("r", (Object)v6, (long)-6047387458911098322L, (long)var1_1);
                                    }
                                }
                                try {
                                    if (v1 /* !! */ ) break block26;
                                    cfr_temp_0 = var12_9.getDestroySpeed(oL.l.level, var3_2) - -1.0f;
                                    v1 /* !! */  = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                }
                                catch (NullPointerException v7) {
                                    throw StringDecryptor.a("r", (Object)v7, (long)-6047387458911098322L, (long)var1_1);
                                }
                            }
                            try {
                                v4 = var10_6;
lbl56:
                                // 2 sources

                                if (v4 == null) break block27;
                                if (!v1 /* !! */ ) break block26;
                            }
                            catch (NullPointerException v8) {
                                throw StringDecryptor.a("r", (Object)v8, (long)-6047387458911098322L, (long)var1_1);
                            }
                            v1 /* !! */  = true;
                            break block27;
                        }
                        v1 /* !! */  = false;
                    }
                    var13_10 = v1 /* !! */ ;
                }
                catch (NullPointerException var11_8) {
                    return false;
                }
                v9 /* !! */  = var13_10;
                if (var10_6 == null) return v9 /* !! */ ;
                {
                    if (true) { // pseudo catch (NullPointerException v10)
                        throw StringDecryptor.a("r", (Object)v10, (long)-6047387458911098322L, (long)var1_1);
                    }
                }
                if (!v9 /* !! */ ) {
                    break block28;
                }
                // pseudo: GOTO lbl92
            }
            try {
                v11 = new Object[3];
                v11[2] = var12_9;
                v11[1] = var8_5;
                v11[0] = var3_2;
                if (StringDecryptor.a("r", (Object)v11, (long)-5900722606884094278L, (long)var1_1) != false) break block29;
                return false;
                if (true) { // pseudo catch (NullPointerException v12)
                    throw StringDecryptor.a("r", (Object)v12, (long)-6047387458911098322L, (long)var1_1);
                }
            }
            catch (NullPointerException v13) {
                throw StringDecryptor.a("r", (Object)v13, (long)-6047387458911098322L, (long)var1_1);
            }
        }
        v14 = new Object[2];
        v14[1] = var6_4;
        v14[0] = var3_2;
        v9 /* !! */  = StringDecryptor.a("r", (Object)v14, (long)-5967350663134201125L, (long)var1_1);
        return v9 /* !! */ ;
    }

    /*
     * Exception decompiling
     */
    public static boolean b(Object[] var0) {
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Object[] var0) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var1_3 = null;
        long var2_1 = 0L;
        Object var4_2 = null;
        Object var5_4 = null;
        block25: {
            block26: {
                block24: {
                    block22: {
                        block23: {
                            var2_1 = (Long)var0[0];
                            var4_2 = (lL)var0[1];
                            var1_3 = (Block)var0[2];
                            var2_1 = oL.a ^ var2_1;
                            var5_4 = StringDecryptor.a("r", (long)1256721883904330262L, (long)var2_1);
                            try {
                                v0 = var4_2.T.a();
                                v1 = d8.Blacklist;
                                if (var5_4 == null) break block22;
                            }
                            catch (NullPointerException v2) {
                                try {
                                    throw StringDecryptor.a("r", (Object)v2, (long)1278189332660098944L, (long)var2_1);
                                }
                                catch (NullPointerException v3) {
                                    try {
                                        throw StringDecryptor.a("r", (Object)v3, (long)1278189332660098944L, (long)var2_1);
                                    }
                                    catch (NullPointerException v4) {
                                        try {
                                            throw StringDecryptor.a("r", (Object)v4, (long)1278189332660098944L, (long)var2_1);
                                        }
                                        catch (NullPointerException v5) {
                                            throw StringDecryptor.a("r", (Object)v5, (long)1278189332660098944L, (long)var2_1);
                                        }
                                    }
                                }
                            }
                            {
                                if (v0 != v1) break block23;
                                v6 = var4_2.S.a(new Object[0]).contains(var1_3);
                            }
                            if (v6) {
                                return false;
                            }
                            break block26;
                        }
                        try {
                            v7 = var4_2;
                            if (var2_1 < 0L) break block24;
                            v0 = v7.T.a();
                            v1 = d8.Whitelist;
                        }
                        catch (NullPointerException v8) {
                            throw StringDecryptor.a("r", (Object)v8, (long)1278189332660098944L, (long)var2_1);
                        }
                    }
                    if (v0 != v1) break block26;
                    v7 = var4_2;
                }
                try {
                    v9 = v7.S.a(new Object[0]).contains(var1_3);
                    v10 = var5_4;
                    if (var2_1 > 0L) {
                        if (v10 == null) break block25;
                    }
                    // pseudo: GOTO lbl60
                }
                catch (NullPointerException v11) {
                    try {
                        throw StringDecryptor.a("r", (Object)v11, (long)1278189332660098944L, (long)var2_1);
                    }
                    catch (NullPointerException v12) {
                        throw StringDecryptor.a("r", (Object)v12, (long)1278189332660098944L, (long)var2_1);
                    }
                }
                {
                    if (v9) break block26;
                    return false;
                }
            }
            v9 = var1_3 instanceof LiquidBlock;
        }
        try {
            v10 = var5_4;
lbl60:
            // 2 sources

            if (v10 == null) return v9;
            if (v9 != false) return false;
            return true;
        }
        catch (NullPointerException v13) {
            throw StringDecryptor.a("r", (Object)v13, (long)1278189332660098944L, (long)var2_1);
        }
    }
}

