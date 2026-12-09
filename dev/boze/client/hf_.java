/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.dI;
import dev.boze.client.he_;
import dev.boze.client.q6;
import dev.boze.client.qj_;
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
public abstract class hf_
extends he_ {
    private boolean g = false;

    public hf_(String string, double d, double d9, double d10, double d11) {
        super(string, d, d9, d10, d11);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        double d;
        String string;
        long l = (Long)objectArray[0];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
        int n = (Integer)objectArray[2];
        int n10 = (Integer)objectArray[3];
        float f = ((Float)objectArray[4]).floatValue();
        long l10 = l;
        long l11 = l10 ^ 0x49959C6B0B8AL;
        long l12 = l10 ^ 0x7A58663E98C3L;
        long l13 = l10 ^ 0x3C739407BD3FL;
        long l14 = l10 ^ 0xCEF9B63F13EL;
        long l15 = l10 ^ 0x5604F98B5F4AL;
        long l16 = l10 ^ 0x1F3645FFA5B2L;
        long l17 = l10 ^ 0x19E68E44840DL;
        long l18 = l10 ^ 0x56E84FD6719CL;
        CallSite callSite = StringDecryptor.a("r", (long)-4302880648032951184L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l17;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l17;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l11;
        Object[] objectArray5 = new Object[5];
        objectArray5[4] = l18;
        objectArray5[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
        objectArray5[2] = this.d + this.f / 2.0 - q6.a(objectArray3).h(objectArray4) / 2.0;
        objectArray5[1] = this.c + 6.0 * a;
        objectArray5[0] = this.b;
        q6.a(objectArray2).j(objectArray5);
        CallSite callSite2 = callSite;
        if (this.g) {
            string = "...";
        } else {
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l14;
            if (this.a(objectArray6).a(new Object[0]) == -1) {
                string = " ";
            } else {
                String string2;
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l14;
                if (this.a(objectArray7).c(new Object[0])) {
                    Object[] objectArray8 = new Object[1];
                    objectArray8[0] = l14;
                    Object[] objectArray9 = new Object[2];
                    objectArray9[1] = this.a(objectArray8).a(new Object[0]);
                    objectArray9[0] = l12;
                    string2 = tj_.a(objectArray9);
                } else {
                    Object[] objectArray10 = new Object[1];
                    objectArray10[0] = l14;
                    string2 = tj_.b(new Object[]{this.a(objectArray10).a(new Object[0])});
                }
                string = string2;
            }
        }
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l14;
        if (this.a(objectArray11).a(new Object[0]) == -1) {
            Object[] objectArray12 = new Object[1];
            objectArray12[0] = l17;
            Object[] objectArray13 = new Object[1];
            objectArray13[0] = l11;
            d = q6.a(objectArray12).h(objectArray13) - a * 2.0;
        } else {
            Object[] objectArray14 = new Object[1];
            objectArray14[0] = l17;
            Object[] objectArray15 = new Object[2];
            objectArray15[1] = string;
            objectArray15[0] = l16;
            d = q6.a(objectArray14).f(objectArray15);
        }
        double d9 = d;
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l17;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l11;
        double d10 = q6.a(objectArray16).h(objectArray17);
        double d11 = Math.max(d9, d10);
        Object[] objectArray18 = new Object[8];
        objectArray18[7] = StringDecryptor.a("r", (Object)new Object[0], (long)-4515589264424305922L, (long)l);
        objectArray18[6] = l15;
        objectArray18[5] = a * 4.0;
        objectArray18[4] = 15;
        objectArray18[3] = d10 + a * 2.0;
        objectArray18[2] = d11 + a * (double)(d11 > d9 ? 2 : 4);
        objectArray18[1] = this.d + this.f * 0.5 - (d10 * 0.5 + a);
        objectArray18[0] = this.c + this.e - (d11 + a * (double)(d11 > d9 ? 2 : 4)) - a * 6.0;
        qj_.n(objectArray18);
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l17;
        Object[] objectArray20 = new Object[5];
        objectArray20[4] = l18;
        objectArray20[3] = StringDecryptor.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)l);
        objectArray20[2] = this.d + this.f * 0.5 - d10 * 0.5;
        objectArray20[1] = this.c + this.e - (d11 + a * (double)(d11 > d9 ? 2 : 4)) * 0.5 - a * 6.0 - d9 / 2.0;
        objectArray20[0] = string;
        q6.a(objectArray19).j(objectArray20);
        Object[] objectArray21 = new Object[7];
        objectArray21[6] = d10 + a * 2.0;
        objectArray21[5] = d11 + a * (double)(d11 > d9 ? 2 : 4);
        objectArray21[4] = l13;
        objectArray21[3] = this.d + this.f * 0.5 - (d10 * 0.5 + a);
        objectArray21[2] = this.c + this.e - (d11 + a * (double)(d11 > d9 ? 2 : 4)) - a * 6.0;
        objectArray21[1] = (double)n10;
        objectArray21[0] = (double)n;
        if (hf_.d(objectArray21)) {
            wo.j.o = dI.IBeam;
        }
        if (StringDecryptor.a("r", (long)-4064593359709850333L, (long)l) != false) return;
        StringDecryptor.a("r", "bkgXT", (long)-4156157309920583815L, (long)l);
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
    public boolean c(Object[] objectArray) {
        boolean bl;
        block10: {
            long l;
            int n;
            int n10;
            int n11;
            block8: {
                block11: {
                    long l10;
                    long l11;
                    block9: {
                        n11 = (Integer)objectArray[0];
                        n10 = (Integer)objectArray[1];
                        long l12 = (Long)objectArray[2];
                        n = (Integer)objectArray[3];
                        long l13 = l12;
                        l = l13 ^ 0L;
                        l11 = l13 ^ 0x5DC469D12138L;
                        l10 = l13 ^ 0x1E8BA965A63BL;
                        CallSite callSite = StringDecryptor.a("r", (long)1463469711233987702L, (long)l12);
                        bl = this.g;
                        if (callSite == null) break block10;
                        try {
                            if (!bl) break block8;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (n11 != 256) break block9;
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l10;
                        objectArray2[0] = tl_.a(new Object[0]);
                        this.c(objectArray2);
                        break block11;
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l11;
                    tl_ tl_2 = this.a(objectArray3);
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = n11;
                    objectArray4[0] = true;
                    tl_2.b(objectArray4);
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = l10;
                    objectArray5[0] = tl_2;
                    this.c(objectArray5);
                }
                this.g = false;
                ti_.a = false;
                return true;
            }
            Object[] objectArray6 = new Object[4];
            objectArray6[3] = n;
            objectArray6[2] = l;
            objectArray6[1] = n10;
            objectArray6[0] = n11;
            bl = super.c(objectArray6);
        }
        return bl;
    }

    public boolean e(Object[] objectArray) {
        return this.g;
    }

    public void b(Object[] objectArray) {
        this.g = false;
        ti_.a = false;
    }

    public abstract void c(Object[] var1);

    public abstract tl_ a(Object[] var1);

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

