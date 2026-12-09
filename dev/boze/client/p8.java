/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.system.MemoryUtil
 */
package dev.boze.client;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.qh_;
import dev.boze.client.qt_;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.BufferUtils;
import org.lwjgl.system.MemoryUtil;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class p8
implements MinecraftAccess {
    public static boolean a;
    public static float b;
    private final RenderPipeline c;
    private final VertexFormat d;
    private final int e;
    private ByteBuffer f = null;
    private long g;
    private long h;
    private ByteBuffer i = null;
    private long j;
    private int k;
    private int m;
    private boolean n;
    private double o;
    private double p;
    private GpuBuffer q;
    private GpuBuffer r;
    private static final long s;
    private static final Map v;

    public p8(RenderPipeline renderPipeline) {
        this.c = renderPipeline;
        this.d = renderPipeline.getVertexFormatBinding(0);
        this.e = this.d.getVertexSize();
    }

    public p8(VertexFormat vertexFormat, PrimitiveTopology primitiveTopology) {
        this.c = null;
        this.d = vertexFormat;
        this.e = vertexFormat.getVertexSize();
    }

    public p8(VertexFormat vertexFormat, PrimitiveTopology primitiveTopology, int n, int n10) {
        this(vertexFormat, primitiveTopology);
        Object[] objectArray = new Object[2];
        objectArray[1] = n10;
        objectArray[0] = n;
        this.f(objectArray);
    }

    public RenderPipeline a(Object[] objectArray) {
        return this.c;
    }

    // removed duplicate method

    public p8 b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        ((Long)objectArray[1]).longValue();
        double d9 = (Double)objectArray[2];
        long l = this.h;
        MemoryUtil.memPutFloat((long)l, (float)((float)d));
        MemoryUtil.memPutFloat((long)(l + 4L), (float)((float)d9));
        this.h += 8L;
        return this;
    }

    public p8 c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        double d = (Double)objectArray[1];
        double d9 = (Double)objectArray[2];
        long l = this.h;
        MemoryUtil.memPutFloat((long)l, (float)((float)d));
        MemoryUtil.memPutFloat((long)(l + 4L), (float)((float)d9));
        this.h += 8L;
        return this;
    }

    public p8 d(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        float f5 = ((Float)objectArray[1]).floatValue();
        float f10 = ((Float)objectArray[2]).floatValue();
        ((Long)objectArray[3]).longValue();
        float f11 = ((Float)objectArray[4]).floatValue();
        long l = this.h;
        MemoryUtil.memPutByte((long)l, (byte)((byte)(f * 255.0f)));
        MemoryUtil.memPutByte((long)(l + 1L), (byte)((byte)(f5 * 255.0f)));
        MemoryUtil.memPutByte((long)(l + 2L), (byte)((byte)(f10 * 255.0f)));
        MemoryUtil.memPutByte((long)(l + 3L), (byte)((byte)(f11 * 255.0f * b)));
        this.h += 4L;
        return this;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public p8 e(Object[] objectArray) {
        float f;
        long l;
        block15: {
            float f5;
            block14: {
                float f10;
                block11: {
                    float f11;
                    CallSite callSite;
                    long l10;
                    qt_ qt_2;
                    block13: {
                        qt_ qt_3;
                        block12: {
                            block10: {
                                qt_2 = (qt_)objectArray[0];
                                f10 = ((Float)objectArray[1]).floatValue();
                                long l11 = (Long)objectArray[2];
                                l11 = s ^ l11;
                                l10 = this.h;
                                callSite = StringDecryptor.a("r", (long)5257198022504200132L, (long)l11);
                                MemoryUtil.memPutByte((long)l10, (byte)((byte)(qt_2.a(new Object[0]) * 255.0f)));
                                l = l10 + 1L;
                                qt_3 = qt_2;
                                if (callSite != null) break block12;
                                try {
                                    MemoryUtil.memPutByte((long)l, (byte)((byte)(qt_3.b(new Object[0]) * 255.0f)));
                                    l = l10 + 2L;
                                    if (!a) break block10;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw runtimeException;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw runtimeException;
                                }
                                f11 = f10 * b;
                                break block13;
                            }
                            qt_3 = qt_2;
                        }
                        f11 = qt_3.c(new Object[0]);
                    }
                    f5 = f11 * 255.0f;
                    if (callSite != null) break block14;
                    try {
                        MemoryUtil.memPutByte((long)l, (byte)((byte)f5));
                        l = l10 + 3L;
                        if (!a) break block11;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    f = qt_2.c(new Object[0]);
                    break block15;
                }
                f5 = f10;
            }
            f = f5 * b;
        }
        MemoryUtil.memPutByte((long)l, (byte)((byte)(f * 255.0f)));
        this.h += 4L;
        return this;
    }

    public p8 f(Object[] objectArray) {
        float[] fArray = (float[])objectArray[0];
        ((Long)objectArray[1]).longValue();
        long l = this.h;
        MemoryUtil.memPutByte((long)l, (byte)((byte)(fArray[0] * 255.0f)));
        MemoryUtil.memPutByte((long)(l + 1L), (byte)((byte)(fArray[1] * 255.0f)));
        MemoryUtil.memPutByte((long)(l + 2L), (byte)((byte)(fArray[2] * 255.0f)));
        MemoryUtil.memPutByte((long)(l + 3L), (byte)-1);
        this.h += 4L;
        return this;
    }

    public p8 g(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        ((Long)objectArray[2]).longValue();
        long l = this.h;
        MemoryUtil.memPutFloat((long)l, (float)((float)d));
        MemoryUtil.memPutFloat((long)(l + 4L), (float)((float)d9));
        this.h += 8L;
        return this;
    }

    public p8 h(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        ((Long)objectArray[1]).longValue();
        float f5 = ((Float)objectArray[2]).floatValue();
        float f10 = ((Float)objectArray[3]).floatValue();
        float f11 = ((Float)objectArray[4]).floatValue();
        long l = this.h;
        MemoryUtil.memPutFloat((long)l, (float)f);
        MemoryUtil.memPutFloat((long)(l + 4L), (float)f5);
        MemoryUtil.memPutFloat((long)(l + 8L), (float)f10);
        MemoryUtil.memPutFloat((long)(l + 12L), (float)f11);
        this.h += 16L;
        return this;
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void i(Object[] objectArray) {
        int n;
        int n10;
        int n11;
        int n12;
        block29: {
            n12 = (Integer)objectArray[0];
            n11 = (Integer)objectArray[1];
            long l = (Long)objectArray[2];
            l = s ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-7672415560727500105L, (long)l);
            p8 p82 = this;
            if (callSite == null) {
                block28: {
                    try {
                        if (p82.f == null) break block28;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    p8 p83 = this;
                    if (p83.i != null) break block29;
                }
                p82 = this;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = 2048;
            objectArray2[0] = 1024;
            p82.f(objectArray2);
            return;
        }
        if ((this.k + n12) * this.e >= this.f.capacity()) {
            n10 = this.c(new Object[0]);
            n = Math.max(this.f.capacity() * 2, this.f.capacity() + n12 * this.e);
            int n13 = 0x4000000;
            try {
                if (n > 0x4000000) {
                    throw new OutOfMemoryError("Buffer would exceed maximum size limit of 67108864 bytes");
                }
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            ByteBuffer byteBuffer = BufferUtils.createByteBuffer((int)n);
            MemoryUtil.memCopy((long)MemoryUtil.memAddress0((ByteBuffer)this.f), (long)MemoryUtil.memAddress0((ByteBuffer)byteBuffer), (long)n10);
            this.f = byteBuffer;
            this.g = MemoryUtil.memAddress0((ByteBuffer)this.f);
            this.h = this.g + (long)n10;
        }
        if ((this.m + n11) * 4 < this.i.capacity()) return;
        n10 = Math.max(this.i.capacity() * 2, this.i.capacity() + n11 * 4);
        n = 0x4000000;
        try {
            if (n10 > 0x4000000) {
                throw new OutOfMemoryError("Buffer would exceed maximum size limit of 67108864 bytes");
            }
        }
        catch (RuntimeException runtimeException) {
            throw runtimeException;
        }
        catch (RuntimeException runtimeException) {
            throw runtimeException;
        }
        ByteBuffer byteBuffer = BufferUtils.createByteBuffer((int)n10);
        MemoryUtil.memCopy((long)MemoryUtil.memAddress0((ByteBuffer)this.i), (long)MemoryUtil.memAddress0((ByteBuffer)byteBuffer), (long)((long)this.m * 4L));
        this.i = byteBuffer;
        this.j = MemoryUtil.memAddress0((ByteBuffer)this.i);
    }

    static {
        s = 58310901669752L;
        v = new HashMap(13);
        a = false;
        b = 1.0f;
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

