/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.qD;
import dev.boze.client.qh_;
import dev.boze.client.qi_;
import dev.boze.client.qt_;
import dev.boze.client.vZ;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.renderer.DynamicUniformStorage;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class qE
implements MinecraftAccess {
    public RenderTarget a;
    public RenderPipeline b;
    private static final int c;
    public static final DynamicUniformStorage d;
    private static final long i;
    private static final Map n;

    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        RenderPipeline renderPipeline = (RenderPipeline)objectArray[1];
        this.a = new TextureTarget("Boze Framebuffer", l.getWindow().getWidth(), l.getWindow().getHeight(), true, GpuFormat.RGBA8_UNORM);
        this.b = renderPipeline;
    }

    public abstract boolean a(Object[] var1);

    public abstract void b(Object[] var1);

    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x744209583D7BL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return this.a(objectArray2);
    }

    public void c(Object[] objectArray) {
        Runnable runnable = (Runnable)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = i ^ l) ^ 0x2587E173E5DCL;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = false;
        objectArray2[3] = qE.l.gameRenderer.mainRenderTarget().getDepthTextureView();
        objectArray2[2] = l10;
        objectArray2[1] = qE.l.gameRenderer.mainRenderTarget().getColorTextureView();
        objectArray2[0] = runnable;
        this.d(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l10;
        long l11;
        long l12;
        boolean bl;
        GpuTextureView gpuTextureView;
        GpuTextureView gpuTextureView2;
        block15: {
            Runnable runnable;
            block14: {
                Runnable runnable2 = (Runnable)objectArray[0];
                gpuTextureView2 = (GpuTextureView)objectArray[1];
                long l13 = (Long)objectArray[2];
                gpuTextureView = (GpuTextureView)objectArray[3];
                bl = (Boolean)objectArray[4];
                long l14 = l13 = i ^ l13;
                l12 = l14 ^ 0x3C947F80803EL;
                l11 = l14 ^ 0x63FDB95A63DDL;
                l10 = l14 ^ 0x5491FB9081A0L;
                l = l14 ^ 0x3F5C45EEC016L;
                long l15 = l14 ^ 0x50CBE7538747L;
                callSite = StringDecryptor.a("r", (long)-7907063179954573816L, (long)l13);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l15;
                if (!this.a(objectArray2)) {
                    return;
                }
                runnable = runnable2;
                if (callSite == false) break block14;
                if (runnable == null) break block15;
                runnable = runnable2;
            }
            runnable.run();
        }
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = qD.a;
        objectArray3[3] = this.b;
        objectArray3[2] = gpuTextureView;
        objectArray3[1] = l11;
        objectArray3[0] = gpuTextureView2;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = d.writeUniform(new vZ(qE.l.getWindow().getWidth(), qE.l.getWindow().getHeight()));
        objectArray4[0] = "SizeUBO";
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
        objectArray5[2] = l10;
        objectArray5[1] = this.a.getColorTextureView();
        objectArray5[0] = "u_Texture";
        qi_ qi_2 = qi_.c(objectArray3).e(objectArray4).f(objectArray5);
        boolean bl2 = bl;
        if (callSite != false) {
            block13: {
                try {
                    if (!bl2) break block13;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                qi_2.g(new Object[]{qt_.c});
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = l;
            objectArray6[0] = qi_2;
            this.b(objectArray6);
            qh_.a = true;
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l12;
            qi_2.a(objectArray7);
            bl2 = false;
        }
        qh_.a = bl2;
    }

    public void e(Object[] objectArray) {
        RenderTarget renderTarget;
        int n;
        int n10;
        block2: {
            block3: {
                n10 = (Integer)objectArray[0];
                n = (Integer)objectArray[1];
                long l = (Long)objectArray[2];
                CallSite callSite = StringDecryptor.a("r", (long)4550919680168100708L, (long)l);
                renderTarget = this.a;
                if (callSite == false) break block2;
                if (renderTarget != null) break block3;
                return;
            }
            renderTarget = this.a;
        }
        renderTarget.resize(n10, n);
    }

    public static void f(Object[] objectArray) {
        d.endFrame();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        i = 124566537501506L;
        long l = i ^ 0x49B18BA278FL;
        n = new HashMap(13);
        qE.b((int)64);
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -5490457546420354141L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                long l11 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                c = new Std140SizeCalculator().putVec2().get();
                d = new DynamicUniformStorage("Boze Size UBO", c, (int)l11);
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

