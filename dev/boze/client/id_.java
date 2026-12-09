/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.DoubleOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.h9;
import dev.boze.client.hS;
import dev.boze.client.iG;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.t7;
import dev.boze.client.th_;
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
public class id_
extends h9
implements MinecraftAccess {
    private final DoubleOption m;
    private double n = 0.0;

    public id_(DoubleOption doubleOption, hS hS2, double d, double d9, double d10, double d11) {
        super(doubleOption, hS2, d, d9, d10, d11);
        this.m = doubleOption;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        block28: {
            String string;
            long l;
            long l10;
            long l11;
            long l12;
            long l13;
            long l14;
            block30: {
                block29: {
                    l14 = (Long)objectArray[0];
                    GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                    int n = (Integer)objectArray[2];
                    int n10 = (Integer)objectArray[3];
                    float f = ((Float)objectArray[4]).floatValue();
                    long l15 = l14;
                    l13 = l15 ^ 0x78A65755D918L;
                    long l16 = l15 ^ 0L;
                    l12 = l15 ^ 0x673732B58DD8L;
                    long l17 = l15 ^ 0x7AA03220802L;
                    l11 = l15 ^ 0x2E058EC17720L;
                    long l18 = l15 ^ 0x219F37E434ACL;
                    long l19 = l15 ^ 0x392460875469L;
                    l10 = l15 ^ 0x28D5457A569FL;
                    l = l15 ^ 0x67DB84E8A30EL;
                    long l20 = l15 ^ 0x4D0181A88C0DL;
                    CallSite callSite = StringDecryptor.a("r", (long)1645763996055601478L, (long)l14);
                    try {
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l19;
                        if (!this.m.d(objectArray2)) break block28;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = (double)(StringDecryptor.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l14) + 4);
                    this.g = id_.a(objectArray3);
                    Object[] objectArray4 = new Object[5];
                    objectArray4[4] = Float.valueOf(f);
                    objectArray4[3] = n10;
                    objectArray4[2] = n;
                    objectArray4[1] = guiGraphicsExtractor;
                    objectArray4[0] = l16;
                    super.a(objectArray4);
                    this.j = StringDecryptor.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)l14);
                    Object[] objectArray5 = new Object[6];
                    objectArray5[5] = this.j;
                    objectArray5[4] = this.g;
                    objectArray5[3] = this.f;
                    objectArray5[2] = this.e;
                    objectArray5[1] = l17;
                    objectArray5[0] = this.d;
                    qj_.g(objectArray5);
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l10;
                    Object[] objectArray7 = new Object[1];
                    objectArray7[0] = l10;
                    Object[] objectArray8 = new Object[1];
                    objectArray8[0] = l13;
                    Object[] objectArray9 = new Object[5];
                    objectArray9[4] = l;
                    objectArray9[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l14);
                    objectArray9[2] = this.e + this.g * 0.33 - q6.a(objectArray7).h(objectArray8) / 2.0;
                    objectArray9[1] = this.d + 6.0 * a;
                    objectArray9[0] = this.b;
                    q6.a(objectArray6).j(objectArray9);
                    this.n = 0.0;
                    id_ id_2 = this;
                    Object[] objectArray10 = new Object[1];
                    objectArray10[0] = l18;
                    if (!id_2.m.b(objectArray10)) break block29;
                    double d = this.g / 18.0;
                    double d9 = this.d + this.f - a * 6.0 - d;
                    if (this.m.c(new Object[0])) {
                        Object[] objectArray11 = new Object[8];
                        objectArray11[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l14);
                        objectArray11[6] = l12;
                        objectArray11[5] = d / 2.0;
                        objectArray11[4] = 15;
                        objectArray11[3] = d * 5.0;
                        objectArray11[2] = d;
                        objectArray11[1] = this.e + d * 2.0;
                        objectArray11[0] = d9;
                        qj_.n(objectArray11);
                    } else {
                        Object[] objectArray12 = new Object[5];
                        objectArray12[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l14);
                        objectArray12[3] = d;
                        objectArray12[2] = this.e + d * 2.0;
                        objectArray12[1] = d9;
                        objectArray12[0] = l20;
                        qj_.p(objectArray12);
                        Object[] objectArray13 = new Object[5];
                        objectArray13[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l14);
                        objectArray13[3] = d;
                        objectArray13[2] = this.e + d * 4.0;
                        objectArray13[1] = d9;
                        objectArray13[0] = l20;
                        qj_.p(objectArray13);
                        Object[] objectArray14 = new Object[5];
                        objectArray14[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l14);
                        objectArray14[3] = d;
                        objectArray14[2] = this.e + d * 6.0;
                        objectArray14[1] = d9;
                        objectArray14[0] = l20;
                        qj_.p(objectArray14);
                    }
                    this.n = a * 6.0 + d / 2.0;
                }
                DecimalFormat decimalFormat = new DecimalFormat("#.###");
                string = decimalFormat.format(this.m.a(new Object[0]));
                try {
                    if (!(this.m.a(new Object[0]) >= 0.0)) break block30;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                String string2 = string;
                if (!string2.startsWith("-")) break block30;
                string = string.substring(1);
            }
            Object[] objectArray15 = new Object[1];
            objectArray15[0] = l10;
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l10;
            Object[] objectArray17 = new Object[2];
            objectArray17[1] = string;
            objectArray17[0] = l11;
            Object[] objectArray18 = new Object[1];
            objectArray18[0] = l10;
            Object[] objectArray19 = new Object[1];
            objectArray19[0] = l13;
            Object[] objectArray20 = new Object[5];
            objectArray20[4] = l;
            objectArray20[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l14);
            objectArray20[2] = this.e + this.g * 0.25 - q6.a(objectArray18).h(objectArray19) / 2.0;
            objectArray20[1] = this.d + this.f - 6.0 * a - this.n - q6.a(objectArray16).f(objectArray17);
            objectArray20[0] = string;
            q6.a(objectArray15).j(objectArray20);
            Object[] objectArray21 = new Object[1];
            objectArray21[0] = l10;
            Object[] objectArray22 = new Object[1];
            objectArray22[0] = l10;
            Object[] objectArray23 = new Object[1];
            objectArray23[0] = l13;
            Object[] objectArray24 = new Object[5];
            objectArray24[4] = l;
            objectArray24[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l14);
            objectArray24[2] = this.e + this.g * 0.7 - q6.a(objectArray22).h(objectArray23) / 2.0;
            objectArray24[1] = this.d + 6.0 * a;
            objectArray24[0] = "-";
            q6.a(objectArray21).j(objectArray24);
            Object[] objectArray25 = new Object[1];
            objectArray25[0] = l10;
            Object[] objectArray26 = new Object[1];
            objectArray26[0] = l10;
            Object[] objectArray27 = new Object[2];
            objectArray27[1] = "+";
            objectArray27[0] = l11;
            Object[] objectArray28 = new Object[1];
            objectArray28[0] = l10;
            Object[] objectArray29 = new Object[1];
            objectArray29[0] = l13;
            Object[] objectArray30 = new Object[5];
            objectArray30[4] = l;
            objectArray30[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l14);
            objectArray30[2] = this.e + this.g * 0.7 - q6.a(objectArray28).h(objectArray29) / 2.0;
            objectArray30[1] = this.d + this.f - 6.0 * a - q6.a(objectArray26).f(objectArray27);
            objectArray30[0] = "+";
            q6.a(objectArray25).j(objectArray30);
            Object[] objectArray31 = new Object[8];
            objectArray31[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1452381910723177108L, (long)l14);
            objectArray31[6] = l12;
            objectArray31[5] = a;
            objectArray31[4] = 15;
            objectArray31[3] = a * 2.0;
            objectArray31[2] = this.f - 24.0 * a;
            objectArray31[1] = this.e + this.g * 0.75 - a;
            objectArray31[0] = this.d + 12.0 * a;
            qj_.n(objectArray31);
            Object[] objectArray32 = new Object[8];
            objectArray32[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)l14);
            objectArray32[6] = l12;
            objectArray32[5] = a;
            objectArray32[4] = 15;
            objectArray32[3] = a * 2.0;
            objectArray32[2] = (this.f - 26.0 * a) * Mth.clamp((this.m.a(new Object[0]) - this.m.p) / (this.m.q - this.m.p), 0.0, 1.0) + a * 2.0;
            objectArray32[1] = this.e + this.g * 0.75 - a;
            objectArray32[0] = this.d + 12.0 * a;
            qj_.n(objectArray32);
            return;
        }
        this.g = 0.0;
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
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        int n = (Integer)objectArray[2];
        double d10 = (Double)objectArray[3];
        double d11 = (Double)objectArray[4];
        long l = (Long)objectArray[5];
        long l10 = l;
        long l11 = l10 ^ 0x23217172003DL;
        long l12 = l10 ^ 0x2E280AF69C2EL;
        long l13 = l10 ^ 0x71F5C6DB0871L;
        long l14 = l10 ^ 0x17C314F3A73FL;
        long l15 = l10 ^ 0L;
        CallSite callSite = StringDecryptor.a("r", (long)5390427718009085278L, (long)l);
        int n10 = n;
        if (callSite != null) {
            block16: {
                try {
                    if (n10 != 0) break block16;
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
                if (!bl) break block16;
                Object[] objectArray3 = new Object[7];
                objectArray3[6] = a * 10.0;
                objectArray3[5] = this.f - 24.0 * a;
                objectArray3[4] = l11;
                objectArray3[3] = this.e + this.g * 0.75 - a * 5.0;
                objectArray3[2] = this.d + 12.0 * a;
                objectArray3[1] = d9;
                objectArray3[0] = d;
                boolean bl2 = id_.f(objectArray3);
                if (bl2) {
                    this.k.a(new Object[0]);
                    double d12 = d - (this.d + 12.0 * a);
                    double d13 = d12 / (this.f - 24.0 * a);
                    d13 *= this.m.q - this.m.p;
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = this.m.r;
                    objectArray4[1] = d13 += this.m.p;
                    objectArray4[0] = l12;
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = l14;
                    objectArray5[0] = t7.a(objectArray4);
                    this.m.c(objectArray5);
                    this.k.a(new Object[0]);
                    return true;
                }
            }
            Object[] objectArray6 = new Object[6];
            objectArray6[5] = l15;
            objectArray6[4] = d11;
            objectArray6[3] = d10;
            objectArray6[2] = n;
            objectArray6[1] = d9;
            objectArray6[0] = d;
            n10 = super.b(objectArray6) ? 1 : 0;
        }
        return n10 != 0;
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

