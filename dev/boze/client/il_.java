/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dI;
import dev.boze.client.h9;
import dev.boze.client.hS;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.rI;
import dev.boze.client.ti_;
import dev.boze.client.tj_;
import dev.boze.client.tl_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class il_
extends h9
implements MinecraftAccess {
    private final rI m;
    private boolean n = false;

    public il_(rI rI2, hS hS2, double d, double d9, double d10, double d11) {
        super(rI2, hS2, d, d9, d10, d11);
        this.m = rI2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        Object v15 = null;
        double d;
        String string;
        long l = (Long)objectArray[0];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
        int n = (Integer)objectArray[2];
        int n10 = (Integer)objectArray[3];
        float f = ((Float)objectArray[4]).floatValue();
        long l10 = l;
        long l11 = l10 ^ 0x78A65755D918L;
        long l12 = l10 ^ 0L;
        long l13 = l10 ^ 0x4B6BAD004A51L;
        long l14 = l10 ^ 0x673732B58DD8L;
        long l15 = l10 ^ 0x7AA03220802L;
        long l16 = l10 ^ 0x2E058EC17720L;
        long l17 = l10 ^ 0x6BF0D72E5C25L;
        long l18 = l10 ^ 0x219F37E434ACL;
        long l19 = l10 ^ 0x392460875469L;
        long l20 = l10 ^ 0x28D5457A569FL;
        long l21 = l10 ^ 0x67DB84E8A30EL;
        long l22 = l10 ^ 0x4D0181A88C0DL;
        CallSite callSite = StringDecryptor.a("r", (long)1645763996055601478L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l19;
        if (!this.m.d(objectArray2)) {
            this.g = 0.0;
            return;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l);
        this.g = il_.a(objectArray3);
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = Float.valueOf(f);
        objectArray4[3] = n10;
        objectArray4[2] = n;
        objectArray4[1] = guiGraphicsExtractor;
        objectArray4[0] = l12;
        super.a(objectArray4);
        this.j = StringDecryptor.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)l);
        Object[] objectArray5 = new Object[6];
        objectArray5[5] = this.j;
        objectArray5[4] = this.g;
        objectArray5[3] = this.f;
        objectArray5[2] = this.e;
        objectArray5[1] = l15;
        objectArray5[0] = this.d;
        qj_.g(objectArray5);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l20;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l20;
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l11;
        Object[] objectArray9 = new Object[5];
        objectArray9[4] = l21;
        objectArray9[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
        objectArray9[2] = this.e + this.g / 2.0 - q6.a(objectArray7).h(objectArray8) / 2.0;
        objectArray9[1] = this.d + 6.0 * a;
        objectArray9[0] = this.b;
        q6.a(objectArray6).j(objectArray9);
        double d9 = 0.0;
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l18;
        if (this.m.b(objectArray10)) {
            double d10 = this.g / 9.0;
            double d11 = this.d + this.f - a * 6.0 - d10;
            if (this.m.c(new Object[0])) {
                Object[] objectArray11 = new Object[8];
                objectArray11[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
                objectArray11[6] = l14;
                objectArray11[5] = d10 / 2.0;
                objectArray11[4] = 15;
                objectArray11[3] = d10 * 5.0;
                objectArray11[2] = d10;
                objectArray11[1] = this.e + d10 * 2.0;
                objectArray11[0] = d11;
                qj_.n(objectArray11);
            } else {
                Object[] objectArray12 = new Object[5];
                objectArray12[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
                objectArray12[3] = d10;
                objectArray12[2] = this.e + d10 * 2.0;
                objectArray12[1] = d11;
                objectArray12[0] = l22;
                qj_.p(objectArray12);
                Object[] objectArray13 = new Object[5];
                objectArray13[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
                objectArray13[3] = d10;
                objectArray13[2] = this.e + d10 * 4.0;
                objectArray13[1] = d11;
                objectArray13[0] = l22;
                qj_.p(objectArray13);
                Object[] objectArray14 = new Object[5];
                objectArray14[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
                objectArray14[3] = d10;
                objectArray14[2] = this.e + d10 * 6.0;
                objectArray14[1] = d11;
                objectArray14[0] = l22;
                qj_.p(objectArray14);
            }
            d9 = a * 6.0 + d10 / 2.0;
        }
        if (this.n) {
            string = "...";
        } else if (this.m.a(new Object[0]).a(new Object[0]) == -1) {
            string = " ";
        } else if (this.m.a(new Object[0]).c(new Object[0])) {
            Object[] objectArray15 = new Object[2];
            objectArray15[1] = this.m.a(new Object[0]).a(new Object[0]);
            objectArray15[0] = l13;
            v15 = tj_.a(objectArray15);
        } else {
            v15 = string = tj_.b(new Object[]{this.m.a(new Object[0]).a(new Object[0])});
        }
        if (this.m.a(new Object[0]).a(new Object[0]) == -1) {
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l20;
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = l11;
            d = q6.a(objectArray16).h(objectArray17) - a * 2.0;
        } else {
            Object[] objectArray18 = new Object[1];
            objectArray18[0] = l20;
            Object[] objectArray19 = new Object[2];
            objectArray19[1] = string;
            objectArray19[0] = l16;
            d = q6.a(objectArray18).f(objectArray19);
        }
        double d12 = d;
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l20;
        Object[] objectArray21 = new Object[1];
        objectArray21[0] = l11;
        double d13 = q6.a(objectArray20).h(objectArray21);
        double d14 = Math.max(d12, d13);
        Object[] objectArray22 = new Object[8];
        objectArray22[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1425202703806834796L, (long)l);
        objectArray22[6] = l14;
        objectArray22[5] = a * 4.0;
        objectArray22[4] = 15;
        objectArray22[3] = d13 + a * 2.0;
        objectArray22[2] = d14 + a * (double)(d14 > d12 ? 2 : 4);
        objectArray22[1] = this.e + this.g * 0.5 - (d13 * 0.5 + a);
        objectArray22[0] = this.d + this.f - d9 - (d14 + a * (double)(d14 > d12 ? 2 : 4)) - a * 6.0;
        qj_.n(objectArray22);
        Object[] objectArray23 = new Object[1];
        objectArray23[0] = l20;
        Object[] objectArray24 = new Object[5];
        objectArray24[4] = l21;
        objectArray24[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
        objectArray24[2] = this.e + this.g * 0.5 - d13 * 0.5;
        objectArray24[1] = this.d + this.f - d9 - (d14 + a * (double)(d14 > d12 ? 2 : 4)) * 0.5 - a * 6.0 - d12 / 2.0;
        objectArray24[0] = string;
        q6.a(objectArray23).j(objectArray24);
        Object[] objectArray25 = new Object[7];
        objectArray25[6] = d13 + a * 2.0;
        objectArray25[5] = d14 + a * (double)(d14 > d12 ? 2 : 4);
        objectArray25[4] = l17;
        objectArray25[3] = this.e + this.g * 0.5 - (d13 * 0.5 + a);
        objectArray25[2] = this.d + this.f - d9 - (d14 + a * (double)(d14 > d12 ? 2 : 4)) - a * 6.0;
        objectArray25[1] = (double)n10;
        objectArray25[0] = (double)n;
        if (!il_.f(objectArray25)) return;
        wo.j.o = dI.IBeam;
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
    public boolean d(Object[] objectArray) {
        boolean bl;
        block11: {
            long l;
            int n;
            int n10;
            int n11;
            block9: {
                block12: {
                    block10: {
                        long l10 = (Long)objectArray[0];
                        n11 = (Integer)objectArray[1];
                        n10 = (Integer)objectArray[2];
                        n = (Integer)objectArray[3];
                        l = l10 ^ 0L;
                        CallSite callSite = StringDecryptor.a("r", (long)-2565086930743571466L, (long)l10);
                        bl = this.n;
                        if (callSite == null) break block11;
                        try {
                            if (!bl) break block9;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (n11 != 256) break block10;
                        this.m.c(new Object[]{tl_.a(new Object[0])});
                        break block12;
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = n11;
                    objectArray2[0] = true;
                    this.m.a(new Object[0]).b(objectArray2);
                }
                this.n = false;
                ti_.a = false;
                return true;
            }
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = n;
            objectArray3[2] = n10;
            objectArray3[1] = n11;
            objectArray3[0] = l;
            bl = super.d(objectArray3);
        }
        return bl;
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

