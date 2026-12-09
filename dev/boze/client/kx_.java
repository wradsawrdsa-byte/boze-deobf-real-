/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.StringDecryptor;
import dev.boze.client.kt_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

public class kx_
extends kt_ {
    public static final kx_ Q;
    private final BooleanOption R;
    private final double S = 0.5;
    private static final long T;
    private static final Map ab;

    public kx_() {
        long l = T ^ 0x71A2651D523DL;
        long l10 = l ^ 0x6B8EE410F799L;
        long l11 = l10 >>> 16;
        int n = (int)(l10 << 48 >>> 48);
        super(l11, "Direction", "Shows which direction you're currently facing", (char)n);
        this.R = new BooleanOption("InterCardinal", false, "Show intercardinal direction");
        this.S = 0.5;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String d(Object[] objectArray) {
        CallSite callSite;
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x7067ECD7FB29L;
        long l12 = l10 ^ 0x4266498F11FL;
        CallSite callSite2 = StringDecryptor.a("r", (long)-5946967145411037315L, (long)l);
        kx_ kx_2 = this;
        if (callSite2 != null) {
            block6: {
                try {
                    if (!kx_2.R.a().booleanValue()) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l12;
                callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5883009847798752214L, (long)l);
                return callSite;
            }
            kx_2 = this;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        callSite = StringDecryptor.a("\u00fd", (Object)kx_2, (Object)objectArray3, (long)-5774252194936324599L, (long)l);
        return callSite;
    }

    @Override
    public String e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x2B7F91C33852L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return "[" + (String)((Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)7892483336722560841L, (long)l)) + "]";
    }

    /*
     * Exception decompiling
     */
    private String f(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [75[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
    private String g(Object[] objectArray) {
        double d;
        long l;
        block43: {
            CallSite callSite;
            double d9;
            block42: {
                l = (Long)objectArray[0];
                l = T ^ l;
                float f = kx_.l.player.getYRot() * ((float)Math.PI / 180);
                CallSite callSite2 = StringDecryptor.a("r", (long)-3383822077688984817L, (long)l);
                double d10 = -Math.sin(f);
                d9 = Math.cos(f);
                double d11 = d10 - -0.5;
                d = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                if (callSite2 != null) {
                    block38: {
                        double d12;
                        block39: {
                            try {
                                if (d > 0) break block38;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            double d13 = d9 - 0.5;
                            d12 = d13 == 0.0 ? 0 : (d13 > 0.0 ? 1 : -1);
                            if (l < 0L) break block39;
                            if (d12 > 0) {
                                return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx_.g>";
                            }
                            double d14 = d9 - -0.5;
                            d12 = d14 == 0.0 ? 0 : (d14 < 0.0 ? -1 : 1);
                        }
                        if (l < 0L) return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx_.g>";
                        if (d12 >= 0) return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx_.g>";
                        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx_.g>";
                    }
                    double d15 = d10 - 0.5;
                    d = d15 == 0.0 ? 0 : (d15 > 0.0 ? 1 : -1);
                }
                callSite = callSite2;
                if (l <= 0L) break block42;
                if (callSite != null) {
                    block40: {
                        double d16;
                        block41: {
                            try {
                                if (d < 0) break block40;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            double d17 = d9 - 0.5;
                            d16 = d17 == 0.0 ? 0 : (d17 > 0.0 ? 1 : -1);
                            if (l <= 0L || callSite2 == null) break block41;
                            if (d16 > 0) {
                                return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx_.g>";
                            }
                            double d18 = d9 - -0.5;
                            d16 = d18 == 0.0 ? 0 : (d18 < 0.0 ? -1 : 1);
                        }
                        if (l <= 0L) return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx_.g>";
                        if (d16 >= 0) return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx_.g>";
                        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx_.g>";
                    }
                    double d19 = d9 - 0.5;
                    d = d19 == 0.0 ? 0 : (d19 > 0.0 ? 1 : -1);
                }
                if (l <= 0L) break block43;
                callSite = callSite2;
            }
            if (callSite != null) {
                try {
                    if (d > 0) {
                        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx_.g>";
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d20 = d9 - -0.5;
                d = d20 == 0.0 ? 0 : (d20 < 0.0 ? -1 : 1);
            }
        }
        if (l <= 0L) return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx_.g>";
        if (d >= 0) return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx_.g>";
        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx_.g>";
    }

    /*
     * Exception decompiling
     */
    private String h(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [25[CATCHBLOCK], 26[CATCHBLOCK]], but top level block is 3[TRYBLOCK]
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

    static {
        T = 30212921920877L;
        ab = new HashMap(13);
        Q = new kx_();
    }

    private static String d(byte[] byArray) {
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

