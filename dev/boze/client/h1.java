/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.option.RangeSliderOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.hS;
import dev.boze.client.hU;
import dev.boze.client.jS;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.t7;
import java.lang.invoke.CallSite;
import java.text.DecimalFormat;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class h1
extends hU
implements MinecraftAccess {
    private final RangeSliderOption m;
    private int n = -1;
    private double o = 0.0;
    public boolean p = false;

    public h1(RangeSliderOption rangeSliderOption, hS hS2, double d, double d9, double d10, double d11) {
        super(rangeSliderOption, hS2, d, d9, d10, d11);
        this.m = rangeSliderOption;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        String string;
        String string2;
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        block31: {
            DecimalFormat decimalFormat;
            block30: {
                block29: {
                    l14 = (Long)objectArray[0];
                    GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                    int n = (Integer)objectArray[2];
                    int n10 = (Integer)objectArray[3];
                    float f = ((Float)objectArray[4]).floatValue();
                    long l15 = l14;
                    l13 = l15 ^ 0x78A65755D918L;
                    l12 = l15 ^ 0x673732B58DD8L;
                    long l16 = l15 ^ 0x7AA03220802L;
                    l11 = l15 ^ 0x2E058EC17720L;
                    long l17 = l15 ^ 0x357FA65B455L;
                    l10 = l15 ^ 0x28D5457A569FL;
                    l = l15 ^ 0x67DB84E8A30EL;
                    long l18 = l15 ^ 0L;
                    long l19 = l15 ^ 0x4D0181A88C0DL;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = (double)(StringDecryptor.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l14) + 4);
                    this.g = h1.a(objectArray2);
                    CallSite callSite = StringDecryptor.a("r", (long)1645763996055601478L, (long)l14);
                    Object[] objectArray3 = new Object[5];
                    objectArray3[4] = Float.valueOf(f);
                    objectArray3[3] = n10;
                    objectArray3[2] = n;
                    objectArray3[1] = guiGraphicsExtractor;
                    objectArray3[0] = l18;
                    super.a(objectArray3);
                    this.j = StringDecryptor.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)l14);
                    Object[] objectArray4 = new Object[6];
                    objectArray4[5] = this.j;
                    objectArray4[4] = this.g;
                    objectArray4[3] = this.f;
                    objectArray4[2] = this.e;
                    objectArray4[1] = l16;
                    objectArray4[0] = this.d;
                    qj_.g(objectArray4);
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l10;
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l10;
                    Object[] objectArray7 = new Object[1];
                    objectArray7[0] = l13;
                    Object[] objectArray8 = new Object[5];
                    objectArray8[4] = l;
                    objectArray8[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l14);
                    objectArray8[2] = this.e + this.g * 0.33 - q6.a(objectArray6).h(objectArray7) / 2.0;
                    objectArray8[1] = this.d + 6.0 * a;
                    objectArray8[0] = this.b;
                    q6.a(objectArray5).j(objectArray8);
                    CallSite callSite2 = callSite;
                    this.o = 0.0;
                    try {
                        Object[] objectArray9 = new Object[2];
                        objectArray9[1] = this.m;
                        objectArray9[0] = l17;
                        if (!jS.a(objectArray9)) break block29;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    double d = this.g / 18.0;
                    double d9 = this.d + this.f - a * 6.0 - d;
                    if (this.p) {
                        Object[] objectArray10 = new Object[8];
                        objectArray10[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l14);
                        objectArray10[6] = l12;
                        objectArray10[5] = d / 2.0;
                        objectArray10[4] = 15;
                        objectArray10[3] = d * 5.0;
                        objectArray10[2] = d;
                        objectArray10[1] = this.e + d * 2.0;
                        objectArray10[0] = d9;
                        qj_.n(objectArray10);
                    } else {
                        Object[] objectArray11 = new Object[5];
                        objectArray11[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l14);
                        objectArray11[3] = d;
                        objectArray11[2] = this.e + d * 2.0;
                        objectArray11[1] = d9;
                        objectArray11[0] = l19;
                        qj_.p(objectArray11);
                        Object[] objectArray12 = new Object[5];
                        objectArray12[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l14);
                        objectArray12[3] = d;
                        objectArray12[2] = this.e + d * 4.0;
                        objectArray12[1] = d9;
                        objectArray12[0] = l19;
                        qj_.p(objectArray12);
                        Object[] objectArray13 = new Object[5];
                        objectArray13[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l14);
                        objectArray13[3] = d;
                        objectArray13[2] = this.e + d * 6.0;
                        objectArray13[1] = d9;
                        objectArray13[0] = l19;
                        qj_.p(objectArray13);
                    }
                    this.o = a * 6.0 + d / 2.0;
                }
                decimalFormat = new DecimalFormat("#.###");
                string2 = decimalFormat.format(this.m.getMin());
                try {
                    if (!(this.m.getMin() >= 0.0)) break block30;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                String string3 = string2;
                if (string3.startsWith("-")) {
                    string2 = string2.substring(1);
                }
            }
            string = decimalFormat.format(this.m.getMax());
            try {
                if (!(this.m.getMax() >= 0.0)) break block31;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            String string4 = string;
            String string5 = "-";
            if (string4.startsWith(string5)) {
                string = string.substring(1);
            }
        }
        String string6 = string2 + "-" + string;
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l10;
        Object[] objectArray15 = new Object[1];
        objectArray15[0] = l10;
        Object[] objectArray16 = new Object[2];
        objectArray16[1] = string6;
        objectArray16[0] = l11;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l10;
        Object[] objectArray18 = new Object[1];
        objectArray18[0] = l13;
        Object[] objectArray19 = new Object[5];
        objectArray19[4] = l;
        objectArray19[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l14);
        objectArray19[2] = this.e + this.g * 0.25 - q6.a(objectArray17).h(objectArray18) / 2.0;
        objectArray19[1] = this.d + this.f - 6.0 * a - this.o - q6.a(objectArray15).f(objectArray16);
        objectArray19[0] = string6;
        q6.a(objectArray14).j(objectArray19);
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l10;
        Object[] objectArray21 = new Object[1];
        objectArray21[0] = l10;
        Object[] objectArray22 = new Object[1];
        objectArray22[0] = l13;
        Object[] objectArray23 = new Object[5];
        objectArray23[4] = l;
        objectArray23[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l14);
        objectArray23[2] = this.e + this.g * 0.7 - q6.a(objectArray21).h(objectArray22) / 2.0;
        objectArray23[1] = this.d + 6.0 * a;
        objectArray23[0] = "-";
        q6.a(objectArray20).j(objectArray23);
        Object[] objectArray24 = new Object[1];
        objectArray24[0] = l10;
        Object[] objectArray25 = new Object[1];
        objectArray25[0] = l10;
        Object[] objectArray26 = new Object[2];
        objectArray26[1] = "+";
        objectArray26[0] = l11;
        Object[] objectArray27 = new Object[1];
        objectArray27[0] = l10;
        Object[] objectArray28 = new Object[1];
        objectArray28[0] = l13;
        Object[] objectArray29 = new Object[5];
        objectArray29[4] = l;
        objectArray29[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l14);
        objectArray29[2] = this.e + this.g * 0.7 - q6.a(objectArray27).h(objectArray28) / 2.0;
        objectArray29[1] = this.d + this.f - 6.0 * a - q6.a(objectArray25).f(objectArray26);
        objectArray29[0] = "+";
        q6.a(objectArray24).j(objectArray29);
        Object[] objectArray30 = new Object[8];
        objectArray30[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1452381910723177108L, (long)l14);
        objectArray30[6] = l12;
        objectArray30[5] = a;
        objectArray30[4] = 15;
        objectArray30[3] = a * 2.0;
        objectArray30[2] = this.f - 24.0 * a;
        objectArray30[1] = this.e + this.g * 0.75 - a;
        objectArray30[0] = this.d + 12.0 * a;
        qj_.n(objectArray30);
        double d = Mth.clamp((this.m.getMin() - this.m.min) / (this.m.max - this.m.min), 0.0, 1.0);
        double d10 = Mth.clamp((this.m.getMax() - this.m.min) / (this.m.max - this.m.min), 0.0, 1.0);
        Object[] objectArray31 = new Object[8];
        objectArray31[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)l14);
        objectArray31[6] = l12;
        objectArray31[5] = a;
        objectArray31[4] = 15;
        objectArray31[3] = a * 2.0;
        objectArray31[2] = (this.f - 26.0 * a) * (d10 - d) + a * 2.0;
        objectArray31[1] = this.e + this.g * 0.75 - a;
        objectArray31[0] = this.d + 12.0 * a + d * (this.f - 26.0 * a);
        qj_.n(objectArray31);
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
    @Override
    public boolean b(Object[] objectArray) {
        long l;
        double d;
        double d9;
        int n;
        double d10;
        double d11;
        block18: {
            d11 = (Double)objectArray[0];
            d10 = (Double)objectArray[1];
            n = (Integer)objectArray[2];
            d9 = (Double)objectArray[3];
            d = (Double)objectArray[4];
            long l10 = (Long)objectArray[5];
            long l11 = l10;
            long l12 = l11 ^ 0x23217172003DL;
            long l13 = l11 ^ 0x2E280AF69C2EL;
            l = l11 ^ 0L;
            CallSite callSite = StringDecryptor.a("r", (long)5390427718009085278L, (long)l10);
            try {
                if (n != 0) break block18;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            int n10 = this.n;
            if (n10 == -1) break block18;
            Object[] objectArray2 = new Object[7];
            objectArray2[6] = a * 10.0;
            objectArray2[5] = this.f - 24.0 * a;
            objectArray2[4] = l12;
            objectArray2[3] = this.e + this.g * 0.75 - a * 5.0;
            objectArray2[2] = this.d + 12.0 * a;
            objectArray2[1] = d10;
            objectArray2[0] = d11;
            boolean bl = h1.f(objectArray2);
            if (!bl) break block18;
            this.k.a(new Object[0]);
            if (this.n == -2) {
                double d12 = d9 / (this.f - 24.0 * a);
                d12 *= this.m.max - this.m.min;
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = this.m.step;
                objectArray3[1] = this.m.getValue()[0] + d12;
                objectArray3[0] = l13;
                this.m.set(0, t7.a(objectArray3));
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = this.m.step;
                objectArray4[1] = this.m.getValue()[1] + d12;
                objectArray4[0] = l13;
                this.m.set(1, t7.a(objectArray4));
                return true;
            }
            double d13 = d11 - (this.d + 12.0 * a);
            double d14 = d13 / (this.f - 24.0 * a);
            d14 *= this.m.max - this.m.min;
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = this.m.step;
            objectArray5[1] = d14 += this.m.min;
            objectArray5[0] = l13;
            this.m.set(this.n, t7.a(objectArray5));
            return true;
        }
        Object[] objectArray6 = new Object[6];
        objectArray6[5] = l;
        objectArray6[4] = d;
        objectArray6[3] = d9;
        objectArray6[2] = n;
        objectArray6[1] = d10;
        objectArray6[0] = d11;
        return super.b(objectArray6);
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

