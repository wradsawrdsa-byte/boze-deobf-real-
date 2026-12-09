/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.hS;
import dev.boze.client.mixin.ToastManagerAccessor;
import dev.boze.client.nL;
import dev.boze.client.nM;
import dev.boze.client.q6;
import dev.boze.client.qb_;
import dev.boze.client.qj_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.t2;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class kf_
extends Module {
    public final DoubleOption x;
    public final BooleanOption y;
    private double z;
    private double A;
    private double B;
    private double C;
    private double D;
    private double E;
    private boolean F;
    private int G;
    private boolean H;
    private boolean I;
    private static String J;
    private static final long bb;
    private static final Map jb;
    private static final long pb;

    public kf_(short s, int n, int n10, String string, String string2, double d, double d9) {
        long l = ((long)s << 48 | (long)n << 32 >>> 16 | (long)n10 << 48 >>> 48) ^ bb;
        long l10 = l ^ 0x7F4658E9F1B0L;
        this(string, string2, l10, ModuleCategory.Hud, d, d9);
    }

    public kf_(String string, String string2, long l, ModuleCategory moduleCategory, double d, double d9) {
        long l10 = (l = bb ^ l) ^ 0x2100A7706B31L;
        int n = (int)(l10 >>> 48);
        int n10 = (int)(l10 << 16 >>> 32);
        int n11 = (int)(l10 << 48 >>> 48);
        this(string, string2, moduleCategory, (double)nL.e(new Object[0]) * 1.5 * hS.a, (double)nL.e(new Object[0]) / 4.0 * hS.a, (short)n, 1, n10, d, (short)n11, d9);
    }

    public kf_(String string, String string2, ModuleCategory moduleCategory, double d, double d9, short s, int n, int n10, double d10, short s10, double d11) {
        long l = ((long)s << 48 | (long)n10 << 32 >>> 16 | (long)s10 << 48 >>> 48) ^ bb;
        long l10 = l ^ 0x6CA70640F359L;
        super(string, string2, moduleCategory, l10);
        this.x = new DoubleOption("Scale", 1.0, 0.5, 1.5, 0.05, "Scale modifier for this HUD module");
        this.y = new BooleanOption("Background", true, "Draw background", () -> false);
        this.F = false;
        this.G = 1;
        this.B = d10;
        this.C = d11;
        this.z = Mth.clamp(d, 0.0, (double)kf_.l.getWindow().getGuiScaledWidth() / 2.0);
        this.A = Mth.clamp(d9, 0.0, (double)kf_.l.getWindow().getGuiScaledHeight() / 2.0);
        this.G = n;
    }

    @Override
    public void b(CompoundTag compoundTag) {
        super.b(compoundTag);
        compoundTag.getCompound("settings").ifPresent(this::a);
    }

    @Override
    public CompoundTag b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0L;
        long l12 = l10 ^ 0x106F2075D996L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        CompoundTag compoundTag = super.b(objectArray2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = compoundTag.getCompoundOrEmpty("settings");
        objectArray3[0] = l12;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-8823320050647805150L, (long)l);
        return compoundTag;
    }

    @Override
    public CompoundTag e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0L;
        long l12 = l10 ^ 0x7BFFBB086333L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        CompoundTag compoundTag = super.e(objectArray2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = compoundTag;
        objectArray3[0] = l12;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)4550938799503567239L, (long)l);
        return compoundTag;
    }

    // removed duplicate method

    @Override
    public Module a(CompoundTag compoundTag) {
        this.z = compoundTag.getDoubleOr("x", this.z);
        this.A = compoundTag.getDoubleOr("y", this.A);
        this.G = compoundTag.getIntOr("a", this.G);
        this.H = compoundTag.getBooleanOr("sX", this.H);
        this.I = compoundTag.getBooleanOr("sY", this.I);
        return super.a(compoundTag);
    }

    public abstract void b(Object[] var1);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        long l12;
        boolean bl;
        qv_ qv_2;
        long l13;
        String string;
        block31: {
            boolean bl2;
            long l14;
            block32: {
                CallSite callSite;
                block29: {
                    CallSite callSite2;
                    block30: {
                        string = (String)objectArray[0];
                        l13 = (Long)objectArray[1];
                        qv_2 = (qv_)objectArray[2];
                        bl = (Boolean)objectArray[3];
                        long l15 = l13 = bb ^ l13;
                        long l16 = l15 ^ 0x5466AB38B9D6L;
                        l14 = l15 ^ 0x1F0620D81DC6L;
                        l12 = l15 ^ 0x7D63DFCF187BL;
                        l11 = l15 ^ 0x30796680435BL;
                        l10 = l15 ^ 0x58D397BE50C9L;
                        l = l15 ^ 0x75C7EEE689D8L;
                        long l17 = l15 ^ 0x43FAFA4F3C26L;
                        long l18 = l15 ^ 0x72D6180EF81EL;
                        long l19 = l15 ^ 0x956C858CF2FL;
                        CallSite callSite3 = StringDecryptor.a("r", (long)188763924795298590L, (long)l13);
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l11;
                        Object[] objectArray3 = new Object[3];
                        objectArray3[2] = bl;
                        objectArray3[1] = string;
                        objectArray3[0] = l18;
                        Object[] objectArray4 = new Object[1];
                        objectArray4[0] = q6.a(objectArray2).e(objectArray3) + (double)nM.x.C.a(new Object[0]).intValue() * 2.0;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)179058902602285758L, (long)l13);
                        callSite2 = callSite3;
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = l11;
                        Object[] objectArray6 = new Object[2];
                        objectArray6[1] = l19;
                        objectArray6[0] = bl;
                        Object[] objectArray7 = new Object[1];
                        objectArray7[0] = q6.a(objectArray5).g(objectArray6) + (double)nM.x.D.a(new Object[0]).intValue() * 2.0;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)38221646015010032L, (long)l13);
                        bl2 = nM.x.ac.a();
                        if (callSite2 != false) {
                            block28: {
                                try {
                                    if (!bl2) break block28;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                boolean bl3 = this.y.a();
                                if (!bl3) break block28;
                                bl2 = nM.x.aa.a();
                                callSite = callSite2;
                                if (l13 < 0L) break block29;
                                if (callSite == false) break block30;
                                if (!bl2) break block28;
                                Object[] objectArray8 = new Object[1];
                                objectArray8[0] = l10;
                                Object[] objectArray9 = new Object[1];
                                objectArray9[0] = l12;
                                Object[] objectArray10 = new Object[1];
                                objectArray10[0] = l16;
                                Object[] objectArray11 = new Object[7];
                                objectArray11[6] = l17;
                                objectArray11[5] = Float.valueOf(1.0f);
                                objectArray11[4] = qx_.a.b.a(objectArray10);
                                objectArray11[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)23930499340903965L, (long)l13);
                                objectArray11[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)111933550598105269L, (long)l13);
                                objectArray11[1] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)118408195900651053L, (long)l13);
                                objectArray11[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)204141545126665474L, (long)l13);
                                qb_.a.r(objectArray11);
                            }
                            bl2 = this.y.a();
                        }
                    }
                    if (l13 <= 0L) break block32;
                    callSite = callSite2;
                }
                if (callSite != false) {
                    try {
                        if (!bl2) break block31;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl2 = nM.x.aa.a();
                }
            }
            if (bl2) {
                Object[] objectArray12 = new Object[1];
                objectArray12[0] = l10;
                Object[] objectArray13 = new Object[1];
                objectArray13[0] = l12;
                Object[] objectArray14 = new Object[6];
                objectArray14[5] = nM.x.ab.a(new Object[0]);
                objectArray14[4] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)23930499340903965L, (long)l13);
                objectArray14[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)111933550598105269L, (long)l13);
                objectArray14[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray13, (long)118408195900651053L, (long)l13);
                objectArray14[1] = l14;
                objectArray14[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray12, (long)204141545126665474L, (long)l13);
                qj_.g(objectArray14);
            }
        }
        Object[] objectArray15 = new Object[1];
        objectArray15[0] = l11;
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l10;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l12;
        Object[] objectArray18 = new Object[6];
        objectArray18[5] = bl;
        objectArray18[4] = qv_2;
        objectArray18[3] = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray17, (long)118408195900651053L, (long)l13) + (double)nM.x.D.a(new Object[0]).intValue());
        objectArray18[2] = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray16, (long)204141545126665474L, (long)l13) + (double)nM.x.C.a(new Object[0]).intValue());
        objectArray18[1] = string;
        objectArray18[0] = l;
        q6.a(objectArray15).i(objectArray18);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        boolean bl;
        qv_ qv_2;
        qv_ qv_3;
        long l14;
        String string;
        String string2;
        block31: {
            boolean bl2;
            long l15;
            block32: {
                CallSite callSite;
                block29: {
                    CallSite callSite2;
                    block30: {
                        string2 = (String)objectArray[0];
                        string = (String)objectArray[1];
                        l14 = (Long)objectArray[2];
                        qv_3 = (qv_)objectArray[3];
                        qv_2 = (qv_)objectArray[4];
                        bl = (Boolean)objectArray[5];
                        long l16 = l14 = bb ^ l14;
                        long l17 = l16 ^ 0x794602C3400DL;
                        l15 = l16 ^ 0x32268923E41DL;
                        l13 = l16 ^ 0x1B8904C09B3FL;
                        l12 = l16 ^ 0x50437634E1A0L;
                        l11 = l16 ^ 0x1D59CF7BBA80L;
                        l10 = l16 ^ 0x75F33E45A912L;
                        l = l16 ^ 0x58E7471D7003L;
                        long l18 = l16 ^ 0x6EDA53B4C5FDL;
                        long l19 = l16 ^ 0x5FF6B1F501C5L;
                        long l20 = l16 ^ 0x247661A336F4L;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l11;
                        Object[] objectArray3 = new Object[3];
                        objectArray3[2] = bl;
                        objectArray3[1] = string2 + " " + string;
                        objectArray3[0] = l19;
                        Object[] objectArray4 = new Object[1];
                        objectArray4[0] = q6.a(objectArray2).e(objectArray3) + (double)nM.x.C.a(new Object[0]).intValue() * 2.0;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-313272581824119963L, (long)l14);
                        CallSite callSite3 = StringDecryptor.a("r", (long)-340669475715093819L, (long)l14);
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = l11;
                        Object[] objectArray6 = new Object[2];
                        objectArray6[1] = l20;
                        objectArray6[0] = bl;
                        Object[] objectArray7 = new Object[1];
                        objectArray7[0] = q6.a(objectArray5).g(objectArray6) + (double)nM.x.D.a(new Object[0]).intValue() * 2.0;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)-478253186120979157L, (long)l14);
                        callSite2 = callSite3;
                        bl2 = nM.x.ac.a();
                        if (callSite2 != false) {
                            block28: {
                                try {
                                    if (!bl2) break block28;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                boolean bl3 = this.y.a();
                                if (!bl3) break block28;
                                bl2 = nM.x.aa.a();
                                callSite = callSite2;
                                if (l14 <= 0L) break block29;
                                if (callSite == false) break block30;
                                if (!bl2) break block28;
                                Object[] objectArray8 = new Object[1];
                                objectArray8[0] = l10;
                                Object[] objectArray9 = new Object[1];
                                objectArray9[0] = l12;
                                Object[] objectArray10 = new Object[1];
                                objectArray10[0] = l17;
                                Object[] objectArray11 = new Object[7];
                                objectArray11[6] = l18;
                                objectArray11[5] = Float.valueOf(1.0f);
                                objectArray11[4] = qx_.a.b.a(objectArray10);
                                objectArray11[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-464388042221101114L, (long)l14);
                                objectArray11[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-552104542387121810L, (long)l14);
                                objectArray11[1] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)-540565542208221194L, (long)l14);
                                objectArray11[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)-356227989398657831L, (long)l14);
                                qb_.a.r(objectArray11);
                            }
                            bl2 = this.y.a();
                        }
                    }
                    if (l14 <= 0L) break block32;
                    callSite = callSite2;
                }
                if (callSite != false) {
                    try {
                        if (!bl2) break block31;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl2 = nM.x.aa.a();
                }
            }
            if (bl2) {
                Object[] objectArray12 = new Object[1];
                objectArray12[0] = l10;
                Object[] objectArray13 = new Object[1];
                objectArray13[0] = l12;
                Object[] objectArray14 = new Object[6];
                objectArray14[5] = nM.x.ab.a(new Object[0]);
                objectArray14[4] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-464388042221101114L, (long)l14);
                objectArray14[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-552104542387121810L, (long)l14);
                objectArray14[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray13, (long)-540565542208221194L, (long)l14);
                objectArray14[1] = l15;
                objectArray14[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray12, (long)-356227989398657831L, (long)l14);
                qj_.g(objectArray14);
            }
        }
        Object[] objectArray15 = new Object[1];
        objectArray15[0] = l11;
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l10;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l12;
        Object[] objectArray18 = new Object[6];
        objectArray18[5] = bl;
        objectArray18[4] = qv_3;
        objectArray18[3] = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray17, (long)-540565542208221194L, (long)l14) + (double)nM.x.D.a(new Object[0]).intValue());
        objectArray18[2] = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray16, (long)-356227989398657831L, (long)l14) + (double)nM.x.C.a(new Object[0]).intValue());
        objectArray18[1] = string2;
        objectArray18[0] = l;
        q6.a(objectArray15).i(objectArray18);
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l11;
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l10;
        Object[] objectArray21 = new Object[1];
        objectArray21[0] = l11;
        Object[] objectArray22 = new Object[2];
        objectArray22[1] = string2 + " ";
        objectArray22[0] = l13;
        Object[] objectArray23 = new Object[1];
        objectArray23[0] = l12;
        Object[] objectArray24 = new Object[6];
        objectArray24[5] = bl;
        objectArray24[4] = qv_2;
        objectArray24[3] = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray23, (long)-540565542208221194L, (long)l14) + (double)nM.x.D.a(new Object[0]).intValue());
        objectArray24[2] = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray20, (long)-356227989398657831L, (long)l14) + (double)nM.x.C.a(new Object[0]).intValue() + q6.a(objectArray21).f(objectArray22));
        objectArray24[1] = string;
        objectArray24[0] = l;
        q6.a(objectArray19).i(objectArray24);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void f(Object[] objectArray) {
        Object v12 = null;
        Object v14 = null;
        Object var31_20 = null;
        Object object;
        reference var31_20;
        long l;
        block39: {
            long l10;
            long l11;
            long l12;
            long l13;
            long l14;
            boolean bl;
            qv_ qv_2;
            qv_ qv_3;
            qv_ qv_4;
            String string;
            String string2;
            String string3;
            block37: {
                long l15;
                block38: {
                    reference v14;
                    block35: {
                        block36: {
                            string3 = (String)objectArray[0];
                            string2 = (String)objectArray[1];
                            string = (String)objectArray[2];
                            qv_4 = (qv_)objectArray[3];
                            qv_3 = (qv_)objectArray[4];
                            qv_2 = (qv_)objectArray[5];
                            bl = (Boolean)objectArray[6];
                            l = (Long)objectArray[7];
                            long l16 = l = bb ^ l;
                            long l17 = l16 ^ 0x25E0861371DCL;
                            l15 = l16 ^ 0x6E800DF3D5CCL;
                            l14 = l16 ^ 0x472F8010AAEEL;
                            l13 = l16 ^ 0xCE5F2E4D071L;
                            l12 = l16 ^ 0x41FF4BAB8B51L;
                            l11 = l16 ^ 0x2955BA9598C3L;
                            l10 = l16 ^ 0x441C3CD41D2L;
                            long l18 = l16 ^ 0x327CD764F42CL;
                            long l19 = l16 ^ 0x35035253014L;
                            long l20 = l16 ^ 0x78D0E5730725L;
                            reference v12 = StringDecryptor.a("r", (long)-3849189770387334380L, (long)l);
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l12;
                            Object[] objectArray3 = new Object[3];
                            objectArray3[2] = bl;
                            objectArray3[1] = string3 + " " + string2 + " " + string;
                            objectArray3[0] = l19;
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = q6.a(objectArray2).e(objectArray3) + (double)nM.x.C.a(new Object[0]).intValue() * 2.0;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-3857803011899209036L, (long)l);
                            Object[] objectArray5 = new Object[1];
                            objectArray5[0] = l12;
                            Object[] objectArray6 = new Object[2];
                            objectArray6[1] = l20;
                            objectArray6[0] = bl;
                            Object[] objectArray7 = new Object[1];
                            objectArray7[0] = q6.a(objectArray5).g(objectArray6) + (double)nM.x.D.a(new Object[0]).intValue() * 2.0;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)-3995330704931070726L, (long)l);
                            var31_20 = v12;
                            object = nM.x.ac.a();
                            if (var31_20 != false) {
                                block34: {
                                    try {
                                        if (!object) break block34;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    boolean bl2 = this.y.a();
                                    if (!bl2) break block34;
                                    object = nM.x.aa.a();
                                    v14 = var31_20;
                                    if (l < 0L) break block35;
                                    if (v14 == false) break block36;
                                    if (!object) break block34;
                                    Object[] objectArray8 = new Object[1];
                                    objectArray8[0] = l11;
                                    Object[] objectArray9 = new Object[1];
                                    objectArray9[0] = l13;
                                    Object[] objectArray10 = new Object[1];
                                    objectArray10[0] = l17;
                                    Object[] objectArray11 = new Object[7];
                                    objectArray11[6] = l18;
                                    objectArray11[5] = Float.valueOf(1.0f);
                                    objectArray11[4] = qx_.a.b.a(objectArray10);
                                    objectArray11[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-4008356295430574569L, (long)l);
                                    objectArray11[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-3924927213653008193L, (long)l);
                                    objectArray11[1] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)-3913951167883968985L, (long)l);
                                    objectArray11[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)-3828288238002940664L, (long)l);
                                    qb_.a.r(objectArray11);
                                }
                                object = this.y.a();
                            }
                        }
                        if (l < 0L) break block38;
                        v14 = var31_20;
                    }
                    if (v14 != false) {
                        try {
                            if (!object) break block37;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        object = nM.x.aa.a();
                    }
                }
                if (l <= 0L) break block39;
                if (object) {
                    Object[] objectArray12 = new Object[1];
                    objectArray12[0] = l11;
                    Object[] objectArray13 = new Object[1];
                    objectArray13[0] = l13;
                    Object[] objectArray14 = new Object[6];
                    objectArray14[5] = nM.x.ab.a(new Object[0]);
                    objectArray14[4] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-4008356295430574569L, (long)l);
                    objectArray14[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-3924927213653008193L, (long)l);
                    objectArray14[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray13, (long)-3913951167883968985L, (long)l);
                    objectArray14[1] = l15;
                    objectArray14[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray12, (long)-3828288238002940664L, (long)l);
                    qj_.g(objectArray14);
                }
            }
            Object[] objectArray15 = new Object[1];
            objectArray15[0] = l12;
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l11;
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = l13;
            Object[] objectArray18 = new Object[6];
            objectArray18[5] = bl;
            objectArray18[4] = qv_4;
            objectArray18[3] = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray17, (long)-3913951167883968985L, (long)l) + (double)nM.x.D.a(new Object[0]).intValue());
            objectArray18[2] = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray16, (long)-3828288238002940664L, (long)l) + (double)nM.x.C.a(new Object[0]).intValue());
            objectArray18[1] = string3;
            objectArray18[0] = l10;
            q6.a(objectArray15).i(objectArray18);
            Object[] objectArray19 = new Object[1];
            objectArray19[0] = l12;
            Object[] objectArray20 = new Object[1];
            objectArray20[0] = l11;
            Object[] objectArray21 = new Object[1];
            objectArray21[0] = l12;
            Object[] objectArray22 = new Object[2];
            objectArray22[1] = string3 + " ";
            objectArray22[0] = l14;
            Object[] objectArray23 = new Object[1];
            objectArray23[0] = l13;
            Object[] objectArray24 = new Object[6];
            objectArray24[5] = bl;
            objectArray24[4] = qv_3;
            objectArray24[3] = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray23, (long)-3913951167883968985L, (long)l) + (double)nM.x.D.a(new Object[0]).intValue());
            objectArray24[2] = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray20, (long)-3828288238002940664L, (long)l) + (double)nM.x.C.a(new Object[0]).intValue() + q6.a(objectArray21).f(objectArray22));
            objectArray24[1] = string2;
            objectArray24[0] = l10;
            q6.a(objectArray19).i(objectArray24);
            Object[] objectArray25 = new Object[1];
            objectArray25[0] = l12;
            Object[] objectArray26 = new Object[1];
            objectArray26[0] = l11;
            Object[] objectArray27 = new Object[1];
            objectArray27[0] = l12;
            Object[] objectArray28 = new Object[2];
            objectArray28[1] = string3 + " " + string2 + " ";
            objectArray28[0] = l14;
            Object[] objectArray29 = new Object[1];
            objectArray29[0] = l13;
            Object[] objectArray30 = new Object[6];
            objectArray30[5] = bl;
            objectArray30[4] = qv_2;
            objectArray30[3] = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray29, (long)-3913951167883968985L, (long)l) + (double)nM.x.D.a(new Object[0]).intValue());
            objectArray30[2] = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray26, (long)-3828288238002940664L, (long)l) + (double)nM.x.C.a(new Object[0]).intValue() + q6.a(objectArray27).f(objectArray28));
            objectArray30[1] = string;
            objectArray30[0] = l10;
            q6.a(objectArray25).i(objectArray30);
            object = StringDecryptor.a("r", (long)-3894393004626537860L, (long)l);
        }
        if (l > 0L) {
            if (!object) return;
            object = ++var31_20;
        }
        StringDecryptor.a("r", (int)object, (long)-3976115311828782486L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void g(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        boolean bl;
        qv_ qv_2;
        qv_ qv_3;
        qv_ qv_4;
        String string;
        String string2;
        String string3;
        block31: {
            boolean bl2;
            long l15;
            block32: {
                CallSite callSite;
                block29: {
                    CallSite callSite2;
                    int n;
                    block30: {
                        n = (Integer)objectArray[0];
                        string3 = (String)objectArray[1];
                        string2 = (String)objectArray[2];
                        string = (String)objectArray[3];
                        qv_4 = (qv_)objectArray[4];
                        int n10 = (Integer)objectArray[5];
                        int n11 = (Integer)objectArray[6];
                        qv_3 = (qv_)objectArray[7];
                        qv_2 = (qv_)objectArray[8];
                        bl = (Boolean)objectArray[9];
                        long l16 = l14 = ((long)n << 32 | (long)n10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ bb;
                        long l17 = l16 ^ 0x131ECAB93017L;
                        l15 = l16 ^ 0x587E41599407L;
                        l13 = l16 ^ 0x71D1CCBAEB25L;
                        l12 = l16 ^ 0x3A1BBE4E91BAL;
                        l11 = l16 ^ 0x77010701CA9AL;
                        l10 = l16 ^ 0x1FABF63FD908L;
                        l = l16 ^ 0x32BF8F670019L;
                        long l18 = l16 ^ 0x4829BCEB5E7L;
                        long l19 = l16 ^ 0x35AE798F71DFL;
                        long l20 = l16 ^ 0x4E2EA9D946EEL;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l11;
                        Object[] objectArray3 = new Object[3];
                        objectArray3[2] = bl;
                        objectArray3[1] = string3 + string2 + string;
                        objectArray3[0] = l19;
                        Object[] objectArray4 = new Object[1];
                        objectArray4[0] = q6.a(objectArray2).e(objectArray3) + (double)nM.x.C.a(new Object[0]).intValue() * 2.0;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-8377431533375812737L, (long)l14);
                        CallSite callSite3 = StringDecryptor.a("r", (long)-8403760118581912865L, (long)l14);
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = l11;
                        Object[] objectArray6 = new Object[2];
                        objectArray6[1] = l20;
                        objectArray6[0] = bl;
                        Object[] objectArray7 = new Object[1];
                        objectArray7[0] = q6.a(objectArray5).g(objectArray6) + (double)nM.x.D.a(new Object[0]).intValue() * 2.0;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)-8554995299050513103L, (long)l14);
                        callSite2 = callSite3;
                        bl2 = nM.x.ac.a();
                        if (callSite2 != false) {
                            block28: {
                                try {
                                    if (!bl2) break block28;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                boolean bl3 = this.y.a();
                                if (!bl3) break block28;
                                bl2 = nM.x.aa.a();
                                callSite = callSite2;
                                if (n10 > 0) break block29;
                                if (callSite == false) break block30;
                                if (!bl2) break block28;
                                Object[] objectArray8 = new Object[1];
                                objectArray8[0] = l10;
                                Object[] objectArray9 = new Object[1];
                                objectArray9[0] = l12;
                                Object[] objectArray10 = new Object[1];
                                objectArray10[0] = l17;
                                Object[] objectArray11 = new Object[7];
                                objectArray11[6] = l18;
                                objectArray11[5] = Float.valueOf(1.0f);
                                objectArray11[4] = qx_.a.b.a(objectArray10);
                                objectArray11[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8533120824989536292L, (long)l14);
                                objectArray11[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8625258049082711692L, (long)l14);
                                objectArray11[1] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)-8618221899066458132L, (long)l14);
                                objectArray11[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)-8425101447105014589L, (long)l14);
                                qb_.a.r(objectArray11);
                            }
                            bl2 = this.y.a();
                        }
                    }
                    if (n < 0) break block32;
                    callSite = callSite2;
                }
                if (callSite != false) {
                    try {
                        if (!bl2) break block31;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl2 = nM.x.aa.a();
                }
            }
            if (bl2) {
                Object[] objectArray12 = new Object[1];
                objectArray12[0] = l10;
                Object[] objectArray13 = new Object[1];
                objectArray13[0] = l12;
                Object[] objectArray14 = new Object[6];
                objectArray14[5] = nM.x.ab.a(new Object[0]);
                objectArray14[4] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8533120824989536292L, (long)l14);
                objectArray14[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8625258049082711692L, (long)l14);
                objectArray14[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray13, (long)-8618221899066458132L, (long)l14);
                objectArray14[1] = l15;
                objectArray14[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray12, (long)-8425101447105014589L, (long)l14);
                qj_.g(objectArray14);
            }
        }
        Object[] objectArray15 = new Object[1];
        objectArray15[0] = l11;
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l10;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l12;
        Object[] objectArray18 = new Object[6];
        objectArray18[5] = bl;
        objectArray18[4] = qv_4;
        objectArray18[3] = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray17, (long)-8618221899066458132L, (long)l14) + (double)nM.x.D.a(new Object[0]).intValue());
        objectArray18[2] = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray16, (long)-8425101447105014589L, (long)l14) + (double)nM.x.C.a(new Object[0]).intValue());
        objectArray18[1] = string3;
        objectArray18[0] = l;
        q6.a(objectArray15).i(objectArray18);
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l11;
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l10;
        Object[] objectArray21 = new Object[1];
        objectArray21[0] = l11;
        Object[] objectArray22 = new Object[2];
        objectArray22[1] = string3;
        objectArray22[0] = l13;
        Object[] objectArray23 = new Object[1];
        objectArray23[0] = l12;
        Object[] objectArray24 = new Object[6];
        objectArray24[5] = bl;
        objectArray24[4] = qv_3;
        objectArray24[3] = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray23, (long)-8618221899066458132L, (long)l14) + (double)nM.x.D.a(new Object[0]).intValue());
        objectArray24[2] = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray20, (long)-8425101447105014589L, (long)l14) + (double)nM.x.C.a(new Object[0]).intValue() + q6.a(objectArray21).f(objectArray22));
        objectArray24[1] = string2;
        objectArray24[0] = l;
        q6.a(objectArray19).i(objectArray24);
        Object[] objectArray25 = new Object[1];
        objectArray25[0] = l11;
        Object[] objectArray26 = new Object[1];
        objectArray26[0] = l10;
        Object[] objectArray27 = new Object[1];
        objectArray27[0] = l11;
        Object[] objectArray28 = new Object[2];
        objectArray28[1] = string3 + string2;
        objectArray28[0] = l13;
        Object[] objectArray29 = new Object[1];
        objectArray29[0] = l12;
        Object[] objectArray30 = new Object[6];
        objectArray30[5] = bl;
        objectArray30[4] = qv_2;
        objectArray30[3] = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray29, (long)-8618221899066458132L, (long)l14) + (double)nM.x.D.a(new Object[0]).intValue());
        objectArray30[2] = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray26, (long)-8425101447105014589L, (long)l14) + (double)nM.x.C.a(new Object[0]).intValue() + q6.a(objectArray27).f(objectArray28));
        objectArray30[1] = string;
        objectArray30[0] = l;
        q6.a(objectArray25).i(objectArray30);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void x(Object[] var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object[] v10 = new Object[0];
        Object[] v11 = new Object[0];
        Object[] v12 = new Object[0];
        Object[] v13 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object[] v5 = new Object[0];
        Object[] v6 = new Object[0];
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        Object var18_10 = null;
        Object var19_11 = null;
        Object var21_12 = null;
        Object var23_13 = null;
        double var2_2 = 0.0;
        double var4_3 = 0.0;
        double var6_4 = 0.0;
        long var8_5 = 0L;
        block10: {
            block11: {
                var2_2 = (Double)var1_1[0];
                var4_3 = (Double)var1_1[1];
                var6_4 = (Double)var1_1[2];
                var8_5 = (Long)var1_1[3];
                v0 = var8_5 = kf_.bb ^ var8_5;
                var10_6 = v0 ^ 48382225723899L;
                var12_7 = v0 ^ 57891403565232L;
                var14_8 = v0 ^ 18789089067010L;
                var16_9 = v0 ^ 46524180395000L;
                var18_10 = StringDecryptor.a("r", (long)-7902174610692406315L, (long)var8_5);
                v1 = new Object[1];
                v1[0] = var10_6;
                v2 = StringDecryptor.a("\u00fd", (Object)this, (Object)v1, (long)-7934393808109198535L, (long)var8_5);
                if (var18_10 != false) {
                    try {
                        if (v2 == false) break block10;
                    }
                    catch (MatchException v3) {
                        throw v3;
                    }
                    catch (MatchException v4) {
                        throw v4;
                    }
                    v2 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-7806490370546877900L, (long)var8_5);
                }
                if (v2 == false) break block10;
                var19_11 = var2_2 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-7982655063480679426L, (long)var8_5);
                var21_12 = var4_3 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8053545606271041599L, (long)var8_5);
                var23_13 = 0.0;
                block6: while (var23_13 <= 1.0) {
                    v5 = new Object[1];
                    v5[0] = var14_8;
                    v6 = new Object[3];
                    v6[2] = var23_13;
                    v6[1] = var19_11;
                    v6[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v5, (long)-7917881876219949623L, (long)var8_5);
                    v7 = new Object[1];
                    v7[0] = var12_7;
                    v8 = new Object[3];
                    v8[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v7, (long)-7966900291093944602L, (long)var8_5);
                    v8[1] = var16_9;
                    v8[0] = t2.a(v6);
                    StringDecryptor.a("\u00fd", (Object)this, (Object)v8, (long)-7922714633741041408L, (long)var8_5);
                    var23_13 += 0.1;
                    do {
                        v9 /* !! */  = (double)var18_10;
                        if (var8_5 <= 0L) { /* pseudo: GOTO lbl65 */ }
                        if (v9 /* !! */  == false) break block11;
                        if (var18_10 != false) continue block6;
                    } while (var8_5 < 0L);
                }
                var23_13 = 0.0;
            }
            do {
                v9 /* !! */  = (cfr_temp_0 = var23_13 - 1.0) == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
lbl65:
                // 2 sources

                if (var8_5 < 0L) continue;
                if (v9 /* !! */  > 0) break;
                v10 = new Object[1];
                v10[0] = var14_8;
                v11 = new Object[1];
                v11[0] = var12_7;
                v12 = new Object[3];
                v12[2] = var23_13;
                v12[1] = var21_12;
                v12[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v11, (long)-7966900291093944602L, (long)var8_5);
                v13 = new Object[3];
                v13[2] = t2.a(v12);
                v13[1] = var16_9;
                v13[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)v10, (long)-7917881876219949623L, (long)var8_5);
                StringDecryptor.a("\u00fd", (Object)this, (Object)v13, (long)-7922714633741041408L, (long)var8_5);
                var23_13 += 0.1;
                v9 /* !! */  = (double)var18_10;
            } while (v9 /* !! */  != false);
        }
    }

    public static double a(Object[] objectArray) {
        return nM.x.B.a(new Object[0]) * (double)Math.min(l.getWindow().getGuiScaledWidth(), l.getWindow().getGuiScaledHeight());
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void y(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object v13 = null;
        Object[] v14 = new Object[0];
        Object[] v15 = new Object[0];
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object[] v19 = new Object[0];
        Object[] v2 = new Object[0];
        Object[] v20 = new Object[0];
        Object[] v21 = new Object[0];
        Object[] v22 = new Object[0];
        Object v23 = null;
        Object v24 = null;
        Object[] v25 = new Object[0];
        Object[] v26 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        Object var10_7 = null;
        Object var11_6 = null;
        Object var13_8 = null;
        long var2_2 = 0L;
        double var4_3 = 0.0;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block47: {
            block44: {
                block45: {
                    block40: {
                        block41: {
                            block46: {
                                block43: {
                                    var2_2 = (Long)var1_1[0];
                                    var4_3 = (Double)var1_1[1];
                                    v0 = var2_2 = kf_.bb ^ var2_2;
                                    var6_4 = v0 ^ 133758122343860L;
                                    var8_5 = v0 ^ 100454958127369L;
                                    var11_6 = StringDecryptor.a("r", (Object)new Object[0], (long)2812597518568475271L, (long)var2_2);
                                    var10_7 = StringDecryptor.a("r", (long)2833216130280339153L, (long)var2_2);
                                    cfr_temp_0 = var4_3 - (0.0 + var11_6);
                                    v1 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                    if (var10_7 != false) {
                                        if (v1 < 0) {
                                            var4_3 = (double)var11_6;
                                        }
                                        v1 = (cfr_temp_1 = var4_3 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)2612842313047084410L, (long)var2_2) - ((double)kf_.l.getWindow().getGuiScaledWidth() - var11_6)) == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                    }
                                    if (var10_7 == false) break block43;
                                    if (v1 > 0) {
                                        var4_3 = (double)kf_.l.getWindow().getGuiScaledWidth() - StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)2612842313047084410L, (long)var2_2) - var11_6;
                                    }
                                    v2 = new Object[1];
                                    v2[0] = var6_4;
                                    v3 = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)v2, (long)2624384057637999586L, (long)var2_2) + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)2709478592660767698L, (long)var2_2) / 2.0);
                                    if (var2_2 < 0L) break block44;
                                    cfr_temp_2 = v3 - (double)((float)kf_.l.getWindow().getGuiScaledHeight() / 2.0f);
                                    v1 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                }
                                if (v1 <= 0) break block45;
                                var13_8 = Math.abs(var4_3 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)2612842313047084410L, (long)var2_2) * 0.5 - (double)kf_.l.getWindow().getGuiScaledWidth() * 0.5);
                                cfr_temp_3 = var13_8 - 0.03 * (double)kf_.l.getWindow().getGuiScaledWidth();
                                v4 /* !! */  = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                if (var2_2 >= 0L && var10_7 != false) {
                                    block39: {
                                        try {
                                            if (v4 /* !! */  >= 0) break block39;
                                        }
                                        catch (MatchException v5) {
                                            throw v5;
                                        }
                                        catch (MatchException v6) {
                                            throw v6;
                                        }
                                        StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{3}, (long)2720293926650228166L, (long)var2_2);
                                        v7 = new Object[1];
                                        v7[0] = var8_5;
                                        v8 = new Object[1];
                                        v8[0] = var4_3 - StringDecryptor.a("\u00fd", (Object)this, (Object)v7, (long)2704508305092951573L, (long)var2_2);
                                        StringDecryptor.a("\u00fd", (Object)this, (Object)v8, (long)2710236420990061980L, (long)var2_2);
                                        this.H = true;
                                        v4 /* !! */  = (double)var10_7;
                                        if (var2_2 < 0L) break block40;
                                        if (v4 /* !! */  != false) break block41;
                                    }
                                    v4 /* !! */  = (cfr_temp_4 = var4_3 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)2612842313047084410L, (long)var2_2) / 2.0 - (double)((float)kf_.l.getWindow().getGuiScaledWidth() / 2.0f)) == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                                }
                                if (var2_2 < 0L) { /* pseudo: GOTO lbl70 */ }
                                if (v4 /* !! */  <= 0) break block46;
                                try {
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{4}, (long)2720293926650228166L, (long)var2_2);
                                    v10 = new Object[1];
                                    v10[0] = var8_5;
                                    v11 = new Object[1];
                                    v11[0] = var4_3 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)2612842313047084410L, (long)var2_2) - StringDecryptor.a("\u00fd", (Object)this, (Object)v10, (long)2704508305092951573L, (long)var2_2);
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v11, (long)2710236420990061980L, (long)var2_2);
                                    this.H = false;
                                    v4 /* !! */  = (double)var10_7;
