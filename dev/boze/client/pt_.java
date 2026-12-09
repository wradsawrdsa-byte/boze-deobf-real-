/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.ChatUtility;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.TravelEvent;
import dev.boze.client.cX;
import dev.boze.client.cZ;
import dev.boze.client.dJ;
import dev.boze.client.dN;
import dev.boze.client.f0;
import dev.boze.client.gF;
import dev.boze.client.gc_;
import dev.boze.client.gf_;
import dev.boze.client.gr_;
import dev.boze.client.hc_;
import dev.boze.client.m6;
import dev.boze.client.nz_;
import dev.boze.client.pq_;
import dev.boze.client.pz_;
import dev.boze.client.r1;
import dev.boze.client.t0;
import dev.boze.client.tb_;
import dev.boze.client.tc_;
import dev.boze.client.uZ;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class pt_
extends pq_ {
    private final tc_ c = new tc_();
    private final Timer d = new Timer();
    private boolean e = false;
    private double f = Double.NaN;
    public float g = -420.0f;
    public float h = -420.0f;
    public float i;
    public float j;
    public boolean k;
    private double m = -420.0;
    private int n = -1;
    private float o = -420.0f;
    private final pz_ p = new pz_(this.a);
    private static final long W = 35892562033645L;
    private static final Map bb = new HashMap(13);

    public pt_(nz_ nz_2) {
        super(nz_2);
    }

    public boolean f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        boolean bl = this.a.y.a() == cX.ControlRocket;
        return bl;
    }

    @Override
    public boolean a(Object[] objectArray) {
        gc_ gc_2 = (gc_)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return false;
    }

    @Override
    public boolean b(Object[] objectArray) {
        gf_ gf_2 = (gf_)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    // removed duplicate method

    // removed duplicate method

    public boolean g(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return true;
    }

    public boolean h(Object[] objectArray) {
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean i(Object[] objectArray) {
        CallSite callSite;
        double d;
        block20: {
            CallSite callSite2;
            block21: {
                double d9;
                block22: {
                    block19: {
                        long l;
                        block18: {
                            l = (Long)objectArray[0];
                            l = W ^ l;
                            callSite2 = StringDecryptor.a("r", (long)-1279428044296338560L, (long)l);
                            boolean bl = this.e;
                            if (callSite2 != false) return bl;
                            try {
                                if (bl) break block18;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            this.f = Double.NaN;
                            return true;
                        }
                        d9 = pt_.l.player.getY();
                        try {
                            if (Double.isNaN(this.f)) break block19;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        double d10 = d9 - this.f;
                        d = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
                        callSite = callSite2;
                        if (l <= 0L) break block20;
                        if (callSite != false) break block21;
                        if (d <= 0) break block22;
                    }
                    this.f = d9;
                    return false;
                }
                double d11 = d9 - (this.f - 1.0);
                d = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
            }
            callSite = callSite2;
        }
        if (callSite != false) return (boolean)d;
        if (d <= 0) {
            d = 1.0;
            return (boolean)d;
        }
        d = 0.0;
        return (boolean)d;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        gr_ gr_2 = (gr_)objectArray[1];
        long l10 = l;
        long l11 = l10 ^ 0x7D5322DC627AL;
        long l12 = l10 ^ 0xD9BD28D412AL;
        long l13 = l10 ^ 0x3E8DAD9D5A08L;
        long l14 = l10 ^ 0x3ECEB1CDF807L;
        CallSite callSite = StringDecryptor.a("r", (long)-6129813500850829432L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        if (!r1.a(objectArray2)) {
            return;
        }
        if (!pt_.l.player.isFallFlying()) return;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l12;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-6243794384532421325L, (long)l) == false) return;
        if (!this.e) return;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = 100.0;
        objectArray4[0] = l14;
        if (!this.a.az.a(objectArray4)) return;
        if (StringDecryptor.a("\u00fd", (Object)m6.x, (Object)new Object[0], (long)-6269639346731712160L, (long)l) != false) {
            this.e = false;
            return;
        }
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = l13;
        objectArray5[2] = (double)this.a.X.a(new Object[0]).floatValue();
        objectArray5[1] = 12;
        objectArray5[0] = this.a;
        uZ.a(objectArray5);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean d(Object[] objectArray) {
        Object object;
        block15: {
            long l = (Long)objectArray[0];
            long l10 = l;
            long l11 = l10 ^ 0x7D904A58A2B6L;
            long l12 = l10 ^ 0xD58BA0981E6L;
            CallSite callSite = StringDecryptor.a("r", (long)7511885075428918657L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)7608152991175607807L, (long)l);
            if (callSite == false) {
                try {
                    if (object == false) break block15;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l11;
                object = r1.a(objectArray3);
            }
            CallSite callSite2 = callSite;
            if (l >= 0L) {
                if (callSite2 == false) {
                    try {
                        if (object == false) break block15;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    object = pt_.l.player.isFallFlying();
                }
                callSite2 = callSite;
            }
            if (callSite2 != false) return (boolean)object;
            if (object != false) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void j(Object[] var1_1) {
        Object v0 = null;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object[] v12 = new Object[0];
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object[] v5 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var11_7 = 0L;
        Object var13_8 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block48: {
            block47: {
                block44: {
                    block42: {
                        block43: {
                            block46: {
                                block45: {
                                    var2_2 = (Long)var1_1[0];
                                    var4_3 = (RotationEvent)var1_1[1];
                                    v0 = var2_2;
                                    var5_4 = v0 ^ 54271617224254L;
                                    var7_5 = v0 ^ 72107805797742L;
                                    var9_6 = v0 ^ 126175593026627L;
                                    var11_7 = v0 ^ 101333475954614L;
                                    var13_8 = StringDecryptor.a("r", (long)-8883386130241672951L, (long)var2_2);
                                    v1 = new Object[1];
                                    v1[0] = var7_5;
                                    v2 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)v1, (long)-8854681488714176137L, (long)var2_2);
                                    if (var13_8 == false) {
                                        try {
                                            if (v2 /* !! */  == false) return;
                                        }
                                        catch (MatchException v3) {
                                            throw v3;
                                        }
                                        catch (MatchException v4) {
                                            throw v4;
                                        }
                                        v5 = new Object[1];
                                        v5[0] = var5_4;
                                        v2 /* !! */  = (CallSite)r1.a(v5);
                                    }
                                    if (v2 /* !! */  == false) return;
                                    try {
                                        if (var4_3.a(new Object[0]) == RotationMode.Grim) {
                                            return;
                                        }
                                    }
                                    catch (MatchException v6) {
                                        throw v6;
                                    }
                                    catch (MatchException v7) {
                                        throw v7;
                                    }
                                    v8 = pt_.l.player.isFallFlying();
                                    if (var2_2 >= 0L && var13_8 == false) {
                                        block41: {
                                            try {
                                                if (v8 != 0) break block41;
                                            }
                                            catch (MatchException v9) {
                                                throw v9;
                                            }
                                            catch (MatchException v10) {
                                                throw v10;
                                            }
                                            this.d.a(new Object[0]);
                                            this.f = NaN;
                                            StringDecryptor.a("\u00fd", (Object)this.p, (Object)new Object[0], (long)-8864857196294741384L, (long)var2_2);
                                            v11 = new Object[1];
                                            v11[0] = var11_7;
                                            this.c.a(v11);
                                            return;
                                        }
                                        v12 = new Object[2];
                                        v12[1] = 500.0;
                                        v12[0] = var9_6;
                                        v8 = (int)this.d.a(v12);
                                    }
                                    if (var2_2 <= 0L) { /* pseudo: GOTO lbl65 */ }
                                    if (v8 == 0) break block45;
                                    try {
                                        cfr_temp_0 = Math.abs(pt_.l.player.getY() - this.m) - 5.0;
                                        v8 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
lbl65:
                                        // 2 sources

                                        v13 = var13_8;
                                        if (var2_2 < 0L) break block42;
                                        if (v13 != false) break block43;
                                    }
                                    catch (MatchException v14) {
                                        throw v14;
                                    }
                                    catch (MatchException v15) {
                                        throw v15;
                                    }
                                    if (v8 <= 0) break block46;
                                }
                                this.m = pt_.l.player.getY();
                            }
                            v8 = (cfr_temp_1 = this.g - -420.0f) == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
                        }
                        if (var2_2 < 0L) break block47;
                        v13 = var13_8;
                    }
                    if (v13 != false) break block47;
                    try {
                        if (v8 == 0) break block44;
                    }
                    catch (MatchException v16) {
                        throw v16;
                    }
                    catch (MatchException v17) {
                        throw v17;
                    }
                    var4_3.e = this.g;
                    var4_3.a(new Object[0]);
                    this.g = -420.0f;
                }
                v18 = this;
                if (var13_8 != false) break block48;
                cfr_temp_2 = v18.h - -420.0f;
                v8 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
            }
            if (v8 == 0) return;
            var4_3.f = this.h;
            var4_3.a(new Object[0]);
            v18 = this;
        }
        v18.h = -420.0f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        Object object;
        long l;
        long l10;
        long l11;
        TravelEvent travelEvent;
        block130: {
            block134: {
                block136: {
                    float f;
                    block137: {
                        block125: {
                            long l12;
                            long l13;
                            block135: {
                                pt_ pt_2;
                                boolean bl;
                                block123: {
                                    block132: {
                                        float f5;
                                        block133: {
                                            block124: {
                                                block131: {
                                                    boolean bl2;
                                                    long l14;
                                                    long l15;
                                                    block122: {
                                                        long l16;
                                                        block127: {
                                                            block128: {
                                                                block129: {
                                                                    block120: {
                                                                        float f10;
                                                                        block119: {
                                                                            float f11;
                                                                            block126: {
                                                                                block118: {
                                                                                    l13 = (Long)objectArray[0];
                                                                                    travelEvent = (TravelEvent)objectArray[1];
                                                                                    long l17 = l13;
                                                                                    long l18 = l17 ^ 0x6545DAE0920EL;
                                                                                    l11 = l17 ^ 0x18DCE749E94DL;
                                                                                    l15 = l17 ^ 0x368D79EED712L;
                                                                                    l10 = l17 ^ 0x684D42AF5BD1L;
                                                                                    long l19 = l17 ^ 0x158D2AB1B15EL;
                                                                                    l14 = l17 ^ 0x4056E63FD99BL;
                                                                                    l12 = l17 ^ 0x1448806D738BL;
                                                                                    l16 = l17 ^ 0x1D9005B187D6L;
                                                                                    l = l17 ^ 0x582DEF0D0985L;
                                                                                    CallSite callSite = StringDecryptor.a("r", (long)6528705500464838652L, (long)l13);
                                                                                    Object[] objectArray2 = new Object[1];
                                                                                    objectArray2[0] = l19;
                                                                                    try {
                                                                                        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)6425948375646025031L, (long)l13) == false) break block118;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw matchException;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw matchException;
                                                                                    }
                                                                                    Object[] objectArray3 = new Object[1];
                                                                                    objectArray3[0] = l18;
                                                                                    if (r1.a(objectArray3) && pt_.l.player.isFallFlying()) break block126;
                                                                                }
                                                                                return;
                                                                            }
                                                                            if (travelEvent.a(new Object[0])) {
                                                                                this.g = -420.0f;
                                                                                this.h = -420.0f;
                                                                                return;
                                                                            }
                                                                            this.g = pt_.l.player.getYRot();
                                                                            if (this.i != 0.0f) break block119;
                                                                            try {
                                                                                float f12 = this.j - 0.0f;
                                                                                f11 = f12 == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1);
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw matchException;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw matchException;
                                                                            }
                                                                            if (f11 != false) break block119;
                                                                            this.g = -420.0f;
                                                                            break block127;
                                                                        }
                                                                        if (this.i == 0.0f) break block128;
                                                                        try {
                                                                            float f13 = this.j - 1.0f;
                                                                            f10 = f13 == 0.0f ? 0 : (f13 > 0.0f ? 1 : -1);
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw matchException;
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw matchException;
                                                                        }
                                                                        if (f10 < 0) break block120;
                                                                        pt_ pt_3 = this;
                                                                        pt_ pt_4 = pt_3;
                                                                        float f14 = pt_3.g;
                                                                        float f15 = this.i - 0.0f;
                                                                        float f16 = f15 == 0.0f ? 0 : (f15 > 0.0f ? 1 : -1);
                                                                        pt_4.g = f14 + (float)(f16 > 0 ? -45 : 45);
                                                                        break block129;
                                                                    }
                                                                    if (this.j <= -1.0f) {
                                                                        float f17;
                                                                        float f18;
                                                                        try {
                                                                            pt_ pt_5 = this;
                                                                            pt_ pt_6 = pt_5;
                                                                            f18 = pt_5.g;
                                                                            float f19 = this.i - 0.0f;
                                                                            f17 = f19 == 0.0f ? 0 : (f19 > 0.0f ? 1 : -1);
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw matchException;
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw matchException;
                                                                        }
                                                                        pt_6.g = f18 + (float)(f17 > 0 ? 45 : -45);
                                                                    }
                                                                }
                                                                if (this.i < 0.0f) {
                                                                    this.g += 180.0f;
                                                                }
                                                                break block127;
                                                            }
                                                            if (this.j != 0.0f) {
                                                                block121: {
                                                                    float f20;
                                                                    try {
                                                                        float f21 = this.j - 1.0f;
                                                                        f20 = f21 == 0.0f ? 0 : (f21 > 0.0f ? 1 : -1);
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw matchException;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw matchException;
                                                                    }
                                                                    if (f20 < 0) break block121;
                                                                    this.g += -90.0f;
                                                                    break block127;
                                                                }
                                                                if (this.j <= 1.0f) {
                                                                    this.g += 90.0f;
                                                                }
                                                            }
                                                        }
                                                        if (this.g != -420.0f) {
                                                            this.g %= 360.0f;
                                                            travelEvent.d = this.g;
                                                            travelEvent.a(new Object[0]);
                                                        }
                                                        if (this.n == pt_.l.player.tickCount) {
                                                            travelEvent.e = this.o;
                                                            travelEvent.a(new Object[0]);
                                                            this.h = this.o;
                                                            return;
                                                        }
                                                        bl2 = pt_.l.options.keyShift.isDown();
                                                        bl = pt_.l.options.keyJump.isDown();
                                                        try {
                                                            if (StringDecryptor.a("\u00fd", (Object)this.a, (long)6539503425276148089L, (long)l13) == false) break block122;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        pt_ pt_7 = this;
                                                        if (pt_7.k) break block122;
                                                        boolean bl3 = bl;
                                                        if (bl3 || bl2) break block122;
                                                        Object[] objectArray4 = new Object[1];
                                                        objectArray4[0] = l16;
                                                        object = StringDecryptor.a("\u00fd", (Object)this.p, (Object)objectArray4, (long)6627818535926719283L, (long)l13);
                                                        break block130;
                                                    }
                                                    StringDecryptor.a("\u00fd", (Object)this.p, (Object)new Object[0], (long)6397899011291790920L, (long)l13);
                                                    Object[] objectArray5 = new Object[1];
                                                    objectArray5[0] = l15;
                                                    Object[] objectArray6 = new Object[4];
                                                    objectArray6[3] = tb_.b(objectArray5);
                                                    objectArray6[2] = Float.valueOf(pt_.l.player.getYRot());
                                                    objectArray6[1] = l14;
                                                    objectArray6[0] = pt_.l.player.getDeltaMovement();
                                                    object = t0.a(objectArray6);
                                                    try {
                                                        if (!bl2) break block123;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    pt_ pt_8 = this;
                                                    if (pt_8.g != -420.0f) break block131;
                                                    object = 90.0f;
                                                    break block132;
                                                }
                                                try {
                                                    Object[] objectArray7 = new Object[1];
                                                    objectArray7[0] = l12;
                                                    if (StringDecryptor.a("\u00fd", (Object)this.a, (Object)objectArray7, (long)6556379507872042167L, (long)l13) != cX.GrimRocket) break block124;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                f5 = 7.5f * this.a.G.a(new Object[0]).floatValue();
                                                break block133;
                                            }
                                            f5 = this.a.J.a(new Object[0]).floatValue();
                                        }
                                        object = f5;
                                    }
                                    this.d.a(new Object[0]);
                                    break block130;
                                }
                                if (!bl) break block134;
                                try {
                                    pt_2 = this;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (pt_2.g != -420.0f) break block135;
                                object = -90.0f;
                                break block136;
                            }
                            try {
                                Object[] objectArray8 = new Object[1];
                                objectArray8[0] = l12;
                                if (StringDecryptor.a("\u00fd", (Object)this.a, (Object)objectArray8, (long)6556379507872042167L, (long)l13) != cX.GrimRocket) break block125;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            f = -7.5f * this.a.F.a(new Object[0]).floatValue();
                            break block137;
                        }
                        f = -this.a.I.a(new Object[0]).floatValue();
                    }
                    object = f;
                }
                this.d.a(new Object[0]);
                break block130;
            }
            if (pt_.l.player.getY() < this.m) {
                object -= 0.5f;
            }
        }
        hc_ hc_2 = new hc_(pt_.l.player);
        hc_ hc_3 = new hc_(pt_.l.player.getYRot(), (float)object);
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = 1.0;
        objectArray9[0] = hc_3;
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l11;
        hc_3 = hc_2.f(objectArray9).b(objectArray10);
        hc_ hc_4 = hc_3.h(new Object[]{hc_2});
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = hc_4;
        objectArray11[0] = l10;
        Pair[] pairArray = hc_.a(objectArray11);
        hc_ hc_5 = hc_4;
        double d = 3.4028234663852886E38;
        Pair[] pairArray2 = pairArray;
        int n = pairArray2.length;
        int n10 = 0;
        while (true) {
            if (n10 >= n) {
                travelEvent.e = this.h = hc_5.b(new Object[0]);
                travelEvent.a(new Object[0]);
                this.n = pt_.l.player.tickCount;
                this.o = this.h;
                return;
            }
            Pair pair = pairArray2[n10];
            Object[] objectArray12 = new Object[3];
            objectArray12[2] = pair;
            objectArray12[1] = hc_2;
            objectArray12[0] = l;
            hc_ hc_6 = hc_.l(objectArray12);
            double d9 = hc_6.a(new Object[0]).distanceTo(hc_3.a(new Object[0]));
            if (d9 < d) {
                hc_5 = hc_6;
                d = d9;
            }
            ++n10;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l(Object[] var1_1) {
        block141: {
            block143: {
                block144: {
                    block140: {
                        block152: {
                            block136: {
                                block139: {
                                    block153: {
                                        block137: {
                                            block138: {
                                                block135: {
                                                    block151: {
                                                        block150: {
                                                            block149: {
                                                                block133: {
                                                                    block148: {
                                                                        block147: {
                                                                            block132: {
                                                                                block131: {
                                                                                    block146: {
                                                                                        block145: {
                                                                                            block129: {
                                                                                                block130: {
                                                                                                    block142: {
                                                                                                        var2_2 = (gF)var1_1[0];
                                                                                                        var3_3 = (Long)var1_1[1];
                                                                                                        v0 = var3_3;
                                                                                                        var5_4 = v0 ^ 90413615567575L;
                                                                                                        var7_5 = v0 ^ 38431352779143L;
                                                                                                        var9_6 = v0 ^ 19958574399448L;
                                                                                                        var11_7 = StringDecryptor.a("r", (long)-7467324396309891616L, (long)var3_3);
                                                                                                        v1 = new Object[1];
                                                                                                        v1[0] = var5_4;
                                                                                                        v2 /* !! */  = r1.a(v1);
                                                                                                        if (var11_7 != false) break block142;
                                                                                                        if (!v2 /* !! */ ) {
                                                                                                            return;
                                                                                                        }
                                                                                                        v3 = pt_.l.player;
                                                                                                        if (var3_3 < 0L) break block143;
                                                                                                        v2 /* !! */  = v3.isFallFlying();
                                                                                                    }
                                                                                                    if (var3_3 <= 0L) { /* pseudo: GOTO lbl28 */ }
                                                                                                    if (!v2 /* !! */ ) break block144;
                                                                                                    try {
                                                                                                        v4 = new Object[1];
                                                                                                        v4[0] = var7_5;
                                                                                                        v2 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)v4, (long)-7353048337702849122L, (long)var3_3);
lbl28:
                                                                                                        // 2 sources

                                                                                                        v5 = var11_7;
                                                                                                        if (var3_3 < 0L) break block129;
                                                                                                        if (v5 != false) break block130;
                                                                                                    }
                                                                                                    catch (MatchException v6) {
                                                                                                        throw v6;
                                                                                                    }
                                                                                                    catch (MatchException v7) {
                                                                                                        throw v7;
                                                                                                    }
                                                                                                    if (!v2 /* !! */ ) {
                                                                                                        return;
                                                                                                    }
                                                                                                    v2 /* !! */  = StringDecryptor.a("\u00fd", (Object)m6.x, (Object)new Object[0], (long)-7471213038992707123L, (long)var3_3);
                                                                                                }
                                                                                                if (var3_3 <= 0L) break block145;
                                                                                                v5 = var11_7;
                                                                                            }
                                                                                            if (v5 == false) {
                                                                                                try {
                                                                                                    if (!v2 /* !! */ ) break block131;
                                                                                                }
                                                                                                catch (MatchException v8) {
                                                                                                    throw v8;
                                                                                                }
                                                                                                catch (MatchException v9) {
                                                                                                    throw v9;
                                                                                                }
                                                                                                v2 /* !! */  = m6.x.y.a();
                                                                                            }
                                                                                        }
                                                                                        if (var3_3 < 0L) { /* pseudo: GOTO lbl60 */ }
                                                                                        if (!v2 /* !! */ ) break block146;
                                                                                        try {
                                                                                            var2_2.b = false;
                                                                                            var2_2.c = true;
                                                                                            if (var3_3 <= 0L) break block131;
                                                                                            v2 /* !! */  = var11_7;
lbl60:
                                                                                            // 2 sources

                                                                                            if (!v2 /* !! */ ) break block131;
                                                                                        }
                                                                                        catch (MatchException v10) {
                                                                                            throw v10;
                                                                                        }
                                                                                        catch (MatchException v11) {
                                                                                            throw v11;
                                                                                        }
                                                                                    }
                                                                                    var2_2.b = true;
                                                                                    var2_2.c = false;
                                                                                }
                                                                                v12 = var2_2.b;
                                                                                if (var3_3 <= 0L || var11_7 != false) break block147;
                                                                                try {
                                                                                    if (!v12) break block132;
                                                                                }
                                                                                catch (MatchException v13) {
                                                                                    throw v13;
                                                                                }
                                                                                catch (MatchException v14) {
                                                                                    throw v14;
                                                                                }
                                                                                v15 = 1.0f;
                                                                                break block148;
                                                                            }
                                                                            v12 = var2_2.c;
                                                                        }
                                                                        v15 = v12 != false ? -1.0f : 0.0f;
                                                                    }
                                                                    this.i = v15;
                                                                    v16 = var2_2.d;
                                                                    if (var3_3 <= 0L || var11_7 != false) break block149;
                                                                    try {
                                                                        if (!v16) break block133;
                                                                    }
                                                                    catch (MatchException v17) {
                                                                        throw v17;
                                                                    }
                                                                    catch (MatchException v18) {
                                                                        throw v18;
                                                                    }
                                                                    v19 = 1.0f;
                                                                    break block150;
                                                                }
                                                                v16 = var2_2.e;
                                                            }
                                                            v19 = v16 != false ? -1.0f : 0.0f;
                                                        }
                                                        this.j = v19;
                                                        cfr_temp_0 = this.i - 0.0f;
                                                        v20 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                        if (var11_7 != false) break block151;
                                                        try {
                                                            if (v20 == false) {
                                                            }
                                                            // pseudo: GOTO lbl_1000
                                                        }
                                                        catch (MatchException v21) {
                                                            throw v21;
                                                        }
                                                        catch (MatchException v22) {
                                                            throw v22;
                                                        }
                                                        cfr_temp_1 = this.j - 0.0f;
                                                        v23 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
                                                        if (v23 != false) lbl_1000:
                                                        // 2 sources

                                                        {
                                                            v20 = (float)true;
                                                        } else {
                                                            v20 = (float)false;
                                                        }
                                                    }
                                                    this.k = v20;
                                                    this.e = false;
                                                    v25 = new Object[1];
                                                    v25[0] = var9_6;
                                                    v26 /* !! */  = var2_2.a(v25);
                                                    v27 = var11_7;
                                                    if (var3_3 >= 0L) {
                                                        if (v27 == false) {
                                                            block134: {
                                                                try {
                                                                    if (!v26 /* !! */ ) break block134;
                                                                }
                                                                catch (MatchException v28) {
                                                                    throw v28;
                                                                }
                                                                catch (MatchException v29) {
                                                                    throw v29;
                                                                }
                                                                var2_2.a(new Object[0]);
                                                                if (var11_7 == false) return;
                                                            }
                                                            v26 /* !! */  = StringDecryptor.a("\u00fd", (Object)this.a, (long)-7342612551733593696L, (long)var3_3);
                                                        }
                                                        v27 = var11_7;
                                                    }
                                                    if (v27 == false) {
                                                        try {
                                                            if (v26 /* !! */  != false) return;
                                                        }
                                                        catch (MatchException v31) {
                                                            throw v31;
                                                        }
                                                        catch (MatchException v32) {
                                                            throw v32;
                                                        }
                                                        v33 = this;
                                                        if (var3_3 < 0L || var11_7 != false) break block135;
                                                        v26 /* !! */  = StringDecryptor.a("\u00fd", (Object)v33, (Object)new Object[0], (long)-7490326564613850103L, (long)var3_3);
                                                    }
                                                    if (v26 /* !! */  == false) return;
                                                    v33 = this;
                                                }
                                                v35 = v33.a.W.a();
                                                v36 = cZ.On;
                                                if (var3_3 <= 0L || var11_7 != false) break block152;
                                                try {
                                                    if (v35 != v36) break block136;
                                                }
                                                catch (MatchException v37) {
                                                    throw v37;
                                                }
                                                catch (MatchException v38) {
                                                    throw v38;
                                                }
                                                v39 /* !! */  = var2_2.f;
                                                v40 = var11_7;
                                                if (var3_3 < 0L) break block137;
                                                if (v40 != false) break block138;
                                                if (v39 /* !! */  != false) break block136;
                                                v39 /* !! */  = var2_2.g;
                                            }
                                            if (var3_3 < 0L) break block153;
                                            v40 = var11_7;
                                        }
                                        if (v40 == false) {
                                            try {
                                                if (v39 /* !! */  != false) break block136;
                                            }
                                            catch (MatchException v43) {
                                                throw v43;
                                            }
                                            catch (MatchException v44) {
                                                throw v44;
                                            }
                                            v39 /* !! */  = pt_.l.player.tickCount % 4;
                                        }
                                    }
                                    if (var3_3 > 0L) {
                                        switch (v39 /* !! */  ? 1 : 0) {
                                            case 0: {
                                                try {
                                                    this.i = 1.0f;
                                                    v39 /* !! */  = (int)var11_7;
                                                    if (var3_3 <= 0L) break block139;
                                                    if (v39 /* !! */  == 0) break;
                                                }
                                                catch (MatchException v45) {
                                                    throw v45;
                                                }
                                                catch (MatchException v46) {
                                                    throw v46;
                                                }
                                            }
                                            case 1: {
                                                this.j = -1.0f;
                                                v39 /* !! */  = (int)var11_7;
                                                if (var3_3 <= 0L) break block139;
                                                if (v39 /* !! */  == 0) break;
                                            }
                                            case 2: {
                                                this.i = -1.0f;
                                                v39 /* !! */  = (int)var11_7;
                                                if (var3_3 <= 0L) break block139;
                                                if (v39 /* !! */  == 0) break;
                                            }
                                            case 3: {
                                                this.j = 1.0f;
                                            }
                                        }
                                        v39 /* !! */  = var11_7;
                                    }
                                }
                                if (v39 /* !! */  == false) return;
                            }
                            v35 = this.a.W.a();
                            v36 = cZ.Timer;
                        }
                        if (v35 != v36) return;
                        try {
                            v49 /* !! */  = var2_2.f;
                            if (var3_3 < 0L || var11_7 != false) break block140;
                        }
                        catch (MatchException v50) {
                            throw v50;
                        }
                        catch (MatchException v51) {
                            throw v51;
                        }
                        if (v49 /* !! */  != false) return;
                        v49 /* !! */  = var2_2.g;
                    }
                    if (var3_3 <= 0L) { /* pseudo: GOTO lbl268 */ }
                    if (v49 /* !! */  != false) return;
                    try {
                        this.e = true;
                        v49 /* !! */  = var11_7;
lbl268:
                        // 2 sources

                        if (v49 /* !! */  == false) return;
                    }
                    catch (MatchException v53) {
                        throw v53;
                    }
                    catch (MatchException v54) {
                        throw v54;
                    }
                }
                v3 = pt_.l.player;
            }
            if (v3.getItemBySlot(EquipmentSlot.CHEST).getItem() != Items.ELYTRA) return;
            try {
                v55 = this.a;
                if (var3_3 < 0L || var11_7 != false) break block141;
            }
            catch (MatchException v56) {
                throw v56;
            }
            catch (MatchException v57) {
                throw v57;
            }
            if (v55.D.a() == false) return;
            v55 = this.a;
        }
        if (v55.y.a() == cX.Packet) return;
        var2_2.f = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void m(Object[] objectArray) {
        long l;
        block48: {
            boolean bl;
            block50: {
                CallSite callSite;
                f0 f02;
                block49: {
                    CallSite callSite2;
                    long l10;
                    block46: {
                        block47: {
                            f02 = (f0)objectArray[0];
                            l10 = (Long)objectArray[1];
                            long l11 = l10;
                            l = l11 ^ 0x86CDB105B6BL;
                            long l12 = l11 ^ 0x4F49F9B36C27L;
                            callSite2 = StringDecryptor.a("r", (long)-8791358815422044096L, (long)l10);
                            pt_ pt_2 = this;
                            if (callSite2 == false) {
                                try {
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l12;
                                    if (StringDecryptor.a("\u00fd", (Object)pt_2, (Object)objectArray2, (long)-8911263821421352898L, (long)l10) == false) return;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                pt_2 = this;
                            }
                            if (pt_2.a.W.a() != cZ.Timer) return;
                            try {
                                if (f02.g != dJ.Press) return;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            bl = pt_.l.options.keyUp.matches(f02.f);
                            callSite = callSite2;
                            if (l10 <= 0L) break block46;
                            if (callSite != false) break block47;
                            if (bl) break block48;
                            bl = pt_.l.options.keyDown.matches(f02.f);
                        }
                        callSite = callSite2;
                    }
                    if (l10 > 0L) {
                        if (callSite == false) {
                            try {
                                if (bl) break block48;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            bl = pt_.l.options.keyLeft.matches(f02.f);
                        }
                        callSite = callSite2;
                    }
                    if (l10 >= 0L) {
                        if (callSite == false) {
                            try {
                                if (bl) break block48;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            bl = pt_.l.options.keyRight.matches(f02.f);
                        }
                        callSite = callSite2;
                    }
                    if (l10 <= 0L) break block49;
                    if (callSite == false) {
                        try {
                            if (bl) break block48;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl = pt_.l.options.keyJump.matches(f02.f);
                    }
                    if (l10 <= 0L) break block50;
                    callSite = callSite2;
                }
                if (callSite == false) {
                    try {
                        if (bl) break block48;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = pt_.l.options.keyShift.matches(f02.f);
                }
            }
            if (!bl) return;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = this.a;
        objectArray3[0] = l;
        uZ.b(objectArray3);
        this.e = false;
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

