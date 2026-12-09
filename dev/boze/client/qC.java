/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dy_;
import dev.boze.client.qD;
import dev.boze.client.qE;
import dev.boze.client.qg_;
import dev.boze.client.qi_;
import dev.boze.client.qt_;
import dev.boze.client.vY;
import dev.boze.client.vZ;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.DynamicUniformStorage;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class qC {
    private final Minecraft a;
    private GpuTextureView[] b;
    private int c;
    private float d;
    private boolean e;
    private dy_ f;
    private GpuTextureView g;
    private static final int h;
    public static final DynamicUniformStorage i;
    private static final int j;
    public static final DynamicUniformStorage k;
    private static final long l;
    private static final Map o;

    public qC(int n, float f, long l, boolean bl) {
        long l10 = (l = qC.l ^ l) ^ 0x3FEE02B4CD81L;
        this.a = Minecraft.getInstance();
        this.b = null;
        this.c = 0;
        this.d = 1.0f;
        this.e = false;
        this.f = dy_.OFF;
        this.g = null;
        this.c = n;
        this.d = f;
        this.e = bl;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        this.h(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block26: {
            int n;
            CallSite callSite;
            long l;
            boolean bl;
            float f;
            int n10;
            block27: {
                n10 = (Integer)objectArray[0];
                f = ((Float)objectArray[1]).floatValue();
                bl = (Boolean)objectArray[2];
                long l10 = (Long)objectArray[3];
                l = (l10 = qC.l ^ l10) ^ 0x5EE5D23CBDBEL;
                callSite = StringDecryptor.a("r", (long)3857121085522577867L, (long)l10);
                n = this.c;
                if (callSite != false) {
                    block25: {
                        block24: {
                            try {
                                if (n != n10) break block24;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            float f5 = this.d - f;
                            float f10 = f5 == 0.0f ? 0 : (f5 > 0.0f ? 1 : -1);
                            if (f10 != false) break block24;
                            boolean bl2 = this.e;
                            if (bl2 == bl) break block25;
                        }
                        n = 1;
                        break block27;
                    }
                    n = 0;
                }
            }
            int n11 = n;
            this.c = n10;
            this.d = f;
            qC qC2 = this;
            if (callSite != false) {
                try {
                    qC2.e = bl;
                    if (n11 == 0) break block26;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                qC2 = this;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            qC2.h(objectArray2);
        }
    }

    public void b(Object[] objectArray) {
        dy_ dy_2 = (dy_)((Object)objectArray[0]);
        GpuTextureView gpuTextureView = (GpuTextureView)objectArray[1];
        this.f = dy_2;
        this.g = gpuTextureView;
    }

    /*
     * Exception decompiling
     */
    public void c(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [7[TRYBLOCK]], but top level block is 8[SWITCH]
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

    public void d(Object[] objectArray) {
        int n;
        CallSite callSite;
        long l;
        block11: {
            block9: {
                int n10;
                block10: {
                    long l10 = (Long)objectArray[0];
                    l = (l10 = qC.l ^ l10) ^ 0x3ABA1D011AAAL;
                    callSite = StringDecryptor.a("r", (long)4435796731005960643L, (long)l10);
                    n10 = this.c;
                    if (callSite == false) break block9;
                    if (n10 != 0) break block10;
                    return;
                }
                n10 = n = 0;
            }
            while (n < this.c) {
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = qg_.C;
                objectArray2[2] = l;
                objectArray2[1] = this.b[n];
                objectArray2[0] = this.b[n + 1];
                this.e(objectArray2);
                ++n;
                if (callSite != false) {
                    continue;
                }
                break block11;
            }
            n = this.c;
        }
        while (n >= 1) {
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = qg_.D;
            objectArray3[2] = l;
            objectArray3[1] = this.b[n];
            objectArray3[0] = this.b[n - 1];
            this.e(objectArray3);
            --n;
            if (callSite != false) continue;
            break;
        }
    }

    private void e(Object[] objectArray) {
        GpuTextureView gpuTextureView = (GpuTextureView)objectArray[0];
        GpuTextureView gpuTextureView2 = (GpuTextureView)objectArray[1];
        long l = (Long)objectArray[2];
        RenderPipeline renderPipeline = (RenderPipeline)objectArray[3];
        long l10 = l = qC.l ^ l;
        long l11 = l10 ^ 0x552B2D9822A3L;
        long l12 = l10 ^ 0xA42EB42C140L;
        long l13 = l10 ^ 0x3D2EA988233DL;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = qD.a;
        objectArray2[3] = renderPipeline;
        objectArray2[2] = null;
        objectArray2[1] = l12;
        objectArray2[0] = gpuTextureView;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = i.writeUniform(new vY(this.d));
        objectArray3[0] = "DualFilterUBO";
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = qE.d.writeUniform(new vZ(gpuTextureView.getWidth(0), gpuTextureView.getHeight(0)));
        objectArray4[0] = "SizeUBO";
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = RenderSystem.getSamplerCache().getSampler(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, false);
        objectArray5[2] = l13;
        objectArray5[1] = gpuTextureView2;
        objectArray5[0] = "u_Texture";
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l11;
        qi_.c(objectArray2).e(objectArray3).e(objectArray4).f(objectArray5).g(new Object[]{qt_.c}).a(objectArray6);
    }

    private void f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = qC.l ^ l;
        if (this.b != null) {
            for (GpuTextureView gpuTextureView : this.b) {
                if (gpuTextureView == null) continue;
                gpuTextureView.close();
            }
            this.b = null;
        }
    }

    private void g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l10 = (l = qC.l ^ l) ^ 0x713E70412102L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        this.f(objectArray2);
        this.b = new GpuTextureView[n];
        for (int i = 0; i < this.b.length; ++i) {
            double d = 1.0 / Math.pow(2.0, i);
            int n10 = (int)((double)this.a.getWindow().getWidth() * d);
            int n11 = (int)((double)this.a.getWindow().getHeight() * d);
            this.b[i] = RenderSystem.getDevice().createTextureView(RenderSystem.getDevice().createTexture("Boze Blur #" + i, 15, GpuFormat.RGBA8_UNORM, n10, n11, 1, 1));
        }
    }

    private void h(Object[] objectArray) {
        block3: {
            long l;
            block2: {
                long l10 = (Long)objectArray[0];
                long l11 = l10 = qC.l ^ l10;
                l = l11 ^ 0x6DF48FC9CF4AL;
                long l12 = l11 ^ 0x25BE29DEF9B4L;
                if (this.c <= 0) break block2;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = this.c + 1;
                objectArray2[0] = l12;
                this.g(objectArray2);
                break block3;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            this.f(objectArray3);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void i(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n10 = (Integer)objectArray[1];
        long l = (Long)objectArray[2];
        l = qC.l ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)7099217776089714714L, (long)l);
        if (this.b != null) {
            for (int i = 0; i < this.b.length; ++i) {
                block8: {
                    GpuTextureView gpuTextureView = this.b[i];
                    if (callSite == false) {
                        try {
                            if (gpuTextureView == null) break block8;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        gpuTextureView = this.b[i];
                    }
                    gpuTextureView.close();
                }
                double d = 1.0 / Math.pow(2.0, i);
                int n11 = (int)((double)n * d);
                int n12 = (int)((double)n10 * d);
                this.b[i] = RenderSystem.getDevice().createTextureView(RenderSystem.getDevice().createTexture("Boze Blur #" + i, 15, GpuFormat.RGBA8_UNORM, n11, n12, 1, 1));
                if (callSite == false) continue;
            }
        }
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void j(Object[] objectArray) {
        block6: {
            int n = (Integer)objectArray[0];
            long l = (Long)objectArray[1];
            long l10 = (l = qC.l ^ l) ^ 0x6B873203C206L;
            CallSite callSite = StringDecryptor.a("r", (long)5202917851963095723L, (long)l);
            qC qC2 = this;
            if (callSite == false) {
                try {
                    if (qC2.c == n) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.c = n;
                qC2 = this;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            qC2.h(objectArray2);
        }
    }

    public void k(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        this.d = f;
    }

    public void l(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        this.e = bl;
    }

    public static void m(Object[] objectArray) {
        i.endFrame();
        k.endFrame();
    }

    static {
        l = 63173974956028L;
        o = new HashMap(13);
        h = new Std140SizeCalculator().putFloat().get();
        i = new DynamicUniformStorage("Boze World Blur UBO", h, 16);
        j = new Std140SizeCalculator().putFloat().get();
        k = new DynamicUniformStorage("Boze Bloom UBO", j, 16);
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

