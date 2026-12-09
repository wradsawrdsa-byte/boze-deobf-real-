/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.option.BindOption;
import dev.boze.api.utility.input.Bind;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dI;
import dev.boze.client.hS;
import dev.boze.client.hU;
import dev.boze.client.jS;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.ti_;
import dev.boze.client.tj_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class hV
extends hU
implements MinecraftAccess {
    private final BindOption m;
    private boolean n = false;
    public boolean o = false;

    public hV(BindOption bindOption, hS hS2, double d, double d9, double d10, double d11) {
        super(bindOption, hS2, d, d9, d10, d11);
        this.m = bindOption;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        Object v14 = null;
        double d;
        String string;
        long l = (Long)objectArray[0];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
        int n = (Integer)objectArray[2];
        int n10 = (Integer)objectArray[3];
        float f = ((Float)objectArray[4]).floatValue();
        long l10 = l;
        long l11 = l10 ^ 0x78A65755D918L;
        long l12 = l10 ^ 0x4B6BAD004A51L;
        long l13 = l10 ^ 0x673732B58DD8L;
        long l14 = l10 ^ 0x7AA03220802L;
        long l15 = l10 ^ 0x2E058EC17720L;
        long l16 = l10 ^ 0x6BF0D72E5C25L;
        long l17 = l10 ^ 0x357FA65B455L;
        long l18 = l10 ^ 0x28D5457A569FL;
        long l19 = l10 ^ 0x67DB84E8A30EL;
        long l20 = l10 ^ 0L;
        long l21 = l10 ^ 0x4D0181A88C0DL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l);
        this.g = hV.a(objectArray2);
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = Float.valueOf(f);
        objectArray3[3] = n10;
        objectArray3[2] = n;
        objectArray3[1] = guiGraphicsExtractor;
        objectArray3[0] = l20;
        super.a(objectArray3);
        CallSite callSite = StringDecryptor.a("r", (long)1645763996055601478L, (long)l);
        this.j = StringDecryptor.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)l);
        Object[] objectArray4 = new Object[6];
        objectArray4[5] = this.j;
        objectArray4[4] = this.g;
        objectArray4[3] = this.f;
        objectArray4[2] = this.e;
        objectArray4[1] = l14;
        objectArray4[0] = this.d;
        qj_.g(objectArray4);
        CallSite callSite2 = callSite;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l18;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l18;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l11;
        Object[] objectArray8 = new Object[5];
        objectArray8[4] = l19;
        objectArray8[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
        objectArray8[2] = this.e + this.g / 2.0 - q6.a(objectArray6).h(objectArray7) / 2.0;
        objectArray8[1] = this.d + 6.0 * a;
        objectArray8[0] = this.b;
        q6.a(objectArray5).j(objectArray8);
        double d9 = 0.0;
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = this.m;
        objectArray9[0] = l17;
        if (jS.a(objectArray9)) {
            double d10 = this.g / 9.0;
            double d11 = this.d + this.f - a * 6.0 - d10;
            if (this.o) {
                Object[] objectArray10 = new Object[8];
                objectArray10[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
                objectArray10[6] = l13;
                objectArray10[5] = d10 / 2.0;
                objectArray10[4] = 15;
                objectArray10[3] = d10 * 5.0;
                objectArray10[2] = d10;
                objectArray10[1] = this.e + d10 * 2.0;
                objectArray10[0] = d11;
                qj_.n(objectArray10);
            } else {
                Object[] objectArray11 = new Object[5];
                objectArray11[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
                objectArray11[3] = d10;
                objectArray11[2] = this.e + d10 * 2.0;
                objectArray11[1] = d11;
                objectArray11[0] = l21;
                qj_.p(objectArray11);
                Object[] objectArray12 = new Object[5];
                objectArray12[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
                objectArray12[3] = d10;
                objectArray12[2] = this.e + d10 * 4.0;
                objectArray12[1] = d11;
                objectArray12[0] = l21;
                qj_.p(objectArray12);
                Object[] objectArray13 = new Object[5];
                objectArray13[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
                objectArray13[3] = d10;
                objectArray13[2] = this.e + d10 * 6.0;
                objectArray13[1] = d11;
                objectArray13[0] = l21;
                qj_.p(objectArray13);
            }
            d9 = a * 6.0 + d10 / 2.0;
        }
        if (this.n) {
            string = "...";
        } else {
            Bind bind = this.m.getValue();
            if (bind.getBind() == -1) {
                string = " ";
            } else if (bind.isButton()) {
                v14 = tj_.b(new Object[]{this.m.getValue().getBind()});
            } else {
                Object[] objectArray14 = new Object[2];
                objectArray14[1] = this.m.getValue().getBind();
                objectArray14[0] = l12;
                v14 = string = tj_.a(objectArray14);
            }
        }
        if (this.m.getValue().getBind() == -1) {
            Object[] objectArray15 = new Object[1];
            objectArray15[0] = l18;
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l11;
            d = q6.a(objectArray15).h(objectArray16) - a * 2.0;
        } else {
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = l18;
            Object[] objectArray18 = new Object[2];
            objectArray18[1] = string;
            objectArray18[0] = l15;
            d = q6.a(objectArray17).f(objectArray18);
        }
        double d12 = d;
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l18;
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l11;
        double d13 = q6.a(objectArray19).h(objectArray20);
        double d14 = Math.max(d12, d13);
        Object[] objectArray21 = new Object[8];
        objectArray21[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1425202703806834796L, (long)l);
        objectArray21[6] = l13;
        objectArray21[5] = a * 4.0;
        objectArray21[4] = 15;
        objectArray21[3] = d13 + a * 2.0;
        objectArray21[2] = d14 + a * (double)(d14 > d12 ? 2 : 4);
        objectArray21[1] = this.e + this.g * 0.5 - (d13 * 0.5 + a);
        objectArray21[0] = this.d + this.f - d9 - (d14 + a * (double)(d14 > d12 ? 2 : 4)) - a * 6.0;
        qj_.n(objectArray21);
        Object[] objectArray22 = new Object[1];
        objectArray22[0] = l18;
        Object[] objectArray23 = new Object[5];
        objectArray23[4] = l19;
        objectArray23[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
        objectArray23[2] = this.e + this.g * 0.5 - d13 * 0.5;
        objectArray23[1] = this.d + this.f - d9 - (d14 + a * (double)(d14 > d12 ? 2 : 4)) * 0.5 - a * 6.0 - d12 / 2.0;
        objectArray23[0] = string;
        q6.a(objectArray22).j(objectArray23);
        Object[] objectArray24 = new Object[7];
        objectArray24[6] = d13 + a * 2.0;
        objectArray24[5] = d14 + a * (double)(d14 > d12 ? 2 : 4);
        objectArray24[4] = l16;
        objectArray24[3] = this.e + this.g * 0.5 - (d13 * 0.5 + a);
        objectArray24[2] = this.d + this.f - d9 - (d14 + a * (double)(d14 > d12 ? 2 : 4)) - a * 6.0;
        objectArray24[1] = (double)n10;
        objectArray24[0] = (double)n;
        if (!hV.f(objectArray24)) return;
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
                        this.m.setValue(new Bind(false, -1));
                        break block12;
                    }
                    this.m.setValue(new Bind(false, n11));
                }
                this.n = false;
                ti_.a = false;
                return true;
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = n;
            objectArray2[2] = n10;
            objectArray2[1] = n11;
            objectArray2[0] = l;
            bl = super.d(objectArray2);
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

