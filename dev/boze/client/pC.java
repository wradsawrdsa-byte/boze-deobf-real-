/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.StringDecryptor;
import dev.boze.client.TravelEvent;
import dev.boze.client.fV;
import dev.boze.client.gF;
import dev.boze.client.gc_;
import dev.boze.client.gf_;
import dev.boze.client.hb_;
import dev.boze.client.hc_;
import dev.boze.client.kd_;
import dev.boze.client.nA;
import dev.boze.client.pA;
import dev.boze.client.s_;
import java.lang.invoke.CallSite;
import net.minecraft.world.level.block.WebBlock;

public class pC
extends pA {
    private float b;
    private float c;
    private float d = -420.0f;

    public pC(nA nA2) {
        super(nA2);
    }

    @Override
    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
    }

    @Override
    public void b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
    }

    @Override
    public void c(Object[] objectArray) {
        gc_ gc_2 = (gc_)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    @Override
    public void d(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        gf_ gf_2 = (gf_)objectArray[1];
    }

    @Override
    public void e(Object[] objectArray) {
        fV fV2 = (fV)objectArray[0];
    }

    @Override
    public void f(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        TravelEvent travelEvent = (TravelEvent)objectArray[1];
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void g(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        hb_ hb_2;
        block91: {
            pC pC2;
            block89: {
                block90: {
                    block87: {
                        float f;
                        block86: {
                            hb_2 = (hb_)objectArray[0];
                            long l12 = (Long)objectArray[1];
                            long l13 = l12;
                            long l14 = l13 ^ 0x7C6B24D1F314L;
                            l11 = l13 ^ 0x645655F03A1FL;
                            long l15 = l13 ^ 0x19C1A6CA99CEL;
                            l10 = l13 ^ 0x340480E72CBFL;
                            l = l13 ^ 0x36E7EE9D5B03L;
                            long l16 = l13 ^ 0x4635A61A573EL;
                            long l17 = l13 ^ 0x686C7AC614B0L;
                            long l18 = l13 ^ 0x2F095AAA068DL;
                            CallSite callSite = StringDecryptor.a("r", (long)-7096892680888639592L, (long)l12);
                            if (pC.l.player.isShiftKeyDown()) {
                                return;
                            }
                            if (!this.a.E.a().booleanValue()) {
                                boolean bl;
                                try {
                                    bl = pC.l.player.isInWater();
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (bl) return;
                                if (pC.l.player.isUnderWater()) return;
                                if (pC.l.player.isInLava()) {
                                    return;
                                }
                            }
                            if (!this.a.F.a().booleanValue()) {
                                boolean bl;
                                try {
                                    Object[] objectArray2 = new Object[2];
                                    objectArray2[1] = WebBlock.class;
                                    objectArray2[0] = l16;
                                    bl = s_.o(objectArray2);
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (bl) {
                                    return;
                                }
                            }
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l14;
                            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-7115460212586267493L, (long)l12) != false) {
                                return;
                            }
                            if (!kd_.x.y.a().booleanValue()) {
                                Object[] objectArray4 = new Object[2];
                                objectArray4[1] = l15;
                                objectArray4[0] = false;
                                StringDecryptor.a("\u00fd", (Object)this.a, (Object)objectArray4, (long)-7031753004521968626L, (long)l12);
                                Object[] objectArray5 = new Object[3];
                                objectArray5[2] = new Object[0];
                                objectArray5[1] = l17;
                                objectArray5[0] = "Speed -> Mode -> Ghost only works with GhostRotations -> Silent on";
                                ChatUtility.f(objectArray5);
                                return;
                            }
                            if (hb_2.a(new Object[0])) {
                                this.d = -420.0f;
                                return;
                            }
                            Object[] objectArray6 = new Object[1];
                            objectArray6[0] = l18;
                            this.d = kd_.x.d(objectArray6);
                            if (this.b == 0.0f) {
                                float f5;
                                try {
                                    float f10 = this.c - 0.0f;
                                    f5 = f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (f5 != false) break block86;
                                this.d = -420.0f;
                                return;
                            }
                        }
                        if (this.b == 0.0f) break block89;
                        try {
                            float f11 = this.c - 1.0f;
                            f = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (f < 0) break block87;
                        pC pC3 = this;
                        pC pC4 = pC3;
                        float f12 = pC3.d;
                        float f13 = this.b - 0.0f;
                        float f14 = f13 == 0.0f ? 0 : (f13 > 0.0f ? 1 : -1);
                        pC4.d = f12 + (float)(f14 > 0 ? -45 : 45);
                        break block90;
                    }
                    if (this.c <= -1.0f) {
                        float f;
                        float f15;
                        try {
                            pC pC5 = this;
                            pC pC6 = pC5;
                            f15 = pC5.d;
                            float f16 = this.b - 0.0f;
                            f = f16 == 0.0f ? 0 : (f16 > 0.0f ? 1 : -1);
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        pC6.d = f15 + (float)(f > 0 ? 45 : -45);
                    }
                }
                if (this.b < 0.0f) {
                    this.d += 180.0f;
                }
                break block91;
            }
            try {
                pC2 = this;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (pC2.c != 0.0f) {
                pC pC7;
                block88: {
                    float f;
                    try {
                        float f17 = this.c - 1.0f;
                        f = f17 == 0.0f ? 0 : (f17 > 0.0f ? 1 : -1);
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (f < 0) break block88;
                    this.d += -90.0f;
                    break block91;
                }
                try {
                    pC7 = this;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (pC7.c <= 1.0f) {
                    this.d += 90.0f;
                }
            }
        }
        this.d %= 360.0f;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l;
        hc_ hc_2 = new hc_(this.d, kd_.x.c(objectArray7));
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = this.a.T.a();
        objectArray8[1] = l11;
        objectArray8[0] = hc_2;
        hc_ hc_3 = hb_2.a(new Object[0]).e(objectArray8);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l10;
        hc_ hc_4 = hc_3.b(objectArray9).a(new Object[0]);
        hb_2.a(new Object[]{hc_4});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void h(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object v13 = null;
        Object[] v14 = new Object[0];
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object[] v23 = new Object[0];
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        boolean v28 = false;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v4 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var11_7 = null;
        long var2_3 = 0L;
        Object var4_2 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block75: {
            block82: {
                block81: {
                    block74: {
                        block80: {
                            block79: {
                                block73: {
                                    block78: {
                                        block72: {
                                            block71: {
                                                block77: {
                                                    block76: {
                                                        block68: {
                                                            block69: {
                                                                block70: {
                                                                    var4_2 = (gF)var1_1[0];
                                                                    var2_3 = (Long)var1_1[1];
                                                                    v0 = var2_3;
                                                                    var5_4 = v0 ^ 8142337129493L;
                                                                    var7_5 = v0 ^ 125948444800498L;
                                                                    var9_6 = v0 ^ 67316294817855L;
                                                                    var11_7 = StringDecryptor.a("r", (long)-3277566398672580455L, (long)var2_3);
                                                                    v1 /* !! */  = pC.l.player.isShiftKeyDown();
                                                                    if (var11_7 == null) {
                                                                        if (v1 /* !! */ ) {
                                                                            return;
                                                                        }
                                                                        v1 /* !! */  = this.a.E.a();
                                                                    }
                                                                    if (var11_7 != null) break block76;
                                                                    try {
                                                                        if (v1 /* !! */ ) break block68;
                                                                    }
                                                                    catch (MatchException v2) {
                                                                        throw v2;
                                                                    }
                                                                    catch (MatchException v3) {
                                                                        throw v3;
                                                                    }
                                                                    v1 /* !! */  = pC.l.player.isInWater();
                                                                    v4 = var11_7;
                                                                    if (var2_3 < 0L) break block69;
                                                                    if (v4 != null) break block70;
                                                                    if (v1 /* !! */  != false) return;
                                                                    v1 /* !! */  = pC.l.player.isUnderWater();
                                                                }
                                                                v4 = var11_7;
                                                            }
                                                            if (var2_3 > 0L) {
                                                                if (v4 == null) {
                                                                    try {
                                                                        if (v1 /* !! */  != false) return;
                                                                    }
                                                                    catch (MatchException v7) {
                                                                        throw v7;
                                                                    }
                                                                    catch (MatchException v8) {
                                                                        throw v8;
                                                                    }
                                                                    v1 /* !! */  = pC.l.player.isInLava();
                                                                }
                                                                v4 = var11_7;
                                                            }
                                                            if (var2_3 <= 0L) break block77;
                                                            if (v4 == null) {
                                                                if (v1 /* !! */ ) {
                                                                    return;
                                                                } else {
                                                                    // pseudo: GOTO lbl56
                                                                }
                                                            }
                                                            break block76;
                                                        }
                                                        v1 /* !! */  = this.a.F.a();
                                                    }
                                                    v4 = var11_7;
                                                }
                                                if (v4 != null) break block72;
                                                try {
                                                    if (v1 /* !! */ ) break block71;
                                                }
                                                catch (MatchException v9) {
                                                    throw v9;
                                                }
                                                catch (MatchException v10) {
                                                    throw v10;
                                                }
                                                v11 = new Object[2];
                                                v11[1] = WebBlock.class;
                                                v11[0] = var9_6;
                                                v1 /* !! */  = s_.o(v11);
                                                if (var11_7 != null) break block72;
                                                if (v1 /* !! */ ) {
                                                    return;
                                                }
                                            }
                                            v13 = this;
                                            if (var2_3 < 0L || var11_7 != null) break block78;
                                            v14 = new Object[1];
                                            v14[0] = var5_4;
                                            v1 /* !! */  = StringDecryptor.a("\u00fd", (Object)v13, (Object)v14, (long)-3296153692749433958L, (long)var2_3);
                                        }
                                        if (v1 /* !! */ ) {
                                            return;
                                        }
                                        v13 = this;
                                    }
                                    v15 = var4_2.b;
                                    if (var2_3 < 0L || var11_7 != null) break block79;
                                    try {
                                        if (!v15) break block73;
                                    }
                                    catch (MatchException v16) {
                                        throw v16;
                                    }
                                    catch (MatchException v17) {
                                        throw v17;
                                    }
                                    v18 = 1.0f;
                                    break block80;
                                }
                                v15 = var4_2.c;
                            }
                            v18 = v15 != false ? -1.0f : 0.0f;
                        }
                        v13.b = v18;
                        v19 = var4_2.d;
                        if (var2_3 <= 0L || var11_7 != null) break block81;
                        try {
                            if (!v19) break block74;
                        }
                        catch (MatchException v20) {
                            throw v20;
                        }
                        catch (MatchException v21) {
                            throw v21;
                        }
                        v22 = 1.0f;
                        break block82;
                    }
                    v19 = var4_2.e;
                }
                v22 = v19 != false ? -1.0f : 0.0f;
            }
            this.c = v22;
            v23 = new Object[1];
            v23[0] = var7_5;
            v24 = var4_2.a(v23);
            if (var2_3 >= 0L && var11_7 == null) {
                try {
                    if (v24 == false) return;
                }
                catch (MatchException v25) {
                    throw v25;
                }
                catch (MatchException v26) {
                    throw v26;
                }
                var4_2.a(new Object[0]);
                v27 = var4_2;
                v28 = true;
                v27.b = v28;
                v24 = this.a.Q.a();
            }
            if (var2_3 <= 0L) { /* pseudo: GOTO lbl152 */ }
            if (v24) break block75;
            try {
                v24 = pC.l.player.onGround();
lbl152:
                // 2 sources

                if (!v24) break block75;
            }
            catch (MatchException v30) {
                throw v30;
            }
            catch (MatchException v31) {
                throw v31;
            }
            var4_2.f = true;
        }
        var4_2.h = true;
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

