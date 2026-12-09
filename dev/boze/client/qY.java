/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.boze.api.render.BloomMode;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.qC;
import dev.boze.client.qD;
import dev.boze.client.qE;
import dev.boze.client.qZ;
import dev.boze.client.qg_;
import dev.boze.client.qi_;
import dev.boze.client.vX;
import dev.boze.client.vZ;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.joml.Vector4f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class qY
implements MinecraftAccess {
    private static RenderTarget a;
    private static qC b;
    private static int c;
    private static boolean d;
    private static int e;
    private static float f;
    private static di_ g;
    private static final long h;
    private static final Map k;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        long l = (Long)objectArray[2];
        BloomMode bloomMode = (BloomMode)((Object)objectArray[3]);
        long l10 = l = h ^ l;
        long l11 = l10 ^ 0x7BD89D153266L;
        long l12 = l10 ^ 0x552625D428ABL;
        CallSite callSite = StringDecryptor.a("r", (long)-2400787926548657754L, (long)l);
        int n10 = n;
        if (callSite != null) {
            block12: {
                try {
                    if (n10 > 0) break block12;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                d = false;
                return;
            }
            e = n;
            qY.f = f;
            n10 = qZ.a[bloomMode.ordinal()];
        }
        g = switch (n10) {
            default -> throw new MatchException(null, null);
            case 1 -> di_.Off;
            case 2 -> di_.Keep;
            case 3 -> di_.Add;
        };
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        qY.c(objectArray2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = n;
        objectArray3[0] = l12;
        qY.d(objectArray3);
        RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Addon Text Bloom Capture Clear", a.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
        d = true;
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = h ^ l;
        long l11 = l10 ^ 0xB88889D9260L;
        long l12 = l10 ^ 0x46B6B949A261L;
        long l13 = l10 ^ 0x292789D09A68L;
        long l14 = l10 ^ 0x54E2A8BF1CF1L;
        long l15 = l10 ^ 0x19DF7F934182L;
        long l16 = l10 ^ 0x2EB33D59A3FFL;
        long l17 = l10 ^ 0x313D6D7E50B5L;
        CallSite callSite = StringDecryptor.a("r", (long)-5703933283513063457L, (long)l);
        if (!d) {
            return;
        }
        d = false;
        if (e <= 0) return;
        try {
            if (a == null) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        qC qC2 = b;
        if (qC2 == null) {
            return;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l14;
        GpuTextureView gpuTextureView = b.a(objectArray2);
        RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Addon Text Bloom Input Clear", gpuTextureView, Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
        GpuBufferSlice gpuBufferSlice = qE.d.writeUniform(new vZ(qY.l.getWindow().getWidth(), qY.l.getWindow().getHeight()));
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = qD.a;
        objectArray3[3] = qg_.J;
        objectArray3[2] = null;
        objectArray3[1] = l15;
        objectArray3[0] = gpuTextureView;
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        objectArray4[2] = l16;
        objectArray4[1] = a.getColorTextureView();
        objectArray4[0] = "u_Texture";
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = gpuBufferSlice;
        objectArray5[0] = "SizeUBO";
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l12;
        qi_.c(objectArray3).f(objectArray4).e(objectArray5).a(objectArray6);
        if (g != di_.Off) {
            gpuBufferSlice = qE.d.writeUniform(new vZ(qY.l.getWindow().getWidth(), qY.l.getWindow().getHeight()));
            Object[] objectArray7 = new Object[4];
            objectArray7[3] = l17;
            objectArray7[2] = qD.a;
            objectArray7[1] = qg_.J;
            objectArray7[0] = qY.l.gameRenderer.mainRenderTarget();
            Object[] objectArray8 = new Object[4];
            objectArray8[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
            objectArray8[2] = l16;
            objectArray8[1] = a.getColorTextureView();
            objectArray8[0] = "u_Texture";
            Object[] objectArray9 = new Object[2];
            objectArray9[1] = gpuBufferSlice;
            objectArray9[0] = "SizeUBO";
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l12;
            qi_.d(objectArray7).f(objectArray8).e(objectArray9).a(objectArray10);
        }
        Object[] objectArray11 = new Object[4];
        objectArray11[3] = l11;
        objectArray11[2] = false;
        objectArray11[1] = Float.valueOf(1.0f);
        objectArray11[0] = e;
        b.a(objectArray11);
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l13;
        b.d(objectArray12);
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l14;
        GpuTextureView gpuTextureView2 = b.a(objectArray13);
        gpuBufferSlice = qE.d.writeUniform(new vZ(qY.l.getWindow().getWidth(), qY.l.getWindow().getHeight()));
        GpuBufferSlice gpuBufferSlice2 = qC.k.writeUniform(new vX(f));
        if (g == di_.Keep) {
            Object[] objectArray14 = new Object[4];
            objectArray14[3] = l17;
            objectArray14[2] = qD.a;
            objectArray14[1] = qg_.L;
            objectArray14[0] = qY.l.gameRenderer.mainRenderTarget();
            Object[] objectArray15 = new Object[4];
            objectArray15[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
            objectArray15[2] = l16;
            objectArray15[1] = gpuTextureView2;
            objectArray15[0] = "u_Texture";
            Object[] objectArray16 = new Object[4];
            objectArray16[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
            objectArray16[2] = l16;
            objectArray16[1] = a.getColorTextureView();
            objectArray16[0] = "u_Mask";
            Object[] objectArray17 = new Object[2];
            objectArray17[1] = gpuBufferSlice;
            objectArray17[0] = "SizeUBO";
            Object[] objectArray18 = new Object[2];
            objectArray18[1] = gpuBufferSlice2;
            objectArray18[0] = "BloomUBO";
            Object[] objectArray19 = new Object[1];
            objectArray19[0] = l12;
            qi_.d(objectArray14).f(objectArray15).f(objectArray16).e(objectArray17).e(objectArray18).a(objectArray19);
            return;
        }
        Object[] objectArray20 = new Object[4];
        objectArray20[3] = l17;
        objectArray20[2] = qD.a;
        objectArray20[1] = qg_.K;
        objectArray20[0] = qY.l.gameRenderer.mainRenderTarget();
        Object[] objectArray21 = new Object[4];
        objectArray21[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        objectArray21[2] = l16;
        objectArray21[1] = gpuTextureView2;
        objectArray21[0] = "u_Texture";
        Object[] objectArray22 = new Object[2];
        objectArray22[1] = gpuBufferSlice;
        objectArray22[0] = "SizeUBO";
        Object[] objectArray23 = new Object[2];
        objectArray23[1] = gpuBufferSlice2;
        objectArray23[0] = "BloomUBO";
        Object[] objectArray24 = new Object[1];
        objectArray24[0] = l12;
        qi_.d(objectArray20).f(objectArray21).e(objectArray22).e(objectArray23).a(objectArray24);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void c(Object[] objectArray) {
        block23: {
            int n;
            int n10;
            block25: {
                RenderTarget renderTarget;
                block24: {
                    long l = (Long)objectArray[0];
                    l = h ^ l;
                    n10 = qY.l.getWindow().getWidth();
                    n = qY.l.getWindow().getHeight();
                    CallSite callSite = StringDecryptor.a("r", (long)-6839031194414598626L, (long)l);
                    renderTarget = a;
                    if (callSite != null) {
                        block22: {
                            try {
                                if (renderTarget == null) break block22;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            RenderTarget renderTarget2 = a;
                            if (renderTarget2.width != n10) break block22;
                            RenderTarget renderTarget3 = a;
                            if (renderTarget3.height == n) break block23;
                        }
                        renderTarget = a;
                    }
                    if (callSite == null) break block24;
                    if (renderTarget == null) break block25;
                    renderTarget = a;
                }
                renderTarget.destroyBuffers();
            }
            a = new TextureTarget("Boze Addon Text Bloom Capture", n10, n, false, GpuFormat.RGBA8_UNORM);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void d(Object[] objectArray) {
        long l;
        int n;
        block14: {
            qC qC2;
            long l10 = (Long)objectArray[0];
            n = (Integer)objectArray[1];
            long l11 = l10 = h ^ l10;
            l = l11 ^ 0x7FAFE4D4E6D4L;
            long l12 = l11 ^ 0x2BC6D463E953L;
            CallSite callSite = StringDecryptor.a("r", (long)-4910102666746843949L, (long)l10);
            if (n == c) return;
            c = n;
            if (n <= 0) return;
            try {
                qC2 = b;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (qC2 != null) break block14;
            b = new qC(n, 1.0f, l12, false);
            return;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = n;
        b.j(objectArray2);
    }

    public static void e(Object[] objectArray) {
        block7: {
            qC qC2;
            long l;
            int n;
            int n10;
            block6: {
                CallSite callSite;
                block5: {
                    RenderTarget renderTarget;
                    block4: {
                        n10 = (Integer)objectArray[0];
                        n = (Integer)objectArray[1];
                        long l10 = (Long)objectArray[2];
                        l = (l10 = h ^ l10) ^ 0x7EF729888024L;
                        callSite = StringDecryptor.a("r", (long)-604951060913823598L, (long)l10);
                        renderTarget = a;
                        if (callSite == null) break block4;
                        if (renderTarget == null) break block5;
                        renderTarget = a;
                    }
                    renderTarget.resize(n10, n);
                }
                qC2 = b;
                if (callSite == null) break block6;
                if (qC2 == null) break block7;
                qC2 = b;
            }
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l;
            objectArray2[1] = n;
            objectArray2[0] = n10;
            qC2.i(objectArray2);
        }
    }

    static {
        h = 46851064221150L;
        k = new HashMap(13);
        a = null;
        b = null;
        c = 0;
        d = false;
        e = 0;
        f = 1.0f;
        g = di_.Keep;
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

