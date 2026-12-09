/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.dF;
import dev.boze.client.dv_;
import dev.boze.client.hS;
import dev.boze.client.iK;
import dev.boze.client.i__;
import dev.boze.client.le_;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.rK;
import dev.boze.client.sQ;
import dev.boze.client.sV;
import dev.boze.client.sY;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;

public class iW
extends iK {
    private final rK r;
    private ArrayList s;
    private static final long t = 131413796721301L;
    private static final Map w = new HashMap(13);

    public iW(rK rK2, long l) {
        long l10 = (l = t ^ l) ^ 0x6B780E9F21A2L;
        super(l10, rK2.a, i__.AddClose, 0.1, 0.4);
        this.r = rK2;
        this.s = new ArrayList(sY.a);
        this.s.remove("MAIN_PROFILE");
        this.s.sort(String.CASE_INSENSITIVE_ORDER);
    }

    @Override
    public int a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.s.size();
    }

    @Override
    public void p(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        int n = (Integer)objectArray[1];
        double d = (Double)objectArray[2];
        double d9 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        double d10 = (Double)objectArray[5];
        double d11 = (Double)objectArray[6];
        long l10 = l;
        long l11 = l10 ^ 0x465C03A5837DL;
        long l12 = l10 ^ 0x59CD6645D7BDL;
        long l13 = l10 ^ 0x5B6E57618F9AL;
        long l14 = l10 ^ 0x162F118A0CFAL;
        long l15 = l10 ^ 0x5921D018F96BL;
        long l16 = l10 ^ 0x2AF8B22D6053L;
        long l17 = l10 ^ 0x31546AAEA7B5L;
        String string = (String)this.s.get(n);
        boolean bl = string.equals(this.r.b(new Object[0]));
        double d12 = d;
        double d13 = d9;
        double d14 = d10;
        double d15 = d11;
        int n10 = 15;
        double d16 = StringDecryptor.a("r", (Object)new Object[0], (long)5582193954810802048L, (long)l) != false ? hS.a * 2.0 : 0.0;
        CallSite callSite = bl ? StringDecryptor.a("r", (Object)new Object[0], (long)5639310877211226353L, (long)l) : StringDecryptor.a("r", (Object)new Object[0], (long)5716134711965295032L, (long)l);
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = callSite;
        objectArray2[6] = l12;
        objectArray2[5] = d16;
        objectArray2[4] = n10;
        objectArray2[3] = d15;
        objectArray2[2] = d14;
        objectArray2[1] = d13;
        objectArray2[0] = d12;
        qj_.n(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l14;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l14;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l11;
        Object[] objectArray6 = new Object[5];
        objectArray6[4] = l15;
        objectArray6[3] = StringDecryptor.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray6[2] = d9 + d11 * 0.5 - q6.a(objectArray4).h(objectArray5) * 0.5;
        objectArray6[1] = d + hS.a * 6.0;
        objectArray6[0] = string;
        q6.a(objectArray3).j(objectArray6);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l17;
        double d17 = d + d10 - hS.a * 6.0 - dv_.DELETE.a(objectArray7);
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l16;
        Object[] objectArray9 = new Object[4];
        objectArray9[3] = StringDecryptor.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray9[2] = l13;
        objectArray9[1] = d9 + d11 * 0.5 - dv_.DELETE.b(objectArray8) * 0.5;
        objectArray9[0] = d17;
        dv_.DELETE.a(objectArray9);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        ((Integer)objectArray[2]).intValue();
        double d = (Double)objectArray[3];
        double d9 = (Double)objectArray[4];
        double d10 = (Double)objectArray[5];
        double d11 = (Double)objectArray[6];
        double d12 = (Double)objectArray[7];
        double d13 = (Double)objectArray[8];
        long l10 = l;
        long l11 = l10 ^ 0x18E3E34B3D70L;
        long l12 = l10 ^ 0x1E533E343B9FL;
        long l13 = l10 ^ 0x157DB41E26B8L;
        long l14 = l10 ^ 0x5452E09357F0L;
        long l15 = l10 ^ 0x3E08CD16DC04L;
        long l16 = l10 ^ 0x52952DC75C9EL;
        long l17 = l10 ^ 0x5833337AE9E1L;
        long l18 = l10 ^ 0x25A415951BE2L;
        String string = (String)this.s.get(n);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l18;
        double d14 = d + d10 - hS.a * 6.0 - dv_.DELETE.a(objectArray2);
        CallSite callSite = StringDecryptor.a("r", (long)-870454340253413077L, (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l15;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l18;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l15;
        Object[] objectArray6 = new Object[7];
        objectArray6[6] = dv_.DELETE.b(objectArray5);
        objectArray6[5] = dv_.DELETE.a(objectArray4);
        objectArray6[4] = l12;
        objectArray6[3] = d9 + d11 * 0.5 - dv_.DELETE.b(objectArray3) * 0.5;
        objectArray6[2] = d14;
        objectArray6[1] = d13;
        objectArray6[0] = d12;
        boolean bl = iW.e(objectArray6);
        if (callSite != false) {
            block14: {
                try {
                    if (!bl) break block14;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = string;
                objectArray7[0] = l13;
                return this.h(objectArray7);
            }
            bl = string.equals(this.r.b(new Object[0]));
        }
        if (callSite == false) return bl;
        if (bl) {
            return false;
        }
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = dF.PROFILE;
        objectArray8[1] = string;
        objectArray8[0] = l16;
        CompoundTag compoundTag = sQ.a(objectArray8);
        try {
            Object[] objectArray9 = new Object[3];
            objectArray9[2] = compoundTag;
            objectArray9[1] = string;
            objectArray9[0] = l11;
            if (!sV.d(objectArray9)) {
                return false;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        String string2 = "v2.main." + string;
        String string3 = "v2.visuals." + string;
        String string4 = "v2.binds." + string;
        String string5 = "v2.client." + string;
        le_.x.y.d(new Object[]{string2});
        le_.x.z.d(new Object[]{string3});
        le_.x.A.d(new Object[]{string4});
        le_.x.B.d(new Object[]{string5});
        Object[] objectArray10 = new Object[3];
        objectArray10[2] = true;
        objectArray10[1] = l17;
        objectArray10[0] = compoundTag;
        StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("r", (Object)new Object[0], (long)-928279999360932232L, (long)l), (Object)objectArray10, (long)-868204766957119512L, (long)l);
        Object[] objectArray11 = new Object[6];
        objectArray11[5] = string5;
        objectArray11[4] = string4;
        objectArray11[3] = l14;
        objectArray11[2] = string3;
        objectArray11[1] = string2;
        objectArray11[0] = true;
        sY.f(objectArray11);
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean h(Object[] objectArray) {
        long l;
        String string;
        block5: {
            long l10 = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = (l10 = t ^ l10) ^ 0x4C09F6C03CC5L;
            CallSite callSite = StringDecryptor.a("r", (long)-4106613532082497675L, (long)l10);
            boolean bl = string.equals(this.r.b(new Object[0]));
            if (callSite != false) return bl;
            if (!bl) break block5;
            return false;
        }
        this.s.remove(string);
        sY.a.remove(string);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = dF.PROFILE;
        objectArray2[1] = string;
        objectArray2[0] = l;
        sQ.g(objectArray2);
        return true;
    }

    @Override
    public void r(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
    }

    @Override
    public void j(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x1C6224A18E3CL;
        long l12 = l10 ^ 0x3F34141DAFCL;
        long l13 = l10 ^ 0x4AC1FD352004L;
        long l14 = l10 ^ 0x4C11368E01BBL;
        long l15 = l10 ^ 0x31FF71CF42AL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l14;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = "Close";
        objectArray3[0] = l13;
        double d = q6.a(objectArray2).f(objectArray3) + hS.a * 6.0;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l14;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l11;
        double d9 = q6.a(objectArray4).h(objectArray5) + hS.a * 6.0;
        double d10 = this.c + this.e - d9 - hS.a * 6.0;
        double d11 = this.b + this.d * 0.5 - d * 0.5;
        double d12 = d11;
        double d13 = d10;
        double d14 = d;
        double d15 = d9;
        int n = 15;
        double d16 = StringDecryptor.a("r", (Object)new Object[0], (long)4627085698171708097L, (long)l) != false ? hS.a * 6.0 : 0.0;
        Object[] objectArray6 = new Object[8];
        objectArray6[7] = StringDecryptor.a("r", (Object)new Object[0], (long)4761026094717250809L, (long)l);
        objectArray6[6] = l12;
        objectArray6[5] = d16;
        objectArray6[4] = n;
        objectArray6[3] = d15;
        objectArray6[2] = d14;
        objectArray6[1] = d13;
        objectArray6[0] = d12;
        qj_.n(objectArray6);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l14;
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l14;
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = "Close";
        objectArray9[0] = l13;
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l14;
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l11;
        Object[] objectArray12 = new Object[5];
        objectArray12[4] = l15;
        objectArray12[3] = StringDecryptor.a("r", (Object)new Object[0], (long)4899286209370339124L, (long)l);
        objectArray12[2] = d10 + d9 * 0.5 - q6.a(objectArray10).h(objectArray11) * 0.5;
        objectArray12[1] = d11 + d * 0.5 - q6.a(objectArray8).f(objectArray9) * 0.5;
        objectArray12[0] = "Close";
        q6.a(objectArray7).j(objectArray12);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block6: {
            double d = (Double)objectArray[0];
            double d9 = (Double)objectArray[1];
            long l = (Long)objectArray[2];
            long l10 = l;
            long l11 = l10 ^ 0x4DE65F0EF8D8L;
            long l12 = l10 ^ 0x1191DA4FC6DL;
            long l13 = l10 ^ 0x1B45869A56E0L;
            long l14 = l10 ^ 0x1D954D21775FL;
            long l15 = l10 ^ 0x35A1CA32E0EFL;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l14;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = "Close";
            objectArray3[0] = l13;
            double d10 = q6.a(objectArray2).f(objectArray3) + hS.a * 6.0;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l14;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l11;
            double d11 = q6.a(objectArray4).h(objectArray5) + hS.a * 6.0;
            double d12 = this.c + this.e - d11 - hS.a * 6.0;
            double d13 = this.b + this.d * 0.5 - d10 * 0.5;
            CallSite callSite = StringDecryptor.a("r", (long)3809233238129108138L, (long)l);
            if (callSite == false) {
                try {
                    Object[] objectArray6 = new Object[7];
                    objectArray6[6] = d11;
                    objectArray6[5] = d10;
                    objectArray6[4] = l12;
                    objectArray6[3] = d12;
                    objectArray6[2] = d13;
                    objectArray6[1] = d9;
                    objectArray6[0] = d;
                    if (!iW.e(objectArray6)) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                iW.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
            }
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = l15;
            objectArray7[0] = null;
            wo.j.a(objectArray7);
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

