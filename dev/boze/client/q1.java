/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 */
package dev.boze.client;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.boze.client.Boze;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.du_;
import dev.boze.client.k6;
import dev.boze.client.nM;
import dev.boze.client.nR;
import dev.boze.client.p8;
import dev.boze.client.p_;
import dev.boze.client.q2;
import dev.boze.client.q3;
import dev.boze.client.q4;
import dev.boze.client.q6;
import dev.boze.client.q7;
import dev.boze.client.qC;
import dev.boze.client.qD;
import dev.boze.client.qE;
import dev.boze.client.qU;
import dev.boze.client.qY;
import dev.boze.client.q__;
import dev.boze.client.qg_;
import dev.boze.client.qi_;
import dev.boze.client.qs_;
import dev.boze.client.qv_;
import dev.boze.client.uq_;
import dev.boze.client.vX;
import dev.boze.client.vZ;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Vector4f;
import org.lwjgl.BufferUtils;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class q1
implements q6,
MinecraftAccess {
    public static boolean a;
    private static qC b;
    private static GpuTextureView c;
    private static int d;
    private final p8 e;
    private final p8 f;
    private final q2[] g;
    private q2 h;
    private final q7 i;
    private boolean j;
    private boolean k;
    private boolean m;
    private double n;
    private final int o;
    private final double p;
    private static String q;
    private static final long r;
    private static final Map v;

    public q1(short s, int n, File file, int n10) {
        block4: {
            long l = ((long)s << 48 | (long)n << 32 >>> 16 | (long)n10 << 48 >>> 48) ^ r;
            long l10 = l ^ 0x609C3E2B550EL;
            int n11 = (int)(l10 >>> 32);
            int n12 = (int)(l10 << 32 >>> 48);
            int n13 = (int)(l10 << 48 >>> 48);
            this.e = new p8(qg_.o);
            this.f = new p8(qg_.p);
            this.i = new q7();
            CallSite callSite = StringDecryptor.a("r", (long)6000940147862455375L, (long)l);
            this.j = false;
            this.n = 1.0;
            byte[] byArray = Files.readAllBytes(file.toPath());
            ByteBuffer byteBuffer = BufferUtils.createByteBuffer((int)byArray.length).put(byArray);
            this.g = new q2[9];
            for (int i = 0; i < this.g.length; ++i) {
                ((Buffer)byteBuffer).flip();
                this.g[i] = new q2(byteBuffer, n11, (short)n12, (short)n13, (int)Math.round(18.0 * ((double)i * 0.5 + 1.0)));
                if (callSite != null) {
                    continue;
                }
                break block4;
            }
            this.o = 18;
            this.p = 1.0;
        }
    }

    public q1(long l, InputStream inputStream) {
        block4: {
            long l10 = l = r ^ l;
            long l11 = l10 ^ 0x5C36DA9805EBL;
            int n = (int)(l11 >>> 32);
            int n10 = (int)(l11 << 32 >>> 48);
            int n11 = (int)(l11 << 48 >>> 48);
            long l12 = l10 ^ 0x3EB205212AFBL;
            this.e = new p8(qg_.o);
            this.f = new p8(qg_.p);
            this.i = new q7();
            this.j = false;
            CallSite callSite = StringDecryptor.a("r", (long)261951978505737386L, (long)l);
            this.n = 1.0;
            Object[] objectArray = new Object[2];
            objectArray[1] = l12;
            objectArray[0] = inputStream;
            byte[] byArray = q1.a(objectArray);
            ByteBuffer byteBuffer = BufferUtils.createByteBuffer((int)byArray.length).put(byArray).flip();
            this.g = new q2[9];
            for (int i = 0; i < this.g.length; ++i) {
                ((Buffer)byteBuffer).flip();
                this.g[i] = new q2(byteBuffer, n, (short)n10, (short)n11, (int)Math.round(18.0 * ((double)i * 0.5 + 1.0)));
                if (callSite != null) {
                    continue;
                }
                break block4;
            }
            this.o = 18;
            this.p = 1.0;
        }
    }

    @Override
    public void h(Object[] objectArray) {
        double d = (Double)objectArray[0];
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void i(Object[] objectArray) {
        double d;
        long l = (Long)objectArray[0];
        double d9 = (Double)objectArray[1];
        boolean bl = (Boolean)objectArray[2];
        boolean bl2 = (Boolean)objectArray[3];
        long l10 = l ^ 0x736B0F205BACL;
        CallSite callSite = StringDecryptor.a("r", (long)-2687625365690888773L, (long)l);
        try {
            if (this.k) {
                throw new RuntimeException("Tried to start building font while already building");
            }
        }
        catch (RuntimeException runtimeException) {
            throw runtimeException;
        }
        catch (RuntimeException runtimeException) {
            throw runtimeException;
        }
        p8.a = false;
        if (!bl) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            this.e.d(objectArray2);
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l10;
            this.f.d(objectArray3);
        }
        if (bl2) {
            this.h = this.g[this.g.length - 1];
        } else {
            d = Math.floor(d9 * 10.0) / 10.0;
            int n = d >= 3.0 ? 5 : (d >= 2.5 ? 4 : (d >= 2.0 ? 3 : (d >= 1.5 ? 2 : 1)));
            this.h = this.g[n - 1 + q1.l.options.guiScale().get()];
        }
        this.k = true;
        this.m = bl;
        this.j = false;
        d = this.h.b(new Object[0]) / (double)this.o;
        this.n = 1.0 + (d9 - d) / d;
    }

    @Override
    public double c(Object[] objectArray) {
        return this.n;
    }

    @Override
    public void m(Object[] objectArray) {
        double d = (Double)objectArray[0];
        this.n = d;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public double d(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        int n = (Integer)objectArray[2];
        boolean bl = (Boolean)objectArray[3];
        long l10 = l;
        long l11 = l10 ^ 0x5F3AB2DC0038L;
        long l12 = l10 ^ 0x51765FEE0B14L;
        long l13 = l10 ^ 0x61F72E888940L;
        long l14 = l10 ^ 0x7C44E81A284EL;
        long l15 = l10 ^ 0x6AEB484FF709L;
        long l16 = l10 ^ 0x347DE89475FDL;
        CallSite callSite = StringDecryptor.a("r", (long)-8300733133639771195L, (long)l);
        String string2 = n != string.length() ? string.substring(0, n) : string;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l13;
        objectArray2[0] = string2;
        boolean bl2 = q1.a(objectArray2);
        if (callSite != null) {
            block17: {
                try {
                    if (!bl2) break block17;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = bl;
                objectArray3[2] = StringDecryptor.a("r", string2, (long)-8291023171635716707L, (long)l);
                objectArray3[1] = this;
                objectArray3[0] = l11;
                return q4.a(objectArray3);
            }
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = string2;
            objectArray4[0] = l12;
            bl2 = q1.b(objectArray4);
        }
        if (callSite != null) {
            block18: {
                try {
                    if (!bl2) break block18;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l14;
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = this.k(objectArray5);
                this.i.m(objectArray6);
                Object[] objectArray7 = new Object[3];
                objectArray7[2] = bl;
                objectArray7[1] = string2;
                objectArray7[0] = l16;
                return this.i.e(objectArray7);
            }
            bl2 = this.k;
        }
        q2 q22 = bl2 ? this.h : this.g[0];
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = string2.length();
        objectArray8[1] = string2;
        objectArray8[0] = l15;
        double d = q22.a(objectArray8);
        boolean bl3 = bl;
        if (callSite == null) return (d + (double)bl3) * this.n;
        if (bl3) {
            bl3 = true;
            return (d + (double)bl3) * this.n;
        }
        bl3 = false;
        return (d + (double)bl3) * this.n;
    }

    @Override
    public double g(Object[] objectArray) {
        boolean bl;
        double d;
        block10: {
            block11: {
                boolean bl2;
                CallSite callSite;
                boolean bl3;
                block8: {
                    block9: {
                        bl3 = (Boolean)objectArray[0];
                        long l = (Long)objectArray[1];
                        callSite = StringDecryptor.a("r", (long)-3602439018742785783L, (long)l);
                        bl2 = a;
                        if (callSite == null) break block8;
                        if (!bl2) break block9;
                        bl3 = true;
                    }
                    bl2 = this.k;
                }
                q2 q22 = bl2 ? this.h : this.g[0];
                q2 q23 = q22;
                d = q23.b(new Object[0]);
                bl = bl3;
                if (callSite == null) break block10;
                if (!bl) break block11;
                bl = true;
                break block10;
            }
            bl = false;
        }
        return (d + (double)bl) * this.n * this.p;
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
    @Override
    public void o(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v11 = null;
        Object[] v14 = new Object[0];
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object[] v3 = new Object[0];
        Object v31 = null;
        Object[] v34 = new Object[0];
        Object[] v35 = new Object[0];
        Object[] v4 = new Object[0];
        Object[] v5 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        long var11_7 = 0L;
        Object var13_8 = null;
        Object var14_9 = null;
        Object var15_10 = null;
        long var2_3 = 0L;
        Object var4_2 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block89: {
            block86: {
                block85: {
                    block83: {
                        block84: {
                            var4_2 = (GuiGraphicsExtractor)var1_1[0];
                            var2_3 = (Long)var1_1[1];
                            v0 = var2_3;
                            var5_4 = v0 ^ 0L;
                            var7_5 = v0 ^ 62001258498106L;
                            var9_6 = v0 ^ 26120236144989L;
                            var11_7 = v0 ^ 85933582319048L;
                            var13_8 = StringDecryptor.a("r", (long)-6932467084244743998L, (long)var2_3);
                            try {
                                if (!this.k) {
                                    throw new RuntimeException("Tried to end text rendering without starting it first");
                                }
                            }
                            catch (RuntimeException v1) {
                                throw v1;
                            }
                            catch (RuntimeException v2) {
                                throw v2;
                            }
                            if (this.j) {
                                v3 = new Object[2];
                                v3[1] = var5_4;
                                v3[0] = var4_2;
                                this.i.o(v3);
                                this.j = false;
                            }
                            if (this.m) {
                                this.k = false;
                                this.n = 1.0;
                                p8.a = false;
                                return;
                            }
                            if (this.e.a(new Object[0])) {
                                v4 = new Object[1];
                                v4[0] = var7_5;
                                this.e.e(v4);
                            }
                            if (this.f.a(new Object[0])) {
                                v5 = new Object[1];
                                v5[0] = var7_5;
                                this.f.e(v5);
                            }
                            var14_9 = this.h.a.getTextureView();
                            try {
                                if (!q3.a(new Object[0])) break block83;
                            }
                            catch (RuntimeException v6) {
                                throw v6;
                            }
                            catch (RuntimeException v7) {
                                throw v7;
                            }
                            v8 = this.e.b(new Object[0]);
                            if (v8 > 0) break block84;
                            v11 = this.f.b(new Object[0]);
                            if (v11 <= 0) break block83;
                        }
                        v14 = new Object[4];
                        v14[3] = var14_9;
                        v14[2] = null;
                        v14[1] = var11_7;
                        v14[0] = q3.a(new Object[0]).getColorTextureView();
                        this.q(v14);
                        this.k = false;
                        this.n = 1.0;
                        p8.a = false;
                        return;
                    }
                    if (qY.a(new Object[0])) {
                        if (this.e.b(new Object[0]) <= 0) {
                            try {
                                v15 = this.f.b(new Object[0]);
                            }
                            catch (RuntimeException v16) {
                                throw v16;
                            }
                            catch (RuntimeException v17) {
                                throw v17;
                            }
                            if (v15 <= 0) break block85;
                        }
                        v19 = new Object[4];
                        v19[3] = var14_9;
                        v19[2] = null;
                        v19[1] = var11_7;
                        v19[0] = qY.a(new Object[0]).getColorTextureView();
                        this.q(v19);
                        this.k = false;
                        this.n = 1.0;
                        p8.a = false;
                        return;
                    }
                }
                if (p_.a(new Object[0]) == du_.HUD) {
                    v20 /* !! */  = nM.x.P.a(new Object[0]);
                } else {
                    try {
                        if (!nR.z) break block86;
                    }
                    catch (RuntimeException v21) {
                        throw v21;
                    }
                    catch (RuntimeException v22) {
                        throw v22;
                    }
                    v20 /* !! */  = (int)StringDecryptor.a("r", (Object)new Object[0], (long)-7061656504371984533L, (long)var2_3);
                }
                break block89;
            }
            v20 /* !! */  = uq_.h != false ? uq_.a(new Object[0]) : 0;
        }
        var15_10 = v20 /* !! */ ;
        try {
            if (var15_10 <= 0) { /* pseudo: break block87 */ }
        }
        catch (RuntimeException v23) {
            throw v23;
        }
        catch (RuntimeException v24) {
            throw v24;
        }
        v25 = this;
        if (!v25.m) {
            block88: {
                try {
                    v27 = this;
                }
                catch (RuntimeException v28) {
                    throw v28;
                }
                catch (RuntimeException v29) {
                    throw v29;
                }
                if (v27.e.b(new Object[0]) > 0) break block88;
                v31 = this;
                if (v31.f.b(new Object[0]) <= 0) { /* pseudo: break block87 */ }
            }
            v34 = new Object[3];
            v34[2] = var15_10;
            v34[1] = var14_9;
            v34[0] = var9_6;
            this.p(v34);
        } else {
            v35 = new Object[4];
            v35[3] = var14_9;
            v35[2] = q1.l.gameRenderer.mainRenderTarget().getDepthTextureView();
            v35[1] = var11_7;
            v35[0] = q1.l.gameRenderer.mainRenderTarget().getColorTextureView();
            this.q(v35);
        }
        this.k = false;
        this.n = 1.0;
        p8.a = false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void p(Object[] objectArray) {
        Object object;
        Object object2;
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        int n;
        GpuTextureView gpuTextureView;
        block25: {
            Object object3;
            long l16;
            long l17;
            block27: {
                block24: {
                    Object object4;
                    long l18;
                    block26: {
                        block23: {
                            l18 = (Long)objectArray[0];
                            gpuTextureView = (GpuTextureView)objectArray[1];
                            n = (Integer)objectArray[2];
                            long l19 = l18 = r ^ l18;
                            l15 = l19 ^ 0x2D1E85615BA2L;
                            l14 = l19 ^ 0x6020B4B56BA3L;
                            l13 = l19 ^ 0xFB1842C53AAL;
                            l17 = l19 ^ 0x1A4827C739AL;
                            l16 = l19 ^ 0x6884B55464FL;
                            l12 = l19 ^ 0xBBD62751B17L;
                            l11 = l19 ^ 0x7274A543D533L;
                            l10 = l19 ^ 0x17AB60829977L;
                            l = l19 ^ 0x82530A56A3DL;
                            CallSite callSite = StringDecryptor.a("r", (long)8725065052900683293L, (long)l18);
                            try {
                                if (!nR.z) break block23;
                            }
                            catch (RuntimeException runtimeException) {
                                throw runtimeException;
                            }
                            catch (RuntimeException runtimeException) {
                                throw runtimeException;
                            }
                            object4 = StringDecryptor.a("r", (Object)new Object[0], (long)8760899999460374114L, (long)l18);
                            break block26;
                        }
                        object4 = uq_.h ? uq_.a(new Object[0]) : (di_)nM.x.Q.a();
                    }
                    object2 = object4;
                    try {
                        if (!nR.z) break block24;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    object3 = StringDecryptor.a("r", (Object)new Object[0], (long)8704528361507332966L, (long)l18);
                    break block27;
                }
                object3 = uq_.h ? uq_.a(new Object[0]) : nM.x.R.a(new Object[0]).floatValue();
            }
            object = object3;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = n;
            objectArray2[0] = l17;
            q1.r(objectArray2);
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l11;
            GpuTextureView gpuTextureView2 = b.a(objectArray3);
            RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Text Bloom Clear", gpuTextureView2, Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
            Object[] objectArray4 = new Object[4];
            objectArray4[3] = gpuTextureView;
            objectArray4[2] = null;
            objectArray4[1] = l12;
            objectArray4[0] = gpuTextureView2;
            this.q(objectArray4);
            try {
                if (object2 != di_.Keep) break block25;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l16;
            q1.s(objectArray5);
            RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Text Bloom Mask Clear", c, Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
            Object[] objectArray6 = new Object[4];
            objectArray6[3] = gpuTextureView;
            objectArray6[2] = null;
            objectArray6[1] = l12;
            objectArray6[0] = c;
            this.q(objectArray6);
        }
        if (object2 != di_.Off) {
            Object[] objectArray7 = new Object[4];
            objectArray7[3] = gpuTextureView;
            objectArray7[2] = q1.l.gameRenderer.mainRenderTarget().getDepthTextureView();
            objectArray7[1] = l12;
            objectArray7[0] = q1.l.gameRenderer.mainRenderTarget().getColorTextureView();
            this.q(objectArray7);
        }
        Object[] objectArray8 = new Object[4];
        objectArray8[3] = l15;
        objectArray8[2] = false;
        objectArray8[1] = Float.valueOf(1.0f);
        objectArray8[0] = n;
        b.a(objectArray8);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l13;
        b.d(objectArray9);
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l11;
        GpuTextureView gpuTextureView3 = b.a(objectArray10);
        GpuBufferSlice gpuBufferSlice = qE.d.writeUniform(new vZ(q1.l.getWindow().getWidth(), q1.l.getWindow().getHeight()));
        GpuBufferSlice gpuBufferSlice2 = qC.k.writeUniform(new vX((float)object));
        if (object2 == di_.Keep) {
            Object[] objectArray11 = new Object[4];
            objectArray11[3] = l10;
            objectArray11[2] = qD.a;
            objectArray11[1] = qg_.L;
            objectArray11[0] = q1.l.gameRenderer.mainRenderTarget();
            Object[] objectArray12 = new Object[4];
            objectArray12[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
            objectArray12[2] = l;
            objectArray12[1] = gpuTextureView3;
            objectArray12[0] = "u_Texture";
            Object[] objectArray13 = new Object[4];
            objectArray13[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
            objectArray13[2] = l;
            objectArray13[1] = c;
            objectArray13[0] = "u_Mask";
            Object[] objectArray14 = new Object[2];
            objectArray14[1] = gpuBufferSlice;
            objectArray14[0] = "SizeUBO";
            Object[] objectArray15 = new Object[2];
            objectArray15[1] = gpuBufferSlice2;
            objectArray15[0] = "BloomUBO";
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l14;
            qi_.d(objectArray11).f(objectArray12).f(objectArray13).e(objectArray14).e(objectArray15).a(objectArray16);
            return;
        }
        Object[] objectArray17 = new Object[4];
        objectArray17[3] = l10;
        objectArray17[2] = qD.a;
        objectArray17[1] = qg_.K;
        objectArray17[0] = q1.l.gameRenderer.mainRenderTarget();
        Object[] objectArray18 = new Object[4];
        objectArray18[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        objectArray18[2] = l;
        objectArray18[1] = gpuTextureView3;
        objectArray18[0] = "u_Texture";
        Object[] objectArray19 = new Object[2];
        objectArray19[1] = gpuBufferSlice;
        objectArray19[0] = "SizeUBO";
        Object[] objectArray20 = new Object[2];
        objectArray20[1] = gpuBufferSlice2;
        objectArray20[0] = "BloomUBO";
        Object[] objectArray21 = new Object[1];
        objectArray21[0] = l14;
        qi_.d(objectArray17).f(objectArray18).e(objectArray19).e(objectArray20).a(objectArray21);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void q(Object[] objectArray) {
        GpuTextureView gpuTextureView = (GpuTextureView)objectArray[0];
        long l = (Long)objectArray[1];
        GpuTextureView gpuTextureView2 = (GpuTextureView)objectArray[2];
        GpuTextureView gpuTextureView3 = (GpuTextureView)objectArray[3];
        long l10 = l = r ^ l;
        long l11 = l10 ^ 0x39C6DB750F36L;
        long l12 = l10 ^ 0xC8982FF0039L;
        long l13 = l10 ^ 0x665856D80FEEL;
        long l14 = l10 ^ 0x66AF1DAFECD5L;
        long l15 = l10 ^ 0x51C35F650EA8L;
        CallSite callSite = StringDecryptor.a("r", (long)2125964652269636232L, (long)l);
        int n = this.e.b(new Object[0]);
        if (callSite != null) {
            block7: {
                try {
                    if (n <= 0) break block7;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                Object[] objectArray2 = new Object[5];
                objectArray2[4] = this.e;
                objectArray2[3] = qg_.o;
                objectArray2[2] = gpuTextureView2;
                objectArray2[1] = l14;
                objectArray2[0] = gpuTextureView;
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = this.h.a.getSampler();
                objectArray3[2] = l15;
                objectArray3[1] = gpuTextureView3;
                objectArray3[0] = "u_Texture";
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l11;
                qi_.c(objectArray2).f(objectArray3).a(objectArray4);
            }
            n = this.f.b(new Object[0]);
        }
        if (n <= 0) return;
        Object[] objectArray5 = new Object[5];
        objectArray5[4] = this.f;
        objectArray5[3] = qg_.p;
        objectArray5[2] = gpuTextureView2;
        objectArray5[1] = l14;
        objectArray5[0] = gpuTextureView;
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = this.h.a.getSampler();
        objectArray6[2] = l15;
        objectArray6[1] = gpuTextureView3;
        objectArray6[0] = "u_FontTexture";
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l12;
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l13;
        Object[] objectArray9 = new Object[4];
        objectArray9[3] = qU.a(objectArray8);
        objectArray9[2] = l15;
        objectArray9[1] = qU.a(objectArray7);
        objectArray9[0] = "u_Texture";
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l11;
        qi_.c(objectArray5).f(objectArray6).f(objectArray9).a(objectArray10);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void r(Object[] objectArray) {
        long l;
        int n;
        block14: {
            qC qC2;
            long l10 = (Long)objectArray[0];
            n = (Integer)objectArray[1];
            long l11 = l10 = r ^ l10;
            l = l11 ^ 0x4B83EA972802L;
            long l12 = l11 ^ 0x1FEADA202785L;
            CallSite callSite = StringDecryptor.a("r", (long)8434674271948169733L, (long)l10);
            if (n == d) return;
            d = n;
            if (n <= 0) return;
            try {
                qC2 = b;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void s(Object[] objectArray) {
        block25: {
            long l = (Long)objectArray[0];
            l = r ^ l;
            int n = q1.l.getWindow().getWidth();
            int n10 = q1.l.getWindow().getHeight();
            CallSite callSite = StringDecryptor.a("r", (long)4672762392398125008L, (long)l);
            GpuTextureView gpuTextureView = c;
            if (callSite != null) {
                block24: {
                    try {
                        if (gpuTextureView == null) break block24;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    GpuTextureView gpuTextureView2 = c;
                    if (gpuTextureView2.getWidth(0) != n) break block24;
                    GpuTextureView gpuTextureView3 = c;
                    if (gpuTextureView3.getHeight(0) == n10) break block25;
                }
                gpuTextureView = c;
            }
            if (callSite != null) {
                block26: {
                    try {
                        if (gpuTextureView == null) break block26;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    c.close();
                }
                gpuTextureView = RenderSystem.getDevice().createTextureView(RenderSystem.getDevice().createTexture("Boze Text Bloom Mask", 15, GpuFormat.RGBA8_UNORM, n, n10, 1, 1));
            }
            c = gpuTextureView;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void t(Object[] objectArray) {
        block10: {
            CallSite callSite;
            int n;
            int n10;
            block12: {
                qC qC2;
                long l;
                block11: {
                    n10 = (Integer)objectArray[0];
                    n = (Integer)objectArray[1];
                    long l10 = (Long)objectArray[2];
                    l = (l10 = r ^ l10) ^ 0x54FDB914ADA3L;
                    callSite = StringDecryptor.a("r", (long)-2729777045161620203L, (long)l10);
                    qC2 = b;
                    if (callSite == null) break block11;
                    if (qC2 == null) break block12;
                    qC2 = b;
                }
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l;
                objectArray2[1] = n;
                objectArray2[0] = n10;
                qC2.i(objectArray2);
            }
            GpuTextureView gpuTextureView = c;
            if (callSite != null) {
                try {
                    if (gpuTextureView == null) break block10;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                c.close();
                gpuTextureView = RenderSystem.getDevice().createTextureView(RenderSystem.getDevice().createTexture("Boze Text Bloom Mask", 15, GpuFormat.RGBA8_UNORM, n10, n, 1, 1));
            }
            c = gpuTextureView;
        }
    }

    private static byte[] a(Object[] objectArray) {
        InputStream inputStream = (InputStream)objectArray[0];
        long l = (Long)objectArray[1];
        l = r ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)6258823735254434259L, (long)l);
        try {
            ByteArrayOutputStream byteArrayOutputStream;
            block6: {
                int n;
                byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] byArray = new byte[256];
                while ((n = inputStream.read(byArray)) > 0) {
                    try {
                        byteArrayOutputStream.write(byArray, 0, n);
                        if (callSite != null) {
                            continue;
                        }
                        break block6;
                    }
                    catch (IOException iOException) {
                        throw StringDecryptor.a("r", (Object)iOException, (long)6131101090020472882L, (long)l);
                    }
                }
                inputStream.close();
            }
            return byteArrayOutputStream.toByteArray();
        }
        catch (IOException iOException) {
            Boze.a.error("Failed to read bytes from input stream for font");
            return new byte[0];
        }
    }

    public void u(Object[] objectArray) {
        p8 p82 = (p8)objectArray[0];
        String string = (String)objectArray[1];
        double d = (Double)objectArray[2];
        double d9 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        float f = ((Float)objectArray[5]).floatValue();
        float f5 = ((Float)objectArray[6]).floatValue();
        float f10 = ((Float)objectArray[7]).floatValue();
        float f11 = ((Float)objectArray[8]).floatValue();
        float f12 = ((Float)objectArray[9]).floatValue();
        double d10 = (Double)objectArray[10];
        long l10 = (l = r ^ l) ^ 0x2327AB7B5D24L;
        Object[] objectArray2 = new Object[10];
        objectArray2[9] = d10;
        objectArray2[8] = Float.valueOf(f11);
        objectArray2[7] = Float.valueOf(f10 * f12);
        objectArray2[6] = l10;
        objectArray2[5] = Float.valueOf(f5 * f12);
        objectArray2[4] = Float.valueOf(f * f12);
        objectArray2[3] = d9;
        objectArray2[2] = d;
        objectArray2[1] = string;
        objectArray2[0] = p82;
        this.h.a(objectArray2);
    }

    /*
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
    private static boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = r ^ l;
        int n = 0;
        CallSite callSite = StringDecryptor.a("r", (long)-550604512842387629L, (long)l);
        while (n < string.length()) {
            char c = string.charAt(n);
            try {
                if (c < ' ') return true;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            char c10 = c;
            if (c10 > '~') {
                return true;
            }
            ++n;
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void v(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l10 = (l = r ^ l) ^ 0x1E26918785EAL;
            CallSite callSite = StringDecryptor.a("r", (long)1293815145532524284L, (long)l);
            q1 q12 = this;
            if (callSite != null) {
                try {
                    if (q12.j) break block6;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l10;
                objectArray2[0] = 1.0;
                this.i.k(objectArray2);
                q12 = this;
            }
            q12.j = true;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double k(Object[] objectArray) {
        double d;
        q2 q22;
        CallSite callSite;
        long l;
        block14: {
            q1 q12;
            block13: {
                block11: {
                    l = (Long)objectArray[0];
                    l = r ^ l;
                    callSite = StringDecryptor.a("r", (long)-2665584323084071927L, (long)l);
                    q12 = this;
                    if (callSite == null) break block13;
                    try {
                        if (!q12.k) break block11;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    q22 = this.h;
                    break block14;
                }
                q12 = this;
            }
            q22 = q12.g[0];
        }
        q2 q23 = q22;
        double d9 = q23.b(new Object[0]) * this.n;
        long cfr_ignored_0 = 0x8B51CB7289F9DEL ^ l;
        Objects.requireNonNull(q1.l.font);
        double d10 = d = (double)(9 + 1) * 1.7;
        double d11 = 0.0;
        if (callSite != null) {
            block12: {
                try {
                    if (!(d10 <= d11)) break block12;
                    return 1.0;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
            }
            d10 = d9;
            d11 = d;
        }
        double d12 = d10 / d11;
        return d12;
    }

    static {
        r = 90551025500034L;
        long l = r ^ 0x90BE558F265L;
        v = new HashMap(13);
        q1.b("baQM4");
        a = false;
        b = null;
        c = null;
        d = 0;
    }

    public static void b(String string) {
        q = string;
    }

    public static String b() {
        return q;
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

