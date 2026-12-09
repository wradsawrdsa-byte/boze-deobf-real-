/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dw_;
import dev.boze.client.p8;
import dev.boze.client.qU;
import dev.boze.client.qi_;
import dev.boze.client.qq_;
import dev.boze.client.qr_;
import dev.boze.client.qs_;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class qj_ {
    public static float a;
    public boolean b = false;
    public static qj_ c;
    public static qj_ d;
    public static qj_ e;
    public static qj_ f;
    private dw_ g;
    public final p8 h;
    public final p8 i;
    public final p8 j;
    public static boolean k;
    private boolean l;
    private static boolean m;
    private static String n;
    private static final long o;
    private static final Map r;

    public qj_(dw_ dw_2) {
        this.g = dw_2;
        this.h = new p8(dw_2.a);
        this.i = new p8(dw_2.b);
        this.j = new p8(dw_2.c);
    }

    public static void a(Object[] objectArray) {
        k = true;
        c = new qj_(dw_.RGBA);
        d = new qj_(dw_.HSBA);
        e = new qj_(dw_.GRADIENT);
        f = new qj_(dw_.TEXTURE);
    }

    public static void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = o ^ l) ^ 0x3200A76DD64L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        qj_.d(objectArray2);
        qj_.c(new Object[0]);
    }

    public static void c(Object[] objectArray) {
        m = true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = o ^ l) ^ 0x48B661FDB0F4L;
        CallSite callSite = StringDecryptor.a("r", (long)7107557094708387218L, (long)l);
        boolean bl = m;
        if (callSite == null) {
            if (!bl) {
                return;
            }
            bl = qj_.c.l;
        }
        if (callSite == null) {
            block17: {
                try {
                    if (!bl) break block17;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                c.v(objectArray2);
            }
            bl = qj_.d.l;
        }
        if (callSite == null) {
            block18: {
                try {
                    if (!bl) break block18;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l10;
                d.v(objectArray3);
            }
            bl = qj_.e.l;
        }
        if (bl) {
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l10;
            e.v(objectArray4);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void e(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l10 = (l = o ^ l) ^ 0x5FDB2E58A3BAL;
            CallSite callSite = StringDecryptor.a("r", (long)-647100725421340620L, (long)l);
            qj_ qj_2 = e;
            if (callSite == null) {
                try {
                    if (qj_2.l) break block6;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                qj_2 = e;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            qj_2.u(objectArray2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void f(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l10 = (l = o ^ l) ^ 0x56BE085FEE6L;
            CallSite callSite = StringDecryptor.a("r", (long)-6171809587000224408L, (long)l);
            qj_ qj_2 = c;
            if (callSite == null) {
                try {
                    if (qj_2.l) break block6;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                qj_2 = c;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            qj_2.u(objectArray2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    public static void g(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        double d9 = (Double)objectArray[2];
        double d10 = (Double)objectArray[3];
        double d11 = (Double)objectArray[4];
        qv_ qv_2 = (qv_)objectArray[5];
        long l10 = (l = o ^ l) ^ 0x111567BCBA63L;
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = Float.valueOf(qv_2.c);
        objectArray2[5] = qv_2.b;
        objectArray2[4] = d11;
        objectArray2[3] = l10;
        objectArray2[2] = d10;
        objectArray2[1] = d9;
        objectArray2[0] = d;
        qj_.j(objectArray2);
    }

    public static void h(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        double d10 = (Double)objectArray[3];
        double d11 = (Double)objectArray[4];
        qv_ qv_2 = (qv_)objectArray[5];
        qv_ qv_3 = (qv_)objectArray[6];
        qv_ qv_4 = (qv_)objectArray[7];
        qv_ qv_5 = (qv_)objectArray[8];
        long l10 = (l = o ^ l) ^ 0x3D96FDD82B84L;
        Object[] objectArray2 = new Object[13];
        objectArray2[12] = Float.valueOf(qv_5.c);
        objectArray2[11] = Float.valueOf(qv_4.c);
        objectArray2[10] = Float.valueOf(qv_3.c);
        objectArray2[9] = Float.valueOf(qv_2.c);
        objectArray2[8] = qv_5.b;
        objectArray2[7] = qv_4.b;
        objectArray2[6] = qv_3.b;
        objectArray2[5] = qv_2.b;
        objectArray2[4] = d11;
        objectArray2[3] = d10;
        objectArray2[2] = d9;
        objectArray2[1] = l10;
        objectArray2[0] = d;
        qj_.k(objectArray2);
    }

    public static void i(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        double d10 = (Double)objectArray[2];
        double d11 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        qt_ qt_2 = (qt_)objectArray[5];
        float f = ((Float)objectArray[6]).floatValue();
        long l10 = (l = o ^ l) ^ 0x1A54BEE5B55L;
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = Float.valueOf(f);
        objectArray2[5] = qt_2;
        objectArray2[4] = d11;
        objectArray2[3] = l10;
        objectArray2[2] = d10;
        objectArray2[1] = d9;
        objectArray2[0] = d;
        qj_.j(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void j(Object[] objectArray) {
        qq_ qq_2;
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        double d10 = (Double)objectArray[2];
        long l = (Long)objectArray[3];
        double d11 = (Double)objectArray[4];
        qq_ qq_3 = (qq_)objectArray[5];
        float f = ((Float)objectArray[6]).floatValue();
        long l10 = l = o ^ l;
        long l11 = l10 ^ 0x5A75EC5C1E73L;
        long l12 = l10 ^ 0x62B322A1E73DL;
        long l13 = l10 ^ 0x3803EC7CBA61L;
        long l14 = l10 ^ 0x5A75EC5C1E73L;
        long l15 = l10 ^ 0x493BB6C4789FL;
        long l16 = l10 ^ 0x4DE9BD2B9B83L;
        CallSite callSite = StringDecryptor.a("r", (long)-6375935300983039819L, (long)l);
        if (!m) {
            return;
        }
        if (qq_3 instanceof qs_) {
            qs_ qs_2 = (qs_)qq_3;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            qj_.e(objectArray2);
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l14;
            Object[] objectArray4 = new Object[7];
            objectArray4[6] = l16;
            objectArray4[5] = Float.valueOf(f);
            objectArray4[4] = qs_2.a(objectArray3);
            objectArray4[3] = d11;
            objectArray4[2] = d10;
            objectArray4[1] = d9;
            objectArray4[0] = d;
            e.r(objectArray4);
            return;
        }
        if (qq_3 instanceof qr_) {
            qr_ qr_2 = (qr_)qq_3;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l13;
            qj_.f(objectArray5);
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l11;
            Object[] objectArray7 = new Object[7];
            objectArray7[6] = l16;
            objectArray7[5] = Float.valueOf(f);
            objectArray7[4] = qr_2.a(objectArray6);
            objectArray7[3] = d11;
            objectArray7[2] = d10;
            objectArray7[1] = d9;
            objectArray7[0] = d;
            c.r(objectArray7);
            return;
        }
        try {
            qq_2 = qq_3;
        }
        catch (RuntimeException runtimeException) {
            throw runtimeException;
        }
        catch (RuntimeException runtimeException) {
            throw runtimeException;
        }
        if (!(qq_2 instanceof qt_)) return;
        qt_ qt_2 = (qt_)qq_3;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = qt_2;
        objectArray8[0] = l15;
        Object[] objectArray9 = new Object[7];
        objectArray9[6] = l16;
        objectArray9[5] = Float.valueOf(f);
        objectArray9[4] = qt_2;
        objectArray9[3] = d11;
        objectArray9[2] = d10;
        objectArray9[1] = d9;
        objectArray9[0] = d;
        qj_.a(objectArray8).r(objectArray9);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void k(Object[] objectArray) {
        qq_ qq_2;
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        double d9 = (Double)objectArray[2];
        double d10 = (Double)objectArray[3];
        double d11 = (Double)objectArray[4];
        qq_ qq_3 = (qq_)objectArray[5];
        qq_ qq_4 = (qq_)objectArray[6];
        qq_ qq_5 = (qq_)objectArray[7];
        qq_ qq_6 = (qq_)objectArray[8];
        float f = ((Float)objectArray[9]).floatValue();
        float f5 = ((Float)objectArray[10]).floatValue();
        float f10 = ((Float)objectArray[11]).floatValue();
        float f11 = ((Float)objectArray[12]).floatValue();
        long l10 = l = o ^ l;
        long l11 = l10 ^ 0x3999AB7DC787L;
        long l12 = l10 ^ 0x5BEFAB5D6395L;
        long l13 = l10 ^ 0x169A37152961L;
        long l14 = l10 ^ 0x2AD7F1E5A16BL;
        CallSite callSite = StringDecryptor.a("r", (long)9110856210544427329L, (long)l);
        if (!m) {
            return;
        }
        if (qq_3 instanceof qs_) {
            throw new RuntimeException("Tried to render gradient of gradient");
        }
        if (qq_3 instanceof qr_) {
            qr_ qr_2 = (qr_)qq_3;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            qj_.f(objectArray2);
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l11;
            qt_ qt_2 = qr_2.a(objectArray3);
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l11;
            qt_ qt_3 = ((qr_)qq_4).a(objectArray4);
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l11;
            qt_ qt_4 = ((qr_)qq_5).a(objectArray5);
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l11;
            qt_ qt_5 = ((qr_)qq_6).a(objectArray6);
            Object[] objectArray7 = new Object[13];
            objectArray7[12] = Float.valueOf(f11);
            objectArray7[11] = Float.valueOf(f10);
            objectArray7[10] = Float.valueOf(f5);
            objectArray7[9] = Float.valueOf(f);
            objectArray7[8] = qt_5;
            objectArray7[7] = qt_4;
            objectArray7[6] = qt_3;
            objectArray7[5] = qt_2;
            objectArray7[4] = d11;
            objectArray7[3] = l13;
            objectArray7[2] = d10;
            objectArray7[1] = d9;
            objectArray7[0] = d;
            c.s(objectArray7);
            return;
        }
        try {
            qq_2 = qq_3;
        }
        catch (RuntimeException runtimeException) {
            throw runtimeException;
        }
        catch (RuntimeException runtimeException) {
            throw runtimeException;
        }
        if (!(qq_2 instanceof qt_)) return;
        qt_ qt_6 = (qt_)qq_3;
        qt_ qt_7 = (qt_)qq_4;
        qt_ qt_8 = (qt_)qq_5;
        qt_ qt_9 = (qt_)qq_6;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = qt_6;
        objectArray8[0] = l14;
        qj_ qj_2 = qj_.a(objectArray8);
        Object[] objectArray9 = new Object[13];
        objectArray9[12] = Float.valueOf(f11);
        objectArray9[11] = Float.valueOf(f10);
        objectArray9[10] = Float.valueOf(f5);
        objectArray9[9] = Float.valueOf(f);
        objectArray9[8] = qt_9;
        objectArray9[7] = qt_8;
        objectArray9[6] = qt_7;
        objectArray9[5] = qt_6;
        objectArray9[4] = d11;
        objectArray9[3] = l13;
        objectArray9[2] = d10;
        objectArray9[1] = d9;
        objectArray9[0] = d;
        qj_2.s(objectArray9);
    }

    public static void l(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        double d9 = (Double)objectArray[2];
        double d10 = (Double)objectArray[3];
        double d11 = (Double)objectArray[4];
        qv_ qv_2 = (qv_)objectArray[5];
        long l10 = (l = o ^ l) ^ 0x308B86EAC658L;
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = Float.valueOf(qv_2.d);
        objectArray2[5] = qv_2.b;
        objectArray2[4] = d11;
        objectArray2[3] = l10;
        objectArray2[2] = d10;
        objectArray2[1] = d9;
        objectArray2[0] = d;
        qj_.m(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void m(Object[] objectArray) {
        qq_ qq_2;
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        double d10 = (Double)objectArray[2];
        long l = (Long)objectArray[3];
        double d11 = (Double)objectArray[4];
        qq_ qq_3 = (qq_)objectArray[5];
        float f = ((Float)objectArray[6]).floatValue();
        long l10 = l = o ^ l;
        long l11 = l10 ^ 0x1A6C9F7D3233L;
        long l12 = l10 ^ 0x52880D0A5442L;
        long l13 = l10 ^ 0x6A4EC3F7AD0CL;
        long l14 = l10 ^ 0x4BEB63E2825AL;
        long l15 = l10 ^ 0x30FE0D2AF050L;
        long l16 = l10 ^ 0x52880D0A5442L;
        long l17 = l10 ^ 0x7EEC2BD9BC1BL;
        long l18 = l10 ^ 0x4CD5EEF53A38L;
        long l19 = l10 ^ 0x41C6579232AEL;
        CallSite callSite = StringDecryptor.a("r", (long)-1318102914104946044L, (long)l);
        if (!m) {
            return;
        }
        if (qq_3 instanceof qs_) {
            qs_ qs_2 = (qs_)qq_3;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l13;
            qj_.e(objectArray2);
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l16;
            qt_ qt_2 = qs_2.a(objectArray3);
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l11;
            qj_.e.i.h(objectArray4);
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = d9;
            objectArray5[1] = l17;
            objectArray5[0] = d;
            Object[] objectArray6 = new Object[3];
            objectArray6[2] = l18;
            objectArray6[1] = Float.valueOf(f);
            objectArray6[0] = qt_2;
            int n = qj_.e.i.b(objectArray5).e(objectArray6).a(new Object[0]);
            Object[] objectArray7 = new Object[3];
            objectArray7[2] = d11;
            objectArray7[1] = l17;
            objectArray7[0] = d10;
            Object[] objectArray8 = new Object[3];
            objectArray8[2] = l18;
            objectArray8[1] = Float.valueOf(f);
            objectArray8[0] = qt_2;
            int n10 = qj_.e.i.b(objectArray7).e(objectArray8).a(new Object[0]);
            Object[] objectArray9 = new Object[3];
            objectArray9[2] = l14;
            objectArray9[1] = n10;
            objectArray9[0] = n;
            qj_.e.i.a(objectArray9);
            return;
        }
        if (qq_3 instanceof qr_) {
            qr_ qr_2 = (qr_)qq_3;
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l15;
            qj_.f(objectArray10);
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l12;
            qt_ qt_3 = qr_2.a(objectArray11);
            Object[] objectArray12 = new Object[1];
            objectArray12[0] = l11;
            qj_.c.i.h(objectArray12);
            Object[] objectArray13 = new Object[3];
            objectArray13[2] = d9;
            objectArray13[1] = l17;
            objectArray13[0] = d;
            Object[] objectArray14 = new Object[3];
            objectArray14[2] = l18;
            objectArray14[1] = Float.valueOf(f);
            objectArray14[0] = qt_3;
            int n = qj_.c.i.b(objectArray13).e(objectArray14).a(new Object[0]);
            Object[] objectArray15 = new Object[3];
            objectArray15[2] = d11;
            objectArray15[1] = l17;
            objectArray15[0] = d10;
            Object[] objectArray16 = new Object[3];
            objectArray16[2] = l18;
            objectArray16[1] = Float.valueOf(f);
            objectArray16[0] = qt_3;
            int n11 = qj_.c.i.b(objectArray15).e(objectArray16).a(new Object[0]);
            Object[] objectArray17 = new Object[3];
            objectArray17[2] = l14;
            objectArray17[1] = n11;
            objectArray17[0] = n;
            qj_.c.i.a(objectArray17);
            return;
        }
        try {
            qq_2 = qq_3;
        }
        catch (RuntimeException runtimeException) {
            throw runtimeException;
        }
        catch (RuntimeException runtimeException) {
            throw runtimeException;
        }
        if (!(qq_2 instanceof qt_)) return;
        qt_ qt_4 = (qt_)qq_3;
        Object[] objectArray18 = new Object[2];
        objectArray18[1] = qt_4;
        objectArray18[0] = l19;
        qj_ qj_2 = qj_.a(objectArray18);
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l11;
        qj_2.i.h(objectArray19);
        Object[] objectArray20 = new Object[3];
        objectArray20[2] = d9;
        objectArray20[1] = l17;
        objectArray20[0] = d;
        Object[] objectArray21 = new Object[3];
        objectArray21[2] = l18;
        objectArray21[1] = Float.valueOf(f);
        objectArray21[0] = qt_4;
        int n = qj_2.i.b(objectArray20).e(objectArray21).a(new Object[0]);
        Object[] objectArray22 = new Object[3];
        objectArray22[2] = d11;
        objectArray22[1] = l17;
        objectArray22[0] = d10;
        Object[] objectArray23 = new Object[3];
        objectArray23[2] = l18;
        objectArray23[1] = Float.valueOf(f);
        objectArray23[0] = qt_4;
        int n12 = qj_2.i.b(objectArray22).e(objectArray23).a(new Object[0]);
        Object[] objectArray24 = new Object[3];
        objectArray24[2] = l14;
        objectArray24[1] = n12;
        objectArray24[0] = n;
        qj_2.i.a(objectArray24);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void n(Object[] objectArray) {
        float f;
        qt_ qt_2;
        qj_ qj_2;
        long l;
        double d;
        int n;
        double d9;
        double d10;
        double d11;
        double d12;
        block13: {
            qq_ qq_2;
            long l10;
            qv_ qv_2;
            block12: {
                long l11;
                long l12;
                block11: {
                    d12 = (Double)objectArray[0];
                    d11 = (Double)objectArray[1];
                    d10 = (Double)objectArray[2];
                    d9 = (Double)objectArray[3];
                    n = (Integer)objectArray[4];
                    d = (Double)objectArray[5];
                    long l13 = (Long)objectArray[6];
                    qv_2 = (qv_)objectArray[7];
                    long l14 = l13 = o ^ l13;
                    l = l14 ^ 0x2516E325BAC4L;
                    l12 = l14 ^ 0x6080F5839676L;
                    long l15 = l14 ^ 0x58463B7E6F38L;
                    l11 = l14 ^ 0x2F6F5A33264L;
                    long l16 = l14 ^ 0x6080F5839676L;
                    l10 = l14 ^ 0x73CEAF1BF09AL;
                    CallSite callSite = StringDecryptor.a("r", (long)3423046238169714864L, (long)l13);
                    if (!m) {
                        return;
                    }
                    qq_2 = qv_2.b;
                    if (!(qq_2 instanceof qs_)) break block11;
                    qs_ qs_2 = (qs_)qq_2;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l15;
                    qj_.e(objectArray2);
                    qj_2 = e;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l16;
                    qt_2 = qs_2.a(objectArray3);
                    f = qv_2.c;
                    break block13;
                }
                qq_2 = qv_2.b;
                if (!(qq_2 instanceof qr_)) break block12;
                qr_ qr_2 = (qr_)qq_2;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l11;
                qj_.f(objectArray4);
                qj_2 = c;
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l12;
                qt_2 = qr_2.a(objectArray5);
                f = qv_2.c;
                break block13;
            }
            qq_2 = qv_2.b;
            boolean bl = qq_2 instanceof qt_;
            if (!bl) return;
            qt_ qt_3 = (qt_)qq_2;
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = qt_3;
            objectArray6[0] = l10;
            qj_2 = qj_.a(objectArray6);
            qt_2 = qt_3;
            f = qv_2.c;
        }
        Object[] objectArray7 = new Object[9];
        objectArray7[8] = Float.valueOf(f);
        objectArray7[7] = qt_2;
        objectArray7[6] = d;
        objectArray7[5] = n;
        objectArray7[4] = d9;
        objectArray7[3] = d10;
        objectArray7[2] = l;
        objectArray7[1] = d11;
        objectArray7[0] = d12;
        qj_2.o(objectArray7);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void o(Object[] objectArray) {
        double d;
        long l;
        long l10;
        float f;
        qt_ qt_2;
        int n;
        double d9;
        double d10;
        double d11;
        double d12;
        block28: {
            block27: {
                double d13;
                block26: {
                    d12 = (Double)objectArray[0];
                    d11 = (Double)objectArray[1];
                    long l11 = (Long)objectArray[2];
                    d10 = (Double)objectArray[3];
                    d9 = (Double)objectArray[4];
                    n = (Integer)objectArray[5];
                    d13 = (Double)objectArray[6];
                    qt_2 = (qt_)objectArray[7];
                    f = ((Float)objectArray[8]).floatValue();
                    long l12 = l11 = o ^ l11;
                    l10 = l12 ^ 0x197708251EFEL;
                    l = l12 ^ 0xCEA2B1840D7L;
                    CallSite callSite = StringDecryptor.a("r", (long)2520173015460142536L, (long)l11);
                    try {
                        if (d13 != 0.0) break block26;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    Object[] objectArray2 = new Object[7];
                    objectArray2[6] = l10;
                    objectArray2[5] = Float.valueOf(f);
                    objectArray2[4] = qt_2;
                    objectArray2[3] = d9;
                    objectArray2[2] = d10;
                    objectArray2[1] = d11;
                    objectArray2[0] = d12;
                    this.r(objectArray2);
                    return;
                }
                if (d13 > d10 / 2.0) {
                    d13 = d10 / 2.0;
                }
                if (d13 > d9 / 2.0) {
                    d13 = d9 / 2.0;
                }
                d = d13;
                Object[] objectArray3 = new Object[7];
                objectArray3[6] = l10;
                objectArray3[5] = Float.valueOf(f);
                objectArray3[4] = qt_2;
                objectArray3[3] = d9;
                objectArray3[2] = d10 - 2.0 * d;
                objectArray3[1] = d11;
                objectArray3[0] = d12 + d;
                this.r(objectArray3);
                Object[] objectArray4 = new Object[7];
                objectArray4[6] = l10;
                objectArray4[5] = Float.valueOf(f);
                objectArray4[4] = qt_2;
                objectArray4[3] = d9 - 2.0 * d;
                objectArray4[2] = d;
                objectArray4[1] = d11 + d;
                objectArray4[0] = d12;
                this.r(objectArray4);
                try {
                    Object[] objectArray5 = new Object[7];
                    objectArray5[6] = l10;
                    objectArray5[5] = Float.valueOf(f);
                    objectArray5[4] = qt_2;
                    objectArray5[3] = d9 - 2.0 * d;
                    objectArray5[2] = d;
                    objectArray5[1] = d11 + d;
                    objectArray5[0] = d12 + d10 - d;
                    this.r(objectArray5);
                    if ((n & 1) == 0) break block27;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                Object[] objectArray6 = new Object[9];
                objectArray6[8] = Float.valueOf(f);
                objectArray6[7] = qt_2;
                objectArray6[6] = 360.0;
                objectArray6[5] = 270.0;
                objectArray6[4] = d11 + d;
                objectArray6[3] = d12 + d;
                objectArray6[2] = l;
                objectArray6[1] = d;
                objectArray6[0] = this.j;
                this.q(objectArray6);
                break block28;
            }
            Object[] objectArray7 = new Object[7];
            objectArray7[6] = l10;
            objectArray7[5] = Float.valueOf(f);
            objectArray7[4] = qt_2;
            objectArray7[3] = d;
            objectArray7[2] = d;
            objectArray7[1] = d11;
            objectArray7[0] = d12;
            this.r(objectArray7);
        }
        if ((n & 8) != 0) {
            Object[] objectArray8 = new Object[9];
            objectArray8[8] = Float.valueOf(f);
            objectArray8[7] = qt_2;
            objectArray8[6] = 270.0;
            objectArray8[5] = 180.0;
            objectArray8[4] = d11 + d9 - d;
            objectArray8[3] = d12 + d;
            objectArray8[2] = l;
            objectArray8[1] = d;
            objectArray8[0] = this.j;
            this.q(objectArray8);
        } else {
            Object[] objectArray9 = new Object[7];
            objectArray9[6] = l10;
            objectArray9[5] = Float.valueOf(f);
            objectArray9[4] = qt_2;
            objectArray9[3] = d;
            objectArray9[2] = d;
            objectArray9[1] = d11 + d9 - d;
            objectArray9[0] = d12;
            this.r(objectArray9);
        }
        if ((n & 4) != 0) {
            Object[] objectArray10 = new Object[9];
            objectArray10[8] = Float.valueOf(f);
            objectArray10[7] = qt_2;
            objectArray10[6] = 180.0;
            objectArray10[5] = 90.0;
            objectArray10[4] = d11 + d9 - d;
            objectArray10[3] = d12 + d10 - d;
            objectArray10[2] = l;
            objectArray10[1] = d;
            objectArray10[0] = this.j;
            this.q(objectArray10);
        } else {
            Object[] objectArray11 = new Object[7];
            objectArray11[6] = l10;
            objectArray11[5] = Float.valueOf(f);
            objectArray11[4] = qt_2;
            objectArray11[3] = d;
            objectArray11[2] = d;
            objectArray11[1] = d11 + d9 - d;
            objectArray11[0] = d12 + d10 - d;
            this.r(objectArray11);
        }
        if ((n & 2) != 0) {
            Object[] objectArray12 = new Object[9];
            objectArray12[8] = Float.valueOf(f);
            objectArray12[7] = qt_2;
            objectArray12[6] = 90.0;
            objectArray12[5] = 0.0;
            objectArray12[4] = d11 + d;
            objectArray12[3] = d12 + d10 - d;
            objectArray12[2] = l;
            objectArray12[1] = d;
            objectArray12[0] = this.j;
            this.q(objectArray12);
            return;
        }
        Object[] objectArray13 = new Object[7];
        objectArray13[6] = l10;
        objectArray13[5] = Float.valueOf(f);
        objectArray13[4] = qt_2;
        objectArray13[3] = d;
        objectArray13[2] = d;
        objectArray13[1] = d11;
        objectArray13[0] = d12 + d10 - d;
        this.r(objectArray13);
    }

    public static void p(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        double d9 = (Double)objectArray[2];
        double d10 = (Double)objectArray[3];
        qv_ qv_2 = (qv_)objectArray[4];
        long l10 = (l = o ^ l) ^ 0x614BFCE9B669L;
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = qv_2;
        objectArray2[6] = l10;
        objectArray2[5] = d10 / 2.0;
        objectArray2[4] = 15;
        objectArray2[3] = d10;
        objectArray2[2] = d10;
        objectArray2[1] = d9;
        objectArray2[0] = d;
        qj_.n(objectArray2);
    }

    private void q(Object[] objectArray) {
        p8 p82 = (p8)objectArray[0];
        double d = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        double d9 = (Double)objectArray[3];
        double d10 = (Double)objectArray[4];
        double d11 = (Double)objectArray[5];
        double d12 = (Double)objectArray[6];
        qt_ qt_2 = (qt_)objectArray[7];
        float f = ((Float)objectArray[8]).floatValue();
        long l10 = l = o ^ l;
        long l11 = l10 ^ 0x59C6135D6662L;
        long l12 = l10 ^ 0x4F6154223960L;
        long l13 = l10 ^ 0x13BC940D63CDL;
        long l14 = l10 ^ 0x65181B6D843CL;
        long l15 = l10 ^ 0x5721DE41021FL;
        long l16 = l10 ^ 0xB5478EF0ED2L;
        double d13 = d;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        p82.g(objectArray2);
        float f5 = this.b ? 0.0f : a;
        float f10 = f5;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = d10 - d13;
        objectArray3[1] = l14;
        objectArray3[0] = d9 - d13;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = l15;
        objectArray4[1] = Float.valueOf(f);
        objectArray4[0] = qt_2;
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = l13;
        objectArray5[1] = d10;
        objectArray5[0] = d9;
        Object[] objectArray6 = new Object[5];
        objectArray6[4] = Float.valueOf((float)d12);
        objectArray6[3] = Float.valueOf((float)d11);
        objectArray6[2] = Float.valueOf((float)d);
        objectArray6[1] = l16;
        objectArray6[0] = Float.valueOf(f10);
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = d10 + d13;
        objectArray7[1] = l14;
        objectArray7[0] = d9 - d13;
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = l15;
        objectArray8[1] = Float.valueOf(f);
        objectArray8[0] = qt_2;
        Object[] objectArray9 = new Object[3];
        objectArray9[2] = l13;
        objectArray9[1] = d10;
        objectArray9[0] = d9;
        Object[] objectArray10 = new Object[5];
        objectArray10[4] = Float.valueOf((float)d12);
        objectArray10[3] = Float.valueOf((float)d11);
        objectArray10[2] = Float.valueOf((float)d);
        objectArray10[1] = l16;
        objectArray10[0] = Float.valueOf(f10);
        Object[] objectArray11 = new Object[3];
        objectArray11[2] = d10 + d13;
        objectArray11[1] = l14;
        objectArray11[0] = d9 + d13;
        Object[] objectArray12 = new Object[3];
        objectArray12[2] = l15;
        objectArray12[1] = Float.valueOf(f);
        objectArray12[0] = qt_2;
        Object[] objectArray13 = new Object[3];
        objectArray13[2] = l13;
        objectArray13[1] = d10;
        objectArray13[0] = d9;
        Object[] objectArray14 = new Object[5];
        objectArray14[4] = Float.valueOf((float)d12);
        objectArray14[3] = Float.valueOf((float)d11);
        objectArray14[2] = Float.valueOf((float)d);
        objectArray14[1] = l16;
        objectArray14[0] = Float.valueOf(f10);
        Object[] objectArray15 = new Object[3];
        objectArray15[2] = d10 - d13;
        objectArray15[1] = l14;
        objectArray15[0] = d9 + d13;
        Object[] objectArray16 = new Object[3];
        objectArray16[2] = l15;
        objectArray16[1] = Float.valueOf(f);
        objectArray16[0] = qt_2;
        Object[] objectArray17 = new Object[3];
        objectArray17[2] = l13;
        objectArray17[1] = d10;
        objectArray17[0] = d9;
        Object[] objectArray18 = new Object[5];
        objectArray18[4] = Float.valueOf((float)d12);
        objectArray18[3] = Float.valueOf((float)d11);
        objectArray18[2] = Float.valueOf((float)d);
        objectArray18[1] = l16;
        objectArray18[0] = Float.valueOf(f10);
        Object[] objectArray19 = new Object[5];
        objectArray19[4] = p82.b(objectArray15).e(objectArray16).g(objectArray17).h(objectArray18).a(new Object[0]);
        objectArray19[3] = p82.b(objectArray11).e(objectArray12).g(objectArray13).h(objectArray14).a(new Object[0]);
        objectArray19[2] = p82.b(objectArray7).e(objectArray8).g(objectArray9).h(objectArray10).a(new Object[0]);
        objectArray19[1] = l12;
        objectArray19[0] = p82.b(objectArray3).e(objectArray4).g(objectArray5).h(objectArray6).a(new Object[0]);
        p82.b(objectArray19);
    }

    public void r(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        double d10 = (Double)objectArray[2];
        double d11 = (Double)objectArray[3];
        qt_ qt_2 = (qt_)objectArray[4];
        float f = ((Float)objectArray[5]).floatValue();
        long l = (Long)objectArray[6];
        long l10 = l = o ^ l;
        long l11 = l10 ^ 0x4C5B3060384BL;
        long l12 = l10 ^ 0x5AFC771F6749L;
        long l13 = l10 ^ 0x70853850DA15L;
        long l14 = l10 ^ 0x42BCFD7C5C36L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        this.h.g(objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = d9;
        objectArray3[1] = l13;
        objectArray3[0] = d;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = l14;
        objectArray4[1] = Float.valueOf(f);
        objectArray4[0] = qt_2;
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = d9 + d11;
        objectArray5[1] = l13;
        objectArray5[0] = d;
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = l14;
        objectArray6[1] = Float.valueOf(f);
        objectArray6[0] = qt_2;
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = d9 + d11;
        objectArray7[1] = l13;
        objectArray7[0] = d + d10;
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = l14;
        objectArray8[1] = Float.valueOf(f);
        objectArray8[0] = qt_2;
        Object[] objectArray9 = new Object[3];
        objectArray9[2] = d9;
        objectArray9[1] = l13;
        objectArray9[0] = d + d10;
        Object[] objectArray10 = new Object[3];
        objectArray10[2] = l14;
        objectArray10[1] = Float.valueOf(f);
        objectArray10[0] = qt_2;
        Object[] objectArray11 = new Object[5];
        objectArray11[4] = this.h.b(objectArray9).e(objectArray10).a(new Object[0]);
        objectArray11[3] = this.h.b(objectArray7).e(objectArray8).a(new Object[0]);
        objectArray11[2] = this.h.b(objectArray5).e(objectArray6).a(new Object[0]);
        objectArray11[1] = l12;
        objectArray11[0] = this.h.b(objectArray3).e(objectArray4).a(new Object[0]);
        this.h.b(objectArray11);
    }

    public void s(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        double d10 = (Double)objectArray[2];
        long l = (Long)objectArray[3];
        double d11 = (Double)objectArray[4];
        qt_ qt_2 = (qt_)objectArray[5];
        qt_ qt_3 = (qt_)objectArray[6];
        qt_ qt_4 = (qt_)objectArray[7];
        qt_ qt_5 = (qt_)objectArray[8];
        float f = ((Float)objectArray[9]).floatValue();
        float f5 = ((Float)objectArray[10]).floatValue();
        float f10 = ((Float)objectArray[11]).floatValue();
        float f11 = ((Float)objectArray[12]).floatValue();
        long l10 = l = o ^ l;
        long l11 = l10 ^ 0x74C4FD7F535DL;
        long l12 = l10 ^ 0x6263BA000C5FL;
        long l13 = l10 ^ 0x481AF54FB103L;
        long l14 = l10 ^ 0x7A2330633720L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        this.h.g(objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = d9;
        objectArray3[1] = l13;
        objectArray3[0] = d;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = l14;
        objectArray4[1] = Float.valueOf(f);
        objectArray4[0] = qt_2;
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = d9 + d11;
        objectArray5[1] = l13;
        objectArray5[0] = d;
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = l14;
        objectArray6[1] = Float.valueOf(f11);
        objectArray6[0] = qt_5;
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = d9 + d11;
        objectArray7[1] = l13;
        objectArray7[0] = d + d10;
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = l14;
        objectArray8[1] = Float.valueOf(f10);
        objectArray8[0] = qt_4;
        Object[] objectArray9 = new Object[3];
        objectArray9[2] = d9;
        objectArray9[1] = l13;
        objectArray9[0] = d + d10;
        Object[] objectArray10 = new Object[3];
        objectArray10[2] = l14;
        objectArray10[1] = Float.valueOf(f5);
        objectArray10[0] = qt_3;
        Object[] objectArray11 = new Object[5];
        objectArray11[4] = this.h.b(objectArray9).e(objectArray10).a(new Object[0]);
        objectArray11[3] = this.h.b(objectArray7).e(objectArray8).a(new Object[0]);
        objectArray11[2] = this.h.b(objectArray5).e(objectArray6).a(new Object[0]);
        objectArray11[1] = l12;
        objectArray11[0] = this.h.b(objectArray3).e(objectArray4).a(new Object[0]);
        this.h.b(objectArray11);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void t(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    double d = (Double)objectArray[0];
                    double d9 = (Double)objectArray[1];
                    double d10 = (Double)objectArray[2];
                    double d11 = (Double)objectArray[3];
                    double d12 = (Double)objectArray[4];
                    l = (Long)objectArray[5];
                    double d13 = (Double)objectArray[6];
                    double d14 = (Double)objectArray[7];
                    double d15 = (Double)objectArray[8];
                    double d16 = (Double)objectArray[9];
                    qt_ qt_2 = (qt_)objectArray[10];
                    float f = ((Float)objectArray[11]).floatValue();
                    long l10 = l = o ^ l;
                    long l11 = l10 ^ 0x6A2DA71E87A0L;
                    long l12 = l10 ^ 0x7C8AE061D8A2L;
                    long l13 = l10 ^ 0x56F3AF2E65FEL;
                    long l14 = l10 ^ 0x64CA6A02E3DDL;
                    long l15 = l10 ^ 0x3CC62D411C96L;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l11;
                    this.h.g(objectArray2);
                    double d17 = Math.toRadians(d12);
                    double d18 = Math.cos(d17);
                    double d19 = Math.sin(d17);
                    double d20 = d + d10 / 2.0;
                    double d21 = d9 + d11 / 2.0;
                    CallSite callSite = StringDecryptor.a("r", (long)3769513427658722145L, (long)l);
                    double d22 = (d - d20) * d18 - (d9 - d21) * d19 + d20;
                    double d23 = (d9 - d21) * d18 + (d - d20) * d19 + d21;
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = d23;
                    objectArray3[1] = l13;
                    objectArray3[0] = d22;
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = d14;
                    objectArray4[1] = d13;
                    objectArray4[0] = l15;
                    Object[] objectArray5 = new Object[3];
                    objectArray5[2] = l14;
                    objectArray5[1] = Float.valueOf(f);
                    objectArray5[0] = qt_2;
                    int n = this.h.b(objectArray3).c(objectArray4).e(objectArray5).a(new Object[0]);
                    double d24 = (d - d20) * d18 - (d9 + d11 - d21) * d19 + d20;
                    double d25 = (d9 + d11 - d21) * d18 + (d - d20) * d19 + d21;
                    Object[] objectArray6 = new Object[3];
                    objectArray6[2] = d25;
                    objectArray6[1] = l13;
                    objectArray6[0] = d24;
                    Object[] objectArray7 = new Object[3];
                    objectArray7[2] = d16;
                    objectArray7[1] = d13;
                    objectArray7[0] = l15;
                    Object[] objectArray8 = new Object[3];
                    objectArray8[2] = l14;
                    objectArray8[1] = Float.valueOf(f);
                    objectArray8[0] = qt_2;
                    int n10 = this.h.b(objectArray6).c(objectArray7).e(objectArray8).a(new Object[0]);
                    double d26 = (d + d10 - d20) * d18 - (d9 + d11 - d21) * d19 + d20;
                    double d27 = (d9 + d11 - d21) * d18 + (d + d10 - d20) * d19 + d21;
                    Object[] objectArray9 = new Object[3];
                    objectArray9[2] = d27;
                    objectArray9[1] = l13;
                    objectArray9[0] = d26;
                    Object[] objectArray10 = new Object[3];
                    objectArray10[2] = d16;
                    objectArray10[1] = d15;
                    objectArray10[0] = l15;
                    Object[] objectArray11 = new Object[3];
                    objectArray11[2] = l14;
                    objectArray11[1] = Float.valueOf(f);
                    objectArray11[0] = qt_2;
                    int n11 = this.h.b(objectArray9).c(objectArray10).e(objectArray11).a(new Object[0]);
                    double d28 = (d + d10 - d20) * d18 - (d9 - d21) * d19 + d20;
                    double d29 = (d9 - d21) * d18 + (d + d10 - d20) * d19 + d21;
                    Object[] objectArray12 = new Object[3];
                    objectArray12[2] = d29;
                    objectArray12[1] = l13;
                    objectArray12[0] = d28;
                    Object[] objectArray13 = new Object[3];
                    objectArray13[2] = d14;
                    objectArray13[1] = d15;
                    objectArray13[0] = l15;
                    Object[] objectArray14 = new Object[3];
                    objectArray14[2] = l14;
                    objectArray14[1] = Float.valueOf(f);
                    objectArray14[0] = qt_2;
                    int n12 = this.h.b(objectArray12).c(objectArray13).e(objectArray14).a(new Object[0]);
                    Object[] objectArray15 = new Object[5];
                    objectArray15[4] = n12;
                    objectArray15[3] = n11;
                    objectArray15[2] = n10;
                    objectArray15[1] = l12;
                    objectArray15[0] = n;
                    this.h.b(objectArray15);
                    if (callSite == null) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)3796726561442678276L, (long)l) == false) break block5;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)3841769477302597585L, (long)l);
        }
    }

    public void u(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = o ^ l) ^ 0x7B72329B6313L;
        this.l = true;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        this.i.d(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l10;
        this.h.d(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l10;
        this.j.d(objectArray4);
    }

    public void v(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = o ^ l) ^ 0x76B21097EE23L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = Minecraft.getInstance().gameRenderer.mainRenderTarget();
        objectArray2[0] = l10;
        this.x(objectArray2);
    }

    public void w(Object[] objectArray) {
        GpuTextureView gpuTextureView = (GpuTextureView)objectArray[0];
        long l = (Long)objectArray[1];
        GpuSampler gpuSampler = (GpuSampler)objectArray[2];
        long l10 = (l = o ^ l) ^ 0x5826384C968DL;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = gpuSampler;
        objectArray2[3] = l10;
        objectArray2[2] = gpuTextureView;
        objectArray2[1] = Minecraft.getInstance().gameRenderer.mainRenderTarget().getDepthTextureView();
        objectArray2[0] = Minecraft.getInstance().gameRenderer.mainRenderTarget().getColorTextureView();
        this.z(objectArray2);
    }

    public void x(Object[] objectArray) {
        long l = (Long)objectArray[0];
        RenderTarget renderTarget = (RenderTarget)objectArray[1];
        long l10 = (l = o ^ l) ^ 0xC1F85634B48L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l10;
        objectArray2[1] = renderTarget.getDepthTextureView();
        objectArray2[0] = renderTarget.getColorTextureView();
        this.y(objectArray2);
    }

    public void y(Object[] objectArray) {
        GpuTextureView gpuTextureView = (GpuTextureView)objectArray[0];
        GpuTextureView gpuTextureView2 = (GpuTextureView)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = l = o ^ l;
        long l11 = l10 ^ 0xF563D577A2BL;
        long l12 = l10 ^ 0x2EEAB395DC36L;
        long l13 = l10 ^ 0x443B67B2D3E1L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l13;
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = qU.a(objectArray3);
        objectArray4[3] = l11;
        objectArray4[2] = qU.a(objectArray2);
        objectArray4[1] = gpuTextureView2;
        objectArray4[0] = gpuTextureView;
        this.z(objectArray4);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void z(Object[] objectArray) {
        GpuTextureView gpuTextureView = (GpuTextureView)objectArray[0];
        GpuTextureView gpuTextureView2 = (GpuTextureView)objectArray[1];
        GpuTextureView gpuTextureView3 = (GpuTextureView)objectArray[2];
        long l = (Long)objectArray[3];
        GpuSampler gpuSampler = (GpuSampler)objectArray[4];
        long l10 = l = o ^ l;
        long l11 = l10 ^ 0x42577C249BE8L;
        long l12 = l10 ^ 0x5F8E98BC1EAEL;
        long l13 = l10 ^ 0xE75E66FD4DL;
        long l14 = l10 ^ 0x378B1CAC1F30L;
        CallSite callSite = StringDecryptor.a("r", (long)943258694143504934L, (long)l);
        boolean bl = this.i.a(new Object[0]);
        if (callSite == null) {
            block15: {
                try {
                    if (!bl) break block15;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l11;
                this.i.e(objectArray2);
            }
            bl = this.h.a(new Object[0]);
        }
        if (callSite == null) {
            block16: {
                try {
                    if (!bl) break block16;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l11;
                this.h.e(objectArray3);
            }
            bl = this.j.a(new Object[0]);
        }
        if (bl) {
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l11;
            this.j.e(objectArray4);
        }
        Object[] objectArray5 = new Object[5];
        objectArray5[4] = this.h;
        objectArray5[3] = this.g.a;
        objectArray5[2] = gpuTextureView2;
        objectArray5[1] = l13;
        objectArray5[0] = gpuTextureView;
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = gpuSampler;
        objectArray6[2] = l14;
        objectArray6[1] = gpuTextureView3;
        objectArray6[0] = "u_Texture";
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l12;
        qi_.c(objectArray5).f(objectArray6).a(objectArray7);
        Object[] objectArray8 = new Object[5];
        objectArray8[4] = this.i;
        objectArray8[3] = this.g.b;
        objectArray8[2] = gpuTextureView2;
        objectArray8[1] = l13;
        objectArray8[0] = gpuTextureView;
        Object[] objectArray9 = new Object[4];
        objectArray9[3] = gpuSampler;
        objectArray9[2] = l14;
        objectArray9[1] = gpuTextureView3;
        objectArray9[0] = "u_Texture";
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l12;
        qi_.c(objectArray8).f(objectArray9).a(objectArray10);
        Object[] objectArray11 = new Object[5];
        objectArray11[4] = this.j;
        objectArray11[3] = this.g.c;
        objectArray11[2] = gpuTextureView2;
        objectArray11[1] = l13;
        objectArray11[0] = gpuTextureView;
        Object[] objectArray12 = new Object[4];
        objectArray12[3] = gpuSampler;
        objectArray12[2] = l14;
        objectArray12[1] = gpuTextureView3;
        objectArray12[0] = "u_Texture";
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l12;
        qi_.c(objectArray11).f(objectArray12).a(objectArray13);
        this.l = false;
    }

    static {
        o = 83001584433084L;
        long l = o ^ 0x3C9FBABEC73AL;
        r = new HashMap(13);
        qj_.b(null);
        a = 1.0f;
        k = false;
        m = false;
    }

    public static void b(String string) {
        n = string;
    }

    public static String b() {
        return n;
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

