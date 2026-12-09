/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.ModeOption;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dx_;
import dev.boze.client.dz_;
import dev.boze.client.gT;
import dev.boze.client.j3;
import dev.boze.client.nY;
import dev.boze.client.p8;
import dev.boze.client.qM;
import dev.boze.client.qP;
import dev.boze.client.qk_;
import dev.boze.client.qq_;
import dev.boze.client.qs_;
import dev.boze.client.qv_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.world.phys.AABB;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class qX
implements j3 {
    public final ModeOption a = new ModeOption("Shader", dz_.Off, "Shader mode\n - Off: No shader\n - Full: full shader effect (configure in Shader module)\n - Line: line bloom only (configure Thickness in Shader module)\n");
    private final Option[] b = new Option[]{this.a};
    private static final qP c;
    private static boolean d;
    private static int e;
    private static final long f;
    private static final Map i;

    @Override
    public Option[] a(Object[] objectArray) {
        return this.b;
    }

    // removed duplicate method

    public void b(Object[] objectArray) {
        Option option = (Option)objectArray[0];
        this.a.g = option;
    }

    // removed duplicate method

    // removed duplicate method

    public static void c(Object[] objectArray) {
        d = false;
        e = 0;
        p8.a = false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        PoseStack poseStack = (PoseStack)objectArray[1];
        long l10 = l = f ^ l;
        long l11 = l10 ^ 0x1F08C47F7B1EL;
        long l12 = l10 ^ 0x15C7B0290A0CL;
        CallSite callSite = StringDecryptor.a("r", (long)7455745368554750864L, (long)l);
        boolean bl = d;
        if (callSite != null) {
            block6: {
                try {
                    if (!bl) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = e;
                objectArray2[0] = l12;
                c.a(objectArray2);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = poseStack;
                objectArray3[0] = l11;
                c.d(objectArray3);
                c.b(new Object[]{false});
            }
            bl = false;
        }
        p8.a = bl;
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void e(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l = f ^ l;
        long l11 = l10 ^ 0x3C16618DA59BL;
        long l12 = l10 ^ 0x3069FE5ED418L;
        CallSite callSite = StringDecryptor.a("r", (long)-5085684075196342908L, (long)l);
        int n10 = d;
        if (callSite != null) {
            block6: {
                try {
                    if (n10 != 0) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n;
                objectArray2[0] = l12;
                c.a(objectArray2);
                c.b(new Object[]{true});
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l11;
                c.c(objectArray3);
                d = true;
            }
            n10 = Math.max(e, n);
        }
        e = n10;
    }

    public void f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = f ^ l) ^ 0x9FF0EB4188L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = (int)nY.x.I.a(new Object[0]);
        qX.e(objectArray2);
    }

    public void g(Object[] objectArray) {
        gT gT2 = (gT)objectArray[0];
        long l = (Long)objectArray[1];
        AABB aABB = (AABB)objectArray[2];
        qv_ qv_2 = (qv_)objectArray[3];
        long l10 = (l = f ^ l) ^ 0x985B865209BL;
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = 0;
        objectArray2[4] = dx_.Full;
        objectArray2[3] = qv_2;
        objectArray2[2] = aABB;
        objectArray2[1] = l10;
        objectArray2[0] = gT2;
        this.i(objectArray2);
    }

    public void h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        gT gT2 = (gT)objectArray[1];
        AABB aABB = (AABB)objectArray[2];
        qv_ qv_2 = (qv_)objectArray[3];
        dx_ dx_2 = (dx_)((Object)objectArray[4]);
        long l10 = (l = f ^ l) ^ 0x4EE291494747L;
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = 0;
        objectArray2[4] = dx_2;
        objectArray2[3] = qv_2;
        objectArray2[2] = aABB;
        objectArray2[1] = l10;
        objectArray2[0] = gT2;
        this.i(objectArray2);
    }

    public void i(Object[] objectArray) {
        gT gT2 = (gT)objectArray[0];
        long l = (Long)objectArray[1];
        AABB aABB = (AABB)objectArray[2];
        qv_ qv_2 = (qv_)objectArray[3];
        dx_ dx_2 = (dx_)((Object)objectArray[4]);
        int n = (Integer)objectArray[5];
        long l10 = (l = f ^ l) ^ 0x7CFDC6DEDC17L;
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = n;
        objectArray2[6] = Float.valueOf(1.0f);
        objectArray2[5] = Float.valueOf(1.0f);
        objectArray2[4] = l10;
        objectArray2[3] = dx_2;
        objectArray2[2] = qv_2;
        objectArray2[1] = aABB;
        objectArray2[0] = gT2;
        this.l(objectArray2);
    }

    public void j(Object[] objectArray) {
        gT gT2 = (gT)objectArray[0];
        AABB aABB = (AABB)objectArray[1];
        long l = (Long)objectArray[2];
        qv_ qv_2 = (qv_)objectArray[3];
        float f = ((Float)objectArray[4]).floatValue();
        long l10 = (l = qX.f ^ l) ^ 0x3FC7A7DFC6D6L;
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = 0;
        objectArray2[5] = Float.valueOf(f);
        objectArray2[4] = dx_.Full;
        objectArray2[3] = qv_2;
        objectArray2[2] = l10;
        objectArray2[1] = aABB;
        objectArray2[0] = gT2;
        this.k(objectArray2);
    }

    public void k(Object[] objectArray) {
        gT gT2 = (gT)objectArray[0];
        AABB aABB = (AABB)objectArray[1];
        long l = (Long)objectArray[2];
        qv_ qv_2 = (qv_)objectArray[3];
        dx_ dx_2 = (dx_)((Object)objectArray[4]);
        float f = ((Float)objectArray[5]).floatValue();
        int n = (Integer)objectArray[6];
        long l10 = (l = qX.f ^ l) ^ 0x3D8D7CB92759L;
        float f5 = 1.0f - Math.max(0.0f, f);
        float f10 = 1.0f + Math.min(0.0f, f);
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = n;
        objectArray2[6] = Float.valueOf(f10);
        objectArray2[5] = Float.valueOf(f5);
        objectArray2[4] = l10;
        objectArray2[3] = dx_2;
        objectArray2[2] = qv_2;
        objectArray2[1] = aABB;
        objectArray2[0] = gT2;
        this.l(objectArray2);
    }

    public void l(Object[] objectArray) {
        gT gT2 = (gT)objectArray[0];
        AABB aABB = (AABB)objectArray[1];
        qv_ qv_2 = (qv_)objectArray[2];
        dx_ dx_2 = (dx_)((Object)objectArray[3]);
        long l = (Long)objectArray[4];
        float f = ((Float)objectArray[5]).floatValue();
        float f5 = ((Float)objectArray[6]).floatValue();
        int n = (Integer)objectArray[7];
        long l10 = (l = qX.f ^ l) ^ 0x331C8C2304F1L;
        Object[] objectArray2 = new Object[10];
        objectArray2[9] = n;
        objectArray2[8] = Float.valueOf(f5);
        objectArray2[7] = Float.valueOf(f);
        objectArray2[6] = dx_2;
        objectArray2[5] = Float.valueOf(qv_2.d);
        objectArray2[4] = Float.valueOf(qv_2.c);
        objectArray2[3] = qv_2.b;
        objectArray2[2] = aABB;
        objectArray2[1] = l10;
        objectArray2[0] = gT2;
        this.o(objectArray2);
    }

    public void m(Object[] objectArray) {
        gT gT2 = (gT)objectArray[0];
        AABB aABB = (AABB)objectArray[1];
        qq_ qq_2 = (qq_)objectArray[2];
        float f = ((Float)objectArray[3]).floatValue();
        float f5 = ((Float)objectArray[4]).floatValue();
        long l = (Long)objectArray[5];
        dx_ dx_2 = (dx_)((Object)objectArray[6]);
        float f10 = ((Float)objectArray[7]).floatValue();
        int n = (Integer)objectArray[8];
        long l10 = (l = qX.f ^ l) ^ 0x77605853DEEEL;
        float f11 = 1.0f - Math.max(0.0f, f10);
        float f12 = 1.0f + Math.min(0.0f, f10);
        Object[] objectArray2 = new Object[10];
        objectArray2[9] = n;
        objectArray2[8] = Float.valueOf(f12);
        objectArray2[7] = Float.valueOf(f11);
        objectArray2[6] = dx_2;
        objectArray2[5] = Float.valueOf(f5);
        objectArray2[4] = Float.valueOf(f);
        objectArray2[3] = qq_2;
        objectArray2[2] = aABB;
        objectArray2[1] = l10;
        objectArray2[0] = gT2;
        this.o(objectArray2);
    }

    public void n(Object[] objectArray) {
        gT gT2 = (gT)objectArray[0];
        AABB aABB = (AABB)objectArray[1];
        qq_ qq_2 = (qq_)objectArray[2];
        float f = ((Float)objectArray[3]).floatValue();
        long l = (Long)objectArray[4];
        float f5 = ((Float)objectArray[5]).floatValue();
        dx_ dx_2 = (dx_)((Object)objectArray[6]);
        float f10 = ((Float)objectArray[7]).floatValue();
        int n = (Integer)objectArray[8];
        float f11 = ((Float)objectArray[9]).floatValue();
        long l10 = (l = qX.f ^ l) ^ 0x439CA79337ACL;
        float f12 = 1.0f - Math.max(0.0f, f10);
        CallSite callSite = StringDecryptor.a("r", (long)-5045919725646078703L, (long)l);
        float f13 = 1.0f + Math.min(0.0f, f10);
        Object[] objectArray2 = new Object[10];
        objectArray2[9] = n;
        objectArray2[8] = Float.valueOf(f13 * f11);
        objectArray2[7] = Float.valueOf(f12 * f11);
        objectArray2[6] = dx_2;
        objectArray2[5] = Float.valueOf(f5);
        objectArray2[4] = Float.valueOf(f);
        objectArray2[3] = qq_2;
        objectArray2[2] = aABB;
        objectArray2[1] = l10;
        objectArray2[0] = gT2;
        this.o(objectArray2);
        CallSite callSite2 = callSite;
        if (StringDecryptor.a("r", (long)-4985208154180269980L, (long)l) == false) {
            StringDecryptor.a("r", "R1okS", (long)-4934262320543442718L, (long)l);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void o(Object[] objectArray) {
        gT gT2 = (gT)objectArray[0];
        long l = (Long)objectArray[1];
        AABB aABB = (AABB)objectArray[2];
        qq_ qq_2 = (qq_)objectArray[3];
        float f = ((Float)objectArray[4]).floatValue();
        float f5 = ((Float)objectArray[5]).floatValue();
        dx_ dx_2 = (dx_)((Object)objectArray[6]);
        float f10 = ((Float)objectArray[7]).floatValue();
        float f11 = ((Float)objectArray[8]).floatValue();
        int n = (Integer)objectArray[9];
        long l10 = l = qX.f ^ l;
        long l11 = l10 ^ 0x1379A35FE9BEL;
        long l12 = l10 ^ 0x3F40A20040A5L;
        long l13 = l10 ^ 0x57B25B0383A5L;
        long l14 = l10 ^ 0x38574A2F7539L;
        long l15 = l10 ^ 0x3962E7E47A0FL;
        long l16 = l10 ^ 0x4A153FF88ACCL;
        long l17 = l10 ^ 0x3F9CC83D693EL;
        long l18 = l10 ^ 0x588FB82C37E3L;
        long l19 = l10 ^ 0x1F04163B744BL;
        long l20 = l10 ^ 0x2840B936528CL;
        long l21 = l10 ^ 0x48895BFA50A7L;
        CallSite callSite = StringDecryptor.a("r", (long)-3528749154462798865L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        if (this.a(objectArray2)) {
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l19;
            objectArray3[0] = qq_2;
            this.q(objectArray3);
            try {
                double d = aABB.minX;
                double d9 = aABB.minY;
                double d10 = aABB.minZ;
                double d11 = aABB.maxX;
                double d12 = aABB.maxY;
                double d13 = aABB.maxZ;
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = l11;
                objectArray4[0] = qq_2;
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l14;
                Object[] objectArray6 = new Object[11];
                objectArray6[10] = n;
                objectArray6[9] = Float.valueOf(f11);
                objectArray6[8] = l20;
                objectArray6[7] = Float.valueOf(f10);
                objectArray6[6] = qq_2.a(objectArray5);
                objectArray6[5] = d13;
                objectArray6[4] = d12;
                objectArray6[3] = d11;
                objectArray6[2] = d10;
                objectArray6[1] = d9;
                objectArray6[0] = d;
                this.c(objectArray4).j(objectArray6);
            }
            catch (Throwable throwable) {
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = l15;
                objectArray7[0] = qq_2;
                this.s(objectArray7);
                throw throwable;
            }
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = l15;
            objectArray8[0] = qq_2;
            this.s(objectArray8);
            return;
        }
        float f12 = f * f10;
        float f13 = f * f11;
        float f14 = f5 * f10;
        float f15 = f5 * f11;
        Object[] objectArray9 = new Object[9];
        objectArray9[8] = n;
        objectArray9[7] = Float.valueOf(f15);
        objectArray9[6] = Float.valueOf(f14);
        objectArray9[5] = Float.valueOf(f13);
        objectArray9[4] = Float.valueOf(f12);
        objectArray9[3] = dx_2;
        objectArray9[2] = l17;
        objectArray9[1] = qq_2;
        objectArray9[0] = aABB;
        gT2.d.g(objectArray9);
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l21;
        try {
            if (!dx_2.a(objectArray10)) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        qX qX2 = this;
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l13;
        if (!qX2.b(objectArray11)) return;
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l18;
        this.f(objectArray12);
        Object[] objectArray13 = new Object[11];
        objectArray13[10] = n;
        objectArray13[9] = Float.valueOf(f15);
        objectArray13[8] = Float.valueOf(f14);
        objectArray13[7] = qq_2;
        objectArray13[6] = aABB.maxZ;
        objectArray13[5] = l16;
        objectArray13[4] = aABB.maxY;
        objectArray13[3] = aABB.maxX;
        objectArray13[2] = aABB.minZ;
        objectArray13[1] = aABB.minY;
        objectArray13[0] = aABB.minX;
        qX.c.b.m(objectArray13);
    }

    public void p(Object[] objectArray) {
        qv_ qv_2 = (qv_)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = f ^ l) ^ 0x6A5CFC57EA0FL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = qv_2.b;
        this.q(objectArray2);
    }

    public void q(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                qq_ qq_2 = (qq_)objectArray[0];
                long l = (Long)objectArray[1];
                l = f ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)-423876959205662986L, (long)l);
                bl = qq_2 instanceof qs_;
                if (callSite == null) break block2;
                if (!bl) break block3;
                bl = true;
            }
            p8.a = bl;
        }
    }

    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        qv_ qv_2 = (qv_)objectArray[1];
        long l10 = (l = f ^ l) ^ 0x29500A4E266DL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = qv_2.b;
        this.s(objectArray2);
    }

    public void s(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                qq_ qq_2 = (qq_)objectArray[0];
                long l = (Long)objectArray[1];
                l = f ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)-839305328246009678L, (long)l);
                bl = qq_2 instanceof qs_;
                if (callSite == null) break block2;
                if (!bl) break block3;
                bl = false;
            }
            p8.a = bl;
        }
    }

    // removed duplicate method

    // removed duplicate method

    static {
        f = 92864824557906L;
        i = new HashMap(13);
        c = new qP();
        d = false;
        e = 0;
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

