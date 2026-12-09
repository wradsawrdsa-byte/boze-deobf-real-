/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.h9;
import dev.boze.client.hS;
import dev.boze.client.iI;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.rE;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.text.DecimalFormat;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ij_
extends h9
implements MinecraftAccess {
    private final rE m;
    private int n = -1;
    private double[] o = null;
    private double p = 0.0;

    public ij_(rE rE2, hS hS2, double d, double d9, double d10, double d11) {
        super(rE2, hS2, d, d9, d10, d11);
        this.m = rE2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        block35: {
            String string;
            String string2;
            long l;
            long l10;
            long l11;
            long l12;
            long l13;
            long l14;
            long l15;
            long l16;
            block38: {
                DecimalFormat decimalFormat;
                block37: {
                    block36: {
                        l16 = (Long)objectArray[0];
                        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                        int n = (Integer)objectArray[2];
                        int n10 = (Integer)objectArray[3];
                        float f = ((Float)objectArray[4]).floatValue();
                        long l17 = l16;
                        l15 = l17 ^ 0x78A65755D918L;
                        long l18 = l17 ^ 0L;
                        l14 = l17 ^ 0x673732B58DD8L;
                        long l19 = l17 ^ 0x7AA03220802L;
                        l13 = l17 ^ 0x2E058EC17720L;
                        long l20 = l17 ^ 0x219F37E434ACL;
                        l12 = l17 ^ 0x7D09B0D0FB5L;
                        l11 = l17 ^ 0x7FEFF966F4C4L;
                        long l21 = l17 ^ 0x392460875469L;
                        l10 = l17 ^ 0x28D5457A569FL;
                        l = l17 ^ 0x67DB84E8A30EL;
                        long l22 = l17 ^ 0x4D0181A88C0DL;
                        CallSite callSite = StringDecryptor.a("r", (long)1645763996055601478L, (long)l16);
                        try {
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l21;
                            if (!this.m.d(objectArray2)) break block35;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = (double)(StringDecryptor.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l16) + 4);
                        this.g = ij_.a(objectArray3);
                        Object[] objectArray4 = new Object[5];
                        objectArray4[4] = Float.valueOf(f);
                        objectArray4[3] = n10;
                        objectArray4[2] = n;
                        objectArray4[1] = guiGraphicsExtractor;
                        objectArray4[0] = l18;
                        super.a(objectArray4);
                        this.j = StringDecryptor.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)l16);
                        Object[] objectArray5 = new Object[6];
                        objectArray5[5] = this.j;
                        objectArray5[4] = this.g;
                        objectArray5[3] = this.f;
                        objectArray5[2] = this.e;
                        objectArray5[1] = l19;
                        objectArray5[0] = this.d;
                        qj_.g(objectArray5);
                        Object[] objectArray6 = new Object[1];
                        objectArray6[0] = l10;
                        Object[] objectArray7 = new Object[1];
                        objectArray7[0] = l10;
                        Object[] objectArray8 = new Object[1];
                        objectArray8[0] = l15;
                        Object[] objectArray9 = new Object[5];
                        objectArray9[4] = l;
                        objectArray9[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l16);
                        objectArray9[2] = this.e + this.g * 0.33 - q6.a(objectArray7).h(objectArray8) / 2.0;
                        objectArray9[1] = this.d + 6.0 * a;
                        objectArray9[0] = this.b;
                        q6.a(objectArray6).j(objectArray9);
                        this.p = 0.0;
                        ij_ ij_2 = this;
                        Object[] objectArray10 = new Object[1];
                        objectArray10[0] = l20;
                        if (!ij_2.m.b(objectArray10)) break block36;
                        double d = this.g / 18.0;
                        double d9 = this.d + this.f - a * 6.0 - d;
                        if (this.m.c(new Object[0])) {
                            Object[] objectArray11 = new Object[8];
                            objectArray11[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l16);
                            objectArray11[6] = l14;
                            objectArray11[5] = d / 2.0;
                            objectArray11[4] = 15;
                            objectArray11[3] = d * 5.0;
                            objectArray11[2] = d;
                            objectArray11[1] = this.e + d * 2.0;
                            objectArray11[0] = d9;
                            qj_.n(objectArray11);
                        } else {
                            Object[] objectArray12 = new Object[5];
                            objectArray12[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l16);
                            objectArray12[3] = d;
                            objectArray12[2] = this.e + d * 2.0;
                            objectArray12[1] = d9;
                            objectArray12[0] = l22;
                            qj_.p(objectArray12);
                            Object[] objectArray13 = new Object[5];
                            objectArray13[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l16);
                            objectArray13[3] = d;
                            objectArray13[2] = this.e + d * 4.0;
                            objectArray13[1] = d9;
                            objectArray13[0] = l22;
                            qj_.p(objectArray13);
                            Object[] objectArray14 = new Object[5];
                            objectArray14[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l16);
                            objectArray14[3] = d;
                            objectArray14[2] = this.e + d * 6.0;
                            objectArray14[1] = d9;
                            objectArray14[0] = l22;
                            qj_.p(objectArray14);
                        }
                        this.p = a * 6.0 + d / 2.0;
                    }
                    decimalFormat = new DecimalFormat("#.###");
                    Object[] objectArray15 = new Object[1];
                    objectArray15[0] = l12;
                    string2 = decimalFormat.format(this.m.a(new Object[0])[this.m.d(objectArray15)]);
                    Object[] objectArray16 = new Object[1];
                    objectArray16[0] = l12;
                    try {
                        if (!((double)this.m.a(new Object[0])[this.m.d(objectArray16)] >= 0.0)) break block37;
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
                Object[] objectArray17 = new Object[1];
                objectArray17[0] = l11;
                string = decimalFormat.format(this.m.a(new Object[0])[this.m.e(objectArray17)]);
                Object[] objectArray18 = new Object[1];
                objectArray18[0] = l11;
                try {
                    if (!((double)this.m.a(new Object[0])[this.m.e(objectArray18)] >= 0.0)) break block38;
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
            Object[] objectArray19 = new Object[1];
            objectArray19[0] = l10;
            Object[] objectArray20 = new Object[1];
            objectArray20[0] = l10;
            Object[] objectArray21 = new Object[2];
            objectArray21[1] = string6;
            objectArray21[0] = l13;
            Object[] objectArray22 = new Object[1];
            objectArray22[0] = l10;
            Object[] objectArray23 = new Object[1];
            objectArray23[0] = l15;
            Object[] objectArray24 = new Object[5];
            objectArray24[4] = l;
            objectArray24[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l16);
            objectArray24[2] = this.e + this.g * 0.25 - q6.a(objectArray22).h(objectArray23) / 2.0;
            objectArray24[1] = this.d + this.f - 6.0 * a - this.p - q6.a(objectArray20).f(objectArray21);
            objectArray24[0] = string6;
            q6.a(objectArray19).j(objectArray24);
            Object[] objectArray25 = new Object[1];
            objectArray25[0] = l10;
            Object[] objectArray26 = new Object[1];
            objectArray26[0] = l10;
            Object[] objectArray27 = new Object[1];
            objectArray27[0] = l15;
            Object[] objectArray28 = new Object[5];
            objectArray28[4] = l;
            objectArray28[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l16);
            objectArray28[2] = this.e + this.g * 0.7 - q6.a(objectArray26).h(objectArray27) / 2.0;
            objectArray28[1] = this.d + 6.0 * a;
            objectArray28[0] = "-";
            q6.a(objectArray25).j(objectArray28);
            Object[] objectArray29 = new Object[1];
            objectArray29[0] = l10;
            Object[] objectArray30 = new Object[1];
            objectArray30[0] = l10;
            Object[] objectArray31 = new Object[2];
            objectArray31[1] = "+";
            objectArray31[0] = l13;
            Object[] objectArray32 = new Object[1];
            objectArray32[0] = l10;
            Object[] objectArray33 = new Object[1];
            objectArray33[0] = l15;
            Object[] objectArray34 = new Object[5];
            objectArray34[4] = l;
            objectArray34[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l16);
            objectArray34[2] = this.e + this.g * 0.7 - q6.a(objectArray32).h(objectArray33) / 2.0;
            objectArray34[1] = this.d + this.f - 6.0 * a - q6.a(objectArray30).f(objectArray31);
            objectArray34[0] = "+";
            q6.a(objectArray29).j(objectArray34);
            Object[] objectArray35 = new Object[8];
            objectArray35[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1452381910723177108L, (long)l16);
            objectArray35[6] = l14;
            objectArray35[5] = a;
            objectArray35[4] = 15;
            objectArray35[3] = a * 2.0;
            objectArray35[2] = this.f - 24.0 * a;
            objectArray35[1] = this.e + this.g * 0.75 - a;
            objectArray35[0] = this.d + 12.0 * a;
            qj_.n(objectArray35);
            Object[] objectArray36 = new Object[1];
            objectArray36[0] = l12;
            double d = Mth.clamp((double)(this.m.a(new Object[0])[this.m.d(objectArray36)] - this.m.q) / (double)(this.m.r - this.m.q), 0.0, 1.0);
            Object[] objectArray37 = new Object[1];
            objectArray37[0] = l11;
            double d10 = Mth.clamp((double)(this.m.a(new Object[0])[this.m.e(objectArray37)] - this.m.q) / (double)(this.m.r - this.m.q), 0.0, 1.0);
            Object[] objectArray38 = new Object[8];
            objectArray38[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)l16);
            objectArray38[6] = l14;
            objectArray38[5] = a;
            objectArray38[4] = 15;
            objectArray38[3] = a * 2.0;
            objectArray38[2] = (this.f - 26.0 * a) * (d10 - d) + a * 2.0;
            objectArray38[1] = this.e + this.g * 0.75 - a;
            objectArray38[0] = this.d + 12.0 * a + d * (this.f - 26.0 * a);
            qj_.n(objectArray38);
            return;
        }
        this.g = 0.0;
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
        block25: {
            d11 = (Double)objectArray[0];
            d10 = (Double)objectArray[1];
            n = (Integer)objectArray[2];
            d9 = (Double)objectArray[3];
            d = (Double)objectArray[4];
            long l10 = (Long)objectArray[5];
            long l11 = l10;
            long l12 = l11 ^ 0x23217172003DL;
            long l13 = l11 ^ 0x71F5C6DB0871L;
            l = l11 ^ 0L;
            long l14 = l11 ^ 0x115B2797270FL;
            CallSite callSite = StringDecryptor.a("r", (long)5390427718009085278L, (long)l10);
            try {
                if (n != 0) break block25;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l13;
            boolean bl = this.m.d(objectArray2);
            if (!bl) break block25;
            int n10 = this.n;
            if (n10 == -1) break block25;
            Object[] objectArray3 = new Object[7];
            objectArray3[6] = a * 10.0;
            objectArray3[5] = this.f - 24.0 * a;
            objectArray3[4] = l12;
            objectArray3[3] = this.e + this.g * 0.75 - a * 5.0;
            objectArray3[2] = this.d + 12.0 * a;
            objectArray3[1] = d10;
            objectArray3[0] = d11;
            boolean bl2 = ij_.f(objectArray3);
            if (!bl2) break block25;
            this.k.a(new Object[0]);
            if (this.n == -2) {
                double d12 = d9 / (this.f - 24.0 * a);
                this.o[0] = this.o[0] + (d12 *= (double)(this.m.r - this.m.q));
                this.o[1] = this.o[1] + d12;
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = (int)this.o[0];
                objectArray4[1] = l14;
                objectArray4[0] = 0;
                this.m.c(objectArray4);
                Object[] objectArray5 = new Object[3];
                objectArray5[2] = (int)this.o[1];
                objectArray5[1] = l14;
                objectArray5[0] = 1;
                this.m.c(objectArray5);
            } else {
                double d13 = d11 - (this.d + 12.0 * a);
                double d14 = d13 / (this.f - 24.0 * a);
                d14 *= (double)(this.m.r - this.m.q);
                Object[] objectArray6 = new Object[3];
                objectArray6[2] = (int)(d14 += (double)this.m.q);
                objectArray6[1] = l14;
                objectArray6[0] = this.n;
                this.m.c(objectArray6);
            }
            this.k.a(new Object[0]);
            return true;
        }
        Object[] objectArray7 = new Object[6];
        objectArray7[5] = l;
        objectArray7[4] = d;
        objectArray7[3] = d9;
        objectArray7[2] = n;
        objectArray7[1] = d10;
        objectArray7[0] = d11;
        return super.b(objectArray7);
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

