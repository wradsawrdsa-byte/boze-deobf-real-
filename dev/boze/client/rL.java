/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.tS;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class rL
extends Option {
    private String n = "";
    private final String o;
    private static final long p = 71306465762839L;
    private static final Map s = new HashMap(13);

    public rL(String string, String string2) {
        super(string, string2);
        this.o = "";
    }

    public rL(String string, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
        this.o = "";
    }

    /*
     * Exception decompiling
     */
    @Override
    public tS a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [5[CATCHBLOCK]], but top level block is 3[TRYBLOCK]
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = p ^ l) ^ 0x39C9197229BDL;
        CallSite callSite = StringDecryptor.a("r", (long)2923171894690845289L, (long)l);
        rL rL2 = this;
        if (callSite != false) {
            block6: {
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l10;
                    if (rL2.a(objectArray2) != null) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.n = "";
            }
            rL2 = this;
        }
        return rL2.n;
    }

    @Override
    public String c(Object[] objectArray) {
        this.n = this.o;
        return this.n;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        String string = (String)objectArray[2];
        long l10 = (l << 16 | (long)n << 48 >>> 48) ^ p;
        long l11 = l10 ^ 0x175D06CEB54L;
        this.n = string;
        CallSite callSite = StringDecryptor.a("r", (long)-1551479192318979968L, (long)l10);
        rL rL2 = this;
        if (callSite != false) {
            block6: {
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l11;
                    if (rL2.a(objectArray2) != null) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.n = "";
            }
            rL2 = this;
        }
        return rL2.n;
    }
    // removed duplicate method

    public String e(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        CompoundTag compoundTag = (CompoundTag)objectArray[1];
        this.n = compoundTag.getStringOr("Value", this.n);
        return this.n;
    }

    // removed duplicate method

    // removed duplicate method

    @Override
    // removed duplicate method

    private static String b(byte[] byArray) {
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

