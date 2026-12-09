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
import dev.boze.client.du_;
import dev.boze.client.k6;
import dev.boze.client.nM;
import dev.boze.client.nR;
import dev.boze.client.p8;
import dev.boze.client.p_;
import dev.boze.client.q1;
import dev.boze.client.q3;
import dev.boze.client.q6;
import dev.boze.client.q8;
import dev.boze.client.q9;
import dev.boze.client.qC;
import dev.boze.client.qD;
import dev.boze.client.qE;
import dev.boze.client.qU;
import dev.boze.client.q__;
import dev.boze.client.qd_;
import dev.boze.client.qg_;
import dev.boze.client.qi_;
import dev.boze.client.qq_;
import dev.boze.client.qs_;
import dev.boze.client.qv_;
import dev.boze.client.uq_;
import dev.boze.client.vX;
import dev.boze.client.vZ;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Vector4f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class q7
implements q6,
MinecraftAccess {
    public static final q7 a;
    private final p8 b = new p8(qg_.q);
    public static RenderTarget c;
    public static boolean d;
    public static RenderTarget e;
    public static boolean f;
    private static qC g;
    private static int h;
    private final qd_ i = new qd_("Boze text", 2048);
    private final qd_ j = new qd_("Boze gradient text", 2048);
    private final Matrix4f k = new Matrix4f();
    private double m = 1.7;
    private double n = 1.0;
    private boolean o;
    private double p = 1.0;
    private boolean q = false;
    private final List r = new LinkedList();
    private final List s = new LinkedList();
    private static final long u;
    private static final Map x;

    public static void p(Object[] objectArray) {
        q7.a.i.b(new Object[0]);
        q7.a.j.b(new Object[0]);
    }

    @Override
    public void h(Object[] objectArray) {
        double d = (Double)objectArray[0];
    }

    @Override
    public double d(Object[] objectArray) {
        int n;
        int n10;
        block10: {
            block11: {
                CallSite callSite;
                block8: {
                    String string;
                    boolean bl;
                    block9: {
                        int n11;
                        String string2;
                        block7: {
                            boolean bl2;
                            block6: {
                                string2 = (String)objectArray[0];
                                long l = (Long)objectArray[1];
                                n11 = (Integer)objectArray[2];
                                bl = (Boolean)objectArray[3];
                                callSite = StringDecryptor.a("r", (long)-8300733133639771195L, (long)l);
                                bl2 = q1.a;
                                if (callSite == null) break block6;
                                if (!bl2) break block7;
                                bl2 = true;
                            }
                            bl = bl2;
                        }
                        string = string2;
                        n10 = n11;
                        n = string.length();
                        if (callSite == null) break block8;
                        if (n10 == n) break block9;
                        string = string.substring(0, n11);
                    }
                    n10 = q7.l.font.width(string);
                    n = bl ? 1 : 0;
                }
                if (callSite == null) break block10;
                if (n == 0) break block11;
                n = 1;
                break block10;
            }
            n = 0;
        }
        return (double)(n10 + n) * this.m * this.n;
    }

    @Override
    public double g(Object[] objectArray) {
        int n;
        int n10;
        block2: {
            block3: {
                int n11 = ((Boolean)objectArray[0]).booleanValue();
                long l = (Long)objectArray[1];
                CallSite callSite = StringDecryptor.a("r", (long)-3602439018742785783L, (long)l);
                Objects.requireNonNull(q7.l.font);
                CallSite callSite2 = callSite;
                n10 = 9;
                n = n11;
                if (callSite2 == null) break block2;
                if (n == 0) break block3;
                n = 2;
                break block2;
            }
            n = 1;
        }
        return (double)(n10 + n) * this.m * this.n;
    }

    @Override
    public double i(Object[] objectArray) {
        boolean bl;
        double d;
        long l;
        long l10;
        block24: {
            boolean bl2;
            block25: {
                CallSite callSite;
                boolean bl3;
                block26: {
                    int n;
                    double d9;
                    double d10;
                    double d11;
                    String string;
                    block21: {
                        long l11;
                        qv_ qv_2;
                        block22: {
                            int n10;
                            block23: {
                                int n11;
                                long l12;
                                block19: {
                                    block20: {
                                        l10 = (Long)objectArray[0];
                                        string = (String)objectArray[1];
                                        d11 = (Double)objectArray[2];
                                        d10 = (Double)objectArray[3];
                                        qv_2 = (qv_)objectArray[4];
                                        bl3 = (Boolean)objectArray[5];
                                        long l13 = l10;
                                        l11 = l13 ^ 0x21A145DE300EL;
                                        l = l13 ^ 0x74753F265CC0L;
                                        l12 = l13 ^ 0x21A145DE300EL;
                                        long l14 = l13 ^ 0x2361E422AD84L;
                                        bl2 = this.o;
                                        callSite = StringDecryptor.a("r", (long)-8577408553211781122L, (long)l10);
                                        if (!bl2) {
                                            Object[] objectArray2 = new Object[1];
                                            objectArray2[0] = l14;
                                            this.l(objectArray2);
                                        }
                                        d9 = this.m * this.n;
                                        d11 += 0.5 * d9;
                                        d10 += 0.5 * d9;
                                        n11 = q1.a;
                                        if (callSite == null) break block19;
                                        if (n11 == 0) break block20;
                                        bl3 = true;
                                    }
                                    n11 = q7.l.font.width(string);
                                }
                                d = n11;
                                qq_ qq_2 = qv_2.b;
                                n = qq_2 instanceof qs_;
                                if (callSite == null) break block21;
                                if (n == 0) break block22;
                                qs_ qs_2 = (qs_)qq_2;
                                Object[] objectArray3 = new Object[1];
                                objectArray3[0] = l12;
                                Object[] objectArray4 = new Object[1];
                                objectArray4[0] = l12;
                                Object[] objectArray5 = new Object[1];
                                objectArray5[0] = l12;
                                n10 = (int)(qs_2.a(objectArray3).a(new Object[0]) * 255.0f) << 16 | (int)(qs_2.a(objectArray4).b(new Object[0]) * 255.0f) << 8 | (int)(qs_2.a(objectArray5).c(new Object[0]) * 255.0f) | (int)(qv_2.c * 255.0f) << 24;
                                if (c != null) break block23;
                                c = new TextureTarget("Boze Vanilla Text Gradient", q7.l.getWindow().getWidth(), q7.l.getWindow().getHeight(), true, GpuFormat.RGBA8_UNORM);
                            }
                            this.r.add(new q9(string, d11 / d9, d10 / d9 + 1.0, n10, bl3, this.m, this.n));
                            break block26;
                        }
                        Object[] objectArray6 = new Object[1];
                        objectArray6[0] = l11;
                        Object[] objectArray7 = new Object[1];
                        objectArray7[0] = l11;
                        Object[] objectArray8 = new Object[1];
                        objectArray8[0] = l11;
                        n = (int)(qv_2.b.a(objectArray6).a(new Object[0]) * 255.0f) << 16 | (int)(qv_2.b.a(objectArray7).b(new Object[0]) * 255.0f) << 8 | (int)(qv_2.b.a(objectArray8).c(new Object[0]) * 255.0f) | (int)(qv_2.c * 255.0f) << 24;
                    }
                    int n12 = n;
                    this.s.add(new q9(string, d11 / d9, d10 / d9 + 1.0, n12, bl3, this.m, this.n));
                }
                bl = bl3;
                if (callSite == null) break block24;
                if (!bl) break block25;
                d += 1.0;
            }
            bl = bl2;
        }
        if (!bl) {
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = l;
            this.n(objectArray9);
        }
        double d12 = d;
        if (StringDecryptor.a("r", (long)-8636124577992977490L, (long)l10) != false) {
            StringDecryptor.a("r", "q8EWec", (long)-8402532403397472181L, (long)l10);
        }
        return d12;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    @Override
    public double c(Object[] objectArray) {
        return this.n;
    }

    @Override
    public void m(Object[] objectArray) {
        double d = (Double)objectArray[0];
        this.n = d;
    }

    private void q(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = u ^ l;
        if (c == null) {
            c = new TextureTarget("Boze Vanilla Text Gradient", q7.l.getWindow().getWidth(), q7.l.getWindow().getHeight(), true, GpuFormat.RGBA8_UNORM);
        }
    }

    private void r(Object[] objectArray) {
        long l;
        int n = (Integer)objectArray[0];
        int n10 = (Integer)objectArray[1];
        int n11 = (Integer)objectArray[2];
        RenderTarget renderTarget = (RenderTarget)objectArray[3];
        long l10 = l = ((long)n << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ u;
        long l11 = l10 ^ 0x133600A48B8EL;
        long l12 = l10 ^ 0x4EA315FCC0F7L;
        long l13 = l10 ^ 0x2679592E8481L;
        long l14 = l10 ^ 0x4CA88D098B56L;
        long l15 = l10 ^ 0x64BDD493795AL;
        long l16 = l10 ^ 0x7B3384B48A10L;
        RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Vanilla Text Clear Pass", c.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f)), c.getDepthTextureView(), OptionalDouble.of(0.0)).close();
        d = true;
        Matrix4fStack matrix4fStack = RenderSystem.getModelViewStack();
        matrix4fStack.pushMatrix();
        matrix4fStack.scale((float)this.m, (float)this.m, 1.0f);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        this.j.a(objectArray2);
        matrix4fStack.popMatrix();
        d = false;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = l15;
        objectArray3[2] = qD.a;
        objectArray3[1] = qg_.B;
        objectArray3[0] = renderTarget;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = qE.d.writeUniform(new vZ(q7.l.getWindow().getWidth(), q7.l.getWindow().getHeight()));
        objectArray4[0] = "SizeUBO";
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
        objectArray5[2] = l16;
        objectArray5[1] = c.getColorTextureView();
        objectArray5[0] = "u_Texture";
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l13;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l14;
        Object[] objectArray8 = new Object[4];
        objectArray8[3] = qU.a(objectArray7);
        objectArray8[2] = l16;
        objectArray8[1] = qU.a(objectArray6);
        objectArray8[0] = "u_Gradient";
        qi_ qi_2 = qi_.d(objectArray3).e(objectArray4).f(objectArray5).f(objectArray8);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l11;
        qi_2.a(objectArray9);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void o(Object[] objectArray) {
        Iterator iterator;
        boolean bl;
        boolean bl2;
        RenderTarget renderTarget;
        boolean bl3;
        boolean bl4;
        int n;
        long l;
        long l10;
        long l11;
        int n10;
        int n11;
        int n12;
        block140: {
            int n13;
            int n14;
            int n15;
            int n16;
            float f;
            float f5;
            int n17;
            int n18;
            int n19;
            int n20;
            int n21;
            int n22;
            qv_ qv_2;
            boolean bl5;
            long l12;
            block138: {
                block137: {
                    long l13;
                    int n23;
                    block128: {
                        Object object;
                        block136: {
                            block127: {
                                GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                                long l14 = (Long)objectArray[1];
                                long l15 = l14;
                                long l16 = l15 ^ 0x64961B5945ADL;
                                n12 = (int)(l16 >>> 48);
                                n11 = (int)(l16 << 16 >>> 32);
                                n10 = (int)(l16 << 48 >>> 48);
                                long l17 = l15 ^ 0x3863CAFD083AL;
                                long l18 = l15 ^ 0x74897DDAA0BEL;
                                n23 = (int)(l18 >>> 56);
                                l13 = l18 << 8 >>> 8;
                                l12 = l15 ^ 0x201643352732L;
                                l11 = l15 ^ 0x16C1E689AA7AL;
                                l10 = l15 ^ 0x782F3B3DC605L;
                                l = l15 ^ 0x7A5693D4D815L;
                                CallSite callSite = StringDecryptor.a("r", (long)-6932467084244743998L, (long)l14);
                                try {
                                    if (!this.o) {
                                        throw new RuntimeException("Tried to end text rendering without starting it first");
                                    }
                                }
                                catch (RuntimeException runtimeException) {
                                    throw runtimeException;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw runtimeException;
                                }
                                if (!this.q) {
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l17;
                                    this.b.e(objectArray2);
                                }
                                if (this.s.isEmpty() && this.r.isEmpty()) {
                                    this.m = 1.7;
                                    this.n = 1.0;
                                    this.o = false;
                                    p8.a = false;
                                    return;
                                }
                                if (p_.a(new Object[0]) == du_.HUD) {
                                    object = nM.x.P.a(new Object[0]);
                                } else {
                                    try {
                                        if (!nR.z) break block127;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw runtimeException;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw runtimeException;
                                    }
                                    object = StringDecryptor.a("r", (Object)new Object[0], (long)-7061656504371984533L, (long)l14);
                                }
                                break block136;
                            }
                            object = uq_.h ? uq_.a(new Object[0]) : 0;
                        }
                        n = object;
                        bl4 = q3.a(new Object[0]);
                        bl3 = !bl4 && n > 0 && !this.q;
                        try {
                            if (!bl4) break block128;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        q7.f = true;
                        break block137;
                    }
                    if (bl3) {
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = l13;
                        objectArray3[0] = (int)((byte)n23);
                        q7.u(objectArray3);
                        RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Vanilla Bloom Capture Clear", e.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f)), e.getDepthTextureView(), OptionalDouble.of(0.0)).close();
                        q7.f = true;
                    }
                }
                renderTarget = bl4 ? q3.a(new Object[0]) : (bl3 ? e : q7.l.gameRenderer.mainRenderTarget());
                bl2 = false;
                bl = false;
                if (this.s.isEmpty()) break block138;
                for (q9 q92 : this.s) {
                    block139: {
                        block130: {
                            k6 k62;
                            block129: {
                                try {
                                    if (q92.e) break block129;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw runtimeException;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw runtimeException;
                                }
                                boolean bl6 = q1.a;
                                if (!bl6) continue;
                            }
                            bl5 = false;
                            qv_2 = null;
                            if (k6.x.C.a() == q__.Color) {
                                qv_2 = k6.x.F.a(new Object[0]);
                                bl5 = qv_2.b instanceof qs_;
                            } else if (k6.x.C.a() == q__.Mod) {
                                bl5 = false;
                            }
                            if (bl5) {
                                if (!bl2) {
                                    Object[] objectArray4 = new Object[1];
                                    objectArray4[0] = l;
                                    this.q(objectArray4);
                                    bl2 = true;
                                }
                                Object[] objectArray5 = new Object[1];
                                objectArray5[0] = l12;
                                Object[] objectArray6 = new Object[1];
                                objectArray6[0] = l12;
                                Object[] objectArray7 = new Object[1];
                                objectArray7[0] = l12;
                                n22 = (int)(qv_2.b.a(objectArray5).a(new Object[0]) * 255.0f) << 16 | (int)(qv_2.b.a(objectArray6).b(new Object[0]) * 255.0f) << 8 | (int)(qv_2.b.a(objectArray7).c(new Object[0]) * 255.0f) | (int)(qv_2.c * 255.0f) << 24;
                                Object[] objectArray8 = new Object[5];
                                objectArray8[4] = this.j;
                                objectArray8[3] = n22;
                                objectArray8[2] = q92.c + 1.0;
                                objectArray8[1] = q92.b + 1.0;
                                objectArray8[0] = q92;
                                this.s(objectArray8);
                                continue;
                            }
                            try {
                                k62 = k6.x;
                            }
                            catch (RuntimeException runtimeException) {
                                throw runtimeException;
                            }
                            catch (RuntimeException runtimeException) {
                                throw runtimeException;
                            }
                            if (k62.C.a() != q__.Color) break block130;
                            qv_2 = k6.x.F.a(new Object[0]);
                            Object[] objectArray9 = new Object[1];
                            objectArray9[0] = l12;
                            Object[] objectArray10 = new Object[1];
                            objectArray10[0] = l12;
                            Object[] objectArray11 = new Object[1];
                            objectArray11[0] = l12;
                            n22 = (int)(qv_2.b.a(objectArray9).a(new Object[0]) * 255.0f) << 16 | (int)(qv_2.b.a(objectArray10).b(new Object[0]) * 255.0f) << 8 | (int)(qv_2.b.a(objectArray11).c(new Object[0]) * 255.0f) | (int)(qv_2.c * 255.0f) << 24;
                            break block139;
                        }
                        n21 = q92.d;
                        n20 = n21 >> 24 & 0xFF;
                        n19 = n21 >> 16 & 0xFF;
                        n18 = n21 >> 8 & 0xFF;
                        n17 = n21 & 0xFF;
                        f5 = k6.x.D.a(new Object[0]).floatValue();
                        f = k6.x.E.a(new Object[0]).floatValue();
                        n16 = (int)((float)n20 * f5);
                        n15 = (int)((float)n19 * f);
                        n14 = (int)((float)n18 * f);
                        n13 = (int)((float)n17 * f);
                        n22 = n16 << 24 | n15 << 16 | n14 << 8 | n13;
                    }
                    Object[] objectArray12 = new Object[5];
                    objectArray12[4] = this.i;
                    objectArray12[3] = n22;
                    objectArray12[2] = q92.c + 1.0;
                    objectArray12[1] = q92.b + 1.0;
                    objectArray12[0] = q92;
                    this.s(objectArray12);
                    bl = true;
                }
            }
            if (this.r.isEmpty()) break block140;
            for (q9 q92 : this.r) {
                block133: {
                    block134: {
                        block141: {
                            block132: {
                                block131: {
                                    try {
                                        if (q92.e) break block131;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw runtimeException;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw runtimeException;
                                    }
                                    boolean bl7 = q1.a;
                                    if (!bl7) continue;
                                }
                                bl5 = false;
                                qv_2 = null;
                                try {
                                    if (k6.x.C.a() != q__.Color) break block132;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw runtimeException;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw runtimeException;
                                }
                                qv_2 = k6.x.F.a(new Object[0]);
                                bl5 = qv_2.b instanceof qs_;
                                break block141;
                            }
                            bl5 = true;
                        }
                        try {
                            if (!bl5) break block133;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        boolean bl8 = bl2;
                        if (bl8) break block134;
                        Object[] objectArray13 = new Object[1];
                        objectArray13[0] = l;
                        this.q(objectArray13);
                        bl2 = true;
                    }
                    if (k6.x.C.a() == q__.Color) {
                        Object[] objectArray14 = new Object[1];
                        objectArray14[0] = l12;
                        Object[] objectArray15 = new Object[1];
                        objectArray15[0] = l12;
                        Object[] objectArray16 = new Object[1];
                        objectArray16[0] = l12;
                        n22 = (int)(qv_2.b.a(objectArray14).a(new Object[0]) * 255.0f) << 16 | (int)(qv_2.b.a(objectArray15).b(new Object[0]) * 255.0f) << 8 | (int)(qv_2.b.a(objectArray16).c(new Object[0]) * 255.0f) | (int)(qv_2.c * 255.0f) << 24;
                    } else {
                        n21 = q92.d;
                        n20 = n21 >> 24 & 0xFF;
                        n19 = n21 >> 16 & 0xFF;
                        n18 = n21 >> 8 & 0xFF;
                        n17 = n21 & 0xFF;
                        f5 = k6.x.D.a(new Object[0]).floatValue();
                        f = k6.x.E.a(new Object[0]).floatValue();
                        n16 = (int)((float)n20 * f5);
                        n15 = (int)((float)n19 * f);
                        n14 = (int)((float)n18 * f);
                        n13 = (int)((float)n17 * f);
                        n22 = n16 << 24 | n15 << 16 | n14 << 8 | n13;
                    }
                    Object[] objectArray17 = new Object[5];
                    objectArray17[4] = this.j;
                    objectArray17[3] = n22;
                    objectArray17[2] = q92.c + 1.0;
                    objectArray17[1] = q92.b + 1.0;
                    objectArray17[0] = q92;
                    this.s(objectArray17);
                    continue;
                }
                qv_2 = k6.x.F.a(new Object[0]);
                Object[] objectArray18 = new Object[1];
                objectArray18[0] = l12;
                Object[] objectArray19 = new Object[1];
                objectArray19[0] = l12;
                Object[] objectArray20 = new Object[1];
                objectArray20[0] = l12;
                n22 = (int)(qv_2.b.a(objectArray18).a(new Object[0]) * 255.0f) << 16 | (int)(qv_2.b.a(objectArray19).b(new Object[0]) * 255.0f) << 8 | (int)(qv_2.b.a(objectArray20).c(new Object[0]) * 255.0f) | (int)(qv_2.c * 255.0f) << 24;
                Object[] objectArray21 = new Object[5];
                objectArray21[4] = this.i;
                objectArray21[3] = n22;
                objectArray21[2] = q92.c + 1.0;
                objectArray21[1] = q92.b + 1.0;
                objectArray21[0] = q92;
                this.s(objectArray21);
                bl = true;
            }
        }
        if (bl) {
            iterator = RenderSystem.getModelViewStack();
            ((Matrix4fStack)((Object)iterator)).pushMatrix();
            ((Matrix4f)((Object)iterator)).scale((float)this.m, (float)this.m, 1.0f);
            Object[] objectArray22 = new Object[1];
            objectArray22[0] = l10;
            this.i.a(objectArray22);
            ((Matrix4fStack)((Object)iterator)).popMatrix();
        }
        if (bl2) {
            Object[] objectArray23 = new Object[4];
            objectArray23[3] = renderTarget;
            objectArray23[2] = (int)((short)n10);
            objectArray23[1] = n11;
            objectArray23[0] = (int)((short)n12);
            this.r(objectArray23);
            bl2 = false;
        }
        if (!this.s.isEmpty()) {
            for (q9 q92 : this.s) {
                Object[] objectArray24 = new Object[5];
                objectArray24[4] = this.i;
                objectArray24[3] = q92.d;
                objectArray24[2] = q92.c;
                objectArray24[1] = q92.b;
                objectArray24[0] = q92;
                this.s(objectArray24);
            }
            iterator = RenderSystem.getModelViewStack();
            ((Matrix4fStack)((Object)iterator)).pushMatrix();
            ((Matrix4f)((Object)iterator)).scale((float)this.m, (float)this.m, 1.0f);
            Object[] objectArray25 = new Object[1];
            objectArray25[0] = l10;
            this.i.a(objectArray25);
            this.s.clear();
            ((Matrix4fStack)((Object)iterator)).popMatrix();
        }
        if (!this.r.isEmpty()) {
            block135: {
                boolean bl9;
                try {
                    bl9 = bl2;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                if (bl9) break block135;
                Object[] objectArray26 = new Object[1];
                objectArray26[0] = l;
                this.q(objectArray26);
                bl2 = true;
            }
            for (q9 q92 : this.r) {
                Object[] objectArray27 = new Object[5];
                objectArray27[4] = this.j;
                objectArray27[3] = q92.d;
                objectArray27[2] = q92.c;
                objectArray27[1] = q92.b;
                objectArray27[0] = q92;
                this.s(objectArray27);
            }
            this.r.clear();
        }
        if (bl2) {
            Object[] objectArray28 = new Object[4];
            objectArray28[3] = renderTarget;
            objectArray28[2] = (int)((short)n10);
            objectArray28[1] = n11;
            objectArray28[0] = (int)((short)n12);
            this.r(objectArray28);
        }
        if (bl4) {
            f = false;
        } else if (bl3) {
            f = false;
            Object[] objectArray29 = new Object[2];
            objectArray29[1] = l11;
            objectArray29[0] = n;
            this.t(objectArray29);
        }
        this.m = 1.7;
        this.n = 1.0;
        this.o = false;
        p8.a = false;
    }

    private void s(Object[] objectArray) {
        q9 q92 = (q9)objectArray[0];
        double d = (Double)objectArray[1];
        double d9 = (Double)objectArray[2];
        int n = (Integer)objectArray[3];
        qd_ qd_2 = (qd_)objectArray[4];
        Matrix4f matrix4f = new Matrix4f(this.k).scale((float)q92.g, (float)q92.g, 1.0f);
        Font.PreparedText preparedText = q7.l.font.prepareText(q92.a, (float)d, (float)d9, n, false, 0);
        preparedText.visit(new q8(this, matrix4f, qd_2));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void t(Object[] objectArray) {
        Object object;
        Object object2;
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        long l16;
        int n;
        block21: {
            block19: {
                Object object3;
                long l17;
                block20: {
                    block18: {
                        n = (Integer)objectArray[0];
                        l17 = (Long)objectArray[1];
                        long l18 = l17 = u ^ l17;
                        l16 = l18 ^ 0x2C5FCCA05458L;
                        l15 = l18 ^ 0x6161FD746459L;
                        l14 = l18 ^ 0xEF0CDED5C50L;
                        l13 = l18 ^ 0x4BCBC0A5E8C6L;
                        l12 = l18 ^ 0x7335EC82DAC9L;
                        l11 = l18 ^ 0x3E083BAE87BAL;
                        l10 = l18 ^ 0x964796465C7L;
                        l = l18 ^ 0x16EA2943968DL;
                        CallSite callSite = StringDecryptor.a("r", (long)8570254645867373031L, (long)l17);
                        try {
                            if (!nR.z) break block18;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        object3 = StringDecryptor.a("r", (Object)new Object[0], (long)8534032537130842520L, (long)l17);
                        break block20;
                    }
                    object3 = uq_.h ? uq_.a(new Object[0]) : (di_)nM.x.Q.a();
                }
                object2 = object3;
                try {
                    if (!nR.z) break block19;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                object = StringDecryptor.a("r", (Object)new Object[0], (long)8590250342245215388L, (long)l17);
                break block21;
            }
            object = uq_.h ? uq_.a(new Object[0]) : nM.x.R.a(new Object[0]).floatValue();
        }
        Object object4 = object;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = n;
        objectArray2[0] = l13;
        q7.v(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l12;
        GpuTextureView gpuTextureView = g.a(objectArray3);
        RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Vanilla Bloom Input Clear", gpuTextureView, Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
        GpuBufferSlice gpuBufferSlice = qE.d.writeUniform(new vZ(q7.l.getWindow().getWidth(), q7.l.getWindow().getHeight()));
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = qD.a;
        objectArray4[3] = qg_.J;
        objectArray4[2] = null;
        objectArray4[1] = l11;
        objectArray4[0] = gpuTextureView;
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        objectArray5[2] = l10;
        objectArray5[1] = e.getColorTextureView();
        objectArray5[0] = "u_Texture";
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = gpuBufferSlice;
        objectArray6[0] = "SizeUBO";
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l15;
        qi_.c(objectArray4).f(objectArray5).e(objectArray6).a(objectArray7);
        if (object2 != di_.Off) {
            gpuBufferSlice = qE.d.writeUniform(new vZ(q7.l.getWindow().getWidth(), q7.l.getWindow().getHeight()));
            Object[] objectArray8 = new Object[4];
            objectArray8[3] = l;
            objectArray8[2] = qD.a;
            objectArray8[1] = qg_.J;
            objectArray8[0] = q7.l.gameRenderer.mainRenderTarget();
            Object[] objectArray9 = new Object[4];
            objectArray9[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
            objectArray9[2] = l10;
            objectArray9[1] = e.getColorTextureView();
            objectArray9[0] = "u_Texture";
            Object[] objectArray10 = new Object[2];
            objectArray10[1] = gpuBufferSlice;
            objectArray10[0] = "SizeUBO";
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l15;
            qi_.d(objectArray8).f(objectArray9).e(objectArray10).a(objectArray11);
        }
        Object[] objectArray12 = new Object[4];
        objectArray12[3] = l16;
        objectArray12[2] = false;
        objectArray12[1] = Float.valueOf(1.0f);
        objectArray12[0] = n;
        g.a(objectArray12);
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l14;
        g.d(objectArray13);
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l12;
        GpuTextureView gpuTextureView2 = g.a(objectArray14);
        gpuBufferSlice = qE.d.writeUniform(new vZ(q7.l.getWindow().getWidth(), q7.l.getWindow().getHeight()));
        GpuBufferSlice gpuBufferSlice2 = qC.k.writeUniform(new vX((float)object4));
        if (object2 == di_.Keep) {
            Object[] objectArray15 = new Object[4];
            objectArray15[3] = l;
            objectArray15[2] = qD.a;
            objectArray15[1] = qg_.L;
            objectArray15[0] = q7.l.gameRenderer.mainRenderTarget();
            Object[] objectArray16 = new Object[4];
            objectArray16[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
            objectArray16[2] = l10;
            objectArray16[1] = gpuTextureView2;
            objectArray16[0] = "u_Texture";
            Object[] objectArray17 = new Object[4];
            objectArray17[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
            objectArray17[2] = l10;
            objectArray17[1] = e.getColorTextureView();
            objectArray17[0] = "u_Mask";
            Object[] objectArray18 = new Object[2];
            objectArray18[1] = gpuBufferSlice;
            objectArray18[0] = "SizeUBO";
            Object[] objectArray19 = new Object[2];
            objectArray19[1] = gpuBufferSlice2;
            objectArray19[0] = "BloomUBO";
            Object[] objectArray20 = new Object[1];
            objectArray20[0] = l15;
            qi_.d(objectArray15).f(objectArray16).f(objectArray17).e(objectArray18).e(objectArray19).a(objectArray20);
            return;
        }
        Object[] objectArray21 = new Object[4];
        objectArray21[3] = l;
        objectArray21[2] = qD.a;
        objectArray21[1] = qg_.K;
        objectArray21[0] = q7.l.gameRenderer.mainRenderTarget();
        Object[] objectArray22 = new Object[4];
        objectArray22[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        objectArray22[2] = l10;
        objectArray22[1] = gpuTextureView2;
        objectArray22[0] = "u_Texture";
        Object[] objectArray23 = new Object[2];
        objectArray23[1] = gpuBufferSlice;
        objectArray23[0] = "SizeUBO";
        Object[] objectArray24 = new Object[2];
        objectArray24[1] = gpuBufferSlice2;
        objectArray24[0] = "BloomUBO";
        Object[] objectArray25 = new Object[1];
        objectArray25[0] = l15;
        qi_.d(objectArray21).f(objectArray22).e(objectArray23).e(objectArray24).a(objectArray25);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void u(Object[] objectArray) {
        block23: {
            int n;
            int n10;
            block25: {
                RenderTarget renderTarget;
                block24: {
                    int n11 = (Integer)objectArray[0];
                    long l = (Long)objectArray[1];
                    long l10 = ((long)n11 << 56 | l << 8 >>> 8) ^ u;
                    n10 = q7.l.getWindow().getWidth();
                    n = q7.l.getWindow().getHeight();
                    CallSite callSite = StringDecryptor.a("r", (long)8947468809057594147L, (long)l10);
                    renderTarget = e;
                    if (callSite != null) {
                        block22: {
                            try {
                                if (renderTarget == null) break block22;
                            }
                            catch (RuntimeException runtimeException) {
                                throw runtimeException;
                            }
                            catch (RuntimeException runtimeException) {
                                throw runtimeException;
                            }
                            RenderTarget renderTarget2 = e;
                            if (renderTarget2.width != n10) break block22;
                            RenderTarget renderTarget3 = e;
                            if (renderTarget3.height == n) break block23;
                        }
                        renderTarget = e;
                    }
                    if (callSite == null) break block24;
                    if (renderTarget == null) break block25;
                    renderTarget = e;
                }
                renderTarget.destroyBuffers();
            }
            e = new TextureTarget("Boze Vanilla Bloom Capture", n10, n, true, GpuFormat.RGBA8_UNORM);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void v(Object[] objectArray) {
        long l;
        int n;
        block14: {
            qC qC2;
            long l10 = (Long)objectArray[0];
            n = (Integer)objectArray[1];
            long l11 = l10 = u ^ l10;
            l = l11 ^ 0xECD9A28079L;
            long l12 = l11 ^ 0x5485E9158FFEL;
            CallSite callSite = StringDecryptor.a("r", (long)-2488607265596290434L, (long)l10);
            if (n == h) return;
            h = n;
            if (n <= 0) return;
            try {
                qC2 = g;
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
            g = new qC(n, 1.0f, l12, false);
            return;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = n;
        g.j(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void w(Object[] objectArray) {
        block18: {
            qC qC2;
            long l;
            int n;
            int n10;
            block17: {
                CallSite callSite;
                block16: {
                    RenderTarget renderTarget;
                    block15: {
                        n10 = (Integer)objectArray[0];
                        long l10 = (Long)objectArray[1];
                        n = (Integer)objectArray[2];
                        l = (l10 = u ^ l10) ^ 0x1BA6D57CD073L;
                        callSite = StringDecryptor.a("r", (long)-6355232841671364411L, (long)l10);
                        renderTarget = c;
                        if (callSite != null) {
                            block14: {
                                try {
                                    if (renderTarget == null) break block14;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw runtimeException;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw runtimeException;
                                }
                                c.resize(n10, n);
                            }
                            renderTarget = e;
                        }
                        if (callSite == null) break block15;
                        if (renderTarget == null) break block16;
                        renderTarget = e;
                    }
                    renderTarget.resize(n10, n);
                }
                qC2 = g;
                if (callSite == null) break block17;
                if (qC2 == null) break block18;
                qC2 = g;
            }
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l;
            objectArray2[1] = n;
            objectArray2[0] = n10;
            qC2.i(objectArray2);
        }
    }

    static {
        u = 90272521798495L;
        x = new HashMap(13);
        a = new q7();
        d = false;
        e = null;
        f = false;
        g = null;
        h = 0;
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

