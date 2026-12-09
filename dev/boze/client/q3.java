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
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.qC;
import dev.boze.client.qD;
import dev.boze.client.qE;
import dev.boze.client.qg_;
import dev.boze.client.qi_;
import dev.boze.client.vX;
import dev.boze.client.vZ;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import org.joml.Vector4f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class q3
implements MinecraftAccess {
    private static RenderTarget a;
    private static qC b;
    private static int c;
    private static boolean d;
    private static final long e;
    private static final Map h;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l = e ^ l;
        long l11 = l10 ^ 0x28601203E8EAL;
        long l12 = l10 ^ 0x7B5289CE71CCL;
        CallSite callSite = StringDecryptor.a("r", (long)913870415873612710L, (long)l);
        int n10 = n;
        if (callSite != null) {
            block6: {
                try {
                    if (n10 > 0) break block6;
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
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            q3.c(objectArray2);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n;
            objectArray3[0] = l11;
            q3.d(objectArray3);
            RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Nametag Bloom Capture Clear", a.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f)), a.getDepthTextureView(), OptionalDouble.of(0.0)).close();
            n10 = 1;
        }
        d = n10;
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
        GpuBufferSlice gpuBufferSlice;
        GpuTextureView gpuTextureView;
        GpuBufferSlice gpuBufferSlice2;
        long l;
        long l10;
        long l11;
        block22: {
            int n;
            long l12 = (Long)objectArray[0];
            long l13 = l12 = e ^ l12;
            long l14 = l13 ^ 0x10A59A9B06DEL;
            l11 = l13 ^ 0x5D9BAB4F36DFL;
            long l15 = l13 ^ 0x320A9BD60ED6L;
            long l16 = l13 ^ 0x4FCFBAB9884FL;
            long l17 = l13 ^ 0x2F26D95D53CL;
            l10 = l13 ^ 0x359E2F5F3741L;
            l = l13 ^ 0x2A107F78C40BL;
            CallSite callSite = StringDecryptor.a("r", (long)2623792957830706017L, (long)l12);
            Object object = d;
            if (callSite != null) {
                if (object == 0) {
                    return;
                }
                d = false;
                object = StringDecryptor.a("r", (Object)new Object[0], (long)2764239248050519240L, (long)l12);
            }
            if ((n = object) <= 0) return;
            try {
                if (a == null) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (b == null) {
                return;
            }
            CallSite callSite2 = StringDecryptor.a("r", (Object)new Object[0], (long)2659592848457100062L, (long)l12);
            CallSite callSite3 = StringDecryptor.a("r", (Object)new Object[0], (long)2715828724641529370L, (long)l12);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l16;
            GpuTextureView gpuTextureView2 = b.a(objectArray2);
            RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Nametag Bloom Input Clear", gpuTextureView2, Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
            gpuBufferSlice2 = qE.d.writeUniform(new vZ(q3.l.getWindow().getWidth(), q3.l.getWindow().getHeight()));
            Object[] objectArray3 = new Object[5];
            objectArray3[4] = qD.a;
            objectArray3[3] = qg_.J;
            objectArray3[2] = null;
            objectArray3[1] = l17;
            objectArray3[0] = gpuTextureView2;
            Object[] objectArray4 = new Object[4];
            objectArray4[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
            objectArray4[2] = l10;
            objectArray4[1] = a.getColorTextureView();
            objectArray4[0] = "u_Texture";
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = gpuBufferSlice2;
            objectArray5[0] = "SizeUBO";
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l11;
            qi_.c(objectArray3).f(objectArray4).e(objectArray5).a(objectArray6);
            if (callSite != null) {
                if (callSite2 != di_.Off) {
                    gpuBufferSlice2 = qE.d.writeUniform(new vZ(q3.l.getWindow().getWidth(), q3.l.getWindow().getHeight()));
                    Object[] objectArray7 = new Object[4];
                    objectArray7[3] = l;
                    objectArray7[2] = qD.a;
                    objectArray7[1] = qg_.J;
                    objectArray7[0] = q3.l.gameRenderer.mainRenderTarget();
                    Object[] objectArray8 = new Object[4];
                    objectArray8[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
                    objectArray8[2] = l10;
                    objectArray8[1] = a.getColorTextureView();
                    objectArray8[0] = "u_Texture";
                    Object[] objectArray9 = new Object[2];
                    objectArray9[1] = gpuBufferSlice2;
                    objectArray9[0] = "SizeUBO";
                    Object[] objectArray10 = new Object[1];
                    objectArray10[0] = l11;
                    qi_.d(objectArray7).f(objectArray8).e(objectArray9).a(objectArray10);
                }
                Object[] objectArray11 = new Object[4];
                objectArray11[3] = l14;
                objectArray11[2] = false;
                objectArray11[1] = Float.valueOf(1.0f);
                objectArray11[0] = n;
                b.a(objectArray11);
                Object[] objectArray12 = new Object[1];
                objectArray12[0] = l15;
                b.d(objectArray12);
            }
            Object[] objectArray13 = new Object[1];
            objectArray13[0] = l16;
            gpuTextureView = b.a(objectArray13);
            gpuBufferSlice2 = qE.d.writeUniform(new vZ(q3.l.getWindow().getWidth(), q3.l.getWindow().getHeight()));
            gpuBufferSlice = qC.k.writeUniform(new vX((float)callSite3));
            if (callSite != null) {
                try {
                    if (callSite2 != di_.Keep) break block22;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray14 = new Object[4];
                objectArray14[3] = l;
                objectArray14[2] = qD.a;
                objectArray14[1] = qg_.L;
                objectArray14[0] = q3.l.gameRenderer.mainRenderTarget();
                Object[] objectArray15 = new Object[4];
                objectArray15[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
                objectArray15[2] = l10;
                objectArray15[1] = gpuTextureView;
                objectArray15[0] = "u_Texture";
                Object[] objectArray16 = new Object[4];
                objectArray16[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
                objectArray16[2] = l10;
                objectArray16[1] = a.getColorTextureView();
                objectArray16[0] = "u_Mask";
                Object[] objectArray17 = new Object[2];
                objectArray17[1] = gpuBufferSlice2;
                objectArray17[0] = "SizeUBO";
                Object[] objectArray18 = new Object[2];
                objectArray18[1] = gpuBufferSlice;
                objectArray18[0] = "BloomUBO";
                Object[] objectArray19 = new Object[1];
                objectArray19[0] = l11;
                qi_.d(objectArray14).f(objectArray15).f(objectArray16).e(objectArray17).e(objectArray18).a(objectArray19);
            }
            if (callSite != null) return;
        }
        Object[] objectArray20 = new Object[4];
        objectArray20[3] = l;
        objectArray20[2] = qD.a;
        objectArray20[1] = qg_.K;
        objectArray20[0] = q3.l.gameRenderer.mainRenderTarget();
        Object[] objectArray21 = new Object[4];
        objectArray21[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        objectArray21[2] = l10;
        objectArray21[1] = gpuTextureView;
        objectArray21[0] = "u_Texture";
        Object[] objectArray22 = new Object[2];
        objectArray22[1] = gpuBufferSlice2;
        objectArray22[0] = "SizeUBO";
        Object[] objectArray23 = new Object[2];
        objectArray23[1] = gpuBufferSlice;
        objectArray23[0] = "BloomUBO";
        Object[] objectArray24 = new Object[1];
        objectArray24[0] = l11;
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
                    l = e ^ l;
                    n10 = q3.l.getWindow().getWidth();
                    n = q3.l.getWindow().getHeight();
                    CallSite callSite = StringDecryptor.a("r", (long)1394871011300836435L, (long)l);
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
            a = new TextureTarget("Boze Nametag Bloom Capture", n10, n, true, GpuFormat.RGBA8_UNORM);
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
            long l11 = l10 = e ^ l10;
            l = l11 ^ 0x70F5AED1D772L;
            long l12 = l11 ^ 0x249C9E66D8F5L;
            CallSite callSite = StringDecryptor.a("r", (long)-8467399544481637003L, (long)l10);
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
                        long l10 = (Long)objectArray[1];
                        n = (Integer)objectArray[2];
                        l = (l10 = e ^ l10) ^ 0x7B37176B91BAL;
                        callSite = StringDecryptor.a("r", (long)-1872145083711655668L, (long)l10);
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
        e = 88874906775097L;
        h = new HashMap(13);
        a = null;
        b = null;
        c = 0;
        d = false;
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

