/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.internal.interfaces.ITextRender;
import dev.boze.api.render.BloomMode;
import dev.boze.api.render.ClientColor;
import dev.boze.api.render.TextType;
import dev.boze.client.ModuleRegistry;
import dev.boze.client.eg_;
import dev.boze.client.q6;
import dev.boze.client.qY;
import dev.boze.client.qv_;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class jO
implements ITextRender {
    private q6 a;
    private boolean b = false;
    private static final long c = 125888972586726L;
    private static final Map f = new HashMap(13);

    @Override
    public void start(TextType textType, double d) {
        this.start(textType, d, false);
    }

    @Override
    public void bloomStart(int n, float f, BloomMode bloomMode) {
        long l = c ^ 0x183BCBE8A63BL;
        long l10 = l ^ 0x3E4FE35CF7EL;
        Object[] objectArray = new Object[4];
        objectArray[3] = bloomMode;
        objectArray[2] = l10;
        objectArray[1] = Float.valueOf(f);
        objectArray[0] = n;
        qY.a(objectArray);
    }

    @Override
    public void bloomStop() {
        long l = c ^ 0x101F6112BF21L;
        long l10 = l ^ 0x353FA067B81DL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        qY.b(objectArray);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void start(TextType var1_1, double var2_2, boolean var4_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [9[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void draw(GuiGraphicsExtractor guiGraphicsExtractor) {
        block5: {
            jO jO2;
            long l;
            block6: {
                long l10 = c ^ 0x1643B58791BFL;
                l = l10 ^ 0x7AF3BED4F440L;
                String[] stringArray = ModuleRegistry.b();
                try {
                    jO2 = this;
                    if (stringArray == null) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw new RuntimeException(runtimeException);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw new RuntimeException(runtimeException2);
                    }
                }
                if (jO2.b) break block6;
                throw new RuntimeException("Text rendering session not started");
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = guiGraphicsExtractor;
            this.a.o(objectArray);
            jO2 = this;
        }
        jO2.b = false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public double render(String string, double d, double d9, ClientColor clientColor, float f, boolean bl) {
        boolean bl2;
        long l;
        long l10;
        block9: {
            boolean bl3;
            long l11;
            long l12 = l11 = c ^ 0x72585D5AD252L;
            l10 = l12 ^ 0x1F5F50E2A091L;
            l = l12 ^ 0x418E622E97DBL;
            String[] stringArray = ModuleRegistry.b();
            try {
                bl3 = this.b;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw new RuntimeException(runtimeException);
                }
                catch (RuntimeException runtimeException2) {
                    throw new RuntimeException(runtimeException2);
                }
            }
            if (bl3) break block9;
            throw new RuntimeException("Text rendering session not started");
        }
        try {
            bl2 = clientColor instanceof eg_;
        }
        catch (RuntimeException runtimeException) {
            throw new RuntimeException(runtimeException);
        }
        if (!bl2) return 0.0;
        eg_ eg_2 = (eg_)clientColor;
        try {
        }
        catch (RuntimeException runtimeException) {
            throw new RuntimeException(runtimeException);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = (double)f;
        this.a.h(objectArray);
        qv_ qv_2 = new qv_(eg_2.a(new Object[0]), 1.0f, l, 1.0f);
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = bl;
        objectArray2[4] = qv_2;
        objectArray2[3] = d9;
        objectArray2[2] = d;
        objectArray2[1] = string;
        objectArray2[0] = l10;
        return this.a.i(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public double getWidth(String string, boolean bl) {
        jO jO2;
        long l;
        block5: {
            block6: {
                long l10 = c ^ 0x14512278A62BL;
                l = l10 ^ 0x7E47D928A52EL;
                String[] stringArray = ModuleRegistry.b();
                try {
                    jO2 = this;
                    if (stringArray == null) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw new RuntimeException(runtimeException);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw new RuntimeException(runtimeException2);
                    }
                }
                if (jO2.b) break block6;
                throw new RuntimeException("Text rendering session not started");
            }
            jO2 = this;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = bl;
        objectArray[1] = string;
        objectArray[0] = l;
        return jO2.a.e(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public double getHeight(boolean bl) {
        jO jO2;
        long l;
        block5: {
            block6: {
                long l10 = c ^ 0x63384DF6F07BL;
                l = l10 ^ 0x72AE66F0C44FL;
                String[] stringArray = ModuleRegistry.b();
                try {
                    jO2 = this;
                    if (stringArray == null) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw new RuntimeException(runtimeException);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw new RuntimeException(runtimeException2);
                    }
                }
                if (jO2.b) break block6;
                throw new RuntimeException("Text rendering session not started");
            }
            jO2 = this;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = bl;
        return jO2.a.g(objectArray);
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

