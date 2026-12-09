/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import org.joml.Matrix3f;
import org.joml.Vector3f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class qQ
implements MinecraftAccess {
    public static final qQ a;
    private GpuBuffer b;
    private int c;
    private float d = Float.NaN;
    private static final long e;
    private static final long j;

    private qQ() {
    }

    /*
     * Loose catch block
     */
    public GpuBuffer a(Object[] objectArray) {
        float f;
        block32: {
            MeshData meshData;
            long l;
            block29: {
                GpuBuffer gpuBuffer;
                block27: {
                    f = ((Float)objectArray[0]).floatValue();
                    l = (Long)objectArray[1];
                    l = e ^ l;
                    CallSite callSite = StringDecryptor.a("r", (long)6300873118185907694L, (long)l);
                    GpuBuffer gpuBuffer2 = this.b;
                    {
                        if (true) { // pseudo catch (Throwable throwable)
                            throw StringDecryptor.a("r", (Object)throwable, (long)6093935688115630915L, (long)l);
                        }
                    }
                    if (gpuBuffer2 == null) break block27;
                    try {
                        block34: {
                            if (!(Math.abs(f - this.d) < 1.0E-4f)) break block27;
                            break block34;
                            if (true) { // pseudo catch (Throwable throwable)
                                throw StringDecryptor.a("r", (Object)throwable, (long)6093935688115630915L, (long)l);
                            }
                        }
                        return this.b;
                    }
                    catch (Throwable throwable) {
                        throw StringDecryptor.a("r", (Object)throwable, (long)6093935688115630915L, (long)l);
                    }
                }
                try {
                    if (this.b == null) break block29;
                    gpuBuffer = this.b;
                }
                catch (Throwable throwable) {
                    throw StringDecryptor.a("r", (Object)throwable, (long)6093935688115630915L, (long)l);
                }
                gpuBuffer.close();
                this.b = null;
            }
            RandomSource randomSource = RandomSource.create(j);
            ByteBufferBuilder byteBufferBuilder = ByteBufferBuilder.exactlySized(DefaultVertexFormat.POSITION.getVertexSize() * 1500 * 4);
            try {
                BufferBuilder bufferBuilder = new BufferBuilder(byteBufferBuilder, PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
                for (int i = 0; i < 1500; ++i) {
                    float f5 = randomSource.nextFloat() * 2.0f - 1.0f;
                    float f10 = randomSource.nextFloat() * 2.0f - 1.0f;
                    float f11 = randomSource.nextFloat() * 2.0f - 1.0f;
                    float f12 = (0.15f + randomSource.nextFloat() * 0.1f) * f;
                    float f13 = Mth.lengthSquared(f5, f10, f11);
                    try {
                        if (f13 <= 0.010000001f || f13 >= 1.0f) continue;
                    }
                    catch (Throwable throwable) {
                        throw StringDecryptor.a("r", (Object)throwable, (long)6093935688115630915L, (long)l);
                    }
                    Vector3f vector3f = new Vector3f(f5, f10, f11).normalize(100.0f);
                    float f14 = (float)(randomSource.nextDouble() * 3.1415927410125732 * 2.0);
                    Matrix3f matrix3f = new Matrix3f().rotateTowards(new Vector3f(vector3f).negate(), new Vector3f(0.0f, 1.0f, 0.0f)).rotateZ(-f14);
                    bufferBuilder.addVertex(new Vector3f(f12, -f12, 0.0f).mul(matrix3f).add(vector3f));
                    bufferBuilder.addVertex(new Vector3f(f12, f12, 0.0f).mul(matrix3f).add(vector3f));
                    bufferBuilder.addVertex(new Vector3f(-f12, f12, 0.0f).mul(matrix3f).add(vector3f));
                    bufferBuilder.addVertex(new Vector3f(-f12, -f12, 0.0f).mul(matrix3f).add(vector3f));
                }
                meshData = bufferBuilder.buildOrThrow();
            }
            catch (Throwable throwable) {
                block33: {
                    try {
                        if (byteBufferBuilder == null) break block33;
                    }
                    catch (Throwable throwable2) {
                        throw StringDecryptor.a("r", (Object)throwable2, (long)6093935688115630915L, (long)l);
                    }
                    try {
                        byteBufferBuilder.close();
                    }
                    catch (Throwable throwable3) {
                        throwable.addSuppressed(throwable3);
                    }
                }
                throw throwable;
            }
            this.c = meshData.drawState().indexCount();
            this.b = RenderSystem.getDevice().createBuffer(() -> "Boze Scaled Stars vertex buffer", 40, meshData.vertexBuffer());
            {
                if (true) { // pseudo catch (Throwable throwable)
                    block31: {
                        try {
                            if (meshData == null) break block31;
                        }
                        catch (Throwable throwable4) {
                            throw StringDecryptor.a("r", (Object)throwable4, (long)6093935688115630915L, (long)l);
                        }
                        try {
                            meshData.close();
                        }
                        catch (Throwable throwable5) {
                            throwable.addSuppressed(throwable5);
                        }
                    }
                    throw throwable;
                }
            }
            if (meshData != null) {
                meshData.close();
            }
            try {
                if (byteBufferBuilder == null) break block32;
            }
            catch (Throwable throwable) {
                throw StringDecryptor.a("r", (Object)throwable, (long)6093935688115630915L, (long)l);
            }
            byteBufferBuilder.close();
        }
        this.d = f;
        return this.b;
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        e = 13532920723503L;
        long l = e ^ 0x519ADE8A3EECL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 903323531321903025L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                j = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = new qQ();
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