lbl70:
                                    // 2 sources

                                    if (var2_2 <= 0L) break block40;
                                    if (v4 /* !! */  != false) break block41;
                                }
                                catch (MatchException v12) {
                                    throw v12;
                                }
                                catch (MatchException v13) {
                                    throw v13;
                                }
                            }
                            StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{3}, (long)2720293926650228166L, (long)var2_2);
                            v14 = new Object[1];
                            v14[0] = var8_5;
                            v15 = new Object[1];
                            v15[0] = var4_3 - StringDecryptor.a("\u00fd", (Object)this, (Object)v14, (long)2704508305092951573L, (long)var2_2);
                            StringDecryptor.a("\u00fd", (Object)this, (Object)v15, (long)2710236420990061980L, (long)var2_2);
                            this.H = false;
                        }
                        v4 /* !! */  = (double)var10_7;
                    }
                    if (v4 /* !! */  != false) return;
                }
                v3 = Math.abs(var4_3 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)2612842313047084410L, (long)var2_2) * 0.5 - (double)kf_.l.getWindow().getGuiScaledWidth() * 0.5);
            }
            var13_8 = v3;
            cfr_temp_5 = var13_8 - 0.03 * (double)kf_.l.getWindow().getGuiScaledWidth();
            v16 /* !! */  = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
            if (var2_2 > 0L && var10_7 != false) {
                block42: {
                    try {
                        if (v16 /* !! */  >= 0) break block42;
                    }
                    catch (MatchException v17) {
                        throw v17;
                    }
                    catch (MatchException v18) {
                        throw v18;
                    }
                    StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{1}, (long)2720293926650228166L, (long)var2_2);
                    v19 = new Object[1];
                    v19[0] = var8_5;
                    v20 = new Object[1];
                    v20[0] = var4_3 - StringDecryptor.a("\u00fd", (Object)this, (Object)v19, (long)2704508305092951573L, (long)var2_2);
                    StringDecryptor.a("\u00fd", (Object)this, (Object)v20, (long)2710236420990061980L, (long)var2_2);
                    this.H = true;
                    return;
                }
                cfr_temp_6 = var4_3 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)2612842313047084410L, (long)var2_2) / 2.0 - (double)((float)kf_.l.getWindow().getGuiScaledWidth() / 2.0f);
                v16 /* !! */  = cfr_temp_6 == 0.0 ? 0 : (cfr_temp_6 > 0.0 ? 1 : -1);
            }
            if (var2_2 <= 0L) { /* pseudo: GOTO lbl131 */ }
            if (v16 /* !! */  <= 0) break block47;
            try {
                StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{2}, (long)2720293926650228166L, (long)var2_2);
                v21 = new Object[1];
                v21[0] = var8_5;
                v22 = new Object[1];
                v22[0] = var4_3 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)2612842313047084410L, (long)var2_2) - StringDecryptor.a("\u00fd", (Object)this, (Object)v21, (long)2704508305092951573L, (long)var2_2);
                StringDecryptor.a("\u00fd", (Object)this, (Object)v22, (long)2710236420990061980L, (long)var2_2);
                this.H = false;
                v16 /* !! */  = (double)var10_7;
