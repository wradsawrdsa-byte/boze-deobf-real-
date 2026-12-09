/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.stb.STBTTFontinfo
 *  org.lwjgl.stb.STBTTPackContext
 *  org.lwjgl.stb.STBTTPackedchar
 *  org.lwjgl.stb.STBTTPackedchar$Buffer
 *  org.lwjgl.stb.STBTruetype
 *  org.lwjgl.system.MemoryStack
 */
package dev.boze.client;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.p8;
import dev.boze.client.q0;
import dev.boze.client.qq_;
import dev.boze.client.wB;
import java.lang.invoke.CallSite;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.BufferUtils;
import org.lwjgl.stb.STBTTFontinfo;
import org.lwjgl.stb.STBTTPackContext;
import org.lwjgl.stb.STBTTPackedchar;
import org.lwjgl.stb.STBTruetype;
import org.lwjgl.system.MemoryStack;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class q2 {
    public wB a;
    private final int b;
    private final float c;
    private final float d;
    private final q0[] e;
    private static final long f = 73790603815894L;
    private static final Map i = new HashMap(13);

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public q2(ByteBuffer byteBuffer, int n, short s, short s10, int n10) {
        IntBuffer intBuffer;
        STBTTPackedchar.Buffer buffer;
        block7: {
            long l;
            long l10 = l = ((long)n << 32 | (long)s << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ f;
            long l11 = l10 ^ 0x662F43F42E68L;
            long l12 = l10 ^ 0x407F59B99CE2L;
            this.b = n10;
            STBTTFontinfo sTBTTFontinfo = STBTTFontinfo.create();
            STBTruetype.stbtt_InitFont((STBTTFontinfo)sTBTTFontinfo, (ByteBuffer)byteBuffer);
            this.e = new q0[128];
            CallSite callSite = StringDecryptor.a("r", (long)7899239828664482455L, (long)l);
            buffer = STBTTPackedchar.create((int)this.e.length);
            ByteBuffer byteBuffer2 = BufferUtils.createByteBuffer((int)0x400000);
            STBTTPackContext sTBTTPackContext = STBTTPackContext.create();
            STBTruetype.stbtt_PackBegin((STBTTPackContext)sTBTTPackContext, (ByteBuffer)byteBuffer2, (int)2048, (int)2048, (int)0, (int)1);
            STBTruetype.stbtt_PackSetOversampling((STBTTPackContext)sTBTTPackContext, (int)2, (int)2);
            STBTruetype.stbtt_PackFontRange((STBTTPackContext)sTBTTPackContext, (ByteBuffer)byteBuffer, (int)0, (float)n10, (int)32, (STBTTPackedchar.Buffer)buffer);
            STBTruetype.stbtt_PackEnd((STBTTPackContext)sTBTTPackContext);
            this.a = new wB(2048, 2048, GpuFormat.R8_UNORM, l11, FilterMode.LINEAR, FilterMode.LINEAR, AddressMode.CLAMP_TO_EDGE);
            Object[] objectArray = new Object[2];
            objectArray[1] = byteBuffer2;
            objectArray[0] = l12;
            this.a.a(objectArray);
            CallSite callSite2 = callSite;
            this.c = STBTruetype.stbtt_ScaleForPixelHeight((STBTTFontinfo)sTBTTFontinfo, (float)n10);
            MemoryStack memoryStack = MemoryStack.stackPush();
            try {
                intBuffer = memoryStack.mallocInt(1);
                STBTruetype.stbtt_GetFontVMetrics((STBTTFontinfo)sTBTTFontinfo, (IntBuffer)intBuffer, null, null);
                this.d = intBuffer.get(0);
                if (memoryStack == null) break block7;
            }
            catch (Throwable throwable) {
                try {
                    if (memoryStack == null) throw throwable;
                }
                catch (Throwable throwable2) {
                    throw StringDecryptor.a("r", (Object)throwable2, (long)7909709242211449448L, (long)l);
                }
                try {
                    memoryStack.close();
                    throw throwable;
                }
                catch (Throwable throwable3) {
                    throwable.addSuppressed(throwable3);
                }
                throw throwable;
            }
            memoryStack.close();
        }
        int n11 = 0;
        while (n11 < this.e.length) {
            intBuffer = (STBTTPackedchar)buffer.get(n11);
            float f = 4.8828125E-4f;
            float f5 = 4.8828125E-4f;
            this.e[n11] = new q0(intBuffer.xoff(), intBuffer.yoff(), intBuffer.xoff2(), intBuffer.yoff2(), (float)intBuffer.x0() * f, (float)intBuffer.y0() * f5, (float)intBuffer.x1() * f, (float)intBuffer.y1() * f5, intBuffer.xadvance());
            ++n11;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        int n = (Integer)objectArray[2];
        l = f ^ l;
        double d = 0.0;
        int n10 = 0;
        CallSite callSite = StringDecryptor.a("r", (long)1158259385741575962L, (long)l);
        while (true) {
            int n11;
            block16: {
                block15: {
                    int n12;
                    if (n10 >= n) {
                        return d;
                    }
                    n11 = string.charAt(n10);
                    try {
                        n12 = n11;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw StringDecryptor.a("r", (Object)matchException, (long)1173650211204581349L, (long)l);
                        }
                        catch (MatchException matchException2) {
                            try {
                                throw StringDecryptor.a("r", (Object)matchException2, (long)1173650211204581349L, (long)l);
                            }
                            catch (MatchException matchException3) {
                                try {
                                    throw StringDecryptor.a("r", (Object)matchException3, (long)1173650211204581349L, (long)l);
                                }
                                catch (MatchException matchException4) {
                                    throw StringDecryptor.a("r", (Object)matchException4, (long)1173650211204581349L, (long)l);
                                }
                            }
                        }
                    }
                    {
                        if (n12 < 32) break block15;
                        if (n11 <= 128) break block16;
                    }
                }
                n11 = 32;
            }
            q0 q02 = this.e[n11 - 32];
            d += (double)q02.i;
            ++n10;
        }
    }

    public double b(Object[] objectArray) {
        return this.b;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public double c(Object[] objectArray) {
        p8 p82 = (p8)objectArray[0];
        String string = (String)objectArray[1];
        double d = (Double)objectArray[2];
        double d9 = (Double)objectArray[3];
        qq_ qq_2 = (qq_)objectArray[4];
        long l = (Long)objectArray[5];
        float f = ((Float)objectArray[6]).floatValue();
        double d10 = (Double)objectArray[7];
        long l10 = l = q2.f ^ l;
        long l11 = l10 ^ 0x17FB7137FA51L;
        long l12 = l10 ^ 0x15C3648A553L;
        long l13 = l10 ^ 0x7415FD4F056L;
        long l14 = l10 ^ 0x2B257907180FL;
        long l15 = l10 ^ 0x191CBC2B9E2CL;
        d9 += (double)(this.d * this.c) * d10;
        int n = 0;
        CallSite callSite = StringDecryptor.a("r", (long)5237346332835897254L, (long)l);
        while (true) {
            int n10;
            block16: {
                block15: {
                    int n11;
                    if (n >= string.length()) {
                        return d;
                    }
                    n10 = string.charAt(n);
                    try {
                        n11 = n10;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw StringDecryptor.a("r", (Object)matchException, (long)5257276218803887961L, (long)l);
                        }
                        catch (MatchException matchException2) {
                            try {
                                throw StringDecryptor.a("r", (Object)matchException2, (long)5257276218803887961L, (long)l);
                            }
                            catch (MatchException matchException3) {
                                try {
                                    throw StringDecryptor.a("r", (Object)matchException3, (long)5257276218803887961L, (long)l);
                                }
                                catch (MatchException matchException4) {
                                    throw StringDecryptor.a("r", (Object)matchException4, (long)5257276218803887961L, (long)l);
                                }
                            }
                        }
                    }
                    {
                        if (n11 < 32) break block15;
                        if (n10 <= 128) break block16;
                    }
                }
                n10 = 32;
            }
            q0 q02 = this.e[n10 - 32];
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l11;
            p82.g(objectArray2);
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = d9 + (double)q02.b * d10;
            objectArray3[1] = l14;
            objectArray3[0] = d + (double)q02.a * d10;
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = (double)q02.f;
            objectArray4[1] = l14;
            objectArray4[0] = (double)q02.e;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l13;
            Object[] objectArray6 = new Object[3];
            objectArray6[2] = l15;
            objectArray6[1] = Float.valueOf(f);
            objectArray6[0] = qq_2.a(objectArray5);
            Object[] objectArray7 = new Object[3];
            objectArray7[2] = d9 + (double)q02.d * d10;
            objectArray7[1] = l14;
            objectArray7[0] = d + (double)q02.a * d10;
            Object[] objectArray8 = new Object[3];
            objectArray8[2] = (double)q02.h;
            objectArray8[1] = l14;
            objectArray8[0] = (double)q02.e;
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = l13;
            Object[] objectArray10 = new Object[3];
            objectArray10[2] = l15;
            objectArray10[1] = Float.valueOf(f);
            objectArray10[0] = qq_2.a(objectArray9);
            Object[] objectArray11 = new Object[3];
            objectArray11[2] = d9 + (double)q02.d * d10;
            objectArray11[1] = l14;
            objectArray11[0] = d + (double)q02.c * d10;
            Object[] objectArray12 = new Object[3];
            objectArray12[2] = (double)q02.h;
            objectArray12[1] = l14;
            objectArray12[0] = (double)q02.g;
            Object[] objectArray13 = new Object[1];
            objectArray13[0] = l13;
            Object[] objectArray14 = new Object[3];
            objectArray14[2] = l15;
            objectArray14[1] = Float.valueOf(f);
            objectArray14[0] = qq_2.a(objectArray13);
            Object[] objectArray15 = new Object[3];
            objectArray15[2] = d9 + (double)q02.b * d10;
            objectArray15[1] = l14;
            objectArray15[0] = d + (double)q02.c * d10;
            Object[] objectArray16 = new Object[3];
            objectArray16[2] = (double)q02.f;
            objectArray16[1] = l14;
            objectArray16[0] = (double)q02.g;
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = l13;
            Object[] objectArray18 = new Object[3];
            objectArray18[2] = l15;
            objectArray18[1] = Float.valueOf(f);
            objectArray18[0] = qq_2.a(objectArray17);
            Object[] objectArray19 = new Object[5];
            objectArray19[4] = p82.b(objectArray15).b(objectArray16).e(objectArray18).a(new Object[0]);
            objectArray19[3] = p82.b(objectArray11).b(objectArray12).e(objectArray14).a(new Object[0]);
            objectArray19[2] = p82.b(objectArray7).b(objectArray8).e(objectArray10).a(new Object[0]);
            objectArray19[1] = l12;
            objectArray19[0] = p82.b(objectArray3).b(objectArray4).e(objectArray6).a(new Object[0]);
            p82.b(objectArray19);
            d += (double)q02.i * d10;
            ++n;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method
}

