/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.datafixers.util.Pair;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.p8;
import dev.boze.client.qh_;
import dev.boze.client.ql_;
import dev.boze.client.qn_;
import dev.boze.client.qt_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.util.ARGB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4fc;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class qi_
implements MinecraftAccess {
    private static final qi_ a;
    private static boolean b;
    private GpuTextureView c;
    private GpuTextureView d;
    private qt_ e;
    private RenderPipeline f;
    private p8 g;
    private Matrix4f h;
    private final HashMap i = new HashMap();
    private final HashMap j = new HashMap();
    private static final long k;
    private static final Map o;

    private qi_() {
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static qi_ a(Object[] objectArray) {
        boolean bl;
        Matrix4f matrix4f;
        p8 p82;
        RenderPipeline renderPipeline;
        GpuTextureView gpuTextureView;
        GpuTextureView gpuTextureView2;
        block5: {
            block6: {
                gpuTextureView2 = (GpuTextureView)objectArray[0];
                gpuTextureView = (GpuTextureView)objectArray[1];
                long l = (Long)objectArray[2];
                renderPipeline = (RenderPipeline)objectArray[3];
                p82 = (p8)objectArray[4];
                matrix4f = (Matrix4f)objectArray[5];
                l = k ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)-8436338627828550179L, (long)l);
                bl = b;
                if (callSite != null) break block5;
                if (!bl) break block6;
                throw new RuntimeException("Tried to render two things at once");
            }
            bl = true;
        }
        b = bl;
        qi_.a.c = gpuTextureView2;
        qi_.a.d = gpuTextureView;
        qi_.a.f = renderPipeline;
        qi_.a.g = p82;
        qi_.a.h = matrix4f;
        return a;
    }

    public static qi_ b(Object[] objectArray) {
        RenderTarget renderTarget = (RenderTarget)objectArray[0];
        RenderPipeline renderPipeline = (RenderPipeline)objectArray[1];
        p8 p82 = (p8)objectArray[2];
        PoseStack poseStack = (PoseStack)objectArray[3];
        long l = (Long)objectArray[4];
        long l10 = (l = k ^ l) ^ 0x75CEED1A7C64L;
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = poseStack.last().pose();
        objectArray2[4] = p82;
        objectArray2[3] = renderPipeline;
        objectArray2[2] = l10;
        objectArray2[1] = renderTarget.getDepthTextureView();
        objectArray2[0] = renderTarget.getColorTextureView();
        return qi_.a(objectArray2);
    }

    public static qi_ c(Object[] objectArray) {
        GpuTextureView gpuTextureView = (GpuTextureView)objectArray[0];
        long l = (Long)objectArray[1];
        GpuTextureView gpuTextureView2 = (GpuTextureView)objectArray[2];
        RenderPipeline renderPipeline = (RenderPipeline)objectArray[3];
        p8 p82 = (p8)objectArray[4];
        long l10 = (l = k ^ l) ^ 0x3A988E817AB6L;
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = null;
        objectArray2[4] = p82;
        objectArray2[3] = renderPipeline;
        objectArray2[2] = l10;
        objectArray2[1] = gpuTextureView2;
        objectArray2[0] = gpuTextureView;
        return qi_.a(objectArray2);
    }

    public static qi_ d(Object[] objectArray) {
        RenderTarget renderTarget = (RenderTarget)objectArray[0];
        RenderPipeline renderPipeline = (RenderPipeline)objectArray[1];
        p8 p82 = (p8)objectArray[2];
        long l = (Long)objectArray[3];
        long l10 = (l = k ^ l) ^ 0x127A9C6C6B81L;
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = null;
        objectArray2[4] = p82;
        objectArray2[3] = renderPipeline;
        objectArray2[2] = l10;
        objectArray2[1] = renderTarget.getDepthTextureView();
        objectArray2[0] = renderTarget.getColorTextureView();
        return qi_.a(objectArray2);
    }

    public qi_ e(Object[] objectArray) {
        String string = (String)objectArray[0];
        GpuBufferSlice gpuBufferSlice = (GpuBufferSlice)objectArray[1];
        this.i.put(string, gpuBufferSlice);
        return this;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public qi_ f(Object[] objectArray) {
        String string = (String)objectArray[0];
        GpuTextureView gpuTextureView = (GpuTextureView)objectArray[1];
        long l = (Long)objectArray[2];
        GpuSampler gpuSampler = (GpuSampler)objectArray[3];
        l = k ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-138754471812333278L, (long)l);
        if (string == null) return this;
        try {
            if (gpuTextureView == null) return this;
        }
        catch (RuntimeException runtimeException) {
            throw runtimeException;
        }
        catch (RuntimeException runtimeException) {
            throw runtimeException;
        }
        Object object = gpuSampler;
        if (callSite != null) return this;
        if (object == null) return this;
        object = this.j.put(string, Pair.of(gpuTextureView, gpuSampler));
        return this;
    }

    public qi_ g(Object[] objectArray) {
        qt_ qt_2 = (qt_)objectArray[0];
        this.e = qt_2;
        return this;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    static {
        k = 31649542040628L;
        o = new HashMap(13);
        a = new qi_();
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