lbl131:
                // 2 sources

                if (v16 /* !! */  != false) return;
            }
            catch (MatchException v23) {
                throw v23;
            }
            catch (MatchException v24) {
                throw v24;
            }
        }
        StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{1}, (long)2720293926650228166L, (long)var2_2);
        v25 = new Object[1];
        v25[0] = var8_5;
        v26 = new Object[1];
        v26[0] = var4_3 - StringDecryptor.a("\u00fd", (Object)this, (Object)v25, (long)2704508305092951573L, (long)var2_2);
        StringDecryptor.a("\u00fd", (Object)this, (Object)v26, (long)2710236420990061980L, (long)var2_2);
        this.H = false;
    }

    // removed duplicate method

    /*
     * Exception decompiling
     */
    private double h(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [9[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void z(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object v13 = null;
        Object[] v14 = new Object[0];
        Object[] v15 = new Object[0];
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object[] v19 = new Object[0];
        Object[] v2 = new Object[0];
        Object[] v20 = new Object[0];
        Object[] v21 = new Object[0];
        Object[] v22 = new Object[0];
        Object v23 = null;
        Object v24 = null;
        Object[] v25 = new Object[0];
        Object[] v26 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        Object var10_7 = null;
        Object var11_6 = null;
        Object var13_8 = null;
        double var2_2 = 0.0;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block47: {
            block44: {
                block45: {
                    block40: {
                        block41: {
                            block46: {
                                block43: {
                                    var2_2 = (Double)var1_1[0];
                                    var4_3 = (Long)var1_1[1];
                                    v0 = var4_3 = kf_.bb ^ var4_3;
                                    var6_4 = v0 ^ 12588477366030L;
                                    var8_5 = v0 ^ 85355994110738L;
                                    var11_6 = StringDecryptor.a("r", (Object)new Object[0], (long)656482372647216275L, (long)var4_3);
                                    var10_7 = StringDecryptor.a("r", (long)840705257375859379L, (long)var4_3);
                                    cfr_temp_0 = var2_2 - (0.0 + var11_6);
                                    v1 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                    if (var10_7 == false) {
                                        if (v1 < 0) {
                                            var2_2 = (double)var11_6;
                                        }
                                        v1 = (cfr_temp_1 = var2_2 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)832622615461375430L, (long)var4_3) - ((double)kf_.l.getWindow().getGuiScaledHeight() - var11_6)) == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                    }
                                    if (var10_7 != false) break block43;
                                    if (v1 > 0) {
                                        var2_2 = (double)kf_.l.getWindow().getGuiScaledHeight() - StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)832622615461375430L, (long)var4_3) - var11_6;
                                    }
                                    v2 = new Object[1];
                                    v2[0] = var8_5;
                                    v3 = (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)v2, (long)652552272825784025L, (long)var4_3) + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)744993389074850670L, (long)var4_3) / 2.0);
                                    if (var4_3 < 0L) break block44;
                                    cfr_temp_2 = v3 - (double)((float)kf_.l.getWindow().getGuiScaledWidth() / 2.0f);
                                    v1 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                }
                                if (v1 <= 0) break block45;
                                var13_8 = Math.abs(var2_2 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)832622615461375430L, (long)var4_3) * 0.5 - (double)kf_.l.getWindow().getGuiScaledHeight() * 0.5);
                                cfr_temp_3 = var13_8 - 0.03 * (double)kf_.l.getWindow().getGuiScaledHeight();
                                v4 /* !! */  = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                if (var4_3 > 0L && var10_7 == false) {
                                    block39: {
                                        try {
                                            if (v4 /* !! */  >= 0) break block39;
                                        }
                                        catch (MatchException v5) {
                                            throw v5;
                                        }
                                        catch (MatchException v6) {
                                            throw v6;
                                        }
                                        StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{2}, (long)852444072533132242L, (long)var4_3);
                                        v7 = new Object[1];
                                        v7[0] = var6_4;
                                        v8 = new Object[1];
                                        v8[0] = var2_2 - StringDecryptor.a("\u00fd", (Object)this, (Object)v7, (long)606831480862666508L, (long)var4_3);
                                        StringDecryptor.a("\u00fd", (Object)this, (Object)v8, (long)776632179947711387L, (long)var4_3);
                                        this.I = true;
                                        v4 /* !! */  = (double)var10_7;
                                        if (var4_3 <= 0L) break block40;
                                        if (v4 /* !! */  == false) break block41;
                                    }
                                    v4 /* !! */  = (cfr_temp_4 = var2_2 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)832622615461375430L, (long)var4_3) / 2.0 - (double)((float)kf_.l.getWindow().getGuiScaledHeight() / 2.0f)) == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                                }
                                if (var4_3 <= 0L) { /* pseudo: GOTO lbl70 */ }
                                if (v4 /* !! */  <= 0) break block46;
                                try {
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{4}, (long)852444072533132242L, (long)var4_3);
                                    v10 = new Object[1];
                                    v10[0] = var6_4;
                                    v11 = new Object[1];
                                    v11[0] = var2_2 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)832622615461375430L, (long)var4_3) - StringDecryptor.a("\u00fd", (Object)this, (Object)v10, (long)606831480862666508L, (long)var4_3);
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v11, (long)776632179947711387L, (long)var4_3);
                                    this.I = false;
                                    v4 /* !! */  = (double)var10_7;
