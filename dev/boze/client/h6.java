/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.ModeOption;
import dev.boze.client.StringDecryptor;
import dev.boze.client.hS;
import dev.boze.client.lc_;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.t__;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class h6
extends hS
implements MinecraftAccess {
    private static final t__[] i;
    private static final long j;

    public h6(double d, double d9, double d10, long l, double d11) {
        super("Mode", null, d, d9, d10, d11);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
        int n = (Integer)objectArray[2];
        int n10 = (Integer)objectArray[3];
        float f = ((Float)objectArray[4]).floatValue();
        long l10 = l;
        long l11 = l10 ^ 0x78A65755D918L;
        long l12 = l10 ^ 0L;
        long l13 = l10 ^ 0x191EF23AC0DCL;
        long l14 = l10 ^ 0x1115EA8D80F4L;
        long l15 = l10 ^ 0x60D8FB84C0FAL;
        long l16 = l10 ^ 0x673732B58DD8L;
        long l17 = l10 ^ 0x7AA03220802L;
        long l18 = l10 ^ 0x4CCA88C2AC12L;
        long l19 = l10 ^ 0x2E058EC17720L;
        long l20 = l10 ^ 0x6CDCCBF78B20L;
        long l21 = l10 ^ 0x28D5457A569FL;
        long l22 = l10 ^ 0x67DB84E8A30EL;
        long l23 = l10 ^ 0x5B56D9B529E2L;
        long l24 = l10 ^ 0x3EA09C6E4B7L;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = Float.valueOf(f);
        objectArray2[3] = n10;
        objectArray2[2] = n;
        objectArray2[1] = guiGraphicsExtractor;
        objectArray2[0] = l12;
        super.a(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l);
        this.g = h6.a(objectArray3);
        CallSite callSite = StringDecryptor.a("r", (long)1645763996055601478L, (long)l);
        CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)new Object[0], (long)1613522770167961170L, (long)l);
        qj_.c(new Object[0]);
        double d = this.d;
        double d9 = this.e;
        if (callSite != null) {
            CallSite callSite3 = StringDecryptor.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)l);
            double d10 = this.g;
            double d11 = this.f;
            double d12 = d9;
            Object[] objectArray4 = new Object[6];
            objectArray4[5] = callSite3;
            objectArray4[4] = d10;
            objectArray4[3] = d11;
            objectArray4[2] = d12;
            objectArray4[1] = l17;
            objectArray4[0] = d;
            qj_.g(objectArray4);
            if (StringDecryptor.a("r", (Object)new Object[0], (long)1497725738235551792L, (long)l) != false) {
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l18;
                Object[] objectArray6 = new Object[7];
                objectArray6[6] = l23;
                objectArray6[5] = Float.valueOf(1.0f);
                objectArray6[4] = qx_.a.b.a(objectArray5);
                objectArray6[3] = this.g;
                objectArray6[2] = this.f;
                objectArray6[1] = this.e;
                objectArray6[0] = this.d;
                wo.j.b.r(objectArray6);
            }
            d = a;
            d9 = 0.5;
        }
        double d13 = d * d9;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l21;
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = l24;
        objectArray8[1] = true;
        objectArray8[0] = d13;
        q6.a(objectArray7).j(objectArray8);
        long cfr_ignored_0 = 0x6F53F25A6EE725CDL ^ l;
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l21;
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = this.b;
        objectArray10[0] = l19;
        double d14 = q6.a(objectArray9).f(objectArray10);
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l21;
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l13;
        q6.a(objectArray11).n(objectArray12);
        double d15 = this.d + 6.0 * a + d14;
        double d16 = this.f - (6.0 * a + d14);
        int n11 = 6;
        if (callSite != null) {
            if (StringDecryptor.a("r", (Object)new Object[0], (long)1480222299775705355L, (long)l) != false) {
                Object[] objectArray13 = new Object[8];
                objectArray13[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1425202703806834796L, (long)l);
                objectArray13[6] = l16;
                objectArray13[5] = a * 4.0;
                objectArray13[4] = 15;
                objectArray13[3] = this.g - a * 2.0;
                objectArray13[2] = d16 - 12.0 * a;
                objectArray13[1] = this.e + a;
                objectArray13[0] = d15 + 6.0 * a;
                qj_.n(objectArray13);
                n11 = 10;
            }
            Object[] objectArray14 = new Object[1];
            objectArray14[0] = l15;
            qj_.d(objectArray14);
            Object[] objectArray15 = new Object[1];
            objectArray15[0] = l21;
            Object[] objectArray16 = new Object[2];
            objectArray16[1] = l14;
            objectArray16[0] = d13;
            q6.a(objectArray15).k(objectArray16);
        }
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l21;
        Object[] objectArray18 = new Object[1];
        objectArray18[0] = l11;
        double d17 = q6.a(objectArray17).h(objectArray18);
        double d18 = this.e + this.g * 0.5 - d17 / 2.0;
        CallSite callSite4 = StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)l);
        float f5 = ((qv_)((Object)callSite4)).c;
        if (callSite != null) {
            block12: {
                try {
                    if (StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)new Object[0], (long)1685258647172424306L, (long)l) == false) break block12;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                ((qv_)((Object)callSite4)).c *= 0.35f;
            }
            Object[] objectArray19 = new Object[1];
            objectArray19[0] = l21;
            Object[] objectArray20 = new Object[5];
            objectArray20[4] = l22;
            objectArray20[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
            objectArray20[2] = d18;
            objectArray20[1] = this.d + 6.0 * a;
            objectArray20[0] = this.b;
            q6.a(objectArray19).j(objectArray20);
        }
        String string = ((Enum)((Object)callSite2)).name();
        Object[] objectArray21 = new Object[1];
        objectArray21[0] = l21;
        Object[] objectArray22 = new Object[5];
        objectArray22[4] = l22;
        objectArray22[3] = callSite4;
        objectArray22[2] = d18;
        objectArray22[1] = d15 + (double)n11 * a;
        objectArray22[0] = "<";
        q6.a(objectArray21).j(objectArray22);
        Object[] objectArray23 = new Object[1];
        objectArray23[0] = l21;
        Object[] objectArray24 = new Object[1];
        objectArray24[0] = l21;
        Object[] objectArray25 = new Object[2];
        objectArray25[1] = string;
        objectArray25[0] = l19;
        Object[] objectArray26 = new Object[5];
        objectArray26[4] = l22;
        objectArray26[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
        objectArray26[2] = d18;
        objectArray26[1] = d15 + d16 * 0.5 - q6.a(objectArray24).f(objectArray25) * 0.5;
        objectArray26[0] = string;
        q6.a(objectArray23).j(objectArray26);
        Object[] objectArray27 = new Object[1];
        objectArray27[0] = l21;
        Object[] objectArray28 = new Object[1];
        objectArray28[0] = l21;
        Object[] objectArray29 = new Object[2];
        objectArray29[1] = ">";
        objectArray29[0] = l19;
        Object[] objectArray30 = new Object[5];
        objectArray30[4] = l22;
        objectArray30[3] = callSite4;
        objectArray30[2] = d18;
        objectArray30[1] = d15 + d16 - (double)n11 * a - q6.a(objectArray28).f(objectArray29);
        objectArray30[0] = ">";
        q6.a(objectArray27).j(objectArray30);
        ((qv_)((Object)callSite4)).c = f5;
        Object[] objectArray31 = new Object[1];
        objectArray31[0] = l21;
        Object[] objectArray32 = new Object[2];
        objectArray32[1] = l20;
        objectArray32[0] = guiGraphicsExtractor;
        q6.a(objectArray31).o(objectArray32);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        j = 88166360037812L;
        long l = j ^ 0x7698D650065EL;
        i = t__.values();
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

