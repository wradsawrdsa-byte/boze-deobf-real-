/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.he_;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.t7;
import dev.boze.client.th_;
import java.lang.invoke.CallSite;
import java.text.DecimalFormat;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class hq_
extends he_ {
    public hq_(String string, double d, double d9, double d10, double d11) {
        super(string, d, d9, d10, d11);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
        ((Integer)objectArray[2]).intValue();
        ((Integer)objectArray[3]).intValue();
        float f = ((Float)objectArray[4]).floatValue();
        long l10 = l;
        long l11 = l10 ^ 0x49959C6B0B8AL;
        long l12 = l10 ^ 0x5604F98B5F4AL;
        long l13 = l10 ^ 0x1F3645FFA5B2L;
        long l14 = l10 ^ 0x19E68E44840DL;
        long l15 = l10 ^ 0x56E84FD6719CL;
        CallSite callSite = StringDecryptor.a("r", (long)-4302880648032951184L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l14;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l14;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l11;
        Object[] objectArray5 = new Object[5];
        objectArray5[4] = l15;
        objectArray5[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
        objectArray5[2] = this.d + this.f * 0.33 - q6.a(objectArray3).h(objectArray4) / 2.0;
        objectArray5[1] = this.c + 6.0 * a;
        objectArray5[0] = this.b;
        q6.a(objectArray2).j(objectArray5);
        DecimalFormat decimalFormat = new DecimalFormat("#.###");
        String string = decimalFormat.format(this.a(new Object[0]));
        CallSite callSite2 = callSite;
        hq_ hq_2 = this;
        if (callSite2 != null) {
            block12: {
                try {
                    if (!(hq_2.a(new Object[0]) >= 0.0f)) break block12;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                String string2 = string;
                if (!string2.startsWith("-")) break block12;
                string = string.substring(1);
            }
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l14;
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l14;
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = string;
            objectArray8[0] = l13;
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = l14;
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l11;
            Object[] objectArray11 = new Object[5];
            objectArray11[4] = l15;
            objectArray11[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
            objectArray11[2] = this.d + this.f * 0.25 - q6.a(objectArray9).h(objectArray10) / 2.0;
            objectArray11[1] = this.c + this.e - 6.0 * a - q6.a(objectArray7).f(objectArray8);
            objectArray11[0] = string;
            q6.a(objectArray6).j(objectArray11);
            Object[] objectArray12 = new Object[1];
            objectArray12[0] = l14;
            Object[] objectArray13 = new Object[1];
            objectArray13[0] = l14;
            Object[] objectArray14 = new Object[1];
            objectArray14[0] = l11;
            Object[] objectArray15 = new Object[5];
            objectArray15[4] = l15;
            objectArray15[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
            objectArray15[2] = this.d + this.f * 0.7 - q6.a(objectArray13).h(objectArray14) / 2.0;
            objectArray15[1] = this.c + 6.0 * a;
            objectArray15[0] = "-";
            q6.a(objectArray12).j(objectArray15);
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l14;
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = l14;
            Object[] objectArray18 = new Object[2];
            objectArray18[1] = "+";
            objectArray18[0] = l13;
            Object[] objectArray19 = new Object[1];
            objectArray19[0] = l14;
            Object[] objectArray20 = new Object[1];
            objectArray20[0] = l11;
            Object[] objectArray21 = new Object[5];
            objectArray21[4] = l15;
            objectArray21[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
            objectArray21[2] = this.d + this.f * 0.7 - q6.a(objectArray19).h(objectArray20) / 2.0;
            objectArray21[1] = this.c + this.e - 6.0 * a - q6.a(objectArray17).f(objectArray18);
            objectArray21[0] = "+";
            q6.a(objectArray16).j(objectArray21);
            Object[] objectArray22 = new Object[8];
            objectArray22[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-4128159747773466618L, (long)l);
            objectArray22[6] = l12;
            objectArray22[5] = a;
            objectArray22[4] = 15;
            objectArray22[3] = a * 2.0;
            objectArray22[2] = this.e - 24.0 * a;
            objectArray22[1] = this.d + this.f * 0.75 - a;
            objectArray22[0] = this.c + 12.0 * a;
            qj_.n(objectArray22);
            hq_2 = this;
        }
        Object[] objectArray23 = new Object[8];
        objectArray23[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-4514700818758332461L, (long)l);
        objectArray23[6] = l12;
        objectArray23[5] = a;
        objectArray23[4] = 15;
        objectArray23[3] = a * 2.0;
        objectArray23[2] = (this.e - 24.0 * a) * (double)Mth.clamp((this.a(new Object[0]) - this.b(new Object[0])) / (this.c(new Object[0]) - this.b(new Object[0])), 0.0f, 1.0f);
        objectArray23[1] = this.d + this.f * 0.75 - a;
        objectArray23[0] = hq_2.c + 12.0 * a;
        qj_.n(objectArray23);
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
    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        double d9 = (Double)objectArray[2];
        int n = (Integer)objectArray[3];
        double d10 = (Double)objectArray[4];
        double d11 = (Double)objectArray[5];
        long l10 = l;
        long l11 = l10 ^ 0x3717C9C1DF2EL;
        long l12 = l10 ^ 0L;
        long l13 = l10 ^ 0x5FBD71E99ED6L;
        long l14 = l10 ^ 0x4C3BDA92B04AL;
        CallSite callSite = StringDecryptor.a("r", (long)-6460391960932678047L, (long)l);
        int n10 = n;
        if (callSite != null) {
            block10: {
                try {
                    if (n10 != 0) break block10;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[7];
                objectArray2[6] = a * 8.0;
                objectArray2[5] = this.e - 24.0 * a;
                objectArray2[4] = l11;
                objectArray2[3] = this.d + this.f * 0.75 - a * 4.0;
                objectArray2[2] = this.c + 12.0 * a;
                objectArray2[1] = d9;
                objectArray2[0] = d;
                boolean bl = hq_.d(objectArray2);
                if (bl) {
                    double d12 = d - (this.c + 12.0 * a);
                    float f = (float)(d12 / (this.e - 24.0 * a));
                    f *= this.c(new Object[0]) - this.b(new Object[0]);
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = l13;
                    objectArray3[1] = Float.valueOf(this.d(new Object[0]));
                    objectArray3[0] = Float.valueOf(f += this.b(new Object[0]));
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = Float.valueOf(t7.b(objectArray3));
                    objectArray4[0] = l14;
                    this.b(objectArray4);
                    return true;
                }
            }
            Object[] objectArray5 = new Object[6];
            objectArray5[5] = d11;
            objectArray5[4] = d10;
            objectArray5[3] = n;
            objectArray5[2] = d9;
            objectArray5[1] = d;
            objectArray5[0] = l12;
            n10 = super.b(objectArray5) ? 1 : 0;
        }
        return n10 != 0;
    }

    public abstract void b(Object[] var1);

    public abstract float a(Object[] var1);

    public abstract float b(Object[] var1);

    public abstract float c(Object[] var1);

    public abstract float d(Object[] var1);

    public abstract void c(Object[] var1);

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