lbl70:
                                    // 2 sources

                                    if (var4_3 <= 0L) break block40;
                                    if (v4 /* !! */  == false) break block41;
                                }
                                catch (MatchException v12) {
                                    throw v12;
                                }
                                catch (MatchException v13) {
                                    throw v13;
                                }
                            }
                            StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{2}, (long)852444072533132242L, (long)var4_3);
                            v14 = new Object[1];
                            v14[0] = var6_4;
                            v15 = new Object[1];
                            v15[0] = var2_2 - StringDecryptor.a("\u00fd", (Object)this, (Object)v14, (long)606831480862666508L, (long)var4_3);
                            StringDecryptor.a("\u00fd", (Object)this, (Object)v15, (long)776632179947711387L, (long)var4_3);
                            this.I = false;
                        }
                        v4 /* !! */  = (double)var10_7;
                    }
                    if (v4 /* !! */  == false) return;
                }
                v3 = Math.abs(var2_2 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)832622615461375430L, (long)var4_3) * 0.5 - (double)kf_.l.getWindow().getGuiScaledHeight() * 0.5);
            }
            var13_8 = v3;
            cfr_temp_5 = var13_8 - 0.03 * (double)kf_.l.getWindow().getGuiScaledHeight();
            v16 /* !! */  = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
            if (var4_3 > 0L && var10_7 == false) {
                block42: {
                    try {
                        if (v16 /* !! */  >= 0) break block42;
                    }
                    catch (MatchException v17) {
                        throw v17;
                    }
                    catch (MatchException v18) {
                        throw v18;
                    }
                    StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{1}, (long)852444072533132242L, (long)var4_3);
                    v19 = new Object[1];
                    v19[0] = var6_4;
                    v20 = new Object[1];
                    v20[0] = var2_2 - StringDecryptor.a("\u00fd", (Object)this, (Object)v19, (long)606831480862666508L, (long)var4_3);
                    StringDecryptor.a("\u00fd", (Object)this, (Object)v20, (long)776632179947711387L, (long)var4_3);
                    this.I = true;
                    return;
                }
                cfr_temp_6 = var2_2 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)832622615461375430L, (long)var4_3) / 2.0 - (double)((float)kf_.l.getWindow().getGuiScaledHeight() / 2.0f);
                v16 /* !! */  = cfr_temp_6 == 0.0 ? 0 : (cfr_temp_6 > 0.0 ? 1 : -1);
            }
            if (var4_3 <= 0L) { /* pseudo: GOTO lbl131 */ }
            if (v16 /* !! */  <= 0) break block47;
            try {
                StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{3}, (long)852444072533132242L, (long)var4_3);
                v21 = new Object[1];
                v21[0] = var6_4;
                v22 = new Object[1];
                v22[0] = var2_2 + StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)832622615461375430L, (long)var4_3) - StringDecryptor.a("\u00fd", (Object)this, (Object)v21, (long)606831480862666508L, (long)var4_3);
                StringDecryptor.a("\u00fd", (Object)this, (Object)v22, (long)776632179947711387L, (long)var4_3);
                this.I = false;
                v16 /* !! */  = (double)var10_7;
