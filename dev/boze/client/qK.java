/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dn_;
import dev.boze.client.dy_;
import dev.boze.client.qC;
import dev.boze.client.qE;
import dev.boze.client.qO;
import dev.boze.client.qU;
import dev.boze.client.qg_;
import dev.boze.client.qi_;
import dev.boze.client.qj_;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.joml.Vector4f;

public class qK
extends qE {
    private final qC f;
    private final RenderPipeline g;
    private final RenderPipeline h;
    private static final long j = 74165660427657L;
    private static final Map q = new HashMap(13);

    public qK(RenderPipeline renderPipeline, RenderPipeline renderPipeline2, long l) {
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x3C3CA170D2DCL;
        long l12 = l10 ^ 0x34FFC33AB647L;
        this.f = new qC((int)StringDecryptor.a("r", (Object)new Object[0], (long)-1828749626359147579L, (long)l), (float)StringDecryptor.a("r", (Object)new Object[0], (long)-1994656092339457087L, (long)l), l12, false);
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
                qK qK2;
                block13: {
                    block11: {
                        long l10 = (Long)objectArray[0];
                        l = (l10 = j ^ l10) ^ 0x71D1B49005DBL;
                        callSite = StringDecryptor.a("r", (long)3535165416789181328L, (long)l10);
                        qK2 = this;
                        if (callSite != false) break block13;
                        try {
                            if (qK2.f.a(new Object[0]) <= 0) break block11;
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
                    qK2 = this;
                }
                renderPipeline = qK2.g;
            }
            RenderPipeline renderPipeline2 = renderPipeline;
            qK qK3 = this;
            if (callSite == false) {
                try {
                    if (qK3.b == renderPipeline2) break block12;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                qK3 = this;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = renderPipeline2;
            objectArray2[0] = l;
            qK3.a(objectArray2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void h(Object[] objectArray) {
        qj_ qj_2;
        long l;
        block6: {
            long l10 = (Long)objectArray[0];
            qj_ qj_3 = (qj_)objectArray[1];
            long l11 = l10 = j ^ l10;
            l = l11 ^ 0x4AD46A26B3F2L;
            long l12 = l11 ^ 0x31319D892CFAL;
            CallSite callSite = StringDecryptor.a("r", (long)4319627685483186541L, (long)l10);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            if (!this.a(objectArray2)) return;
            try {
                qj_2 = qj_3;
                if (callSite != false) break block6;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (qj_2 == null) {
                return;
            }
            qj_2 = qj_3;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = this.a;
        objectArray3[0] = l;
        qj_2.x(objectArray3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void i(Object[] objectArray) {
        block5: {
            long l = (Long)objectArray[0];
            long l10 = (l = j ^ l) ^ 0x46D40BDE9E37L;
            CallSite callSite = StringDecryptor.a("r", (long)-8415994113606699144L, (long)l);
            if (callSite == false) return;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            if (this.a(objectArray2)) break block5;
            return;
        }
        RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Nametags Mask Clear", this.a.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void j(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x1F1B0B07CB58L;
        long l12 = l10 ^ 0x4476048DFFAEL;
        long l13 = l10 ^ 0x483FABBCAD68L;
        long l14 = l10 ^ 0x1FFBAD648025L;
        long l15 = l10 ^ 0x3E7AA200FC20L;
        long l16 = l10 ^ 0x40712B2545C9L;
        CallSite callSite = StringDecryptor.a("r", (long)-1647445142280350353L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l15;
        if (!this.a(objectArray2)) {
            return;
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = l11;
        objectArray3[2] = false;
        objectArray3[1] = Float.valueOf((float)StringDecryptor.a("r", (Object)new Object[0], (long)-1625302257522393375L, (long)l));
        objectArray3[0] = (int)StringDecryptor.a("r", (Object)new Object[0], (long)-1459532380383928603L, (long)l);
        this.f.a(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l12;
        this.g(objectArray4);
        if (this.f.a(new Object[0]) > 0) {
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l16;
            Object[] objectArray6 = new Object[5];
            objectArray6[4] = true;
            objectArray6[3] = qK.l.gameRenderer.mainRenderTarget().getDepthTextureView();
            objectArray6[2] = l14;
            objectArray6[1] = this.f.a(objectArray5);
            objectArray6[0] = null;
            this.d(objectArray6);
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = this.a.getColorTextureView();
            objectArray7[0] = dy_.INVERSE;
            this.f.b(objectArray7);
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l13;
            this.f.c(objectArray8);
            return;
        }
        Object[] objectArray9 = new Object[5];
        objectArray9[4] = false;
        objectArray9[3] = qK.l.gameRenderer.mainRenderTarget().getDepthTextureView();
        objectArray9[2] = l14;
        objectArray9[1] = qK.l.gameRenderer.mainRenderTarget().getColorTextureView();
        objectArray9[0] = null;
        this.d(objectArray9);
    }

    @Override
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        return (boolean)StringDecryptor.a("r", (Object)new Object[0], (long)1541265662840299551L, (long)l);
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
        Object v62 = null;
        qi_ qi_2;
        long l;
        long l10;
        long l11;
        qi_ qi_3;
        block22: {
            Object object;
            reference v62;
            Object object2;
            CallSite callSite;
            qt_ qt_2;
            long l12;
            block24: {
                block23: {
                    qi_3 = (qi_)objectArray[0];
                    l12 = (Long)objectArray[1];
                    long l13 = l12;
                    long l14 = l13 ^ 0x664573EEA66L;
                    long l15 = l13 ^ 0x483B945F10DDL;
                    l11 = l13 ^ 0x368763E44F27L;
                    l10 = l13 ^ 0x5C56B7C340F0L;
                    l = l13 ^ 0x6BCDBE7E41B6L;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l14;
                    qt_2 = ((qv_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)5773358634596681700L, (long)l12))).b.a(objectArray2);
                    callSite = StringDecryptor.a("r", (long)5931883589142736414L, (long)l12);
                    object2 = StringDecryptor.a("r", (Object)new Object[0], (long)6004393125780121430L, (long)l12);
                    if (callSite != false) {
                        block20: {
                            try {
                                if (object2 <= ((dn_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)6007223171031318534L, (long)l12))).minRadius) break block20;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l15;
                            object2 = StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("r", (Object)new Object[0], (long)6007223171031318534L, (long)l12), (Object)objectArray3, (long)6048588486636403346L, (long)l12);
                            break block23;
                        }
                        object2 = false;
                    }
                }
                v62 = StringDecryptor.a("r", (Object)new Object[0], (long)6004393125780121430L, (long)l12) + true;
                object = StringDecryptor.a("r", (Object)new Object[0], (long)5867780614749979892L, (long)l12);
                if (callSite != false) {
                    block21: {
                        try {
                            if (!(object > 0.0f)) break block21;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        object = StringDecryptor.a("r", (Object)new Object[0], (long)5867780614749979892L, (long)l12);
                        break block24;
                    }
                    object = 10000.0f;
                }
            }
            Object[] objectArray4 = new Object[8];
            objectArray4[7] = Float.valueOf(((qv_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)5773358634596681700L, (long)l12))).c);
            objectArray4[6] = Float.valueOf(qt_2.c(new Object[0]));
            objectArray4[5] = Float.valueOf(qt_2.b(new Object[0]));
            objectArray4[4] = Float.valueOf(qt_2.a(new Object[0]));
            objectArray4[3] = Float.valueOf((float)object);
            objectArray4[2] = (int)v62;
            objectArray4[1] = Float.valueOf(1.0f);
            objectArray4[0] = (int)object2;
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = qO.a(objectArray4);
            objectArray5[0] = "GuiUBO";
            qi_2 = qi_3.e(objectArray5);
            if (callSite == false) return;
            try {
                if (this.b == qg_.y) break block22;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (this.b != qg_.A) return;
        }
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l11;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l10;
        Object[] objectArray8 = new Object[4];
        objectArray8[3] = qU.a(objectArray7);
        objectArray8[2] = l;
        objectArray8[1] = qU.a(objectArray6);
        objectArray8[0] = "u_Gradient";
        qi_2 = qi_3.f(objectArray8);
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

