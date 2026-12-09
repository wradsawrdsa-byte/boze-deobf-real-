/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dn_;
import dev.boze.client.dy_;
import dev.boze.client.mixininterfaces.IWorldRenderer;
import dev.boze.client.nF;
import dev.boze.client.nY;
import dev.boze.client.qA;
import dev.boze.client.qB;
import dev.boze.client.qC;
import dev.boze.client.qD;
import dev.boze.client.qE;
import dev.boze.client.qM;
import dev.boze.client.qN;
import dev.boze.client.qU;
import dev.boze.client.qg_;
import dev.boze.client.qh_;
import dev.boze.client.qi_;
import dev.boze.client.qk_;
import dev.boze.client.vZ;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.util.Util;
import org.joml.Vector4f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class qF
extends qE {
    public final qk_ f;
    private final qC g;
    private static final long h = 71722731516964L;
    private static final Map q = new HashMap(13);

    public qF(long l, RenderPipeline renderPipeline) {
        long l10 = l = h ^ l;
        long l11 = l10 ^ 0x7DCA13BE78E8L;
        long l12 = l10 ^ 0x1225948C3B85L;
        long l13 = l10 ^ 0x1AE6F6C65F1EL;
        this.f = new qk_(false, l11, true);
        this.g = new qC(nY.x.D.a(new Object[0]), nY.x.E.a(new Object[0]).floatValue(), l13, nY.x.F.a());
        Object[] objectArray = new Object[2];
        objectArray[1] = renderPipeline;
        objectArray[0] = l12;
        this.a(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0L;
        CallSite callSite = StringDecryptor.a("r", (long)2916172462854444084L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        boolean bl = super.b(objectArray2);
        if (callSite == false) return bl;
        try {
            if (!bl) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze World ESPs Clear Pass", this.a.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
        return true;
    }

    public void g(Object[] objectArray) {
        Object object;
        block5: {
            long l;
            block6: {
                l = (Long)objectArray[0];
                long l10 = (l = h ^ l) ^ 0x19C1E8A64EF9L;
                CallSite callSite = StringDecryptor.a("r", (long)6627678952377378742L, (long)l);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                object = this.a(objectArray2);
                if (callSite == false) break block5;
                if (object) break block6;
                return;
            }
            object = StringDecryptor.a("\u00fd", (Object)nF.x, (Object)new Object[0], (long)6447654725643038951L, (long)l);
        }
        if (object) {
            ((IWorldRenderer)((Object)qF.l.levelRenderer)).boze$setEntityFramebuffer(this.a);
            ((IWorldRenderer)((Object)qF.l.levelRenderer)).boze$restoreEntityFramebuffer();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void h(Object[] objectArray) {
        block12: {
            long l;
            block13: {
                long l10;
                block11: {
                    long l11 = (Long)objectArray[0];
                    long l12 = l11 = h ^ l11;
                    long l13 = l12 ^ 0x125B6C6D6173L;
                    long l14 = l12 ^ 0x2D35923E9DA3L;
                    l10 = l12 ^ 0x4676C34A3490L;
                    l = l12 ^ 0x457FCCD60743L;
                    long l15 = l12 ^ 0x12BBCA0E2A0EL;
                    long l16 = l12 ^ 0x4D314C4FEFE2L;
                    Object[] objectArray2 = new Object[4];
                    objectArray2[3] = l13;
                    objectArray2[2] = (boolean)nY.x.F.a();
                    objectArray2[1] = Float.valueOf(nY.x.E.a(new Object[0]).floatValue());
                    objectArray2[0] = (int)nY.x.D.a(new Object[0]);
                    this.g.a(objectArray2);
                    CallSite callSite = StringDecryptor.a("r", (long)4684698491132867484L, (long)l11);
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = null;
                    objectArray3[0] = dy_.OFF;
                    this.g.b(objectArray3);
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l14;
                    this.i(objectArray4);
                    CallSite callSite2 = callSite;
                    try {
                        if (this.g.a(new Object[0]) <= 0) break block11;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l16;
                    Object[] objectArray6 = new Object[5];
                    objectArray6[4] = true;
                    objectArray6[3] = null;
                    objectArray6[2] = l15;
                    objectArray6[1] = this.g.a(objectArray5);
                    objectArray6[0] = null;
                    this.d(objectArray6);
                    break block13;
                }
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = l10;
                objectArray7[0] = null;
                this.c(objectArray7);
            }
            try {
                if (this.g.a(new Object[0]) <= 0) break block12;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l;
            this.g.c(objectArray8);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void i(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l10;
        long l11;
        block16: {
            int n;
            CallSite callSite2;
            long l12;
            long l13;
            block14: {
                block15: {
                    block12: {
                        block13: {
                            l13 = (Long)objectArray[0];
                            long l14 = l13 = h ^ l13;
                            l12 = l14 ^ 0x586A0E683604L;
                            long l15 = l14 ^ 0x5F3468BBFF8CL;
                            l11 = l14 ^ 0x336BF068F8F5L;
                            l10 = l14 ^ 0x44E0245F0A21L;
                            l = l14 ^ 0x5B6E7478F96BL;
                            callSite2 = StringDecryptor.a("r", (long)-1692218232689534437L, (long)l13);
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l15;
                            n = this.a(objectArray2);
                            if (callSite2 != false) break block12;
                            if (n != 0) break block13;
                            return;
                        }
                        float f = nY.x.H.a(new Object[0]).floatValue() - 0.0f;
                        n = f == 0.0f ? (byte)0 : (f < 0.0f ? (byte)-1 : 1);
                    }
                    if (callSite2 != false) break block14;
                    if (n > 0) break block15;
                    return;
                }
                n = nY.x.G.b(new Object[0]).isEmpty() ? 1 : 0;
            }
            if (n != 0) {
                return;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l12;
            callSite = StringDecryptor.a("\u00fd", (Object)nY.x, (Object)objectArray3, (long)-1532852671048579162L, (long)l13);
            if (callSite2 != false) return;
            if (callSite != null) break block16;
            return;
        }
        qh_.a = true;
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = l10;
        objectArray4[2] = qD.a;
        objectArray4[1] = qg_.t;
        objectArray4[0] = qF.l.gameRenderer.mainRenderTarget();
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = qE.d.writeUniform(new vZ(qF.l.getWindow().getWidth(), qF.l.getWindow().getHeight()));
        objectArray5[0] = "SizeUBO";
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = qA.a(new Object[]{Float.valueOf(nY.x.H.a(new Object[0]).floatValue())});
        objectArray6[0] = "EspImageUBO";
        Object[] objectArray7 = new Object[4];
        objectArray7[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
        objectArray7[2] = l;
        objectArray7[1] = this.a.getColorTextureView();
        objectArray7[0] = "u_Texture";
        Object[] objectArray8 = new Object[4];
        objectArray8[3] = ((AbstractTexture)((Object)callSite)).getSampler();
        objectArray8[2] = l;
        objectArray8[1] = ((AbstractTexture)((Object)callSite)).getTextureView();
        objectArray8[0] = "u_Image";
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l11;
        qi_.d(objectArray4).e(objectArray5).e(objectArray6).f(objectArray7).f(objectArray8).a(objectArray9);
        qh_.a = false;
    }

    public void j(Object[] objectArray) {
        AbstractTexture abstractTexture;
        boolean bl;
        long l;
        long l10;
        long l11;
        float f;
        float f5;
        block5: {
            boolean bl2;
            block6: {
                long l12 = (Long)objectArray[0];
                bl2 = (Boolean)objectArray[1];
                f5 = ((Float)objectArray[2]).floatValue();
                f = ((Float)objectArray[3]).floatValue();
                long l13 = l12 = h ^ l12;
                long l14 = l13 ^ 0x50B9ACC0B7C9L;
                l11 = l13 ^ 0x3CE63413B0B0L;
                l10 = l13 ^ 0x4B6DE0244264L;
                l = l13 ^ 0x54E3B003B12EL;
                CallSite callSite = StringDecryptor.a("r", (long)-6863195602207731106L, (long)l12);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l14;
                bl = this.a(objectArray2);
                if (callSite != false) break block5;
                if (bl) break block6;
                return;
            }
            bl = bl2;
        }
        if (!bl) {
            return;
        }
        try {
            abstractTexture = qF.l.getTextureManager().getTexture(ItemFeatureRenderer.ENCHANTED_GLINT_ARMOR);
            abstractTexture.getTextureView();
        }
        catch (Exception exception) {
            return;
        }
        long l15 = (long)((double)Util.getMillis() * qF.l.options.glintSpeed().get() * (double)f * 8.0);
        float f10 = (float)(l15 % 110000L) / 110000.0f;
        float f11 = (float)(l15 % 30000L) / 30000.0f;
        qh_.a = true;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = l10;
        objectArray3[2] = qD.a;
        objectArray3[1] = qg_.w;
        objectArray3[0] = qF.l.gameRenderer.mainRenderTarget();
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = qE.d.writeUniform(new vZ(qF.l.getWindow().getWidth(), qF.l.getWindow().getHeight()));
        objectArray4[0] = "SizeUBO";
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = Float.valueOf(f5);
        objectArray5[1] = Float.valueOf(f11);
        objectArray5[0] = Float.valueOf(f10);
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = qN.a(objectArray5);
        objectArray6[0] = "GlintUBO";
        Object[] objectArray7 = new Object[4];
        objectArray7[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
        objectArray7[2] = l;
        objectArray7[1] = this.a.getColorTextureView();
        objectArray7[0] = "u_Mask";
        Object[] objectArray8 = new Object[4];
        objectArray8[3] = abstractTexture.getSampler();
        objectArray8[2] = l;
        objectArray8[1] = abstractTexture.getTextureView();
        objectArray8[0] = "u_GlintTexture";
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l11;
        qi_.d(objectArray3).e(objectArray4).e(objectArray6).f(objectArray7).f(objectArray8).a(objectArray9);
        qh_.a = false;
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
        this.g.i(objectArray3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean a(Object[] objectArray) {
        boolean bl;
        block5: {
            long l = (Long)objectArray[0];
            CallSite callSite = StringDecryptor.a("r", (long)1659672462832575895L, (long)l);
            bl = this.b.equals(qg_.s);
            if (callSite != false) return bl;
            if (!bl) break block5;
            return qM.o;
        }
        bl = qM.n;
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    // removed duplicate method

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

