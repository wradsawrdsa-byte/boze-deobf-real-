/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.qC;
import dev.boze.client.qD;
import dev.boze.client.qE;
import dev.boze.client.qg_;
import dev.boze.client.qi_;
import dev.boze.client.qk_;
import dev.boze.client.qt_;
import dev.boze.client.vZ;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.joml.Vector4f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class qP
implements MinecraftAccess {
    private RenderTarget a;
    public final qk_ b;
    private final qC c;
    private int d;
    private boolean e;
    private static final long f = 82370556628642L;
    private static final Map i = new HashMap(13);

    public qP() {
        long l;
        long l10 = l = f ^ 0x4D80A7A05753L;
        long l11 = l10 ^ 0x77072A0BA85CL;
        long l12 = l10 ^ 0x102BCF738FAAL;
        this.b = new qk_(false, l11, true);
        this.d = 0;
        this.e = false;
        this.c = new qC(0, 1.0f, l12, false);
    }

    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l10 = (l = f ^ l) ^ 0x673423C9BC1FL;
        this.d = n;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = n;
        this.c.j(objectArray2);
        this.c.k(new Object[]{Float.valueOf(1.0f)});
        this.c.l(new Object[]{false});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    public void b(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        this.e = bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        block13: {
            long l = (Long)objectArray[0];
            long l10 = (l = f ^ l) ^ 0xE72DFE54EF5L;
            CallSite callSite = StringDecryptor.a("r", (long)-7902647434734427957L, (long)l);
            qP qP2 = this;
            if (callSite == false) {
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l10;
                    if (!qP2.a(objectArray2)) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                qP2 = this;
            }
            if (callSite == false) {
                try {
                    if (qP2.a != null) break block13;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                qP2 = this;
            }
            qP2.a = new TextureTarget("Boze Line Bloom", qP.l.getWindow().getWidth(), qP.l.getWindow().getHeight(), true, GpuFormat.RGBA8_UNORM);
        }
        RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Line Bloom Clear Pass", this.a.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void d(Object[] objectArray) {
        qP qP2;
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        block12: {
            long l15;
            PoseStack poseStack;
            block13: {
                CallSite callSite;
                block10: {
                    block11: {
                        long l16 = (Long)objectArray[0];
                        poseStack = (PoseStack)objectArray[1];
                        long l17 = l16 = f ^ l16;
                        l15 = l17 ^ 0x25B13C81CA0EL;
                        l14 = l17 ^ 0x15A7867482B4L;
                        long l18 = l17 ^ 0x8C234604E64L;
                        l13 = l17 ^ 0x7A36B6EDBABDL;
                        l12 = l17 ^ 0x7F397823C24L;
                        l11 = l17 ^ 0x4ACE40AE6157L;
                        l10 = l17 ^ 0x7DA20264832AL;
                        l = l17 ^ 0x622C52437060L;
                        callSite = StringDecryptor.a("r", (long)-7870833406621933478L, (long)l16);
                        qP2 = this;
                        if (callSite != false) break block10;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l18;
                        if (qP2.a(objectArray2)) break block11;
                        return;
                    }
                    qP2 = this;
                }
                if (callSite != false) break block12;
                if (qP2.a != null) break block13;
                return;
            }
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l15;
            objectArray3[1] = this.a;
            objectArray3[0] = poseStack;
            this.b.d(objectArray3);
            qP2 = this;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l12;
        GpuTextureView gpuTextureView = qP2.c.a(objectArray4);
        Object[] objectArray5 = new Object[5];
        objectArray5[4] = qD.a;
        objectArray5[3] = qg_.E;
        objectArray5[2] = null;
        objectArray5[1] = l11;
        objectArray5[0] = gpuTextureView;
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = qE.d.writeUniform(new vZ(qP.l.getWindow().getWidth(), qP.l.getWindow().getHeight()));
        objectArray6[0] = "SizeUBO";
        Object[] objectArray7 = new Object[4];
        objectArray7[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        objectArray7[2] = l10;
        objectArray7[1] = this.a.getColorTextureView();
        objectArray7[0] = "u_Texture";
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l14;
        qi_.c(objectArray5).e(objectArray6).f(objectArray7).g(new Object[]{qt_.c}).a(objectArray8);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l13;
        this.c.d(objectArray9);
        Object[] objectArray10 = new Object[4];
        objectArray10[3] = l;
        objectArray10[2] = qD.a;
        objectArray10[1] = qg_.E;
        objectArray10[0] = qP.l.gameRenderer.mainRenderTarget();
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = qE.d.writeUniform(new vZ(qP.l.getWindow().getWidth(), qP.l.getWindow().getHeight()));
        objectArray11[0] = "SizeUBO";
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l12;
        Object[] objectArray13 = new Object[4];
        objectArray13[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        objectArray13[2] = l10;
        objectArray13[1] = this.c.a(objectArray12);
        objectArray13[0] = "u_Texture";
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l14;
        qi_.d(objectArray10).e(objectArray11).f(objectArray13).a(objectArray14);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n10 = (Integer)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = (l = f ^ l) ^ 0x7039852DA080L;
        CallSite callSite = StringDecryptor.a("r", (long)-2886167637941687362L, (long)l);
        qP qP2 = this;
        if (callSite != false) {
            block6: {
                try {
                    if (qP2.a == null) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.a.resize(n, n10);
            }
            qP2 = this;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l10;
        objectArray2[1] = n10;
        objectArray2[0] = n;
        qP2.c.i(objectArray2);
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

