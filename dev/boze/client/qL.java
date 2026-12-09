/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dn_;
import dev.boze.client.dy_;
import dev.boze.client.lb_;
import dev.boze.client.qC;
import dev.boze.client.qE;
import dev.boze.client.qO;
import dev.boze.client.qU;
import dev.boze.client.qg_;
import dev.boze.client.qi_;
import dev.boze.client.qt_;
import dev.boze.client.uq_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.joml.Vector4f;

public class qL
extends qE {
    private final qC f;
    private final RenderPipeline g;
    private final RenderPipeline h;
    private static final long j = 83534077766937L;
    private static final Map q = new HashMap(13);

    public qL(RenderPipeline renderPipeline, long l, RenderPipeline renderPipeline2) {
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x2600F8FE0404L;
        long l12 = l10 ^ 0x2EC39AB4609FL;
        this.f = new qC(0, 1.0f, l12, false);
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
                qL qL2;
                block13: {
                    block11: {
                        long l10 = (Long)objectArray[0];
                        l = (l10 = j ^ l10) ^ 0x3B733D126285L;
                        callSite = StringDecryptor.a("r", (long)6219792786509882574L, (long)l10);
                        qL2 = this;
                        if (callSite != false) break block13;
                        try {
                            if (qL2.f.a(new Object[0]) <= 0) break block11;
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
                    qL2 = this;
                }
                renderPipeline = qL2.g;
            }
            RenderPipeline renderPipeline2 = renderPipeline;
            qL qL3 = this;
            if (callSite == false) {
                try {
                    if (qL3.b == renderPipeline2) break block12;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                qL3 = this;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = renderPipeline2;
            objectArray2[0] = l;
            qL3.a(objectArray2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x791E99949D4BL;
        long l12 = l10 ^ 0x2E3A392FFB7BL;
        long l13 = l10 ^ 0x587F3093AA33L;
        long l14 = l10 ^ 0x605C5D4CC673L;
        long l15 = l10 ^ 0x79FE3FF7D636L;
        long l16 = l10 ^ 0x2674B9B613DAL;
        CallSite callSite = StringDecryptor.a("r", (long)-4811235073951952988L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l13;
        if (!this.a(objectArray2)) {
            return;
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = l11;
        objectArray3[2] = false;
        objectArray3[1] = Float.valueOf(lb_.x.ab.a(new Object[0]).floatValue());
        objectArray3[0] = (int)lb_.x.aa.a(new Object[0]);
        this.f.a(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l14;
        this.g(objectArray4);
        if (this.f.a(new Object[0]) > 0) {
            RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Notification Outline Clear Pass", this.a.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l16;
            Object[] objectArray6 = new Object[5];
            objectArray6[4] = true;
            objectArray6[3] = qL.l.gameRenderer.mainRenderTarget().getDepthTextureView();
            objectArray6[2] = l15;
            objectArray6[1] = this.f.a(objectArray5);
            objectArray6[0] = () -> {
                long l = j ^ 0x62DC7A8545A2L;
                long l10 = l ^ 0x5EBB4BAE6AFL;
                Object[] objectArray = new Object[2];
                objectArray[1] = this.a;
                objectArray[0] = l10;
                uq_.d.x(objectArray);
            };
            this.d(objectArray6);
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = this.a.getColorTextureView();
            objectArray7[0] = dy_.INVERSE;
            this.f.b(objectArray7);
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l12;
            this.f.c(objectArray8);
            return;
        }
        RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Notification Outline Clear Pass", this.a.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
        Object[] objectArray9 = new Object[5];
        objectArray9[4] = false;
        objectArray9[3] = qL.l.gameRenderer.mainRenderTarget().getDepthTextureView();
        objectArray9[2] = l15;
        objectArray9[1] = qL.l.gameRenderer.mainRenderTarget().getColorTextureView();
        objectArray9[0] = () -> {
            long l = j ^ 0x6F2D28B895D0L;
            long l10 = l ^ 0x81AE68736DDL;
            Object[] objectArray = new Object[2];
            objectArray[1] = this.a;
            objectArray[0] = l10;
            uq_.d.x(objectArray);
        };
        this.d(objectArray9);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x9FDFC3FA53BL;
        CallSite callSite = StringDecryptor.a("r", (long)1514096941765437775L, (long)l);
        boolean bl = lb_.x.V.a();
        if (callSite != false) {
            try {
                if (!bl) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            bl = uq_.b(objectArray2);
        }
        if (callSite == false) return bl;
        if (!bl) return false;
        return true;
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
        qi_ qi_2;
        long l;
        long l10;
        long l11;
        qi_ qi_3;
        block22: {
            float f;
            int n;
            Object object;
            CallSite callSite;
            qt_ qt_2;
            block24: {
                block23: {
                    qi_3 = (qi_)objectArray[0];
                    long l12 = (Long)objectArray[1];
                    long l13 = l12;
                    long l14 = l13 ^ 0x664573EEA66L;
                    long l15 = l13 ^ 0x483B945F10DDL;
                    l11 = l13 ^ 0x368763E44F27L;
                    l10 = l13 ^ 0x5C56B7C340F0L;
                    l = l13 ^ 0x6BCDBE7E41B6L;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l14;
                    qt_2 = lb_.x.W.a((Object[])new Object[0]).b.a(objectArray2);
                    callSite = StringDecryptor.a("r", (long)5789721298005353158L, (long)l12);
                    object = lb_.x.X.a(new Object[0]);
                    if (callSite == false) {
                        block20: {
                            try {
                                if (object <= ((dn_)lb_.x.Y.a()).minRadius) break block20;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l15;
                            object = StringDecryptor.a("\u00fd", (Object)((Object)((dn_)lb_.x.Y.a())), (Object)objectArray3, (long)6048588486636403346L, (long)l12);
                            break block23;
                        }
                        object = 0;
                    }
                }
                n = lb_.x.X.a(new Object[0]) + 1;
                f = lb_.x.Z.a(new Object[0]).floatValue();
                if (callSite == false) {
                    block21: {
                        try {
                            if (!(f > 0.0f)) break block21;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        f = lb_.x.Z.a(new Object[0]).floatValue();
                        break block24;
                    }
                    f = 10000.0f;
                }
            }
            Object[] objectArray4 = new Object[8];
            objectArray4[7] = Float.valueOf(lb_.x.W.a((Object[])new Object[0]).c);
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
            qi_2 = qi_3.e(objectArray5);
            if (callSite != false) return;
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

