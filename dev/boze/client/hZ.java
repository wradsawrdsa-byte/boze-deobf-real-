/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.option.PageOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dv_;
import dev.boze.client.hS;
import dev.boze.client.hT;
import dev.boze.client.hU;
import dev.boze.client.q6;
import dev.boze.client.qc_;
import dev.boze.client.qj_;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class hZ
extends hU
implements MinecraftAccess {
    public final PageOption m;

    public hZ(PageOption pageOption, hS hS2, double d, double d9, double d10, double d11) {
        super(pageOption, hS2, d, d9, d10, d11);
        this.m = pageOption;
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
        long l12 = l10 ^ 0x162A829FA522L;
        long l13 = l10 ^ 0x7AA03220802L;
        long l14 = l10 ^ 0x65940391D5FFL;
        long l15 = l10 ^ 0x28D5457A569FL;
        long l16 = l10 ^ 0x67DB84E8A30EL;
        long l17 = l10 ^ 0L;
        long l18 = l10 ^ 0xFAE3E5EFDD0L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l);
        this.g = hZ.a(objectArray2);
        CallSite callSite = StringDecryptor.a("r", (long)1645763996055601478L, (long)l);
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = Float.valueOf(f);
        objectArray3[3] = n10;
        objectArray3[2] = n;
        objectArray3[1] = guiGraphicsExtractor;
        objectArray3[0] = l17;
        super.a(objectArray3);
        this.j = StringDecryptor.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)l);
        Object[] objectArray4 = new Object[6];
        objectArray4[5] = this.j;
        objectArray4[4] = this.g;
        objectArray4[3] = this.f;
        objectArray4[2] = this.e;
        objectArray4[1] = l13;
        objectArray4[0] = this.d;
        qj_.g(objectArray4);
        hS hS2 = this.c;
        if (callSite != null) {
            if (hS2 instanceof hT) {
                hT hT2 = (hT)hS2;
                if (hT2.p == this.m) {
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l15;
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l15;
                    Object[] objectArray7 = new Object[1];
                    objectArray7[0] = l11;
                    Object[] objectArray8 = new Object[5];
                    objectArray8[4] = l16;
                    objectArray8[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
                    objectArray8[2] = this.e + this.g / 2.0 - q6.a(objectArray6).h(objectArray7) / 2.0;
                    objectArray8[1] = this.d + 6.0 * a;
                    objectArray8[0] = "Back";
                    q6.a(objectArray5).j(objectArray8);
                    Object[] objectArray9 = new Object[1];
                    objectArray9[0] = l18;
                    Object[] objectArray10 = new Object[1];
                    objectArray10[0] = l12;
                    Object[] objectArray11 = new Object[4];
                    objectArray11[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
                    objectArray11[2] = l14;
                    objectArray11[1] = this.e + this.g * 0.5 - qc_.a(objectArray10) * 0.5;
                    objectArray11[0] = this.d + this.f - a * 6.0 - dv_.EXPAND_LESS.a(objectArray9);
                    dv_.EXPAND_LESS.a(objectArray11);
                    return;
                }
            }
            Object[] objectArray12 = new Object[1];
            objectArray12[0] = l15;
            Object[] objectArray13 = new Object[1];
            objectArray13[0] = l15;
            Object[] objectArray14 = new Object[1];
            objectArray14[0] = l11;
            Object[] objectArray15 = new Object[5];
            objectArray15[4] = l16;
            objectArray15[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
            objectArray15[2] = this.e + this.g / 2.0 - q6.a(objectArray13).h(objectArray14) / 2.0;
            objectArray15[1] = this.d + 6.0 * a;
            objectArray15[0] = this.b;
            q6.a(objectArray12).j(objectArray15);
        }
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l18;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l12;
        Object[] objectArray18 = new Object[4];
        objectArray18[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
        objectArray18[2] = l14;
        objectArray18[1] = this.e + this.g * 0.5 - qc_.a(objectArray17) * 0.5;
        objectArray18[0] = this.d + this.f - a * 6.0 - dv_.VIEW_LIST.a(objectArray16);
        dv_.VIEW_LIST.a(objectArray18);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    // removed duplicate method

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

