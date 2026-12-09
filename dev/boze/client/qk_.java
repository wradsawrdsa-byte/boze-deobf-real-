/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dx_;
import dev.boze.client.lc_;
import dev.boze.client.p8;
import dev.boze.client.qU;
import dev.boze.client.qg_;
import dev.boze.client.qi_;
import dev.boze.client.qq_;
import dev.boze.client.qr_;
import dev.boze.client.qs_;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import dev.boze.client.u6;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class qk_ {
    public final p8 a;
    public final p8 b;
    public final p8 c;
    public final p8 d;
    public static final long e;
    public final boolean f;
    public final boolean g;
    private boolean h;
    private boolean i;
    private static final long j;
    private static final Map m;

    public qk_() {
        long l = j ^ 0x789241C9CE74L;
        long l10 = l ^ 0x6C4C9D1586DEL;
        this(false, l10, false);
    }

    public qk_(boolean bl, long l, boolean bl2) {
        this.h = false;
        this.i = false;
        this.f = bl;
        this.g = bl2;
        this.a = new p8(bl2 ? qg_.a : qg_.c);
        this.b = new p8(qg_.c);
        this.c = new p8(bl2 ? qg_.b : qg_.d);
        this.d = new p8(qg_.d);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l10 = (l = j ^ l) ^ 0x25E8B6298ECBL;
            CallSite callSite = StringDecryptor.a("r", (long)1070523473778176490L, (long)l);
            qk_ qk_2 = this;
            if (callSite == null) {
                try {
                    if (qk_2.h) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                this.a.d(objectArray2);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l10;
                this.b.d(objectArray3);
                qk_2 = this;
            }
            qk_2.h = true;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l10 = (l = j ^ l) ^ 0x857860D4A02L;
            CallSite callSite = StringDecryptor.a("r", (long)-3885921679131069149L, (long)l);
            qk_ qk_2 = this;
            if (callSite == null) {
                try {
                    if (qk_2.i) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                this.c.d(objectArray2);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l10;
                this.d.d(objectArray3);
                qk_2 = this;
            }
            qk_2.i = true;
        }
    }

    public void c(Object[] objectArray) {
        PoseStack poseStack = (PoseStack)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = j ^ l) ^ 0x3B29566DBF53L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l10;
        objectArray2[1] = Minecraft.getInstance().gameRenderer.mainRenderTarget();
        objectArray2[0] = poseStack;
        this.d(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        PoseStack poseStack = (PoseStack)objectArray[0];
        RenderTarget renderTarget = (RenderTarget)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x54A5884671BDL;
        long l12 = l10 ^ 0x61EAD1CC7EB2L;
        long l13 = l10 ^ 0xB3B05EB7165L;
        long l14 = l10 ^ 0x3CA00C567023L;
        long l15 = l10 ^ 0x449A2D07948CL;
        CallSite callSite = StringDecryptor.a("r", (long)7062818373662580021L, (long)l);
        boolean bl = this.h;
        if (callSite == null) {
            block9: {
                try {
                    if (!bl) break block9;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[5];
                objectArray2[4] = l15;
                objectArray2[3] = poseStack;
                objectArray2[2] = this.a;
                objectArray2[1] = this.a.a(new Object[0]);
                objectArray2[0] = renderTarget;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l11;
                qi_.b(objectArray2).a(objectArray3);
                Object[] objectArray4 = new Object[5];
                objectArray4[4] = l15;
                objectArray4[3] = poseStack;
                objectArray4[2] = this.b;
                objectArray4[1] = this.b.a(new Object[0]);
                objectArray4[0] = renderTarget;
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l11;
                qi_.b(objectArray4).a(objectArray5);
                this.h = false;
            }
            bl = this.i;
        }
        if (bl) {
            Object[] objectArray6 = new Object[5];
            objectArray6[4] = l15;
            objectArray6[3] = poseStack;
            objectArray6[2] = this.c;
            objectArray6[1] = this.c.a(new Object[0]);
            objectArray6[0] = renderTarget;
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l12;
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l13;
            Object[] objectArray9 = new Object[4];
            objectArray9[3] = qU.a(objectArray8);
            objectArray9[2] = l14;
            objectArray9[1] = qU.a(objectArray7);
            objectArray9[0] = "u_Texture";
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l11;
            qi_.b(objectArray6).f(objectArray9).a(objectArray10);
            Object[] objectArray11 = new Object[5];
            objectArray11[4] = l15;
            objectArray11[3] = poseStack;
            objectArray11[2] = this.d;
            objectArray11[1] = this.d.a(new Object[0]);
            objectArray11[0] = renderTarget;
            Object[] objectArray12 = new Object[1];
            objectArray12[0] = l12;
            Object[] objectArray13 = new Object[1];
            objectArray13[0] = l13;
            Object[] objectArray14 = new Object[4];
            objectArray14[3] = qU.a(objectArray13);
            objectArray14[2] = l14;
            objectArray14[1] = qU.a(objectArray12);
            objectArray14[0] = "u_Texture";
            Object[] objectArray15 = new Object[1];
            objectArray15[0] = l11;
            qi_.b(objectArray11).f(objectArray14).a(objectArray15);
            this.i = false;
        }
    }

    public void e(Object[] objectArray) {
        AABB aABB = (AABB)objectArray[0];
        long l = (Long)objectArray[1];
        qv_ qv_2 = (qv_)objectArray[2];
        long l10 = (l = j ^ l) ^ 0x44AF9414A2B7L;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = 0;
        objectArray2[3] = dx_.Full;
        objectArray2[2] = l10;
        objectArray2[1] = qv_2;
        objectArray2[0] = aABB;
        this.f(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void f(Object[] objectArray) {
        AABB aABB = (AABB)objectArray[0];
        qv_ qv_2 = (qv_)objectArray[1];
        long l = (Long)objectArray[2];
        dx_ dx_2 = (dx_)((Object)objectArray[3]);
        int n = (Integer)objectArray[4];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x2C5808423415L;
        long l12 = l10 ^ 0xF9F6823202L;
        long l13 = l10 ^ 0x44A061FCC347L;
        long l14 = l10 ^ 0x27A6E1DCCBBL;
        double d = aABB.minX;
        double d9 = aABB.minY;
        CallSite callSite = StringDecryptor.a("r", (long)5823726401015820259L, (long)l);
        double d10 = aABB.minZ;
        double d11 = aABB.maxX;
        double d12 = aABB.maxY;
        double d13 = aABB.maxZ;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        boolean bl = dx_2.b(objectArray2);
        if (callSite == null) {
            block7: {
                try {
                    if (!bl) break block7;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[9];
                objectArray3[8] = n;
                objectArray3[7] = qv_2;
                objectArray3[6] = l13;
                objectArray3[5] = d13;
                objectArray3[4] = d12;
                objectArray3[3] = d11;
                objectArray3[2] = d10;
                objectArray3[1] = d9;
                objectArray3[0] = d;
                this.h(objectArray3);
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l14;
            bl = dx_2.a(objectArray4);
        }
        if (!bl) return;
        Object[] objectArray5 = new Object[9];
        objectArray5[8] = n;
        objectArray5[7] = qv_2;
        objectArray5[6] = d13;
        objectArray5[5] = d12;
        objectArray5[4] = d11;
        objectArray5[3] = d10;
        objectArray5[2] = d9;
        objectArray5[1] = l11;
        objectArray5[0] = d;
        this.k(objectArray5);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void g(Object[] objectArray) {
        AABB aABB = (AABB)objectArray[0];
        qq_ qq_2 = (qq_)objectArray[1];
        long l = (Long)objectArray[2];
        dx_ dx_2 = (dx_)((Object)objectArray[3]);
        float f = ((Float)objectArray[4]).floatValue();
        float f5 = ((Float)objectArray[5]).floatValue();
        float f10 = ((Float)objectArray[6]).floatValue();
        float f11 = ((Float)objectArray[7]).floatValue();
        int n = (Integer)objectArray[8];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x112539EBFE27L;
        long l12 = l10 ^ 0x113AC576DAF5L;
        long l13 = l10 ^ 0x736F43B802B5L;
        long l14 = l10 ^ 0x13A6A174009EL;
        double d = aABB.minX;
        double d9 = aABB.minY;
        double d10 = aABB.minZ;
        double d11 = aABB.maxX;
        CallSite callSite = StringDecryptor.a("r", (long)-7136206966888242234L, (long)l);
        double d12 = aABB.maxY;
        double d13 = aABB.maxZ;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        boolean bl = dx_2.b(objectArray2);
        if (callSite == null) {
            block7: {
                try {
                    if (!bl) break block7;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[11];
                objectArray3[10] = n;
                objectArray3[9] = Float.valueOf(f5);
                objectArray3[8] = l13;
                objectArray3[7] = Float.valueOf(f);
                objectArray3[6] = qq_2;
                objectArray3[5] = d13;
                objectArray3[4] = d12;
                objectArray3[3] = d11;
                objectArray3[2] = d10;
                objectArray3[1] = d9;
                objectArray3[0] = d;
                this.j(objectArray3);
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l14;
            bl = dx_2.a(objectArray4);
        }
        if (!bl) return;
        Object[] objectArray5 = new Object[11];
        objectArray5[10] = n;
        objectArray5[9] = Float.valueOf(f11);
        objectArray5[8] = Float.valueOf(f10);
        objectArray5[7] = qq_2;
        objectArray5[6] = d13;
        objectArray5[5] = l12;
        objectArray5[4] = d12;
        objectArray5[3] = d11;
        objectArray5[2] = d10;
        objectArray5[1] = d9;
        objectArray5[0] = d;
        this.m(objectArray5);
    }

    public void h(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        double d10 = (Double)objectArray[2];
        double d11 = (Double)objectArray[3];
        double d12 = (Double)objectArray[4];
        double d13 = (Double)objectArray[5];
        long l = (Long)objectArray[6];
        qv_ qv_2 = (qv_)objectArray[7];
        int n = (Integer)objectArray[8];
        long l10 = (l = j ^ l) ^ 0x64B943B54E90L;
        Object[] objectArray2 = new Object[10];
        objectArray2[9] = n;
        objectArray2[8] = Float.valueOf(qv_2.c);
        objectArray2[7] = qv_2.b;
        objectArray2[6] = d13;
        objectArray2[5] = d12;
        objectArray2[4] = d11;
        objectArray2[3] = d10;
        objectArray2[2] = l10;
        objectArray2[1] = d9;
        objectArray2[0] = d;
        this.i(objectArray2);
    }

    public void i(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        double d10 = (Double)objectArray[3];
        double d11 = (Double)objectArray[4];
        double d12 = (Double)objectArray[5];
        double d13 = (Double)objectArray[6];
        qq_ qq_2 = (qq_)objectArray[7];
        float f = ((Float)objectArray[8]).floatValue();
        int n = (Integer)objectArray[9];
        long l10 = (l = j ^ l) ^ 0x42AAAE984347L;
        Object[] objectArray2 = new Object[11];
        objectArray2[10] = n;
        objectArray2[9] = Float.valueOf(f);
        objectArray2[8] = l10;
        objectArray2[7] = Float.valueOf(f);
        objectArray2[6] = qq_2;
        objectArray2[5] = d13;
        objectArray2[4] = d12;
        objectArray2[3] = d11;
        objectArray2[2] = d10;
        objectArray2[1] = d9;
        objectArray2[0] = d;
        this.j(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void j(Object[] objectArray) {
        qq_ qq_2;
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        double d10 = (Double)objectArray[2];
        double d11 = (Double)objectArray[3];
        double d12 = (Double)objectArray[4];
        double d13 = (Double)objectArray[5];
        qq_ qq_3 = (qq_)objectArray[6];
        float f = ((Float)objectArray[7]).floatValue();
        long l = (Long)objectArray[8];
        float f5 = ((Float)objectArray[9]).floatValue();
        int n = (Integer)objectArray[10];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x2990970E9099L;
        long l12 = l10 ^ 0x74A4C1AA1EB2L;
        long l13 = l10 ^ 0x42FA72A5450L;
        long l14 = l10 ^ 0x3F86FB24A5D7L;
        int n10 = (int)(l14 >>> 48);
        int n11 = (int)(l14 << 16 >>> 32);
        int n12 = (int)(l14 << 48 >>> 48);
        CallSite callSite = StringDecryptor.a("r", (long)-6393688364188542860L, (long)l);
        if (qq_3 instanceof qs_) {
            qs_ qs_2 = (qs_)qq_3;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l13;
            this.b(objectArray2);
            Object[] objectArray3 = new Object[14];
            objectArray3[13] = n;
            objectArray3[12] = Float.valueOf(f5);
            objectArray3[11] = (int)((short)n12);
            objectArray3[10] = Float.valueOf(f);
            objectArray3[9] = qs_2;
            objectArray3[8] = d13;
            objectArray3[7] = d12;
            objectArray3[6] = d11;
            objectArray3[5] = d10;
            objectArray3[4] = d9;
            objectArray3[3] = n11;
            objectArray3[2] = d;
            objectArray3[1] = (int)((char)n10);
            objectArray3[0] = this.c;
            this.s(objectArray3);
            return;
        }
        if (qq_3 instanceof qr_) {
            qr_ qr_2 = (qr_)qq_3;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l11;
            this.a(objectArray4);
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l12;
            Object[] objectArray6 = new Object[14];
            objectArray6[13] = n;
            objectArray6[12] = Float.valueOf(f5);
            objectArray6[11] = (int)((short)n12);
            objectArray6[10] = Float.valueOf(f);
            objectArray6[9] = qr_2.a(objectArray5);
            objectArray6[8] = d13;
            objectArray6[7] = d12;
            objectArray6[6] = d11;
            objectArray6[5] = d10;
            objectArray6[4] = d9;
            objectArray6[3] = n11;
            objectArray6[2] = d;
            objectArray6[1] = (int)((char)n10);
            objectArray6[0] = this.a;
            this.s(objectArray6);
            return;
        }
        try {
            qq_2 = qq_3;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!(qq_2 instanceof qt_)) return;
        qt_ qt_2 = (qt_)qq_3;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l11;
        this.a(objectArray7);
        Object[] objectArray8 = new Object[14];
        objectArray8[13] = n;
        objectArray8[12] = Float.valueOf(f5);
        objectArray8[11] = (int)((short)n12);
        objectArray8[10] = Float.valueOf(f);
        objectArray8[9] = qt_2;
        objectArray8[8] = d13;
        objectArray8[7] = d12;
        objectArray8[6] = d11;
        objectArray8[5] = d10;
        objectArray8[4] = d9;
        objectArray8[3] = n11;
        objectArray8[2] = d;
        objectArray8[1] = (int)((char)n10);
        objectArray8[0] = this.a;
        this.s(objectArray8);
    }

    public void k(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        double d9 = (Double)objectArray[2];
        double d10 = (Double)objectArray[3];
        double d11 = (Double)objectArray[4];
        double d12 = (Double)objectArray[5];
        double d13 = (Double)objectArray[6];
        qv_ qv_2 = (qv_)objectArray[7];
        int n = (Integer)objectArray[8];
        long l10 = (l = j ^ l) ^ 0x739437424E64L;
        Object[] objectArray2 = new Object[10];
        objectArray2[9] = n;
        objectArray2[8] = Float.valueOf(qv_2.d);
        objectArray2[7] = qv_2.b;
        objectArray2[6] = l10;
        objectArray2[5] = d13;
        objectArray2[4] = d12;
        objectArray2[3] = d11;
        objectArray2[2] = d10;
        objectArray2[1] = d9;
        objectArray2[0] = d;
        this.l(objectArray2);
    }

    public void l(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        double d10 = (Double)objectArray[2];
        double d11 = (Double)objectArray[3];
        double d12 = (Double)objectArray[4];
        double d13 = (Double)objectArray[5];
        long l = (Long)objectArray[6];
        qq_ qq_2 = (qq_)objectArray[7];
        float f = ((Float)objectArray[8]).floatValue();
        int n = (Integer)objectArray[9];
        long l10 = (l = j ^ l) ^ 0x5F2A351F6CA1L;
        Object[] objectArray2 = new Object[11];
        objectArray2[10] = n;
        objectArray2[9] = Float.valueOf(f);
        objectArray2[8] = Float.valueOf(f);
        objectArray2[7] = qq_2;
        objectArray2[6] = d13;
        objectArray2[5] = l10;
        objectArray2[4] = d12;
        objectArray2[3] = d11;
        objectArray2[2] = d10;
        objectArray2[1] = d9;
        objectArray2[0] = d;
        this.m(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void m(Object[] objectArray) {
        qq_ qq_2;
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        double d10 = (Double)objectArray[2];
        double d11 = (Double)objectArray[3];
        double d12 = (Double)objectArray[4];
        long l = (Long)objectArray[5];
        double d13 = (Double)objectArray[6];
        qq_ qq_3 = (qq_)objectArray[7];
        float f = ((Float)objectArray[8]).floatValue();
        float f5 = ((Float)objectArray[9]).floatValue();
        int n = (Integer)objectArray[10];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x1E951C95317DL;
        long l12 = l10 ^ 0x4BC511C048D9L;
        long l13 = l10 ^ 0x16F14764C6F2L;
        long l14 = l10 ^ 0x667A21E48C10L;
        CallSite callSite = StringDecryptor.a("r", (long)9152840682282450996L, (long)l);
        if (qq_3 instanceof qs_) {
            qs_ qs_2 = (qs_)qq_3;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l14;
            this.b(objectArray2);
            Object[] objectArray3 = new Object[12];
            objectArray3[11] = n;
            objectArray3[10] = Float.valueOf(f5);
            objectArray3[9] = Float.valueOf(f);
            objectArray3[8] = qs_2;
            objectArray3[7] = d13;
            objectArray3[6] = d12;
            objectArray3[5] = l11;
            objectArray3[4] = d11;
            objectArray3[3] = d10;
            objectArray3[2] = d9;
            objectArray3[1] = d;
            objectArray3[0] = this.d;
            this.t(objectArray3);
            return;
        }
        if (qq_3 instanceof qr_) {
            qr_ qr_2 = (qr_)qq_3;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l12;
            this.a(objectArray4);
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l13;
            Object[] objectArray6 = new Object[12];
            objectArray6[11] = n;
            objectArray6[10] = Float.valueOf(f5);
            objectArray6[9] = Float.valueOf(f);
            objectArray6[8] = qr_2.a(objectArray5);
            objectArray6[7] = d13;
            objectArray6[6] = d12;
            objectArray6[5] = l11;
            objectArray6[4] = d11;
            objectArray6[3] = d10;
            objectArray6[2] = d9;
            objectArray6[1] = d;
            objectArray6[0] = this.b;
            this.t(objectArray6);
            return;
        }
        try {
            qq_2 = qq_3;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!(qq_2 instanceof qt_)) return;
        qt_ qt_2 = (qt_)qq_3;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l12;
        this.a(objectArray7);
        Object[] objectArray8 = new Object[12];
        objectArray8[11] = n;
        objectArray8[10] = Float.valueOf(f5);
        objectArray8[9] = Float.valueOf(f);
        objectArray8[8] = qt_2;
        objectArray8[7] = d13;
        objectArray8[6] = d12;
        objectArray8[5] = l11;
        objectArray8[4] = d11;
        objectArray8[3] = d10;
        objectArray8[2] = d9;
        objectArray8[1] = d;
        objectArray8[0] = this.b;
        this.t(objectArray8);
    }

    public void n(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        double d10 = (Double)objectArray[2];
        double d11 = (Double)objectArray[3];
        double d12 = (Double)objectArray[4];
        double d13 = (Double)objectArray[5];
        qv_ qv_2 = (qv_)objectArray[6];
        long l = (Long)objectArray[7];
        long l10 = (l = j ^ l) ^ 0x5281D0186232L;
        Object[] objectArray2 = new Object[10];
        objectArray2[9] = Float.valueOf(qv_2.c);
        objectArray2[8] = Float.valueOf(qv_2.c);
        objectArray2[7] = qv_2.b;
        objectArray2[6] = d13;
        objectArray2[5] = l10;
        objectArray2[4] = d12;
        objectArray2[3] = d11;
        objectArray2[2] = d10;
        objectArray2[1] = d9;
        objectArray2[0] = d;
        this.p(objectArray2);
    }

    public void o(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        Vec3 vec32 = (Vec3)objectArray[1];
        long l = (Long)objectArray[2];
        qv_ qv_2 = (qv_)objectArray[3];
        long l10 = (l = j ^ l) ^ 0x313D08D1F718L;
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = l10;
        objectArray2[6] = qv_2;
        objectArray2[5] = vec32.z;
        objectArray2[4] = vec32.y;
        objectArray2[3] = vec32.x;
        objectArray2[2] = vec3.z;
        objectArray2[1] = vec3.y;
        objectArray2[0] = vec3.x;
        this.n(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void p(Object[] objectArray) {
        qq_ qq_2;
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        double d10 = (Double)objectArray[2];
        double d11 = (Double)objectArray[3];
        double d12 = (Double)objectArray[4];
        long l = (Long)objectArray[5];
        double d13 = (Double)objectArray[6];
        qq_ qq_3 = (qq_)objectArray[7];
        float f = ((Float)objectArray[8]).floatValue();
        float f5 = ((Float)objectArray[9]).floatValue();
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x3C922B3E9F4CL;
        long l12 = l10 ^ 0x2942EFED7716L;
        long l13 = l10 ^ 0x61A67D9A1167L;
        long l14 = l10 ^ 0x112D1B1A5B85L;
        long l15 = l10 ^ 0x734FE6FB09D0L;
        CallSite callSite = StringDecryptor.a("r", (long)-6300505863651174495L, (long)l);
        if (qq_3 instanceof qs_) {
            qs_ qs_2 = (qs_)qq_3;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l14;
            this.b(objectArray2);
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l12;
            this.d.h(objectArray3);
            Object[] objectArray4 = new Object[11];
            objectArray4[10] = Float.valueOf(f5);
            objectArray4[9] = Float.valueOf(f);
            objectArray4[8] = qs_2;
            objectArray4[7] = l15;
            objectArray4[6] = d13;
            objectArray4[5] = d12;
            objectArray4[4] = d11;
            objectArray4[3] = d10;
            objectArray4[2] = d9;
            objectArray4[1] = d;
            objectArray4[0] = this.d;
            this.v(objectArray4);
            return;
        }
        if (qq_3 instanceof qr_) {
            qr_ qr_2 = (qr_)qq_3;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l11;
            this.a(objectArray5);
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l12;
            this.b.h(objectArray6);
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l13;
            Object[] objectArray8 = new Object[11];
            objectArray8[10] = Float.valueOf(f5);
            objectArray8[9] = Float.valueOf(f);
            objectArray8[8] = qr_2.a(objectArray7);
            objectArray8[7] = l15;
            objectArray8[6] = d13;
            objectArray8[5] = d12;
            objectArray8[4] = d11;
            objectArray8[3] = d10;
            objectArray8[2] = d9;
            objectArray8[1] = d;
            objectArray8[0] = this.b;
            this.v(objectArray8);
            return;
        }
        try {
            qq_2 = qq_3;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!(qq_2 instanceof qt_)) return;
        qt_ qt_2 = (qt_)qq_3;
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l11;
        this.a(objectArray9);
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l12;
        this.b.h(objectArray10);
        Object[] objectArray11 = new Object[11];
        objectArray11[10] = Float.valueOf(f5);
        objectArray11[9] = Float.valueOf(f);
        objectArray11[8] = qt_2;
        objectArray11[7] = l15;
        objectArray11[6] = d13;
        objectArray11[5] = d12;
        objectArray11[4] = d11;
        objectArray11[3] = d10;
        objectArray11[2] = d9;
        objectArray11[1] = d;
        objectArray11[0] = this.b;
        this.v(objectArray11);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void q(Object[] objectArray) {
        qq_ qq_2;
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        double d10 = (Double)objectArray[2];
        double d11 = (Double)objectArray[3];
        double d12 = (Double)objectArray[4];
        double d13 = (Double)objectArray[5];
        double d14 = (Double)objectArray[6];
        double d15 = (Double)objectArray[7];
        long l = (Long)objectArray[8];
        double d16 = (Double)objectArray[9];
        qq_ qq_3 = (qq_)objectArray[10];
        float f = ((Float)objectArray[11]).floatValue();
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x47079062F826L;
        long l12 = l10 ^ 0x1A33C6C6760DL;
        long l13 = l10 ^ 0x6AB8A0463CEFL;
        long l14 = l10 ^ 0x1DAD5E6F323FL;
        CallSite callSite = StringDecryptor.a("r", (long)-3460346875057393461L, (long)l);
        if (qq_3 instanceof qs_) {
            qs_ qs_2 = (qs_)qq_3;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l13;
            this.b(objectArray2);
            Object[] objectArray3 = new Object[13];
            objectArray3[12] = Float.valueOf(f);
            objectArray3[11] = qs_2;
            objectArray3[10] = d16;
            objectArray3[9] = d15;
            objectArray3[8] = d14;
            objectArray3[7] = d13;
            objectArray3[6] = d12;
            objectArray3[5] = d11;
            objectArray3[4] = d10;
            objectArray3[3] = d9;
            objectArray3[2] = l14;
            objectArray3[1] = d;
            objectArray3[0] = this.c;
            this.r(objectArray3);
            return;
        }
        if (qq_3 instanceof qr_) {
            qr_ qr_2 = (qr_)qq_3;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l11;
            this.a(objectArray4);
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l12;
            Object[] objectArray6 = new Object[13];
            objectArray6[12] = Float.valueOf(f);
            objectArray6[11] = qr_2.a(objectArray5);
            objectArray6[10] = d16;
            objectArray6[9] = d15;
            objectArray6[8] = d14;
            objectArray6[7] = d13;
            objectArray6[6] = d12;
            objectArray6[5] = d11;
            objectArray6[4] = d10;
            objectArray6[3] = d9;
            objectArray6[2] = l14;
            objectArray6[1] = d;
            objectArray6[0] = this.a;
            this.r(objectArray6);
            return;
        }
        try {
            qq_2 = qq_3;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!(qq_2 instanceof qt_)) return;
        qt_ qt_2 = (qt_)qq_3;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l11;
        this.a(objectArray7);
        Object[] objectArray8 = new Object[13];
        objectArray8[12] = Float.valueOf(f);
        objectArray8[11] = qt_2;
        objectArray8[10] = d16;
        objectArray8[9] = d15;
        objectArray8[8] = d14;
        objectArray8[7] = d13;
        objectArray8[6] = d12;
        objectArray8[5] = d11;
        objectArray8[4] = d10;
        objectArray8[3] = d9;
        objectArray8[2] = l14;
        objectArray8[1] = d;
        objectArray8[0] = this.a;
        this.r(objectArray8);
    }

    private void r(Object[] objectArray) {
        p8 p82 = (p8)objectArray[0];
        double d = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        double d9 = (Double)objectArray[3];
        double d10 = (Double)objectArray[4];
        double d11 = (Double)objectArray[5];
        double d12 = (Double)objectArray[6];
        double d13 = (Double)objectArray[7];
        double d14 = (Double)objectArray[8];
        double d15 = (Double)objectArray[9];
        double d16 = (Double)objectArray[10];
        qq_ qq_2 = (qq_)objectArray[11];
        float f = ((Float)objectArray[12]).floatValue();
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x5AF505273C2BL;
        long l12 = l10 ^ 0x2BD49359927FL;
        long l13 = l10 ^ 0x632DAA1A7D35L;
        long l14 = l10 ^ 0x7D7049E5134FL;
        long l15 = l10 ^ 0x367DB172CE3CL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l13;
        qt_ qt_2 = qq_2.a(objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l15;
        objectArray3[1] = 3;
        objectArray3[0] = 3;
        p82.i(objectArray3);
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = d10;
        objectArray4[2] = d9;
        objectArray4[1] = d;
        objectArray4[0] = l11;
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = l14;
        objectArray5[1] = Float.valueOf(f);
        objectArray5[0] = qt_2;
        int n = p82.a(objectArray4).e(objectArray5).a(new Object[0]);
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = d13;
        objectArray6[2] = d12;
        objectArray6[1] = d11;
        objectArray6[0] = l11;
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = l14;
        objectArray7[1] = Float.valueOf(f);
        objectArray7[0] = qt_2;
        int n10 = p82.a(objectArray6).e(objectArray7).a(new Object[0]);
        Object[] objectArray8 = new Object[4];
        objectArray8[3] = d16;
        objectArray8[2] = d15;
        objectArray8[1] = d14;
        objectArray8[0] = l11;
        Object[] objectArray9 = new Object[3];
        objectArray9[2] = l14;
        objectArray9[1] = Float.valueOf(f);
        objectArray9[0] = qt_2;
        int n11 = p82.a(objectArray8).e(objectArray9).a(new Object[0]);
        Object[] objectArray10 = new Object[4];
        objectArray10[3] = l12;
        objectArray10[2] = n11;
        objectArray10[1] = n10;
        objectArray10[0] = n;
        p82.c(objectArray10);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void s(Object[] objectArray) {
        long l;
        block25: {
            int n;
            int n10;
            int n11;
            int n12;
            int n13;
            int n14;
            int n15;
            int n16;
            long l10;
            long l11;
            int n17;
            p8 p82;
            block24: {
                p82 = (p8)objectArray[0];
                int n18 = (Integer)objectArray[1];
                double d = (Double)objectArray[2];
                int n19 = (Integer)objectArray[3];
                double d9 = (Double)objectArray[4];
                double d10 = (Double)objectArray[5];
                double d11 = (Double)objectArray[6];
                double d12 = (Double)objectArray[7];
                double d13 = (Double)objectArray[8];
                qq_ qq_2 = (qq_)objectArray[9];
                float f = ((Float)objectArray[10]).floatValue();
                int n20 = (Integer)objectArray[11];
                float f5 = ((Float)objectArray[12]).floatValue();
                n17 = (Integer)objectArray[13];
                long l12 = l = ((long)n18 << 48 | (long)n19 << 32 >>> 16 | (long)n20 << 48 >>> 48) ^ j;
                long l13 = l12 ^ 0x1649A700C37CL;
                l11 = l12 ^ 0x298C61A1D767L;
                long l14 = l12 ^ 0x2F91083D8262L;
                long l15 = l12 ^ 0x31CCEBC2EC18L;
                long l16 = l12 ^ 0x7AC11355316BL;
                l10 = l12 ^ 0x4AC2B020B5E7L;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l14;
                qt_ qt_2 = qq_2.a(objectArray2);
                CallSite callSite = StringDecryptor.a("r", (long)4293431807047222436L, (long)l);
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = l16;
                objectArray3[1] = 36;
                objectArray3[0] = 8;
                p82.i(objectArray3);
                Object[] objectArray4 = new Object[4];
                objectArray4[3] = d10;
                objectArray4[2] = d9;
                objectArray4[1] = d;
                objectArray4[0] = l13;
                Object[] objectArray5 = new Object[3];
                objectArray5[2] = l15;
                objectArray5[1] = Float.valueOf(f5);
                objectArray5[0] = qt_2;
                n16 = p82.a(objectArray4).e(objectArray5).a(new Object[0]);
                Object[] objectArray6 = new Object[4];
                objectArray6[3] = d13;
                objectArray6[2] = d9;
                objectArray6[1] = d;
                objectArray6[0] = l13;
                Object[] objectArray7 = new Object[3];
                objectArray7[2] = l15;
                objectArray7[1] = Float.valueOf(f5);
                objectArray7[0] = qt_2;
                n15 = p82.a(objectArray6).e(objectArray7).a(new Object[0]);
                Object[] objectArray8 = new Object[4];
                objectArray8[3] = d10;
                objectArray8[2] = d9;
                objectArray8[1] = d11;
                objectArray8[0] = l13;
                Object[] objectArray9 = new Object[3];
                objectArray9[2] = l15;
                objectArray9[1] = Float.valueOf(f5);
                objectArray9[0] = qt_2;
                n14 = p82.a(objectArray8).e(objectArray9).a(new Object[0]);
                Object[] objectArray10 = new Object[4];
                objectArray10[3] = d13;
                objectArray10[2] = d9;
                objectArray10[1] = d11;
                objectArray10[0] = l13;
                Object[] objectArray11 = new Object[3];
                objectArray11[2] = l15;
                objectArray11[1] = Float.valueOf(f5);
                objectArray11[0] = qt_2;
                n13 = p82.a(objectArray10).e(objectArray11).a(new Object[0]);
                Object[] objectArray12 = new Object[4];
                objectArray12[3] = d10;
                objectArray12[2] = d12;
                objectArray12[1] = d;
                objectArray12[0] = l13;
                Object[] objectArray13 = new Object[3];
                objectArray13[2] = l15;
                objectArray13[1] = Float.valueOf(f);
                objectArray13[0] = qt_2;
                n12 = p82.a(objectArray12).e(objectArray13).a(new Object[0]);
                Object[] objectArray14 = new Object[4];
                objectArray14[3] = d13;
                objectArray14[2] = d12;
                objectArray14[1] = d;
                objectArray14[0] = l13;
                Object[] objectArray15 = new Object[3];
                objectArray15[2] = l15;
                objectArray15[1] = Float.valueOf(f);
                objectArray15[0] = qt_2;
                n11 = p82.a(objectArray14).e(objectArray15).a(new Object[0]);
                Object[] objectArray16 = new Object[4];
                objectArray16[3] = d10;
                objectArray16[2] = d12;
                objectArray16[1] = d11;
                objectArray16[0] = l13;
                Object[] objectArray17 = new Object[3];
                objectArray17[2] = l15;
                objectArray17[1] = Float.valueOf(f);
                objectArray17[0] = qt_2;
                n10 = p82.a(objectArray16).e(objectArray17).a(new Object[0]);
                Object[] objectArray18 = new Object[4];
                objectArray18[3] = d13;
                objectArray18[2] = d12;
                objectArray18[1] = d11;
                objectArray18[0] = l13;
                Object[] objectArray19 = new Object[3];
                objectArray19[2] = l15;
                objectArray19[1] = Float.valueOf(f);
                objectArray19[0] = qt_2;
                n = p82.a(objectArray18).e(objectArray19).a(new Object[0]);
                try {
                    if (n17 != 0) break block24;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray20 = new Object[5];
                objectArray20[4] = n12;
                objectArray20[3] = n11;
                objectArray20[2] = n15;
                objectArray20[1] = l11;
                objectArray20[0] = n16;
                p82.b(objectArray20);
                Object[] objectArray21 = new Object[5];
                objectArray21[4] = n13;
                objectArray21[3] = n;
                objectArray21[2] = n10;
                objectArray21[1] = l11;
                objectArray21[0] = n14;
                p82.b(objectArray21);
                Object[] objectArray22 = new Object[5];
                objectArray22[4] = n14;
                objectArray22[3] = n10;
                objectArray22[2] = n12;
                objectArray22[1] = l11;
                objectArray22[0] = n16;
                p82.b(objectArray22);
                Object[] objectArray23 = new Object[5];
                objectArray23[4] = n11;
                objectArray23[3] = n;
                objectArray23[2] = n13;
                objectArray23[1] = l11;
                objectArray23[0] = n15;
                p82.b(objectArray23);
                Object[] objectArray24 = new Object[5];
                objectArray24[4] = n15;
                objectArray24[3] = n13;
                objectArray24[2] = n14;
                objectArray24[1] = l11;
                objectArray24[0] = n16;
                p82.b(objectArray24);
                Object[] objectArray25 = new Object[5];
                objectArray25[4] = n10;
                objectArray25[3] = n;
                objectArray25[2] = n11;
                objectArray25[1] = l11;
                objectArray25[0] = n12;
                p82.b(objectArray25);
                break block25;
            }
            Object[] objectArray26 = new Object[3];
            objectArray26[2] = 32;
            objectArray26[1] = n17;
            objectArray26[0] = l10;
            if (u6.a(objectArray26)) {
                Object[] objectArray27 = new Object[5];
                objectArray27[4] = n12;
                objectArray27[3] = n11;
                objectArray27[2] = n15;
                objectArray27[1] = l11;
                objectArray27[0] = n16;
                p82.b(objectArray27);
            }
            Object[] objectArray28 = new Object[3];
            objectArray28[2] = 64;
            objectArray28[1] = n17;
            objectArray28[0] = l10;
            if (u6.a(objectArray28)) {
                Object[] objectArray29 = new Object[5];
                objectArray29[4] = n13;
                objectArray29[3] = n;
                objectArray29[2] = n10;
                objectArray29[1] = l11;
                objectArray29[0] = n14;
                p82.b(objectArray29);
            }
            Object[] objectArray30 = new Object[3];
            objectArray30[2] = 8;
            objectArray30[1] = n17;
            objectArray30[0] = l10;
            if (u6.a(objectArray30)) {
                Object[] objectArray31 = new Object[5];
                objectArray31[4] = n14;
                objectArray31[3] = n10;
                objectArray31[2] = n12;
                objectArray31[1] = l11;
                objectArray31[0] = n16;
                p82.b(objectArray31);
            }
            Object[] objectArray32 = new Object[3];
            objectArray32[2] = 16;
            objectArray32[1] = n17;
            objectArray32[0] = l10;
            if (u6.a(objectArray32)) {
                Object[] objectArray33 = new Object[5];
                objectArray33[4] = n11;
                objectArray33[3] = n;
                objectArray33[2] = n13;
                objectArray33[1] = l11;
                objectArray33[0] = n15;
                p82.b(objectArray33);
            }
            Object[] objectArray34 = new Object[3];
            objectArray34[2] = 4;
            objectArray34[1] = n17;
            objectArray34[0] = l10;
            if (u6.a(objectArray34)) {
                Object[] objectArray35 = new Object[5];
                objectArray35[4] = n15;
                objectArray35[3] = n13;
                objectArray35[2] = n14;
                objectArray35[1] = l11;
                objectArray35[0] = n16;
                p82.b(objectArray35);
            }
            Object[] objectArray36 = new Object[3];
            objectArray36[2] = 2;
            objectArray36[1] = n17;
            objectArray36[0] = l10;
            if (u6.a(objectArray36)) {
                Object[] objectArray37 = new Object[5];
                objectArray37[4] = n10;
                objectArray37[3] = n;
                objectArray37[2] = n11;
                objectArray37[1] = l11;
                objectArray37[0] = n12;
                p82.b(objectArray37);
            }
        }
        if (StringDecryptor.a("r", (long)4200271047881580994L, (long)l) == false) return;
        StringDecryptor.a("r", "Jo8Aeb", (long)4264808544835713125L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void t(Object[] objectArray) {
        p8 p82 = (p8)objectArray[0];
        double d = (Double)objectArray[1];
        double d9 = (Double)objectArray[2];
        double d10 = (Double)objectArray[3];
        double d11 = (Double)objectArray[4];
        long l = (Long)objectArray[5];
        double d12 = (Double)objectArray[6];
        double d13 = (Double)objectArray[7];
        qq_ qq_2 = (qq_)objectArray[8];
        float f = ((Float)objectArray[9]).floatValue();
        float f5 = ((Float)objectArray[10]).floatValue();
        int n = (Integer)objectArray[11];
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x4A58F524D1A7L;
        long l12 = l10 ^ 0x6CD76942CE88L;
        long l13 = l10 ^ 0x984D15FF90DL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        qt_ qt_2 = qq_2.a(objectArray2);
        CallSite callSite = StringDecryptor.a("r", (long)8610625465936676942L, (long)l);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = 32;
        objectArray3[1] = n;
        objectArray3[0] = l13;
        boolean bl = u6.a(objectArray3);
        if (callSite == null) {
            block139: {
                try {
                    if (!bl) break block139;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = 8;
                objectArray4[1] = n;
                objectArray4[0] = l13;
                boolean bl2 = u6.a(objectArray4);
                if (!bl2) break block139;
                Object[] objectArray5 = new Object[12];
                objectArray5[11] = Float.valueOf(f);
                objectArray5[10] = Float.valueOf(f5);
                objectArray5[9] = qt_2;
                objectArray5[8] = qt_2;
                objectArray5[7] = l11;
                objectArray5[6] = d10;
                objectArray5[5] = d12;
                objectArray5[4] = d;
                objectArray5[3] = d10;
                objectArray5[2] = d9;
                objectArray5[1] = d;
                objectArray5[0] = p82;
                this.x(objectArray5);
            }
            Object[] objectArray6 = new Object[3];
            objectArray6[2] = 32;
            objectArray6[1] = n;
            objectArray6[0] = l13;
            bl = u6.a(objectArray6);
        }
        if (callSite == null) {
            block140: {
                try {
                    if (!bl) break block140;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray7 = new Object[3];
                objectArray7[2] = 16;
                objectArray7[1] = n;
                objectArray7[0] = l13;
                boolean bl3 = u6.a(objectArray7);
                if (!bl3) break block140;
                Object[] objectArray8 = new Object[12];
                objectArray8[11] = Float.valueOf(f);
                objectArray8[10] = Float.valueOf(f5);
                objectArray8[9] = qt_2;
                objectArray8[8] = qt_2;
                objectArray8[7] = l11;
                objectArray8[6] = d13;
                objectArray8[5] = d12;
                objectArray8[4] = d;
                objectArray8[3] = d13;
                objectArray8[2] = d9;
                objectArray8[1] = d;
                objectArray8[0] = p82;
                this.x(objectArray8);
            }
            Object[] objectArray9 = new Object[3];
            objectArray9[2] = 64;
            objectArray9[1] = n;
            objectArray9[0] = l13;
            bl = u6.a(objectArray9);
        }
        if (callSite == null) {
            block141: {
                try {
                    if (!bl) break block141;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray10 = new Object[3];
                objectArray10[2] = 8;
                objectArray10[1] = n;
                objectArray10[0] = l13;
                boolean bl4 = u6.a(objectArray10);
                if (!bl4) break block141;
                Object[] objectArray11 = new Object[12];
                objectArray11[11] = Float.valueOf(f);
                objectArray11[10] = Float.valueOf(f5);
                objectArray11[9] = qt_2;
                objectArray11[8] = qt_2;
                objectArray11[7] = l11;
                objectArray11[6] = d10;
                objectArray11[5] = d12;
                objectArray11[4] = d11;
                objectArray11[3] = d10;
                objectArray11[2] = d9;
                objectArray11[1] = d11;
                objectArray11[0] = p82;
                this.x(objectArray11);
            }
            Object[] objectArray12 = new Object[3];
            objectArray12[2] = 64;
            objectArray12[1] = n;
            objectArray12[0] = l13;
            bl = u6.a(objectArray12);
        }
        if (callSite == null) {
            block142: {
                try {
                    if (!bl) break block142;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray13 = new Object[3];
                objectArray13[2] = 16;
                objectArray13[1] = n;
                objectArray13[0] = l13;
                boolean bl5 = u6.a(objectArray13);
                if (!bl5) break block142;
                Object[] objectArray14 = new Object[12];
                objectArray14[11] = Float.valueOf(f);
                objectArray14[10] = Float.valueOf(f5);
                objectArray14[9] = qt_2;
                objectArray14[8] = qt_2;
                objectArray14[7] = l11;
                objectArray14[6] = d13;
                objectArray14[5] = d12;
                objectArray14[4] = d11;
                objectArray14[3] = d13;
                objectArray14[2] = d9;
                objectArray14[1] = d11;
                objectArray14[0] = p82;
                this.x(objectArray14);
            }
            Object[] objectArray15 = new Object[3];
            objectArray15[2] = 32;
            objectArray15[1] = n;
            objectArray15[0] = l13;
            bl = u6.a(objectArray15);
        }
        if (callSite == null) {
            block143: {
                try {
                    if (!bl) break block143;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray16 = new Object[3];
                objectArray16[2] = 4;
                objectArray16[1] = n;
                objectArray16[0] = l13;
                boolean bl6 = u6.a(objectArray16);
                if (!bl6) break block143;
                Object[] objectArray17 = new Object[12];
                objectArray17[11] = Float.valueOf(f5);
                objectArray17[10] = Float.valueOf(f5);
                objectArray17[9] = qt_2;
                objectArray17[8] = qt_2;
                objectArray17[7] = l11;
                objectArray17[6] = d13;
                objectArray17[5] = d9;
                objectArray17[4] = d;
                objectArray17[3] = d10;
                objectArray17[2] = d9;
                objectArray17[1] = d;
                objectArray17[0] = p82;
                this.x(objectArray17);
            }
            Object[] objectArray18 = new Object[3];
            objectArray18[2] = 64;
            objectArray18[1] = n;
            objectArray18[0] = l13;
            bl = u6.a(objectArray18);
        }
        if (callSite == null) {
            block144: {
                try {
                    if (!bl) break block144;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray19 = new Object[3];
                objectArray19[2] = 4;
                objectArray19[1] = n;
                objectArray19[0] = l13;
                boolean bl7 = u6.a(objectArray19);
                if (!bl7) break block144;
                Object[] objectArray20 = new Object[12];
                objectArray20[11] = Float.valueOf(f5);
                objectArray20[10] = Float.valueOf(f5);
                objectArray20[9] = qt_2;
                objectArray20[8] = qt_2;
                objectArray20[7] = l11;
                objectArray20[6] = d13;
                objectArray20[5] = d9;
                objectArray20[4] = d11;
                objectArray20[3] = d10;
                objectArray20[2] = d9;
                objectArray20[1] = d11;
                objectArray20[0] = p82;
                this.x(objectArray20);
            }
            Object[] objectArray21 = new Object[3];
            objectArray21[2] = 8;
            objectArray21[1] = n;
            objectArray21[0] = l13;
            bl = u6.a(objectArray21);
        }
        if (callSite == null) {
            block145: {
                try {
                    if (!bl) break block145;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray22 = new Object[3];
                objectArray22[2] = 4;
                objectArray22[1] = n;
                objectArray22[0] = l13;
                boolean bl8 = u6.a(objectArray22);
                if (!bl8) break block145;
                Object[] objectArray23 = new Object[12];
                objectArray23[11] = Float.valueOf(f5);
                objectArray23[10] = Float.valueOf(f5);
                objectArray23[9] = qt_2;
                objectArray23[8] = qt_2;
                objectArray23[7] = l11;
                objectArray23[6] = d10;
                objectArray23[5] = d9;
                objectArray23[4] = d11;
                objectArray23[3] = d10;
                objectArray23[2] = d9;
                objectArray23[1] = d;
                objectArray23[0] = p82;
                this.x(objectArray23);
            }
            Object[] objectArray24 = new Object[3];
            objectArray24[2] = 16;
            objectArray24[1] = n;
            objectArray24[0] = l13;
            bl = u6.a(objectArray24);
        }
        if (callSite == null) {
            block146: {
                try {
                    if (!bl) break block146;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray25 = new Object[3];
                objectArray25[2] = 4;
                objectArray25[1] = n;
                objectArray25[0] = l13;
                boolean bl9 = u6.a(objectArray25);
                if (!bl9) break block146;
                Object[] objectArray26 = new Object[12];
                objectArray26[11] = Float.valueOf(f5);
                objectArray26[10] = Float.valueOf(f5);
                objectArray26[9] = qt_2;
                objectArray26[8] = qt_2;
                objectArray26[7] = l11;
                objectArray26[6] = d13;
                objectArray26[5] = d9;
                objectArray26[4] = d11;
                objectArray26[3] = d13;
                objectArray26[2] = d9;
                objectArray26[1] = d;
                objectArray26[0] = p82;
                this.x(objectArray26);
            }
            Object[] objectArray27 = new Object[3];
            objectArray27[2] = 32;
            objectArray27[1] = n;
            objectArray27[0] = l13;
            bl = u6.a(objectArray27);
        }
        if (callSite == null) {
            block147: {
                try {
                    if (!bl) break block147;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray28 = new Object[3];
                objectArray28[2] = 2;
                objectArray28[1] = n;
                objectArray28[0] = l13;
                boolean bl10 = u6.a(objectArray28);
                if (!bl10) break block147;
                Object[] objectArray29 = new Object[12];
                objectArray29[11] = Float.valueOf(f);
                objectArray29[10] = Float.valueOf(f);
                objectArray29[9] = qt_2;
                objectArray29[8] = qt_2;
                objectArray29[7] = l11;
                objectArray29[6] = d13;
                objectArray29[5] = d12;
                objectArray29[4] = d;
                objectArray29[3] = d10;
                objectArray29[2] = d12;
                objectArray29[1] = d;
                objectArray29[0] = p82;
                this.x(objectArray29);
            }
            Object[] objectArray30 = new Object[3];
            objectArray30[2] = 64;
            objectArray30[1] = n;
            objectArray30[0] = l13;
            bl = u6.a(objectArray30);
        }
        if (callSite == null) {
            block148: {
                try {
                    if (!bl) break block148;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray31 = new Object[3];
                objectArray31[2] = 2;
                objectArray31[1] = n;
                objectArray31[0] = l13;
                boolean bl11 = u6.a(objectArray31);
                if (!bl11) break block148;
                Object[] objectArray32 = new Object[12];
                objectArray32[11] = Float.valueOf(f);
                objectArray32[10] = Float.valueOf(f);
                objectArray32[9] = qt_2;
                objectArray32[8] = qt_2;
                objectArray32[7] = l11;
                objectArray32[6] = d13;
                objectArray32[5] = d12;
                objectArray32[4] = d11;
                objectArray32[3] = d10;
                objectArray32[2] = d12;
                objectArray32[1] = d11;
                objectArray32[0] = p82;
                this.x(objectArray32);
            }
            Object[] objectArray33 = new Object[3];
            objectArray33[2] = 8;
            objectArray33[1] = n;
            objectArray33[0] = l13;
            bl = u6.a(objectArray33);
        }
        if (callSite == null) {
            block149: {
                try {
                    if (!bl) break block149;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray34 = new Object[3];
                objectArray34[2] = 2;
                objectArray34[1] = n;
                objectArray34[0] = l13;
                boolean bl12 = u6.a(objectArray34);
                if (!bl12) break block149;
                Object[] objectArray35 = new Object[12];
                objectArray35[11] = Float.valueOf(f);
                objectArray35[10] = Float.valueOf(f);
                objectArray35[9] = qt_2;
                objectArray35[8] = qt_2;
                objectArray35[7] = l11;
                objectArray35[6] = d10;
                objectArray35[5] = d12;
                objectArray35[4] = d11;
                objectArray35[3] = d10;
                objectArray35[2] = d12;
                objectArray35[1] = d;
                objectArray35[0] = p82;
                this.x(objectArray35);
            }
            Object[] objectArray36 = new Object[3];
            objectArray36[2] = 16;
            objectArray36[1] = n;
            objectArray36[0] = l13;
            bl = u6.a(objectArray36);
        }
        if (callSite == null) {
            try {
                if (!bl) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray37 = new Object[3];
            objectArray37[2] = 2;
            objectArray37[1] = n;
            objectArray37[0] = l13;
            bl = u6.a(objectArray37);
        }
        if (!bl) return;
        Object[] objectArray38 = new Object[12];
        objectArray38[11] = Float.valueOf(f);
        objectArray38[10] = Float.valueOf(f);
        objectArray38[9] = qt_2;
        objectArray38[8] = qt_2;
        objectArray38[7] = l11;
        objectArray38[6] = d13;
        objectArray38[5] = d12;
        objectArray38[4] = d11;
        objectArray38[3] = d13;
        objectArray38[2] = d12;
        objectArray38[1] = d;
        objectArray38[0] = p82;
        this.x(objectArray38);
    }

    public void u(Object[] objectArray) {
        p8 p82 = (p8)objectArray[0];
        double d = (Double)objectArray[1];
        double d9 = (Double)objectArray[2];
        double d10 = (Double)objectArray[3];
        double d11 = (Double)objectArray[4];
        double d12 = (Double)objectArray[5];
        double d13 = (Double)objectArray[6];
        qq_ qq_2 = (qq_)objectArray[7];
        float f = ((Float)objectArray[8]).floatValue();
        long l = (Long)objectArray[9];
        long l10 = (l = j ^ l) ^ 0x211338B5B453L;
        Object[] objectArray2 = new Object[11];
        objectArray2[10] = Float.valueOf(f);
        objectArray2[9] = Float.valueOf(f);
        objectArray2[8] = qq_2;
        objectArray2[7] = l10;
        objectArray2[6] = d13;
        objectArray2[5] = d12;
        objectArray2[4] = d11;
        objectArray2[3] = d10;
        objectArray2[2] = d9;
        objectArray2[1] = d;
        objectArray2[0] = p82;
        this.v(objectArray2);
    }

    public void v(Object[] objectArray) {
        p8 p82 = (p8)objectArray[0];
        double d = (Double)objectArray[1];
        double d9 = (Double)objectArray[2];
        double d10 = (Double)objectArray[3];
        double d11 = (Double)objectArray[4];
        double d12 = (Double)objectArray[5];
        double d13 = (Double)objectArray[6];
        long l = (Long)objectArray[7];
        qq_ qq_2 = (qq_)objectArray[8];
        float f = ((Float)objectArray[9]).floatValue();
        float f5 = ((Float)objectArray[10]).floatValue();
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x50D535B43E9FL;
        long l12 = l10 ^ 0x765AA9D221B0L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l12;
        Object[] objectArray4 = new Object[12];
        objectArray4[11] = Float.valueOf(f5);
        objectArray4[10] = Float.valueOf(f);
        objectArray4[9] = qq_2.a(objectArray3);
        objectArray4[8] = qq_2.a(objectArray2);
        objectArray4[7] = l11;
        objectArray4[6] = d13;
        objectArray4[5] = d12;
        objectArray4[4] = d11;
        objectArray4[3] = d10;
        objectArray4[2] = d9;
        objectArray4[1] = d;
        objectArray4[0] = p82;
        this.x(objectArray4);
    }

    public void w(Object[] objectArray) {
        p8 p82 = (p8)objectArray[0];
        double d = (Double)objectArray[1];
        double d9 = (Double)objectArray[2];
        double d10 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        double d11 = (Double)objectArray[5];
        double d12 = (Double)objectArray[6];
        double d13 = (Double)objectArray[7];
        qt_ qt_2 = (qt_)objectArray[8];
        qt_ qt_3 = (qt_)objectArray[9];
        float f = ((Float)objectArray[10]).floatValue();
        float f5 = ((Float)objectArray[11]).floatValue();
        long l10 = (l = j ^ l) ^ 0x176DAC324DA1L;
        Object[] objectArray2 = new Object[12];
        objectArray2[11] = Float.valueOf(f5);
        objectArray2[10] = Float.valueOf(f);
        objectArray2[9] = qt_3;
        objectArray2[8] = qt_2;
        objectArray2[7] = l10;
        objectArray2[6] = d13;
        objectArray2[5] = d12;
        objectArray2[4] = d11;
        objectArray2[3] = d10;
        objectArray2[2] = d9;
        objectArray2[1] = d;
        objectArray2[0] = p82;
        this.x(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void x(Object[] objectArray) {
        block10: {
            p8 p82 = (p8)objectArray[0];
            double d = (Double)objectArray[1];
            double d9 = (Double)objectArray[2];
            double d10 = (Double)objectArray[3];
            double d11 = (Double)objectArray[4];
            double d12 = (Double)objectArray[5];
            double d13 = (Double)objectArray[6];
            long l = (Long)objectArray[7];
            qt_ qt_2 = (qt_)objectArray[8];
            qt_ qt_3 = (qt_)objectArray[9];
            float f = ((Float)objectArray[10]).floatValue();
            float f5 = ((Float)objectArray[11]).floatValue();
            long l10 = l = j ^ l;
            long l11 = l10 ^ 0x7BE401E86736L;
            long l12 = l10 ^ 0x4421C749732DL;
            long l13 = l10 ^ 0x5C614D2A4852L;
            long l14 = l10 ^ 0x176CB5BD9521L;
            CallSite callSite = StringDecryptor.a("r", (long)-6926755207002890002L, (long)l);
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l14;
            objectArray2[1] = 6;
            objectArray2[0] = 4;
            p82.i(objectArray2);
            Vec3 vec3 = Minecraft.getInstance().gameRenderer.mainCamera().position();
            double d14 = d11 - d;
            double d15 = d12 - d9;
            double d16 = d13 - d10;
            double d17 = d - vec3.x;
            double d18 = d9 - vec3.y;
            double d19 = d10 - vec3.z;
            CallSite callSite2 = callSite;
            double d20 = d11 - vec3.x;
            double d21 = d12 - vec3.y;
            double d22 = d13 - vec3.z;
            double d23 = d15 * d19 - d16 * d18;
            double d24 = d16 * d17 - d14 * d19;
            double d25 = d14 * d18 - d15 * d17;
            double d26 = d15 * d22 - d16 * d21;
            double d27 = d16 * d20 - d14 * d22;
            double d28 = d14 * d21 - d15 * d20;
            double d29 = Math.sqrt(d23 * d23 + d24 * d24 + d25 * d25);
            double d30 = Math.sqrt(d26 * d26 + d27 * d27 + d28 * d28);
            double d31 = d29 - 1.0E-6;
            double d32 = d31 == 0.0 ? 0 : (d31 < 0.0 ? -1 : 1);
            if (callSite2 == null) {
                try {
                    if (d32 < 0) break block10;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d33 = d30;
                double d34 = 1.0E-6;
                double d35 = d33 - d34;
                d32 = d35 == 0.0 ? 0 : (d35 < 0.0 ? -1 : 1);
            }
            if (d32 >= 0) {
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = d19;
                objectArray3[1] = d18;
                objectArray3[0] = d17;
                double d36 = qk_.a(objectArray3) / d29;
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = d22;
                objectArray4[1] = d21;
                objectArray4[0] = d20;
                double d37 = qk_.a(objectArray4) / d30;
                d23 *= d36;
                d24 *= d36;
                d25 *= d36;
                d26 *= d37;
                d27 *= d37;
                d28 *= d37;
                Object[] objectArray5 = new Object[4];
                objectArray5[3] = d10 + d25;
                objectArray5[2] = d9 + d24;
                objectArray5[1] = d + d23;
                objectArray5[0] = l11;
                Object[] objectArray6 = new Object[3];
                objectArray6[2] = l13;
                objectArray6[1] = Float.valueOf(f);
                objectArray6[0] = qt_2;
                Object[] objectArray7 = new Object[4];
                objectArray7[3] = d13 + d28;
                objectArray7[2] = d12 + d27;
                objectArray7[1] = d11 + d26;
                objectArray7[0] = l11;
                Object[] objectArray8 = new Object[3];
                objectArray8[2] = l13;
                objectArray8[1] = Float.valueOf(f5);
                objectArray8[0] = qt_3;
                Object[] objectArray9 = new Object[4];
                objectArray9[3] = d13 - d28;
                objectArray9[2] = d12 - d27;
                objectArray9[1] = d11 - d26;
                objectArray9[0] = l11;
                Object[] objectArray10 = new Object[3];
                objectArray10[2] = l13;
                objectArray10[1] = Float.valueOf(f5);
                objectArray10[0] = qt_3;
                Object[] objectArray11 = new Object[4];
                objectArray11[3] = d10 - d25;
                objectArray11[2] = d9 - d24;
                objectArray11[1] = d - d23;
                objectArray11[0] = l11;
                Object[] objectArray12 = new Object[3];
                objectArray12[2] = l13;
                objectArray12[1] = Float.valueOf(f);
                objectArray12[0] = qt_2;
                Object[] objectArray13 = new Object[5];
                objectArray13[4] = p82.a(objectArray11).e(objectArray12).a(new Object[0]);
                objectArray13[3] = p82.a(objectArray9).e(objectArray10).a(new Object[0]);
                objectArray13[2] = p82.a(objectArray7).e(objectArray8).a(new Object[0]);
                objectArray13[1] = l12;
                objectArray13[0] = p82.a(objectArray5).e(objectArray6).a(new Object[0]);
                p82.b(objectArray13);
                return;
            }
        }
    }

    // removed duplicate method

    public void y(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        double d10 = (Double)objectArray[2];
        double d11 = (Double)objectArray[3];
        double d12 = (Double)objectArray[4];
        double d13 = (Double)objectArray[5];
        double d14 = (Double)objectArray[6];
        double d15 = (Double)objectArray[7];
        double d16 = (Double)objectArray[8];
        double d17 = (Double)objectArray[9];
        long l = (Long)objectArray[10];
        double d18 = (Double)objectArray[11];
        double d19 = (Double)objectArray[12];
        qv_ qv_2 = (qv_)objectArray[13];
        dx_ dx_2 = (dx_)((Object)objectArray[14]);
        long l10 = (l = j ^ l) ^ 0x4122BAF045FDL;
        Object[] objectArray2 = new Object[17];
        objectArray2[16] = dx_2;
        objectArray2[15] = Float.valueOf(qv_2.d);
        objectArray2[14] = Float.valueOf(qv_2.c);
        objectArray2[13] = qv_2.b;
        objectArray2[12] = d19;
        objectArray2[11] = d18;
        objectArray2[10] = d17;
        objectArray2[9] = d16;
        objectArray2[8] = l10;
        objectArray2[7] = d15;
        objectArray2[6] = d14;
        objectArray2[5] = d13;
        objectArray2[4] = d12;
        objectArray2[3] = d11;
        objectArray2[2] = d10;
        objectArray2[1] = d9;
        objectArray2[0] = d;
        this.z(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void z(Object[] objectArray) {
        qq_ qq_2;
        qq_ qq_3;
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        double d10 = (Double)objectArray[2];
        double d11 = (Double)objectArray[3];
        double d12 = (Double)objectArray[4];
        double d13 = (Double)objectArray[5];
        double d14 = (Double)objectArray[6];
        double d15 = (Double)objectArray[7];
        long l = (Long)objectArray[8];
        double d16 = (Double)objectArray[9];
        double d17 = (Double)objectArray[10];
        double d18 = (Double)objectArray[11];
        double d19 = (Double)objectArray[12];
        qq_ qq_4 = (qq_)objectArray[13];
        float f = ((Float)objectArray[14]).floatValue();
        float f5 = ((Float)objectArray[15]).floatValue();
        dx_ dx_2 = (dx_)((Object)objectArray[16]);
        long l10 = l = j ^ l;
        long l11 = l10 ^ 0x7D535D608922L;
        long l12 = l10 ^ 0x78D151316575L;
        long l13 = l10 ^ 0x25E50795EB5EL;
        long l14 = l10 ^ 0x556E6115A1BCL;
        CallSite callSite = StringDecryptor.a("r", (long)5956396500501245336L, (long)l);
        if (qq_4 instanceof qs_) {
            qq_3 = (qs_)qq_4;
            if (l >= 0L) {
                qq_ qq_5 = qq_3;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l14;
                this.b(objectArray2);
                Object[] objectArray3 = new Object[19];
                objectArray3[18] = dx_2;
                objectArray3[17] = Float.valueOf(f5);
                objectArray3[16] = l11;
                objectArray3[15] = Float.valueOf(f);
                objectArray3[14] = qq_5;
                objectArray3[13] = d19;
                objectArray3[12] = d18;
                objectArray3[11] = d17;
                objectArray3[10] = d16;
                objectArray3[9] = d15;
                objectArray3[8] = d14;
                objectArray3[7] = d13;
                objectArray3[6] = d12;
                objectArray3[5] = d11;
                objectArray3[4] = d10;
                objectArray3[3] = d9;
                objectArray3[2] = d;
                objectArray3[1] = this.c;
                objectArray3[0] = this.d;
                this.A(objectArray3);
                return;
            }
        } else {
            qq_3 = qq_4;
        }
        if (qq_3 instanceof qr_) {
            qr_ qr_2 = (qr_)qq_4;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l12;
            this.a(objectArray4);
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l13;
            Object[] objectArray6 = new Object[19];
            objectArray6[18] = dx_2;
            objectArray6[17] = Float.valueOf(f5);
            objectArray6[16] = l11;
            objectArray6[15] = Float.valueOf(f);
            objectArray6[14] = qr_2.a(objectArray5);
            objectArray6[13] = d19;
            objectArray6[12] = d18;
            objectArray6[11] = d17;
            objectArray6[10] = d16;
            objectArray6[9] = d15;
            objectArray6[8] = d14;
            objectArray6[7] = d13;
            objectArray6[6] = d12;
            objectArray6[5] = d11;
            objectArray6[4] = d10;
            objectArray6[3] = d9;
            objectArray6[2] = d;
            objectArray6[1] = this.a;
            objectArray6[0] = this.b;
            this.A(objectArray6);
            if (l > 0L) {
                return;
            }
        }
        try {
            qq_2 = qq_4;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!(qq_2 instanceof qt_)) return;
        qt_ qt_2 = (qt_)qq_4;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l12;
        this.a(objectArray7);
        Object[] objectArray8 = new Object[19];
        objectArray8[18] = dx_2;
        objectArray8[17] = Float.valueOf(f5);
        objectArray8[16] = l11;
        objectArray8[15] = Float.valueOf(f);
        objectArray8[14] = qt_2;
        objectArray8[13] = d19;
        objectArray8[12] = d18;
        objectArray8[11] = d17;
        objectArray8[10] = d16;
        objectArray8[9] = d15;
        objectArray8[8] = d14;
        objectArray8[7] = d13;
        objectArray8[6] = d12;
        objectArray8[5] = d11;
        objectArray8[4] = d10;
        objectArray8[3] = d9;
        objectArray8[2] = d;
        objectArray8[1] = this.a;
        objectArray8[0] = this.b;
        this.A(objectArray8);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void A(Object[] objectArray) {
        block13: {
            p8 p82 = (p8)objectArray[0];
            p8 p83 = (p8)objectArray[1];
            double d = (Double)objectArray[2];
            double d9 = (Double)objectArray[3];
            double d10 = (Double)objectArray[4];
            double d11 = (Double)objectArray[5];
            double d12 = (Double)objectArray[6];
            double d13 = (Double)objectArray[7];
            double d14 = (Double)objectArray[8];
            double d15 = (Double)objectArray[9];
            double d16 = (Double)objectArray[10];
            double d17 = (Double)objectArray[11];
            double d18 = (Double)objectArray[12];
            double d19 = (Double)objectArray[13];
            qq_ qq_2 = (qq_)objectArray[14];
            float f = ((Float)objectArray[15]).floatValue();
            long l = (Long)objectArray[16];
            float f5 = ((Float)objectArray[17]).floatValue();
            dx_ dx_2 = (dx_)((Object)objectArray[18]);
            long l10 = l = j ^ l;
            long l11 = l10 ^ 0x5DDC77B1A65L;
            long l12 = l10 ^ 0x3A1801DA0E7EL;
            long l13 = l10 ^ 0x6B4CF921CE98L;
            long l14 = l10 ^ 0x4E58E10C805CL;
            long l15 = l10 ^ 0x3C0568465B7BL;
            long l16 = l10 ^ 0x22588BB93501L;
            long l17 = l10 ^ 0x6955732EE872L;
            long l18 = l10 ^ 0x4CDB79937EE5L;
            CallSite callSite = StringDecryptor.a("r", (long)-2122243329972101699L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l18;
            int n = dx_2.a(objectArray2);
            if (callSite == null) {
                block12: {
                    try {
                        if (n == 0) break block12;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = l17;
                    objectArray3[1] = 4;
                    objectArray3[0] = 4;
                    p82.i(objectArray3);
                    Object[] objectArray4 = new Object[10];
                    objectArray4[9] = l13;
                    objectArray4[8] = Float.valueOf(f5);
                    objectArray4[7] = qq_2;
                    objectArray4[6] = d13;
                    objectArray4[5] = d12;
                    objectArray4[4] = d11;
                    objectArray4[3] = d10;
                    objectArray4[2] = d9;
                    objectArray4[1] = d;
                    objectArray4[0] = p82;
                    this.u(objectArray4);
                    Object[] objectArray5 = new Object[10];
                    objectArray5[9] = l13;
                    objectArray5[8] = Float.valueOf(f5);
                    objectArray5[7] = qq_2;
                    objectArray5[6] = d16;
                    objectArray5[5] = d15;
                    objectArray5[4] = d14;
                    objectArray5[3] = d13;
                    objectArray5[2] = d12;
                    objectArray5[1] = d11;
                    objectArray5[0] = p82;
                    this.u(objectArray5);
                    Object[] objectArray6 = new Object[10];
                    objectArray6[9] = l13;
                    objectArray6[8] = Float.valueOf(f5);
                    objectArray6[7] = qq_2;
                    objectArray6[6] = d19;
                    objectArray6[5] = d18;
                    objectArray6[4] = d17;
                    objectArray6[3] = d16;
                    objectArray6[2] = d15;
                    objectArray6[1] = d14;
                    objectArray6[0] = p82;
                    this.u(objectArray6);
                    Object[] objectArray7 = new Object[10];
                    objectArray7[9] = l13;
                    objectArray7[8] = Float.valueOf(f5);
                    objectArray7[7] = qq_2;
                    objectArray7[6] = d10;
                    objectArray7[5] = d9;
                    objectArray7[4] = d;
                    objectArray7[3] = d19;
                    objectArray7[2] = d18;
                    objectArray7[1] = d17;
                    objectArray7[0] = p82;
                    this.u(objectArray7);
                }
                Object[] objectArray8 = new Object[1];
                objectArray8[0] = l14;
                n = dx_2.b(objectArray8);
            }
            if (callSite == null) {
                try {
                    if (n == 0) break block13;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray9 = new Object[3];
                objectArray9[2] = l17;
                objectArray9[1] = 0;
                objectArray9[0] = 4;
                p83.i(objectArray9);
                Object[] objectArray10 = new Object[4];
                objectArray10[3] = d10;
                objectArray10[2] = d9;
                objectArray10[1] = d;
                objectArray10[0] = l11;
                Object[] objectArray11 = new Object[1];
                objectArray11[0] = l15;
                Object[] objectArray12 = new Object[3];
                objectArray12[2] = l16;
                objectArray12[1] = Float.valueOf(f);
                objectArray12[0] = qq_2.a(objectArray11);
                n = p83.a(objectArray10).e(objectArray12).a(new Object[0]);
            }
            int n10 = n;
            Object[] objectArray13 = new Object[4];
            objectArray13[3] = d13;
            objectArray13[2] = d12;
            objectArray13[1] = d11;
            objectArray13[0] = l11;
            Object[] objectArray14 = new Object[1];
            objectArray14[0] = l15;
            Object[] objectArray15 = new Object[3];
            objectArray15[2] = l16;
            objectArray15[1] = Float.valueOf(f);
            objectArray15[0] = qq_2.a(objectArray14);
            int n11 = p83.a(objectArray13).e(objectArray15).a(new Object[0]);
            Object[] objectArray16 = new Object[4];
            objectArray16[3] = d16;
            objectArray16[2] = d15;
            objectArray16[1] = d14;
            objectArray16[0] = l11;
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = l15;
            Object[] objectArray18 = new Object[3];
            objectArray18[2] = l16;
            objectArray18[1] = Float.valueOf(f);
            objectArray18[0] = qq_2.a(objectArray17);
            int n12 = p83.a(objectArray16).e(objectArray18).a(new Object[0]);
            Object[] objectArray19 = new Object[4];
            objectArray19[3] = d19;
            objectArray19[2] = d18;
            objectArray19[1] = d17;
            objectArray19[0] = l11;
            Object[] objectArray20 = new Object[1];
            objectArray20[0] = l15;
            Object[] objectArray21 = new Object[3];
            objectArray21[2] = l16;
            objectArray21[1] = Float.valueOf(f);
            objectArray21[0] = qq_2.a(objectArray20);
            int n13 = p83.a(objectArray19).e(objectArray21).a(new Object[0]);
            Object[] objectArray22 = new Object[5];
            objectArray22[4] = n11;
            objectArray22[3] = n12;
            objectArray22[2] = n13;
            objectArray22[1] = l12;
            objectArray22[0] = n10;
            p83.b(objectArray22);
        }
    }

    static {
        j = 110720812529927L;
        m = new HashMap(13);
        e = System.currentTimeMillis();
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