lbl131:
                // 2 sources

                if (v16 /* !! */  == false) return;
            }
            catch (MatchException v23) {
                throw v23;
            }
            catch (MatchException v24) {
                throw v24;
            }
        }
        StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{1}, (long)852444072533132242L, (long)var4_3);
        v25 = new Object[1];
        v25[0] = var6_4;
        v26 = new Object[1];
        v26[0] = var2_2 - StringDecryptor.a("\u00fd", (Object)this, (Object)v25, (long)606831480862666508L, (long)var4_3);
        StringDecryptor.a("\u00fd", (Object)this, (Object)v26, (long)776632179947711387L, (long)var4_3);
        this.I = false;
    }

    public double i(Object[] objectArray) {
        return this.z;
    }

    public void A(Object[] objectArray) {
        double d = (Double)objectArray[0];
        this.z = d;
    }

    public double j(Object[] objectArray) {
        return this.A;
    }

    public void B(Object[] objectArray) {
        double d = (Double)objectArray[0];
        this.A = d;
    }

    public void C(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        this.I = bl;
    }

    public double k(Object[] objectArray) {
        return this.B;
    }

    public void D(Object[] objectArray) {
        double d = (Double)objectArray[0];
        this.B = d;
    }

    public double l(Object[] objectArray) {
        return this.C;
    }

    public void E(Object[] objectArray) {
        double d = (Double)objectArray[0];
        this.C = d;
    }

    public double m(Object[] objectArray) {
        return this.D;
    }

    public void F(Object[] objectArray) {
        double d = (Double)objectArray[0];
        this.D = d;
    }

    public double n(Object[] objectArray) {
        return this.E;
    }

    public void G(Object[] objectArray) {
        double d = (Double)objectArray[0];
        this.E = d;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    public void H(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        this.F = bl;
    }

    // removed duplicate method

    public void I(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        this.G = n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public double o(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v6 = null;
        Object v9 = null;
        Object var10_8 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        Object var7_5 = null;
        Object var7_6 = null;
        Object var8_9 = null;
        block91: {
            block84: {
                block83: {
                    block85: {
                        block86: {
                            block81: {
                                block82: {
                                    block89: {
                                        block77: {
                                            block78: {
                                                block79: {
                                                    block80: {
                                                        var2_2 = (Long)var1_1[0];
                                                        var4_3 = (var2_2 = kf_.bb ^ var2_2) ^ 53365785671246L;
                                                        var6_4 = StringDecryptor.a("r", (long)2063966308191573437L, (long)var2_2);
                                                        v0 /* !! */  = kf_.l.gui.screen() instanceof ChatScreen;
                                                        if (var6_4 != false) break block89;
                                                        try {
                                                            if (v0 /* !! */  == 0) break block77;
                                                        }
                                                        catch (MatchException v1) {
                                                            throw v1;
                                                        }
                                                        catch (MatchException v2) {
                                                            throw v2;
                                                        }
                                                        v3 = nM.x.E.a();
                                                        if (!v3) break block77;
                                                        cfr_temp_0 = Math.abs((double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)2272722715560913328L, (long)var2_2)) - 5.0;
                                                        v0 /* !! */  = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                        v6 = var6_4;
                                                        if (var2_2 < 0L) break block78;
                                                        if (v6 != false) break block79;
                                                        if (var2_2 < 0L) break block79;
                                                        if (v0 /* !! */  < 0) break block80;
                                                        cfr_temp_1 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)2074230249484487508L, (long)var2_2) - 0.0;
                                                        v9 = cfr_temp_1 == 0 ? 0 : (cfr_temp_1 > 0 ? 1 : -1);
                                                        if (v9 != false) break block77;
                                                    }
                                                    v0 /* !! */  = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)2142966775937063793L, (long)var2_2);
                                                }
                                                if (var2_2 <= 0L) break block89;
                                                v6 = var6_4;
                                            }
                                            if (v6 == false) {
                                                try {
                                                    if (v0 /* !! */  > 2) {
                                                        return -15.0;
                                                    }
                                                }
                                                catch (MatchException v12) {
                                                    throw v12;
                                                }
                                                catch (MatchException v13) {
                                                    throw v13;
                                                }
                                            }
                                            break block89;
                                        }
                                        v0 /* !! */  = (cfr_temp_2 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)2272722715560913328L, (long)var2_2) - 5.0) == 0 ? 0 : (cfr_temp_2 < 0 ? -1 : 1);
                                    }
                                    if (var2_2 < 0L) { /* pseudo: GOTO lbl75 */ }
                                    if (v0 /* !! */  >= 0) return 0.0;
                                    try {
                                        v0 /* !! */  = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)2142966775937063793L, (long)var2_2);
lbl75:
                                        // 2 sources

                                        v14 = var6_4;
                                        if (var2_2 <= 0L) break block81;
                                        if (v14 != false) break block82;
                                    }
                                    catch (MatchException v15) {
                                        throw v15;
                                    }
                                    catch (MatchException v16) {
                                        throw v16;
                                    }
                                    if (v0 /* !! */  != 2) return 0.0;
                                    v0 /* !! */  = (int)nM.x.G.a().booleanValue();
                                }
                                v14 = var6_4;
                            }
                            if (v14 != false) break block84;
                            try {
                                if (v0 /* !! */  == 0) break block83;
                            }
                            catch (MatchException v18) {
                                throw v18;
                            }
                            catch (MatchException v19) {
                                throw v19;
                            }
                            v20 = new Object[1];
                            v20[0] = var4_3;
                            v0 /* !! */  = (int)StringDecryptor.a("r", (Object)v20, (long)2267901919000033337L, (long)var2_2);
                            if (var6_4 != false) break block84;
                            if (v0 /* !! */  != 0) break block83;
                            var7_5 = 0.0;
                            for (MobEffectInstance var10_8 : kf_.l.player.getActiveEffects()) {
                                block87: {
                                    block88: {
                                        block90: {
                                            v0 /* !! */  = (int)var10_8.showIcon();
                                            v22 = var6_4;
                                            if (var2_2 <= 0L) break block85;
                                            if (v22 != false) break block86;
                                            try {
                                                if (var2_2 < 0L) break block87;
                                                if (v0 /* !! */  == 0) break block88;
                                            }
                                            catch (MatchException v23) {
                                                throw v23;
                                            }
                                            catch (MatchException v24) {
                                                throw v24;
                                            }
                                            if (!var10_8.getEffect().value().isBeneficial()) break block90;
                                            var7_5 = Math.max(var7_5, 18.0);
                                            v25 = var6_4;
                                            if (var2_2 <= 0L) break block87;
                                            if (v25 == false) break block88;
                                        }
                                        var7_5 = 44.0;
                                    }
                                    v25 = var6_4;
                                }
                                if (v25 == false) continue;
                            }
                            v26 = var7_5;
                            v27 = 0.0;
                            if (var2_2 < 0L) return v26 + v27;
                            cfr_temp_3 = v26 - v27;
                            v0 /* !! */  = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
                        }
                        v22 = var6_4;
                    }
                    if (var2_2 < 0L) break block91;
                    if (v22 == false) {
                        try {
                            if (v0 /* !! */  <= 0) break block83;
                        }
                        catch (MatchException v28) {
                            throw v28;
                        }
                        catch (MatchException v29) {
                            throw v29;
                        }
                        v26 = var7_5;
                        v27 = 4.0;
                        return v26 + v27;
                    }
                    break block84;
                }
                v0 /* !! */  = (int)nM.x.F.a().booleanValue();
            }
            v22 = var6_4;
        }
        if (v22 == false) {
            if (v0 /* !! */  == 0) return 0.0;
            v0 /* !! */  = 0;
        }
        var7_6 /* !! */  = v0 /* !! */ ;
        block64: for (var8_9 = 0; var8_9 < ((ToastManagerAccessor)kf_.l.gui.toastManager()).getVisibleToasts().size(); ++var8_9) {
            if (var6_4 != false) return 0.0;
            if (((ToastManagerAccessor)kf_.l.gui.toastManager()).getVisibleToasts().get(var8_9) == null) continue;
            v30 /* !! */  = var8_9;
            v31 /* !! */  = (CallSite)true;
            do {
                var7_6 /* !! */  = v30 /* !! */  + v31 /* !! */ ;
                if (var6_4 == false) continue block64;
                v30 /* !! */  = var7_6 /* !! */ ;
                v31 /* !! */  = var6_4;
            } while (var2_2 <= 0L);
        }
        if (v31 /* !! */  != false) return v32;
        try {
            if (v30 /* !! */  <= 0) return 0.0;
        }
        catch (MatchException v33) {
            throw v33;
        }
        catch (MatchException v34) {
            throw v34;
        }
        v32 = var7_6 /* !! */  * (int)kf_.pb + 4;
        return v32;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void J(Object[] objectArray) {
        block12: {
            Object object;
            kf_ kf_2;
            long l;
            block13: {
                block14: {
                    l = (Long)objectArray[0];
                    double d = (Double)objectArray[1];
                    double d9 = (Double)objectArray[2];
                    int n = (Integer)objectArray[3];
                    long l10 = (l = bb ^ l) ^ 0x3187EA5D6F0EL;
                    CallSite callSite = StringDecryptor.a("r", (long)5521636928529390880L, (long)l);
                    Object object2 = n;
                    if (callSite != false) {
                        try {
                            if (object2 != 0) break block12;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        kf_2 = this;
                        object = callSite;
                        if (l < 0L) break block13;
                        if (!object) break block14;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l10;
                        object2 = StringDecryptor.a("\u00fd", (Object)kf_2, (Object)objectArray2, (long)5698816430442184140L, (long)l);
                    }
                    if (object2 == 0) break block12;
                    kf_2 = this;
                }
                object = false;
            }
            StringDecryptor.a("\u00fd", (Object)kf_2, (Object)new Object[]{object}, (long)5502701151658745756L, (long)l);
        }
    }

    @Override
    // removed duplicate method

    public static void b(String string) {
        J = string;
    }

    public static String c() {
        return J;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        bb = 9821606487721L;
        long l = bb ^ 0x69D9E934C098L;
        jb = new HashMap(13);
        kf_.b(null);
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 1163810865108335243L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                pb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String b(byte[] byArray) {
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

