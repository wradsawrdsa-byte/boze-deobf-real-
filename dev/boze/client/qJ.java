/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.dn_;
import dev.boze.client.dy_;
import dev.boze.client.nM;
import dev.boze.client.qC;
import dev.boze.client.qE;
import dev.boze.client.qO;
import dev.boze.client.qU;
import dev.boze.client.qb_;
import dev.boze.client.qg_;
import dev.boze.client.qi_;
import dev.boze.client.qt_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.joml.Vector4f;

public class qJ
extends qE {
    private final qC f;
    private final RenderPipeline g;
    private final RenderPipeline h;
    private static final long j = 22662639924593L;
    private static final Map q = new HashMap(13);

    public qJ(RenderPipeline renderPipeline, RenderPipeline renderPipeline2, long l) {
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x57F30BD70BE6L;
        long l12 = l10 ^ 0x5F30699D6F7DL;
        this.f = new qC(nM.x.ah.a(new Object[0]), nM.x.ai.a(new Object[0]).floatValue(), l12, false);
        this.g = renderPipeline;
        this.h = renderPipeline2;
        Object[] objectArray = new Object[2];
        objectArray[1] = renderPipeline;
        objectArray[0] = l11;
        this.a(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] objectArray) {
        block12: {
            RenderPipeline renderPipeline;
            CallSite callSite;
            long l;
            block14: {
                qJ qJ2;
                block13: {
                    block11: {
                        long l10 = (Long)objectArray[0];
                        int n = (Integer)objectArray[1];
                        long l11 = (l10 << 8 | (long)n << 56 >>> 56) ^ j;
                        l = l11 ^ 0x1407485AFA7FL;
                        callSite = StringDecryptor.a("r", (long)-3554734417379460044L, (long)l11);
                        qJ2 = this;
                        if (callSite != false) break block13;
                        try {
                            if (qJ2.f.a(new Object[0]) <= 0) break block11;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        renderPipeline = this.h;
                        break block14;
                    }
                    qJ2 = this;
                }
                renderPipeline = qJ2.g;
            }
            RenderPipeline renderPipeline2 = renderPipeline;
            qJ qJ3 = this;
            if (callSite == false) {
                try {
                    if (qJ3.b == renderPipeline2) break block12;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                qJ3 = this;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = renderPipeline2;
            objectArray2[0] = l;
            qJ3.a(objectArray2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void h(Object[] objectArray) {
        long l;
        block16: {
            long l10;
            block18: {
                block17: {
                    long l11 = (Long)objectArray[0];
                    long l12 = l11 = j ^ l11;
                    long l13 = l12 ^ 0x6D8A27F9EDFCL;
                    l10 = l12 ^ 0x3AAE87428BCCL;
                    l = l12 ^ 0x6D6A819AA681L;
                    long l14 = l12 ^ 0x4D953FB3656L;
                    long l15 = l14 >>> 8;
                    int n = (int)(l14 << 56 >>> 56);
                    long l16 = l12 ^ 0x32E007DB636DL;
                    long l17 = l12 ^ 0x4CEB8EFEDA84L;
                    CallSite callSite = StringDecryptor.a("r", (long)-3635500406792192237L, (long)l11);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l17;
                    if (!this.a(objectArray2)) {
                        return;
                    }
                    di_ di_2 = (di_)nM.x.aj.a();
                    Object[] objectArray3 = new Object[4];
                    objectArray3[3] = l13;
                    objectArray3[2] = di_2 != di_.Off;
                    objectArray3[1] = Float.valueOf(nM.x.ai.a(new Object[0]).floatValue());
                    objectArray3[0] = (int)nM.x.ah.a(new Object[0]);
                    this.f.a(objectArray3);
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = (int)((byte)n);
                    objectArray4[0] = l15;
                    this.g(objectArray4);
                    try {
                        if (this.f.a(new Object[0]) <= 0) break block16;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze HUD Outline Clear Pass", this.a.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
                    qJ qJ2 = this;
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l16;
                    Object[] objectArray6 = new Object[5];
                    objectArray6[4] = true;
                    objectArray6[3] = qJ.l.gameRenderer.mainRenderTarget().getDepthTextureView();
                    objectArray6[2] = l;
                    objectArray6[1] = this.f.a(objectArray5);
                    objectArray6[0] = () -> {
                        long l = j ^ 0x356D2EC3D5B1L;
                        long l10 = l ^ 0xD3F256E6ED4L;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = this.a;
                        objectArray[0] = l10;
                        qb_.a.x(objectArray);
                    };
                    qJ2.d(objectArray6);
                    if (di_2 != di_.Add) break block17;
                    Object[] objectArray7 = new Object[2];
                    objectArray7[1] = null;
                    objectArray7[0] = dy_.OFF;
                    this.f.b(objectArray7);
                    break block18;
                }
                Object[] objectArray8 = new Object[2];
                objectArray8[1] = this.a.getColorTextureView();
                objectArray8[0] = dy_.INVERSE;
                this.f.b(objectArray8);
            }
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = l10;
            this.f.c(objectArray9);
            return;
        }
        RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze HUD Outline Clear Pass", this.a.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
        Object[] objectArray10 = new Object[5];
        objectArray10[4] = false;
        objectArray10[3] = qJ.l.gameRenderer.mainRenderTarget().getDepthTextureView();
        objectArray10[2] = l;
        objectArray10[1] = qJ.l.gameRenderer.mainRenderTarget().getColorTextureView();
        objectArray10[0] = () -> {
            long l = j ^ 0x530F6843B7EAL;
            long l10 = l ^ 0x6B5D63EE0C8FL;
            Object[] objectArray = new Object[2];
            objectArray[1] = this.a;
            objectArray[0] = l10;
            qb_.a.x(objectArray);
        };
        this.d(objectArray10);
    }

    @Override
    public boolean a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return nM.x.ac.a();
    }

    @Override
    public void e(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n10 = (Integer)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = l;
        long l11 = l10 ^ 0x28BCF6AD485AL;
        long l12 = l10 ^ 0L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l12;
        objectArray2[1] = n10;
        objectArray2[0] = n;
        super.e(objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l11;
        objectArray3[1] = n10;
        objectArray3[0] = n;
        this.f.i(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        Object var15_10 = null;
        reference var15_10;
        long l;
        block25: {
            float f;
            int n;
            Object object;
            qt_ qt_2;
            long l10;
            long l11;
            long l12;
            qi_ qi_2;
            block27: {
                block26: {
                    qi_2 = (qi_)objectArray[0];
                    l = (Long)objectArray[1];
                    long l13 = l;
                    long l14 = l13 ^ 0x664573EEA66L;
                    long l15 = l13 ^ 0x483B945F10DDL;
                    l12 = l13 ^ 0x368763E44F27L;
                    l11 = l13 ^ 0x5C56B7C340F0L;
                    l10 = l13 ^ 0x6BCDBE7E41B6L;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l14;
                    qt_2 = nM.x.ad.a((Object[])new Object[0]).b.a(objectArray2);
                    var15_10 = StringDecryptor.a("r", (long)5789721298005353158L, (long)l);
                    object = nM.x.ae.a(new Object[0]);
                    if (var15_10 == false) {
                        block22: {
                            try {
                                if (object <= ((dn_)nM.x.af.a()).minRadius) break block22;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l15;
                            object = StringDecryptor.a("\u00fd", (Object)((Object)((dn_)nM.x.af.a())), (Object)objectArray3, (long)6048588486636403346L, (long)l);
                            break block26;
                        }
                        object = 0;
                    }
                }
                n = nM.x.ae.a(new Object[0]) + 1;
                f = nM.x.ag.a(new Object[0]).floatValue();
                if (var15_10 == false) {
                    block23: {
                        try {
                            if (!(f > 0.0f)) break block23;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        f = nM.x.ag.a(new Object[0]).floatValue();
                        break block27;
                    }
                    f = 10000.0f;
                }
            }
            Object[] objectArray4 = new Object[8];
            objectArray4[7] = Float.valueOf(nM.x.ad.a((Object[])new Object[0]).c);
            objectArray4[6] = Float.valueOf(qt_2.c(new Object[0]));
            objectArray4[5] = Float.valueOf(qt_2.b(new Object[0]));
            objectArray4[4] = Float.valueOf(qt_2.a(new Object[0]));
            objectArray4[3] = Float.valueOf(f);
            objectArray4[2] = n;
            objectArray4[1] = Float.valueOf(1.0f);
            objectArray4[0] = object;
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = qO.a(objectArray4);
            objectArray5[0] = "GuiUBO";
            qi_ qi_3 = qi_2.e(objectArray5);
            if (var15_10 == false) {
                block24: {
                    try {
                        if (this.b == qg_.y) break block24;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (this.b != qg_.A) break block25;
                }
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l12;
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l11;
                Object[] objectArray8 = new Object[4];
                objectArray8[3] = qU.a(objectArray7);
                objectArray8[2] = l10;
                objectArray8[1] = qU.a(objectArray6);
                objectArray8[0] = "u_Gradient";
                qi_3 = qi_2.f(objectArray8);
            }
        }
        if (StringDecryptor.a("r", (long)6012818161829126597L, (long)l) != false) return;
        StringDecryptor.a("r", (int)(++var15_10), (long)6017732049342491418L, (long)l);
    }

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

