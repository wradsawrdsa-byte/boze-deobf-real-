/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.k5;
import dev.boze.client.p8;
import dev.boze.client.qj_;
import dev.boze.client.qk_;
import dev.boze.client.qq_;
import dev.boze.client.qs_;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import dev.boze.client.qw_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class qU
implements MinecraftAccess {
    private static final HashMap a;
    private static RenderTarget b;
    private static GpuSampler c;
    private static long d;
    private static final long f;

    public static float a(Object[] objectArray) {
        String string = (String)objectArray[0];
        return a.getOrDefault(string, Float.valueOf(0.0f)).floatValue();
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        boolean bl;
        boolean bl2;
        int n;
        Collection collection;
        long l;
        long l10;
        long l11;
        long l12;
        block37: {
            l12 = (Long)objectArray[0];
            long l13 = l12 = f ^ l12;
            l11 = l13 ^ 0x74080BD7887FL;
            l10 = l13 ^ 0xFBCBA55C234L;
            l = l13 ^ 0x4A7EA6AA5708L;
            long l14 = l13 ^ 0x3DC064CC62FAL;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l14;
            qU.a(objectArray2);
            collection = qs_.c.values();
            CallSite callSite = StringDecryptor.a("r", (long)-2376409773655585786L, (long)l12);
            if (qU.l.gui.screen() instanceof wo) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
                Object object = k5.x.y;
                synchronized (object) {
                    k5.x.y.values().stream().filter(qq_2 -> qq_2 instanceof qs_).map(qq_2 -> (qs_)qq_2).forEach(linkedHashSet::add);
                }
                qq_ qq_3 = ((qv_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-2521187836680510543L, (long)l12))).b;
                if (qq_3 instanceof qs_) {
                    object = (qs_)qq_3;
                    linkedHashSet.add(object);
                }
                if ((qq_3 = ((qv_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-2472878962655365403L, (long)l12))).b) instanceof qs_) {
                    object = (qs_)qq_3;
                    linkedHashSet.add(object);
                }
                if ((qq_3 = ((qv_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-2674501643280457399L, (long)l12))).b) instanceof qs_) {
                    object = (qs_)qq_3;
                    linkedHashSet.add(object);
                }
                collection = new ArrayList(linkedHashSet);
            }
            if ((n = collection.size()) == 0) {
                return;
            }
            bl2 = collection.stream().anyMatch(qs_2 -> {
                boolean bl;
                block2: {
                    block3: {
                        long l = f ^ 0x4B8CD6AFEE0AL;
                        String[] stringArray = qU.b();
                        try {
                            bl = qs_2.g;
                            if (stringArray == null) break block2;
                            if (bl) break block3;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        bl = true;
                        break block2;
                    }
                    bl = false;
                }
                return bl;
            });
            bl = collection.stream().anyMatch(qs_2 -> qs_2.g);
            try {
                if (!bl2) break block37;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l11;
            qj_.c.u(objectArray3);
        }
        if (bl) {
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l11;
            qj_.d.u(objectArray4);
        }
        double d = (double)qU.l.getWindow().getGuiScaledHeight() / (double)n;
        float f = 1.0f / (float)n;
        float f5 = f / 2.0f;
        double d9 = 0.0;
        float f10 = f5;
        float f11 = (float)(System.nanoTime() - qU.d) / 1.0E9f;
        qU.d = System.nanoTime();
        for (qs_ qs_3 : collection) {
            qj_ qj_2;
            block39: {
                block38: {
                    try {
                        if (!qs_3.g) break block38;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    qj_2 = qj_.d;
                    break block39;
                }
                qj_2 = qj_.c;
            }
            Object[] objectArray5 = new Object[7];
            objectArray5[6] = d;
            objectArray5[5] = (double)qU.l.getWindow().getScreenWidth();
            objectArray5[4] = d9;
            objectArray5[3] = 0.0;
            objectArray5[2] = l10;
            objectArray5[1] = qs_3;
            objectArray5[0] = qj_2;
            qU.c(objectArray5);
            a.put(qs_3.f, Float.valueOf(f10));
            d9 += d;
            f10 += f;
            qs_3.i += qs_3.j * f11;
            qs_3.i %= 1.0f;
            try {
                if (!(qs_3.i < 0.0f)) continue;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            qs_3.i += 1.0f;
        }
        if (bl2) {
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = b;
            objectArray6[0] = l;
            qj_.c.x(objectArray6);
        }
        if (bl) {
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = b;
            objectArray7[0] = l;
            qj_.d.x(objectArray7);
        }
        if (StringDecryptor.a("r", (long)-2513241988280809833L, (long)l12) == false) return;
        StringDecryptor.a("r", (Object)new String[3], (long)-2413819259012312052L, (long)l12);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void c(Object[] objectArray) {
        qt_ qt_2;
        int n;
        int n10;
        int n11;
        float f;
        long l;
        long l10;
        double d;
        double d9;
        double d10;
        double d11;
        qs_ qs_2;
        qj_ qj_2;
        block49: {
            block46: {
                qj_2 = (qj_)objectArray[0];
                qs_2 = (qs_)objectArray[1];
                long l11 = (Long)objectArray[2];
                d11 = (Double)objectArray[3];
                d10 = (Double)objectArray[4];
                d9 = (Double)objectArray[5];
                d = (Double)objectArray[6];
                long l12 = l11 = qU.f ^ l11;
                l10 = l12 ^ 0x5E066C8C3E7CL;
                l = l12 ^ 0x1380C18203C3L;
                long l13 = System.currentTimeMillis();
                float f5 = (float)(l13 - qk_.e) / 1000.0f;
                CallSite callSite = StringDecryptor.a("r", (long)2098437264316419612L, (long)l11);
                f = f5 * qs_2.l * 0.25f % 1.0f;
                if (f < 0.0f) {
                    f += 1.0f;
                }
                if ((n11 = qs_2.e.size()) == 0) {
                    return;
                }
                try {
                    if (!qs_2.h) break block46;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                n10 = n11 - 1;
                break block49;
            }
            n10 = 1;
        }
        qt_[] qt_Array = new qt_[n11 + n10];
        for (n = 0; n < n11; ++n) {
            qt_Array[n] = (qt_)qs_2.e.get(n);
        }
        float f10 = qs_2.k;
        if (f10 == 0.0f) {
            f10 = 0.01f;
        }
        if (qs_2.h) {
            int n12 = n11 - 2;
            while (n < qt_Array.length) {
                qt_Array[n] = (qt_)qs_2.e.get(n12--);
                ++n;
            }
        } else {
            qt_Array[n11] = (qt_)qs_2.e.get(0);
            f10 *= 1.0f / ((float)qt_Array.length - 2.0f) / (1.0f / ((float)qt_Array.length - 1.0f));
        }
        float[] fArray = new float[qt_Array.length];
        n = 0;
        while (n < qt_Array.length) {
            block47: {
                float f11 = (float)n / (float)(qt_Array.length - 1);
                fArray[n] = (f11 + f) % 1.0f;
                try {
                    if (!(fArray[n] < 0.0f)) break block47;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                int n13 = n;
                fArray[n13] = fArray[n13] + 1.0f;
            }
            int n14 = n++;
            fArray[n14] = fArray[n14] * f10;
        }
        double d12 = d9 / (double)(qt_Array.length - 1) * (double)f10;
        int n15 = 0;
        float f12 = fArray[0];
        for (n = 1; n < fArray.length; ++n) {
            if (!(fArray[n] < f12)) continue;
            n15 = n;
            f12 = fArray[n];
        }
        if (fArray[n15] != 0.0f) {
            int n16;
            int n17;
            block48: {
                n17 = n15 - 1;
                n16 = n15;
                try {
                    if (n17 >= 0) break block48;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                n17 += fArray.length - 1;
            }
            qt_ qt_3 = qt_Array[n17];
            qt_2 = qt_Array[n16];
            if (qs_2.g) {
                Object[] objectArray2 = new Object[8];
                objectArray2[7] = qt_2;
                objectArray2[6] = qt_3;
                objectArray2[5] = d;
                objectArray2[4] = l10;
                objectArray2[3] = d12;
                objectArray2[2] = d10;
                objectArray2[1] = d11 + d9 * (double)fArray[n15] - d12;
                objectArray2[0] = qj_2.h;
                qU.e(objectArray2);
            } else {
                Object[] objectArray3 = new Object[8];
                objectArray3[7] = qt_2;
                objectArray3[6] = qt_3;
                objectArray3[5] = d;
                objectArray3[4] = d12;
                objectArray3[3] = l;
                objectArray3[2] = d10;
                objectArray3[1] = d11 + d9 * (double)fArray[n15] - d12;
                objectArray3[0] = qj_2.h;
                qU.d(objectArray3);
            }
        }
        float f13 = 0.0f;
        while ((double)f13 < d9) {
            for (n = 0; n < qt_Array.length - 1; ++n) {
                double d13 = (double)fArray[n] * d9 + (double)f13;
                qt_2 = qt_Array[n];
                qt_ qt_4 = qt_Array[n + 1];
                if (qs_2.g) {
                    Object[] objectArray4 = new Object[8];
                    objectArray4[7] = qt_4;
                    objectArray4[6] = qt_2;
                    objectArray4[5] = d;
                    objectArray4[4] = l10;
                    objectArray4[3] = d12;
                    objectArray4[2] = d10;
                    objectArray4[1] = d11 + d13;
                    objectArray4[0] = qj_2.h;
                    qU.e(objectArray4);
                    continue;
                }
                Object[] objectArray5 = new Object[8];
                objectArray5[7] = qt_4;
                objectArray5[6] = qt_2;
                objectArray5[5] = d;
                objectArray5[4] = d12;
                objectArray5[3] = l;
                objectArray5[2] = d10;
                objectArray5[1] = d11 + d13;
                objectArray5[0] = qj_2.h;
                qU.d(objectArray5);
            }
            f13 += (float)(d12 * (double)(qt_Array.length - 1));
        }
        return;
    }

    private static void d(Object[] objectArray) {
        p8 p82 = (p8)objectArray[0];
        double d = (Double)objectArray[1];
        double d9 = (Double)objectArray[2];
        long l = (Long)objectArray[3];
        double d10 = (Double)objectArray[4];
        double d11 = (Double)objectArray[5];
        qt_ qt_2 = (qt_)objectArray[6];
        qt_ qt_3 = (qt_)objectArray[7];
        long l10 = l = f ^ l;
        long l11 = l10 ^ 0x54EEF1B2AEC7L;
        long l12 = l10 ^ 0x4249B6CDF1C5L;
        long l13 = l10 ^ 0x6830F9824C99L;
        long l14 = l10 ^ 0x5A093CAECABAL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        p82.g(objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = d9;
        objectArray3[1] = l13;
        objectArray3[0] = d;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = l14;
        objectArray4[1] = Float.valueOf(1.0f);
        objectArray4[0] = qt_2;
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = d9 + d11;
        objectArray5[1] = l13;
        objectArray5[0] = d;
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = l14;
        objectArray6[1] = Float.valueOf(1.0f);
        objectArray6[0] = qt_2;
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = d9 + d11;
        objectArray7[1] = l13;
        objectArray7[0] = d + d10;
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = l14;
        objectArray8[1] = Float.valueOf(1.0f);
        objectArray8[0] = qt_3;
        Object[] objectArray9 = new Object[3];
        objectArray9[2] = d9;
        objectArray9[1] = l13;
        objectArray9[0] = d + d10;
        Object[] objectArray10 = new Object[3];
        objectArray10[2] = l14;
        objectArray10[1] = Float.valueOf(1.0f);
        objectArray10[0] = qt_3;
        Object[] objectArray11 = new Object[5];
        objectArray11[4] = p82.b(objectArray9).e(objectArray10).a(new Object[0]);
        objectArray11[3] = p82.b(objectArray7).e(objectArray8).a(new Object[0]);
        objectArray11[2] = p82.b(objectArray5).e(objectArray6).a(new Object[0]);
        objectArray11[1] = l12;
        objectArray11[0] = p82.b(objectArray3).e(objectArray4).a(new Object[0]);
        p82.b(objectArray11);
    }

    private static void e(Object[] objectArray) {
        p8 p82 = (p8)objectArray[0];
        double d = (Double)objectArray[1];
        double d9 = (Double)objectArray[2];
        double d10 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        double d11 = (Double)objectArray[5];
        qt_ qt_2 = (qt_)objectArray[6];
        qt_ qt_3 = (qt_)objectArray[7];
        long l10 = l = f ^ l;
        long l11 = l10 ^ 0x19685CBC9378L;
        long l12 = l10 ^ 0x1CEE21B6B166L;
        long l13 = l10 ^ 0xFCF1BC3CC7AL;
        long l14 = l10 ^ 0x221F0E90C67L;
        long l15 = l10 ^ 0x25B6548C7126L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = qt_2.f;
        objectArray2[2] = l14;
        objectArray2[1] = qt_2.e;
        objectArray2[0] = qt_2.d;
        float[] fArray = qw_.a(objectArray2);
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = qt_3.f;
        objectArray3[2] = l14;
        objectArray3[1] = qt_3.e;
        objectArray3[0] = qt_3.d;
        float[] fArray2 = qw_.a(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l11;
        p82.g(objectArray4);
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = d9;
        objectArray5[1] = l15;
        objectArray5[0] = d;
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l12;
        objectArray6[0] = fArray;
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = d9 + d11;
        objectArray7[1] = l15;
        objectArray7[0] = d;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = l12;
        objectArray8[0] = fArray;
        Object[] objectArray9 = new Object[3];
        objectArray9[2] = d9 + d11;
        objectArray9[1] = l15;
        objectArray9[0] = d + d10;
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = l12;
        objectArray10[0] = fArray2;
        Object[] objectArray11 = new Object[3];
        objectArray11[2] = d9;
        objectArray11[1] = l15;
        objectArray11[0] = d + d10;
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = l12;
        objectArray12[0] = fArray2;
        Object[] objectArray13 = new Object[5];
        objectArray13[4] = p82.b(objectArray11).f(objectArray12).a(new Object[0]);
        objectArray13[3] = p82.b(objectArray9).f(objectArray10).a(new Object[0]);
        objectArray13[2] = p82.b(objectArray7).f(objectArray8).a(new Object[0]);
        objectArray13[1] = l13;
        objectArray13[0] = p82.b(objectArray5).f(objectArray6).a(new Object[0]);
        p82.b(objectArray13);
    }

    public static void f(Object[] objectArray) {
        block3: {
            RenderTarget renderTarget;
            int n;
            int n10;
            block2: {
                n10 = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                n = (Integer)objectArray[2];
                l = f ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)514619714136167463L, (long)l);
                renderTarget = b;
                if (callSite == null) break block2;
                if (renderTarget == null) break block3;
                renderTarget = b;
            }
            renderTarget.resize(n10, n);
        }
    }

    static {
        f = 107513788629038L;
        long l = f ^ 0x2A77B4C06254L;
        if (qU.b() == null) {
            qU.b((String[])new String[3]);
        }
        a = new HashMap();
        d = System.nanoTime();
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

