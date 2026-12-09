/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.gE;
import dev.boze.client.gF;
import dev.boze.client.gH;
import dev.boze.client.gf_;
import dev.boze.client.hb_;
import dev.boze.client.hc_;
import dev.boze.client.kd_;
import dev.boze.client.m6;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.nz_;
import dev.boze.client.pq_;
import dev.boze.client.pz_;
import dev.boze.client.r1;
import dev.boze.client.t0;
import dev.boze.client.tb_;
import dev.boze.client.tm_;
import dev.boze.client.tr_;
import dev.boze.client.ty_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.HitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class pw_
extends pq_ {
    private final Timer c;
    private final Timer d;
    private double e;
    private float f;
    private float g;
    private int h;
    private float i;
    private float j;
    private boolean k;
    private int m;
    private double n;
    private double o;
    private double p;
    private double q;
    private double r;
    private boolean s;
    private double t;
    private double u;
    private int v;
    private int w;
    private double x;
    private long y;
    private double z;
    private double A;
    private double B;
    private double C;
    private double D;
    private double E;
    private double F;
    private boolean G;
    private int H;
    private int I;
    private final pz_ J;
    private boolean K;
    private int L;
    private int M;
    private static final long N = 7696459242466L;
    private static final Map Q = new HashMap(13);

    /*
     * WARNING - void declaration
     */
    public pw_(char c, nz_ nz_2, short s, int n) {
        Object var7_7 = null;
        long l = ((long)c << 48 | (long)s << 48 >>> 16 | (long)n << 32 >>> 32) ^ N;
        super(nz_2);
        this.c = new Timer();
        this.d = new Timer();
        this.e = -420.0;
        this.h = -1;
        this.k = false;
        this.m = 1;
        this.t = 0.0;
        this.u = 0.0;
        this.v = 0;
        this.w = 1;
        this.A = 12.0;
        this.B = 0.0;
        this.C = 0.0;
        this.D = 0.0;
        this.E = 0.0;
        this.F = 1.0;
        this.G = false;
        CallSite callSite = StringDecryptor.a("r", (long)1319742675355811822L, (long)l);
        this.H = 0;
        this.I = 0;
        this.J = new pz_(this.a);
        this.K = false;
        this.L = 0;
        this.M = 0;
        if (StringDecryptor.a("r", (long)1207621671106169674L, (long)l) != false) {
            // pseudo: void var7_7;
            StringDecryptor.a("r", (int)(++var7_7), (long)1280227056318636333L, (long)l);
        }
    }

    @Override
    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x55E8CFAB9DF1L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)7903916014320339799L, (long)l);
    }

    @Override
    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x7CC301CE0AC0L;
        long l12 = l10 ^ 0x2044FDCAF441L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)288278828524282599L, (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l11;
        objectArray3[0] = this.a;
        ty_.a(objectArray3);
    }

    private void q(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = N ^ l;
        this.f = 0.0f;
        this.g = 0.0f;
        this.h = -1;
        this.y = 0L;
        this.z = 0.0;
        this.A = ThreadLocalRandom.current().nextDouble(12.0, 24.0);
        this.t = 0.0;
        this.v = 0;
        this.B = 0.0;
        this.E = 0.0;
        this.k = false;
        this.G = false;
        StringDecryptor.a("\u00fd", (Object)this.J, (Object)new Object[0], (long)-1688967049813750258L, (long)l);
        this.d.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l(Object[] objectArray) {
        block38: {
            long l;
            gF gF2;
            block37: {
                float f;
                float f5;
                float f10;
                block40: {
                    block36: {
                        float f11;
                        block39: {
                            block35: {
                                block34: {
                                    gF2 = (gF)objectArray[0];
                                    l = (Long)objectArray[1];
                                    long l10 = l ^ 0x523B0F7052D7L;
                                    CallSite callSite = StringDecryptor.a("r", (long)-7467324396309891616L, (long)l);
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l10;
                                    if (!r1.a(objectArray2)) {
                                        return;
                                    }
                                    f10 = this.f;
                                    f5 = this.g;
                                    try {
                                        if (StringDecryptor.a("\u00fd", (Object)m6.x, (Object)new Object[0], (long)-7471213038992707123L, (long)l) == false) break block34;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    if (m6.x.y.a().booleanValue()) {
                                        gF2.b = false;
                                        gF2.c = true;
                                    } else {
                                        gF2.b = true;
                                        gF2.c = false;
                                    }
                                }
                                try {
                                    if (!gF2.b) break block35;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                f11 = 1.0f;
                                break block39;
                            }
                            f11 = gF2.c ? -1.0f : 0.0f;
                        }
                        this.f = f11;
                        try {
                            if (!gF2.d) break block36;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        f = 1.0f;
                        break block40;
                    }
                    f = gF2.e ? -1.0f : 0.0f;
                }
                this.g = f;
                try {
                    if (this.f != f10) break block37;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                float f12 = this.g;
                float f13 = f5;
                if (f12 == f13) break block38;
            }
            boolean bl = gF2.e;
            boolean bl2 = gF2.d;
            boolean bl3 = gF2.c;
            boolean bl4 = gF2.b;
            float f = this.g;
            float f14 = this.f;
            StringDecryptor.a("r", "input fwd=" + f14 + " side=" + f + " (f=" + bl4 + " b=" + bl3 + " l=" + bl2 + " r=" + bl + ")", (long)-7280717879133752693L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void n(Object[] objectArray) {
        CallSite callSite;
        CallSite callSite2;
        double d;
        long l;
        hb_ hb_2;
        block51: {
            int n;
            CallSite callSite3;
            long l10;
            long l11;
            long l12;
            block52: {
                block47: {
                    boolean bl;
                    float f;
                    float f5;
                    block53: {
                        block48: {
                            hb_2 = (hb_)objectArray[0];
                            l12 = (Long)objectArray[1];
                            long l13 = l12;
                            long l14 = l13 ^ 0x538EC5E0577EL;
                            l = l13 ^ 0x2E17F8492C3DL;
                            l11 = l13 ^ 0x346BC7BD086CL;
                            l10 = l13 ^ 0x134475AB8301L;
                            callSite3 = StringDecryptor.a("r", (long)-6923534813666692468L, (long)l12);
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l14;
                            n = r1.a(objectArray2);
                            if (callSite3 != false) {
                                if (n == 0) {
                                    return;
                                }
                                n = pw_.l.player.isFallFlying();
                            }
                            if (callSite3 != false) {
                                block45: {
                                    block46: {
                                        try {
                                            if (n != 0) break block45;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        this.y = 0L;
                                        pw_ pw_2 = this;
                                        if (!pw_2.K) break block46;
                                        StringDecryptor.a("r", "glide ended, releasing steer", (long)-6963497288526874846L, (long)l12);
                                        this.K = false;
                                    }
                                    this.f = 0.0f;
                                    this.g = 0.0f;
                                    this.k = false;
                                    StringDecryptor.a("\u00fd", (Object)this.J, (Object)new Object[0], (long)-7081398540712379592L, (long)l12);
                                    this.h = -1;
                                    this.d.a(new Object[0]);
                                    return;
                                }
                                n = this.K;
                            }
                            if (callSite3 == false) break block52;
                            try {
                                if (n != 0) break block47;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            f5 = pw_.l.player.getYRot();
                            f = pw_.l.player.getXRot();
                            if (kd_.x.O == null) break block48;
                            bl = true;
                            break block53;
                        }
                        bl = false;
                    }
                    boolean bl2 = bl;
                    float f10 = f;
                    float f11 = f5;
                    StringDecryptor.a("r", "glide started, body=" + f11 + "/" + f10 + " fakeRotation=" + bl2, (long)-6963497288526874846L, (long)l12);
                    this.K = true;
                }
                n = hb_2.a(new Object[0]);
            }
            if (callSite3 != false) {
                block49: {
                    try {
                        if (n == 0) break block49;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    this.y = 0L;
                    this.k = false;
                    this.h = -1;
                    ++this.M;
                    return;
                }
                n = this.h;
            }
            if (n != pw_.l.player.tickCount) {
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l11;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-6966649813521979619L, (long)l12);
                this.h = pw_.l.player.tickCount;
            }
            ++this.L;
            long l15 = System.nanoTime();
            d = this.y == 0L ? 0.0 : Math.min(0.05, (double)(l15 - this.y) / 1.0E9);
            this.y = l15;
            this.z += d / this.A;
            double d9 = this.z;
            double d10 = 1.0;
            if (callSite3 != false) {
                block50: {
                    try {
                        if (!(d9 >= d10)) break block50;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    this.z -= 1.0;
                    this.A = ThreadLocalRandom.current().nextDouble(12.0, 24.0);
                }
                d9 = 0.5;
                d10 = 0.5 * Math.cos(this.z * Math.PI * 2.0);
            }
            double d11 = d9 - d10;
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = d11;
            objectArray4[0] = this.a.ab.a();
            callSite2 = StringDecryptor.a("r", (Object)objectArray4, (long)-7011303376332382645L, (long)l12);
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = d11;
            objectArray5[0] = this.a.ac.a();
            callSite = StringDecryptor.a("r", (Object)objectArray5, (long)-7011303376332382645L, (long)l12);
            pw_ pw_3 = this;
            if (callSite3 != false) {
                try {
                    if (!pw_3.k) break block51;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                pw_3 = this;
            }
            Object[] objectArray6 = new Object[4];
            objectArray6[3] = (double)callSite;
            objectArray6[2] = l10;
            objectArray6[1] = (double)callSite2;
            objectArray6[0] = d;
            StringDecryptor.a("\u00fd", (Object)pw_3, (Object)objectArray6, (long)-7065202937880010509L, (long)l12);
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l;
            hb_2.a(new Object[]{new hc_((float)this.n, (float)this.q).b(objectArray7).a(new Object[0])});
            return;
        }
        hc_ hc_2 = new hc_(this.i, this.j);
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = 1.0 - Math.exp((double)(-callSite * 5.0 * d));
        objectArray8[1] = 1.0 - Math.exp((double)(-callSite2 * 5.0 * d));
        objectArray8[0] = hc_2;
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l;
        hb_2.a(new Object[]{hb_2.a(new Object[0]).g(objectArray8).b(objectArray9).a(new Object[0])});
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void r(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object[] v15 = new Object[0];
        Object[] v16 = new Object[0];
        Object[] v17 = new Object[0];
        Object[] v18 = new Object[0];
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        String v30 = null;
        Object[] v31 = new Object[0];
        Object[] v32 = new Object[0];
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        boolean v5 = false;
        Object[] v6 = new Object[0];
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        Object var20_14 = null;
        Object var21_11 = null;
        Object var22_12 = null;
        Object var23_13 = null;
        Object var24_15 = null;
        Object var25_16 = null;
        Object var26_17 = null;
        boolean var27_18 = false;
        Object var28_19 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block85: {
            block86: {
                block77: {
                    block79: {
                        block83: {
                            block84: {
                                block76: {
                                    block81: {
                                        block82: {
                                            block75: {
                                                block80: {
                                                    block74: {
                                                        block78: {
                                                            var2_2 = (Long)var1_1[0];
                                                            v0 = var2_2 = pw_.N ^ var2_2;
                                                            var4_3 = v0 ^ 11403201162631L;
                                                            var6_4 = v0 ^ 65293290593140L;
                                                            var8_5 = v0 ^ 128460560988541L;
                                                            var10_6 = v0 ^ 55879033094636L;
                                                            var12_7 = v0 ^ 74808771088229L;
                                                            var14_8 = v0 ^ 28377481498920L;
                                                            var16_9 = v0 ^ 37964993584781L;
                                                            var18_10 = v0 ^ 8306953360769L;
                                                            var21_11 = kd_.x.y.a();
                                                            var22_12 = pw_.l.options.keyJump.isDown();
                                                            var23_13 = pw_.l.options.keyShift.isDown();
                                                            var20_14 = StringDecryptor.a("r", (long)-8180349847878884409L, (long)var2_2);
                                                            try {
                                                                if (this.f == 0.0f) {
                                                                }
                                                                // pseudo: GOTO lbl_1000
                                                            }
                                                            catch (MatchException v1) {
                                                                throw v1;
                                                            }
                                                            catch (MatchException v2) {
                                                                throw v2;
                                                            }
                                                            cfr_temp_0 = this.g - 0.0f;
                                                            v3 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                            if (v3 != false) lbl_1000:
                                                            // 2 sources

                                                            {
                                                                v5 = true;
                                                            } else {
                                                                v5 = false;
                                                            }
                                                            var24_15 = v5;
                                                            v6 = new Object[1];
                                                            v6[0] = var6_4;
                                                            StringDecryptor.a("\u00fd", (Object)this, (Object)v6, (long)-8180674020368020106L, (long)var2_2);
                                                            if (var21_11) {
                                                                v7 = new Object[1];
                                                                v7[0] = var18_10;
                                                                var25_16 = kd_.x.d(v7);
                                                                if (var24_15) {
                                                                    v8 = new Object[3];
                                                                    v8[2] = Float.valueOf(this.g);
                                                                    v8[1] = var8_5;
                                                                    v8[0] = Float.valueOf(this.f);
                                                                    var25_16 += StringDecryptor.a("r", (Object)v8, (long)-8225343884161532032L, (long)var2_2);
                                                                }
                                                            } else {
                                                                var25_16 = pw_.l.player.getYRot();
                                                                if (this.g != 0.0f) {
                                                                    var25_16 += (float)((double)(-this.g) * this.B);
                                                                }
                                                            }
                                                            var26_17 = var24_15 == false && var22_12 == false && var23_13 == false;
                                                            try {
                                                                if (var26_17) {
                                                                }
                                                                // pseudo: GOTO lbl_1000
                                                            }
                                                            catch (MatchException v9) {
                                                                throw v9;
                                                            }
                                                            catch (MatchException v10) {
                                                                throw v10;
                                                            }
                                                            if (StringDecryptor.a("\u00fd", (Object)this.a, (long)-8340948085546078329L, (long)var2_2) != false) {
                                                                v11 = true;
                                                            } else lbl_1000:
                                                            // 2 sources

                                                            {
                                                                v11 = var27_18 = false;
                                                            }
                                                            if (!var26_17 || var27_18) { /* pseudo: GOTO lbl_1000 */ }
                                                            try {
                                                                v12 = this;
                                                            }
                                                            catch (MatchException v13) {
                                                                throw v13;
                                                            }
                                                            catch (MatchException v14) {
                                                                throw v14;
                                                            }
                                                            if (v12.a.ad.a().booleanValue()) {
                                                                v15 = new Object[1];
                                                                v15[0] = var4_3;
                                                                var25_16 = (float)StringDecryptor.a("\u00fd", (Object)this, (Object)v15, (long)-8223224678662084878L, (long)var2_2);
                                                            } else lbl_1000:
                                                            // 2 sources

                                                            {
                                                                this.k = false;
                                                            }
                                                            if (!var27_18) break block78;
                                                            v16 = new Object[1];
                                                            v16[0] = var14_8;
                                                            var28_19 = StringDecryptor.a("\u00fd", (Object)this.J, (Object)v16, (long)-8285293418042837555L, (long)var2_2);
                                                            break block79;
                                                        }
                                                        StringDecryptor.a("\u00fd", (Object)this.J, (Object)new Object[0], (long)-8198834870213187402L, (long)var2_2);
                                                        v17 = new Object[1];
                                                        v17[0] = var10_6;
                                                        v18 = new Object[4];
                                                        v18[3] = tb_.b(v17);
                                                        v18[2] = Float.valueOf(var25_16);
                                                        v18[1] = var12_7;
                                                        v18[0] = pw_.l.player.getDeltaMovement();
                                                        var28_19 = (reference)t0.a(v18);
                                                        try {
                                                            v19 = new Object[2];
                                                            v19[1] = 500.0;
                                                            v19[0] = var16_9;
                                                            if (!this.d.a(v19)) break block74;
                                                        }
                                                        catch (MatchException v20) {
                                                            throw v20;
                                                        }
                                                        catch (MatchException v21) {
                                                            throw v21;
                                                        }
                                                        cfr_temp_1 = Math.abs(pw_.l.player.getY() - this.e) - 5.0;
                                                        v22 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                                        if (v22 <= 0) break block80;
                                                    }
                                                    this.e = pw_.l.player.getY();
                                                }
                                                if (!var23_13) break block81;
                                                try {
                                                    if (!var24_15) break block75;
                                                }
                                                catch (MatchException v24) {
                                                    throw v24;
                                                }
                                                catch (MatchException v25) {
                                                    throw v25;
                                                }
                                                v26 = this.a.J.a(new Object[0]).floatValue();
                                                break block82;
                                            }
                                            v26 = 90.0f;
                                        }
                                        var28_19 = (reference)v26;
                                        this.d.a(new Object[0]);
                                        break block79;
                                    }
                                    if (!var22_12) break block83;
                                    try {
                                        if (!var24_15) break block76;
                                    }
                                    catch (MatchException v27) {
                                        throw v27;
                                    }
                                    catch (MatchException v28) {
                                        throw v28;
                                    }
                                    v29 = -this.a.I.a(new Object[0]).floatValue();
                                    break block84;
                                }
                                v29 = -90.0f;
                            }
                            var28_19 = (reference)v29;
                            this.d.a(new Object[0]);
                            break block79;
                        }
                        if (pw_.l.player.getY() < this.e) {
                            var28_19 -= 0.5f;
                        }
                    }
                    this.i = Mth.wrapDegrees(var25_16);
                    this.j = Mth.clamp((float)var28_19, -90.0f, 90.0f);
                    if (!nz_.ax) break block85;
                    try {
                        v30 = "silent=%b fwd=%.0f side=%.0f jump=%b sneak=%b steering=%b infinite=%b | orbit=%b orbiting=%b dir=%d radius=%.1f rate=%.2f offset=%.1f heading=%.1f | body=%.1f/%.1f cam=%.1f fake=%s | target=%.1f/%.1f | lastTick claimed=%d dirty=%d";
                        v31 = new Object[22];
                        v31[0] = var21_11;
                        v31[1] = Float.valueOf(this.f);
                        v31[2] = Float.valueOf(this.g);
                        v31[3] = var22_12;
                        v31[4] = var23_13;
                        v31[5] = var24_15;
                        v31[6] = var27_18;
                        v31[7] = this.a.ad.a();
                        v31[8] = this.k;
                        v31[9] = this.m;
                        v31[10] = this.t;
                        v31[11] = this.B;
                        v31[12] = this.C;
                        v31[13] = this.n;
                        v31[14] = Float.valueOf(pw_.l.player.getYRot());
                        v31[15] = Float.valueOf(pw_.l.player.getXRot());
                        v32 = new Object[1];
                        v32[0] = var18_10;
                        v31[16] = Float.valueOf(kd_.x.d(v32));
                        v33 = v31;
                        v34 = v31;
                        v35 = 17;
                        if (kd_.x.O != null) break block77;
                    }
                    catch (MatchException v36) {
                        throw v36;
                    }
                    catch (MatchException v37) {
                        throw v37;
                    }
                    v38 = "null";
                    break block86;
                }
                v38 = String.format("%.1f/%.1f fix=%b", new Object[]{Float.valueOf(kd_.x.O.a(new Object[0])), Float.valueOf(kd_.x.O.b(new Object[0])), kd_.x.O.a(new Object[0])});
            }
            v33[v35] = v38;
            v34[18] = Float.valueOf(this.i);
            v34[19] = Float.valueOf(this.j);
            v34[20] = this.L;
            v34[21] = this.M;
            StringDecryptor.a("r", String.format(v30, v34), (long)-8299427642563582804L, (long)var2_2);
            this.L = 0;
            this.M = 0;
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
    private void s(Object[] objectArray) {
        double d;
        double d9;
        block28: {
            double d10;
            double d11;
            block29: {
                block30: {
                    double d12;
                    block32: {
                        long l = (Long)objectArray[0];
                        l = N ^ l;
                        double[] dArray = this.a.ae.a();
                        CallSite callSite = StringDecryptor.a("r", (long)-3535410669906140335L, (long)l);
                        double d13 = Math.min(dArray[0], dArray[1]);
                        double d14 = Math.max(dArray[0], dArray[1]);
                        pw_ pw_2 = this;
                        pw_ pw_3 = pw_2;
                        int n = pw_2.v - 1;
                        if (callSite == false) {
                            double d15;
                            block27: {
                                block26: {
                                    try {
                                        pw_3.v = n;
                                        if (n <= 0) break block26;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    pw_3 = this;
                                    if (l < 0L) break block27;
                                    if (l < 0L) break block27;
                                    if (pw_3.u < d13) break block26;
                                    d9 = this.u;
                                    if (l < 0L) break block28;
                                    d11 = d14;
                                    if (l <= 0L) break block29;
                                    if (!(d9 > d11)) break block30;
                                }
                                pw_3 = this;
                            }
                            n = (d15 = this.t - 0.0) == 0.0 ? 0 : (d15 > 0.0 ? 1 : -1);
                        }
                        pw_3.x = n > 0 ? Mth.clamp(this.t, d13, d14) : (d13 + d14) * 0.5;
                        d12 = d13;
                        if (callSite == false) {
                            block31: {
                                try {
                                    if (d12 != d14) break block31;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                d12 = d13;
                                break block32;
                            }
                            d12 = ThreadLocalRandom.current().nextDouble(d13, d14);
                        }
                    }
                    this.u = d12;
                    this.w = this.v = ThreadLocalRandom.current().nextInt(0, 0);
                }
                d10 = 1.0;
                d11 = this.v;
            }
            d9 = d10 - d11 / (double)this.w;
        }
        double d16 = d9;
        this.t = this.x + (this.u - this.x) * (0.5 - 0.5 * Math.cos(Math.PI * d16));
        double d17 = pw_.l.player.getDeltaMovement().horizontalDistance();
        this.B = d = Math.min(20.0, Math.toDegrees(d17 / Math.max(this.t, 0.1)));
    }

    /*
     * Exception decompiling
     */
    private void t(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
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
    @Override
    public void f(Object[] objectArray) {
        long l;
        long l10;
        block68: {
            long l11;
            long l12;
            long l13;
            block66: {
                block67: {
                    l10 = (Long)objectArray[0];
                    gf_ gf_2 = (gf_)objectArray[1];
                    long l14 = l10;
                    long l15 = l14 ^ 0x911560AF1E7L;
                    l13 = l14 ^ 0x360EAC60F174L;
                    l12 = l14 ^ 0x5AD9F504B4FBL;
                    l11 = l14 ^ 0x591B0203E52CL;
                    l = l14 ^ 0x4A8CC51B6B9AL;
                    CallSite callSite = StringDecryptor.a("r", (long)4139920056441246741L, (long)l10);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l15;
                    int n = r1.a(objectArray2);
                    if (callSite != false) {
                        block65: {
                            try {
                                if (n == 0) break block65;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            boolean bl = pw_.l.player.isFallFlying();
                            if (bl) break block66;
                        }
                        this.G = false;
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l15;
                        n = r1.a(objectArray3) ? 1 : 0;
                    }
                    if (callSite != false) {
                        try {
                            if (n == 0) break block67;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        pw_ pw_2 = this;
                        n = pw_2.H;
                    }
                    if (n > pw_.l.player.tickCount) {
                        this.H = -1000;
                    }
                }
                return;
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l12;
            if (tb_.b(objectArray4)) {
                this.c.a(new Object[0]);
                this.G = false;
                return;
            }
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l13;
            if (tm_.b(objectArray5)) {
                this.G = false;
                return;
            }
            boolean bl = this.f == 0.0f && this.g == 0.0f && !pw_.l.options.keyJump.isDown() && !pw_.l.options.keyShift.isDown();
            try {
                if (!bl) break block68;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            CallSite callSite = StringDecryptor.a("\u00fd", (Object)this.a, (long)4118990336022452880L, (long)l10);
            if (callSite == false) break block68;
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l11;
            CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)this.J, (Object)objectArray6, (long)4230342664077821755L, (long)l10);
            if (callSite2 != false) break block68;
            this.G = false;
            return;
        }
        if (pw_.l.player.tickCount - this.H < this.I) {
            return;
        }
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = (double)(this.a.Z.a(new Object[0]) * 50);
        objectArray7[0] = l;
        if (this.c.a(objectArray7)) {
            pw_ pw_3;
            try {
                pw_3 = this;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!pw_3.G) {
                StringDecryptor.a("r", "rocket due", (long)4162991281772892603L, (long)l10);
            }
            this.G = true;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void o(Object[] objectArray) {
        int n;
        gE gE2 = (gE)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l;
        long l11 = l10 ^ 0x21220DBDA1EFL;
        long l12 = l10 ^ 0x41B8DEB22FA8L;
        long l13 = l10 ^ 0x4F093C3E2D5L;
        long l14 = l10 ^ 0x3286B2C78890L;
        long l15 = l10 ^ 0x81C44587D7DL;
        long l16 = l10 ^ 0x696D280A5213L;
        long l17 = l10 ^ 0x4F026AD98977L;
        long l18 = l10 ^ 0x5E19ACAD6475L;
        CallSite callSite = StringDecryptor.a("r", (long)3044994900840613671L, (long)l);
        Object object = this.G;
        if (callSite != false) {
            try {
                if (object == 0) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l13;
            object = r1.a(objectArray2);
        }
        if (callSite != false) {
            if (object == 0) {
                return;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l15;
            object = StringDecryptor.a("r", (Object)objectArray3, (long)2911201381309979864L, (long)l);
        }
        if (callSite != false) {
            if (object != 0) {
                return;
            }
            object = this.a.P.a();
        }
        if (callSite != false) {
            block35: {
                try {
                    if (object != 0) break block35;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l11;
                boolean bl = tb_.a(objectArray4);
                if (bl) {
                    return;
                }
            }
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = 8;
            objectArray5[2] = 0;
            objectArray5[1] = l16;
            objectArray5[0] = itemStack -> {
                boolean bl;
                long l = N ^ 0x4E3930801E0L;
                try {
                    bl = itemStack.getItem() == Items.FIREWORK_ROCKET;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                return bl;
            };
            object = tr_.e(objectArray5);
        }
        Object object2 = n = object;
        if (callSite != false) {
            block36: {
                try {
                    if (object2 == -1) break block36;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                nz_ nz_2 = this.a;
                Object[] objectArray6 = new Object[4];
                objectArray6[3] = n;
                objectArray6[2] = l17;
                objectArray6[1] = 600;
                objectArray6[0] = nz_2;
                if (ty_.a(objectArray6)) return;
                StringDecryptor.a("r", "rocket: GhostSwap refused, owner=" + String.valueOf(ty_.a(new Object[0])) + " priority=" + ty_.a(new Object[0]), (long)3096197678759281289L, (long)l);
                return;
            }
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l14;
            object2 = StringDecryptor.a("r", (Object)objectArray7, (long)3102246625760354133L, (long)l);
        }
        if (object2 != 0) {
            return;
        }
        this.G = false;
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l12;
        StringDecryptor.a("\u00fd", (Object)this.a, (Object)objectArray8, (long)3105341583839082658L, (long)l);
        Object[] objectArray9 = new Object[4];
        objectArray9[3] = new Object[0];
        objectArray9[2] = "No fireworks in the hotbar or offhand, disabling";
        objectArray9[1] = StringDecryptor.a("\u00fd", (Object)this.a, (long)3010178836320811942L, (long)l);
        objectArray9[0] = l18;
        ChatUtility.g(objectArray9);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void p(Object[] objectArray) {
        ItemStack itemStack;
        long l;
        long l10;
        block52: {
            LocalPlayer localPlayer;
            block51: {
                block50: {
                    KeyBindingAccessor keyBindingAccessor;
                    CallSite callSite;
                    long l11;
                    long l12;
                    gH gH2;
                    block48: {
                        gH2 = (gH)objectArray[0];
                        l12 = (Long)objectArray[1];
                        long l13 = l12;
                        long l14 = l13 ^ 0x5D8BCB503F3L;
                        long l15 = l13 ^ 0x33AE9DB169B6L;
                        l11 = l13 ^ 0x9346B2E9C5BL;
                        l10 = l13 ^ 0xB02FC309360L;
                        l = l13 ^ 0x48CF18B4C4D8L;
                        callSite = StringDecryptor.a("r", (long)-3928568352446716732L, (long)l12);
                        if (gH2.b != a__.Vanilla) {
                            return;
                        }
                        Object object = this.G;
                        if (callSite == false) {
                            try {
                                if (!object) return;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            object = gH2.f(new Object[0]);
                        }
                        if (callSite == false) {
                            try {
                                if (object) return;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l14;
                            object = r1.a(objectArray2);
                        }
                        if (callSite == false) {
                            if (!object) {
                                return;
                            }
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l11;
                            object = StringDecryptor.a("r", (Object)objectArray3, (long)-3944965174310633986L, (long)l12);
                        }
                        if (callSite == false) {
                            try {
                                if (object) break block48;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = l15;
                            object = StringDecryptor.a("r", (Object)objectArray4, (long)-3878894544507404685L, (long)l12);
                        }
                        if (!object) {
                            return;
                        }
                    }
                    Minecraft minecraft = pw_.l;
                    if (callSite == false) {
                        block49: {
                            try {
                                if (minecraft.hitResult == null) break block49;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Minecraft minecraft2 = pw_.l;
                            if (minecraft2.hitResult.getType() != HitResult.Type.BLOCK) break block49;
                            StringDecryptor.a("r", "rocket: crosshair on a block, holding the click", (long)-3759971007241067601L, (long)l12);
                            return;
                        }
                        minecraft = pw_.l;
                    }
                    KeyBindingAccessor keyBindingAccessor2 = keyBindingAccessor = (KeyBindingAccessor)((Object)minecraft.options.keyUse);
                    if (callSite == false) {
                        try {
                            if (keyBindingAccessor2.getClickCount() != 0) {
                                return;
                            }
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        keyBindingAccessor2 = keyBindingAccessor;
                    }
                    keyBindingAccessor2.setClickCount(1);
                    gH2.a(new Object[0]);
                    StringDecryptor.a("r", "rocket: use click, mainhand=" + String.valueOf(pw_.l.player.getMainHandItem().getItem()) + " offhand=" + String.valueOf(pw_.l.player.getOffhandItem().getItem()), (long)-3759971007241067601L, (long)l12);
                    pw_ pw_2 = this;
                    localPlayer = pw_.l.player;
                    if (callSite != false) break block51;
                    try {
                        pw_2.H = localPlayer.tickCount;
                        pw_2 = this;
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = l11;
                        if (StringDecryptor.a("r", (Object)objectArray5, (long)-3944965174310633986L, (long)l12) == false) break block50;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    itemStack = pw_.l.player.getMainHandItem();
                    break block52;
                }
                localPlayer = pw_.l.player;
            }
            itemStack = localPlayer.getOffhandItem();
        }
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l10;
        objectArray6[0] = itemStack;
        pw_2.I = tb_.a(objectArray6) - 3;
        this.G = false;
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l;
        objectArray7[0] = this.a;
        ty_.a(objectArray7);
    }

    // removed duplicate method

    private static boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = N ^ l;
        boolean bl = pw_.l.player.getOffhandItem().getItem() == Items.FIREWORK_ROCKET;
        return bl;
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

