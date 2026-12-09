/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.dI;
import dev.boze.client.dv_;
import dev.boze.client.hS;
import dev.boze.client.iK;
import dev.boze.client.iX;
import dev.boze.client.iw_;
import dev.boze.client.q6;
import dev.boze.client.qc_;
import dev.boze.client.qj_;
import dev.boze.client.qt_;
import dev.boze.client.qx_;
import dev.boze.client.rM;
import dev.boze.client.tS;
import dev.boze.client.th_;
import dev.boze.client.ti_;
import dev.boze.client.tj_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.function.IntConsumer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import org.lwjgl.glfw.GLFW;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class i2
extends iw_ {
    private final tS g;
    private final rM h;
    private String i;
    private int j;
    private double k;
    private double m;
    private double n;
    private int o;
    private boolean p;
    private int q;
    private String r;
    private int s;
    private double t;
    private double u;
    private double v;
    private double w;
    private static final long x = 38786727759748L;
    private static final Map B = new HashMap(13);

    public i2(long l, tS tS2, rM rM2) {
        long l10 = (l = x ^ l) ^ 0x4B1ED79B0627L;
        super(l10, tS2.a, 0.8, 0.4);
        this.j = 0;
        this.o = 0;
        this.p = false;
        this.q = -1;
        this.r = "";
        this.s = 0;
        this.g = tS2;
        this.h = rM2;
        this.i = "";
    }

    private double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = x ^ l) ^ 0xE922279609AL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l10;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l10;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l10;
        return dv_.EXPAND_LESS.a(objectArray2) + dv_.EXPAND_MORE.a(objectArray3) + dv_.EDIT.a(objectArray4) + dv_.DELETE.a(objectArray5) + hS.a * 9.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    @Override
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean f(Object[] objectArray) {
        boolean bl;
        long l;
        int n;
        block123: {
            boolean bl2;
            long l10;
            long l11;
            long l12;
            double d;
            double d9;
            block124: {
                long l13;
                long l14;
                block115: {
                    d9 = (Double)objectArray[0];
                    d = (Double)objectArray[1];
                    long l15 = (Long)objectArray[2];
                    n = (Integer)objectArray[3];
                    long l16 = l15 = x ^ l15;
                    l12 = l16 ^ 0x1D8680B854C9L;
                    l = l16 ^ 0x6665F1251ABAL;
                    l14 = l16 ^ 0x730A557228F3L;
                    l11 = l16 ^ 0x5179C212507CL;
                    long l17 = l16 ^ 0x4B25592CFAF1L;
                    l10 = l16 ^ 0x4DF59297DB4EL;
                    long l18 = l16 ^ 0x7F1D84A2AB58L;
                    l13 = l16 ^ 0x6A8EE9B37001L;
                    long l19 = l16 ^ 0x65C115844CFEL;
                    CallSite callSite = StringDecryptor.a("r", (long)-7491516663354230072L, (long)l15);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l10;
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = "Close";
                    objectArray3[0] = l17;
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l10;
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l12;
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l10;
                    Object[] objectArray7 = new Object[2];
                    objectArray7[1] = "Close";
                    objectArray7[0] = l17;
                    Object[] objectArray8 = new Object[1];
                    objectArray8[0] = l10;
                    Object[] objectArray9 = new Object[1];
                    objectArray9[0] = l12;
                    Object[] objectArray10 = new Object[7];
                    objectArray10[6] = q6.a(objectArray8).h(objectArray9) + hS.a * 6.0;
                    objectArray10[5] = q6.a(objectArray6).f(objectArray7) + hS.a * 6.0;
                    objectArray10[4] = l11;
                    objectArray10[3] = this.c + this.e - q6.a(objectArray4).h(objectArray5) - hS.a * 12.0;
                    objectArray10[2] = this.b + this.d * 0.5 - q6.a(objectArray2).f(objectArray3) * 0.5 - hS.a * 3.0;
                    objectArray10[1] = d;
                    objectArray10[0] = d9;
                    try {
                        if (!i2.e(objectArray10)) break block115;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray11 = new Object[1];
                    objectArray11[0] = l;
                    this.f(objectArray11);
                    i2.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
                    Object[] objectArray12 = new Object[2];
                    objectArray12[1] = l19;
                    objectArray12[0] = new iX(l18, this.h);
                    wo.j.a(objectArray12);
                    return true;
                }
                Object[] objectArray13 = new Object[7];
                objectArray13[6] = this.m;
                objectArray13[5] = this.d - hS.a * 24.0;
                objectArray13[4] = l11;
                objectArray13[3] = this.k;
                objectArray13[2] = this.b + hS.a * 12.0;
                objectArray13[1] = d;
                objectArray13[0] = d9;
                if (!i2.e(objectArray13)) break block124;
                int n10 = 0;
                while (n10 < Math.min(this.g.d.size(), 12)) {
                    block128: {
                        block129: {
                            i2 i22;
                            int n11;
                            block122: {
                                int n12;
                                double d10;
                                double d11;
                                double d12;
                                block120: {
                                    block127: {
                                        i2 i23;
                                        block121: {
                                            double d13;
                                            block118: {
                                                block126: {
                                                    block119: {
                                                        double d14;
                                                        block116: {
                                                            block125: {
                                                                int n13;
                                                                block117: {
                                                                    boolean bl3;
                                                                    n11 = n10 + this.o;
                                                                    double d15 = this.b + hS.a * 18.0;
                                                                    double d16 = this.k + (double)n10 * (this.n + hS.a * 2.0) + hS.a * 6.0;
                                                                    double d17 = this.d - hS.a * 36.0;
                                                                    Object[] objectArray14 = new Object[1];
                                                                    objectArray14[0] = l14;
                                                                    d12 = d16 + this.n * 0.5 - qc_.a(objectArray14) * 0.5;
                                                                    Object[] objectArray15 = new Object[1];
                                                                    objectArray15[0] = l14;
                                                                    d11 = qc_.a(objectArray15);
                                                                    double d18 = d15 + d17 - hS.a * 6.0;
                                                                    Object[] objectArray16 = new Object[1];
                                                                    objectArray16[0] = l13;
                                                                    d14 = d18 - dv_.DELETE.a(objectArray16);
                                                                    try {
                                                                        Object[] objectArray17 = new Object[1];
                                                                        objectArray17[0] = l13;
                                                                        Object[] objectArray18 = new Object[7];
                                                                        objectArray18[6] = d11;
                                                                        objectArray18[5] = dv_.DELETE.a(objectArray17);
                                                                        objectArray18[4] = l11;
                                                                        objectArray18[3] = d12;
                                                                        objectArray18[2] = d14;
                                                                        objectArray18[1] = d;
                                                                        objectArray18[0] = d9;
                                                                        bl3 = i2.e(objectArray18);
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw matchException;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw matchException;
                                                                    }
                                                                    if (!bl3) break block116;
                                                                    int n14 = this.q;
                                                                    int n15 = n11;
                                                                    if (n14 != n15) break block117;
                                                                    this.q = -1;
                                                                    this.r = "";
                                                                    break block125;
                                                                }
                                                                try {
                                                                    n13 = this.q--;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw matchException;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw matchException;
                                                                }
                                                                if (n13 > n11) {
                                                                    // empty if block
                                                                }
                                                            }
                                                            this.g.d.remove(n11);
                                                            i2.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
                                                            return true;
                                                        }
                                                        Object[] objectArray19 = new Object[1];
                                                        objectArray19[0] = l13;
                                                        d13 = d14 - hS.a * 3.0 - dv_.EDIT.a(objectArray19);
                                                        try {
                                                            Object[] objectArray20 = new Object[1];
                                                            objectArray20[0] = l13;
                                                            Object[] objectArray21 = new Object[7];
                                                            objectArray21[6] = d11;
                                                            objectArray21[5] = dv_.EDIT.a(objectArray20);
                                                            objectArray21[4] = l11;
                                                            objectArray21[3] = d12;
                                                            objectArray21[2] = d13;
                                                            objectArray21[1] = d;
                                                            objectArray21[0] = d9;
                                                            if (!i2.e(objectArray21)) break block118;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        i2 i24 = this;
                                                        if (i24.q != n11) break block119;
                                                        Object[] objectArray22 = new Object[1];
                                                        objectArray22[0] = l;
                                                        this.f(objectArray22);
                                                        break block126;
                                                    }
                                                    Object[] objectArray23 = new Object[1];
                                                    objectArray23[0] = l;
                                                    this.f(objectArray23);
                                                    this.q = n11;
                                                    this.r = (String)this.g.d.get(n11);
                                                    this.s = this.r.length();
                                                }
                                                i2.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
                                                return true;
                                            }
                                            Object[] objectArray24 = new Object[1];
                                            objectArray24[0] = l13;
                                            d10 = d13 - hS.a * 3.0 - dv_.EXPAND_MORE.a(objectArray24);
                                            try {
                                                Object[] objectArray25 = new Object[1];
                                                objectArray25[0] = l13;
                                                Object[] objectArray26 = new Object[7];
                                                objectArray26[6] = d11;
                                                objectArray26[5] = dv_.EXPAND_MORE.a(objectArray25);
                                                objectArray26[4] = l11;
                                                objectArray26[3] = d12;
                                                objectArray26[2] = d10;
                                                objectArray26[1] = d;
                                                objectArray26[0] = d9;
                                                if (!i2.e(objectArray26)) break block120;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            int n16 = n11;
                                            if (n16 >= this.g.d.size() - 1) return true;
                                            Collections.swap(this.g.d, n11, n11 + 1);
                                            int n17 = this.q;
                                            int n18 = n11;
                                            if (n17 != n18) break block121;
                                            this.q = n11 + 1;
                                            break block127;
                                        }
                                        try {
                                            i23 = this;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        if (i23.q == n11 + 1) {
                                            this.q = n11;
                                        }
                                    }
                                    i2.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
                                    return true;
                                }
                                Object[] objectArray27 = new Object[1];
                                objectArray27[0] = l13;
                                double d19 = d10 - hS.a * 3.0 - dv_.EXPAND_LESS.a(objectArray27);
                                Object[] objectArray28 = new Object[1];
                                objectArray28[0] = l13;
                                Object[] objectArray29 = new Object[7];
                                objectArray29[6] = d11;
                                objectArray29[5] = dv_.EXPAND_LESS.a(objectArray28);
                                objectArray29[4] = l11;
                                objectArray29[3] = d12;
                                objectArray29[2] = d19;
                                objectArray29[1] = d;
                                objectArray29[0] = d9;
                                if (!i2.e(objectArray29)) break block128;
                                try {
                                    n12 = n11;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (n12 <= 0) return true;
                                Collections.swap(this.g.d, n11, n11 - 1);
                                int n19 = this.q;
                                int n20 = n11;
                                if (n19 != n20) break block122;
                                this.q = n11 - 1;
                                break block129;
                            }
                            try {
                                i22 = this;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (i22.q == n11 - 1) {
                                this.q = n11;
                            }
                        }
                        i2.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
                        return true;
                    }
                    ++n10;
                }
                return true;
            }
            Object[] objectArray30 = new Object[1];
            objectArray30[0] = l10;
            Object[] objectArray31 = new Object[1];
            objectArray31[0] = l12;
            Object[] objectArray32 = new Object[7];
            objectArray32[6] = hS.a * 16.0;
            objectArray32[5] = hS.a * 16.0;
            objectArray32[4] = l11;
            objectArray32[3] = this.k + this.m + hS.a * 4.0 + q6.a(objectArray30).h(objectArray31) * 0.5;
            objectArray32[2] = this.b + hS.a * 12.0 + (this.d - hS.a * 42.0);
            objectArray32[1] = d;
            objectArray32[0] = d9;
            if (i2.e(objectArray32)) {
                int n21;
                try {
                    n21 = this.i.length();
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (n21 <= 0) return true;
                Object[] objectArray33 = new Object[1];
                objectArray33[0] = l;
                this.f(objectArray33);
                this.g.d.add(this.i);
                this.i = "";
                this.j = 0;
                i2.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
                return true;
            }
            Object[] objectArray34 = new Object[7];
            objectArray34[6] = this.w;
            objectArray34[5] = this.v;
            objectArray34[4] = l11;
            objectArray34[3] = this.u;
            objectArray34[2] = this.t;
            objectArray34[1] = d;
            objectArray34[0] = d9;
            if (!i2.e(objectArray34)) return true;
            try {
                bl2 = this.p;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!bl2) break block123;
            Object[] objectArray35 = new Object[2];
            objectArray35[1] = n;
            objectArray35[0] = false;
            this.g.b.b(objectArray35);
            this.p = false;
            ti_.a = false;
            return true;
        }
        if (n != 0) return true;
        try {
            bl = ti_.a;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (bl) return true;
        Object[] objectArray36 = new Object[1];
        objectArray36[0] = l;
        this.f(objectArray36);
        this.p = true;
        ti_.a = true;
        i2.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean c(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        double d9 = (Double)objectArray[2];
        double d10 = (Double)objectArray[3];
        long l10 = l;
        long l11 = l10 ^ 0x10EB98212FDAL;
        long l12 = l10 ^ 0L;
        CallSite callSite = StringDecryptor.a("r", (long)-1771589758769809635L, (long)l);
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = this.m;
        objectArray2[5] = this.d - hS.a * 24.0;
        objectArray2[4] = l11;
        objectArray2[3] = this.k;
        objectArray2[2] = this.b + hS.a * 12.0;
        objectArray2[1] = d9;
        objectArray2[0] = d;
        boolean bl = i2.e(objectArray2);
        if (callSite == false) {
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
                this.o = (int)Mth.clamp((double)this.o - d10, 0.0, (double)Mth.clamp(this.g.d.size() - 12, 0, this.g.d.size()));
                return true;
            }
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = d10;
            objectArray3[2] = d9;
            objectArray3[1] = l12;
            objectArray3[0] = d;
            bl = super.c(objectArray3);
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean d(Object[] var1_1) {
        Object v0 = null;
        Object[] v1 = new Object[0];
        Object[] v2 = new Object[0];
        Object[] v3 = new Object[0];
        Object[] v4 = new Object[0];
        Object[] v5 = new Object[0];
        Object[] v6 = new Object[0];
        long var11_8 = 0L;
        Object var13_9 = null;
        Object var14_10 = null;
        Object var14_11 = null;
        Object var14_12 = null;
        Object var14_13 = null;
        Object var15_14 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        Object var5_5 = null;
        Object var6_4 = null;
        long var7_6 = 0L;
        long var9_7 = 0L;
        block99: {
            block100: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (Integer)var1_1[1];
                var6_4 = (Integer)var1_1[2];
                var5_5 = (Integer)var1_1[3];
                v0 = var2_2;
                var7_6 = v0 ^ 103140485781379L;
                var9_7 = v0 ^ 0L;
                var11_8 = v0 ^ 39271861728808L;
                var13_9 = StringDecryptor.a("r", (long)-5432875402791823782L, (long)var2_2);
                if (this.p) {
                    if (var4_3 == 256) {
                        v1 = new Object[2];
                        v1[1] = -1;
                        v1[0] = true;
                        this.g.b.b(v1);
                    } else {
                        v2 = new Object[2];
                        v2[1] = var4_3;
                        v2[0] = true;
                        this.g.b.b(v2);
                    }
                    this.p = false;
                    ti_.a = false;
                    return true;
                }
                if (this.q < 0) break block100;
                if (var4_3 != 256) { /* pseudo: GOTO lbl_1000 */ }
                this.q = -1;
                this.r = "";
                this.s = 0;
                return true;
lbl_1000:
                // 1 sources

                {
                    if (var4_3 != 257) { /* pseudo: GOTO lbl_1000 */ }
                }
                v3 = new Object[1];
                v3[0] = var11_8;
                this.f(v3);
                i2.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
                return true;
lbl_1000:
                // 1 sources

                {
                    if (var4_3 != 259) { /* pseudo: GOTO lbl46 */ }
                }
                try {
                    if (this.s <= 0) return true;
                    this.r = this.r.substring(0, this.s - 1) + this.r.substring(this.s);
                    --this.s;
                    return true;
lbl46:
                    // 1 sources

                    if (var4_3 == 261) {
                    }
                    // pseudo: GOTO lbl55
                }
                catch (Exception var14_11) {
                    // empty catch block
                    return true;
                }
                {
                    if (this.s >= this.r.length()) return true;
                    this.r = this.r.substring(0, this.s) + this.r.substring(this.s + 1);
                    return true;
lbl55:
                    // 1 sources

                    if (var4_3 != 263) { /* pseudo: GOTO lbl59 */ }
                }
                {
                    if (this.s <= 0) return true;
                    --this.s;
                    return true;
lbl59:
                    // 1 sources

                    if (var4_3 != 262) { /* pseudo: GOTO lbl63 */ }
                }
                {
                    if (this.s >= this.r.length()) return true;
                    ++this.s;
                    return true;
lbl63:
                    // 1 sources

                    if (var4_3 == 268) {
                        this.s = 0;
                        return true;
                    }
                    if (var4_3 != 269) { /* pseudo: GOTO lbl_1000 */ }
                    this.s = this.r.length();
                    return true;
                }
lbl_1000:
                // 1 sources

                {
                    if (var4_3 != 86) return true;
                    v4 = new Object[2];
                    v4[1] = var7_6;
                    v4[0] = 341;
                    if (th_.a(v4) == false) return true;
                    var14_10 = GLFW.glfwGetClipboardString((long)i2.l.getWindow().handle());
                    if (var14_10 == null) return true;
                    if (var14_10.isEmpty() != false) return true;
                    var15_14 = var14_10.replace("\n", " ").replace("\r", "");
                    this.r = this.r.substring(0, this.s) + var15_14 + this.r.substring(this.s);
                    this.s += var15_14.length();
                    return true;
                }
            }
            try {
                if (var4_3 == 259) {
                }
                // pseudo: GOTO lbl94
            }
            catch (Exception var14_13) {
                // empty catch block
                break block99;
            }
            {
                if (this.j > 0) {
                    this.i = this.i.substring(0, this.j - 1) + this.i.substring(this.j);
                    --this.j;
                }
                break block99;
lbl94:
                // 1 sources

                if (var4_3 != 261) { /* pseudo: GOTO lbl98 */ }
            }
            {
                if (this.j < this.i.length()) {
                    this.i = this.i.substring(0, this.j) + this.i.substring(this.j + 1);
                }
                break block99;
lbl98:
                // 1 sources

                if (var4_3 != 263) { /* pseudo: GOTO lbl102 */ }
            }
            {
                if (this.j > 0) {
                    --this.j;
                }
                break block99;
lbl102:
                // 1 sources

                if (var4_3 != 262) { /* pseudo: GOTO lbl106 */ }
            }
            {
                if (this.j < this.i.length()) {
                    ++this.j;
                }
                break block99;
lbl106:
                // 1 sources

                if (var4_3 == 268) {
                    this.j = 0;
                    break block99;
                }
                if (var4_3 == 269) {
                    this.j = this.i.length();
                    break block99;
                }
                if (var4_3 != 257) { /* pseudo: GOTO lbl_1000 */ }
            }
            {
                if (this.i.length() <= 0) break block99;
                this.g.d.add(this.i);
            }
            this.i = "";
            this.j = 0;
            i2.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
            break block99;
lbl_1000:
            // 1 sources

            {
                if (var4_3 != 86) break block99;
                v5 = new Object[2];
                v5[1] = var7_6;
                v5[0] = 341;
                if (!th_.a(v5) || (var14_12 = GLFW.glfwGetClipboardString((long)i2.l.getWindow().handle())) == null || var14_12.isEmpty()) break block99;
                // pseudo: var14_12.chars().forEach((IntConsumer)LambdaMetafactory.metafactory(null, null, null, (I)V, lambda$keyPressed$0(int ), (I)V)((i2)this));
            }
        }
        v6 = new Object[4];
        v6[3] = var5_5;
        v6[2] = var6_4;
        v6[1] = var4_3;
        v6[0] = var9_7;
        return super.d(v6);
    }

    /*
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$keyPressed$0(int var1_1) {
        var2_2 = i2.x ^ 20349917189275L;
        var4_3 = var2_2 ^ 118259415410202L;
        var7_4 = (char)var1_1;
        var6_5 = iK.b();
        try {
            v0 = var7_4;
        }
        catch (MatchException v1) {
            try {
                throw i2.a((Exception)v1);
            }
            catch (MatchException v2) {
                throw i2.a((Exception)v2);
            }
        }
        {
            if (v0 != '\n') { /* pseudo: GOTO lbl40 */ }
        }
        try {
            try {
                if (this.i.length() <= 0) return;
            }
            catch (MatchException v3) {
                throw i2.a((Exception)v3);
            }
            this.g.d.add(this.i);
        }
        catch (MatchException v4) {
            throw i2.a((Exception)v4);
        }
        try {
            this.i = "";
            this.j = 0;
            return;
lbl40:
            // 1 sources

            v5 = new Object[2];
            v5[1] = (int)var7_4;
            v5[0] = var4_3;
            this.d(v5);
            return;
        }
        catch (MatchException v6) {
            throw i2.a((Exception)v6);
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

