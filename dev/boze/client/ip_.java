/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dI;
import dev.boze.client.df_;
import dev.boze.client.h9;
import dev.boze.client.hS;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import dev.boze.client.rI;
import dev.boze.client.ti_;
import dev.boze.client.tj_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ip_
extends h9
implements MinecraftAccess {
    private final Module m;
    private boolean n = false;
    private static final Map r = new HashMap(13);

    public ip_(Module module, hS hS2, double d, double d9, long l, double d10, double d11) {
        super(new rI("Bind", module.i, "Bind for " + module.c), hS2, d, d9, d10, d11);
        this.m = module;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        Object v11 = null;
        double d;
        double d9;
        double d10;
        double d11;
        String string;
        q6 q62;
        double d12;
        double d13;
        double d14;
        long l;
        long l10;
        long l11;
        long l12;
        block40: {
            double d15;
            String string2;
            long l13;
            long l14;
            long l15;
            long l16;
            long l17;
            long l18;
            float f;
            int n;
            int n10;
            GuiGraphicsExtractor guiGraphicsExtractor;
            block39: {
                l12 = (Long)objectArray[0];
                guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                n10 = (Integer)objectArray[2];
                n = (Integer)objectArray[3];
                f = ((Float)objectArray[4]).floatValue();
                long l19 = l12;
                l18 = l19 ^ 0x78A65755D918L;
                l17 = l19 ^ 0L;
                l16 = l19 ^ 0x4B6BAD004A51L;
                l15 = l19 ^ 0x673732B58DD8L;
                l14 = l19 ^ 0x7AA03220802L;
                l11 = l19 ^ 0x2E058EC17720L;
                l13 = l19 ^ 0x6BF0D72E5C25L;
                l10 = l19 ^ 0x28D5457A569FL;
                l = l19 ^ 0x67DB84E8A30EL;
                CallSite callSite = StringDecryptor.a("r", (long)1645763996055601478L, (long)l12);
                if (StringDecryptor.a("r", (Object)new Object[0], (long)1575492768409104507L, (long)l12) != df_.Bind) {
                    try {
                        if (StringDecryptor.a("r", (Object)new Object[0], (long)1575492768409104507L, (long)l12) != df_.Icons) break block39;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                }
                this.g = 0.0;
                return;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l12);
            this.g = ip_.a(objectArray2);
            Object[] objectArray3 = new Object[5];
            objectArray3[4] = Float.valueOf(f);
            objectArray3[3] = n;
            objectArray3[2] = n10;
            objectArray3[1] = guiGraphicsExtractor;
            objectArray3[0] = l17;
            super.a(objectArray3);
            this.j = StringDecryptor.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)l12);
            Object[] objectArray4 = new Object[6];
            objectArray4[5] = this.j;
            objectArray4[4] = this.g;
            objectArray4[3] = this.f;
            objectArray4[2] = this.e;
            objectArray4[1] = l14;
            objectArray4[0] = this.d;
            qj_.g(objectArray4);
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l10;
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l10;
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l18;
            Object[] objectArray8 = new Object[5];
            objectArray8[4] = l;
            objectArray8[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l12);
            objectArray8[2] = this.e + this.g / 2.0 - q6.a(objectArray6).h(objectArray7) / 2.0;
            objectArray8[1] = this.d + 6.0 * a;
            objectArray8[0] = this.b;
            q6.a(objectArray5).j(objectArray8);
            double d16 = 0.0;
            if (this.n) {
                string2 = "...";
            } else if (this.m.i.a(new Object[0]) == -1) {
                string2 = " ";
            } else if (this.m.i.c(new Object[0])) {
                Object[] objectArray9 = new Object[2];
                objectArray9[1] = this.m.i.a(new Object[0]);
                objectArray9[0] = l16;
                v11 = tj_.a(objectArray9);
            } else {
                v11 = string2 = tj_.b(new Object[]{this.m.i.a(new Object[0])});
            }
            if (this.m.i.a(new Object[0]) == -1) {
                Object[] objectArray10 = new Object[1];
                objectArray10[0] = l10;
                Object[] objectArray11 = new Object[1];
                objectArray11[0] = l18;
                d15 = q6.a(objectArray10).h(objectArray11) - a * 2.0;
            } else {
                Object[] objectArray12 = new Object[1];
                objectArray12[0] = l10;
                Object[] objectArray13 = new Object[2];
                objectArray13[1] = string2;
                objectArray13[0] = l11;
                d15 = q6.a(objectArray12).f(objectArray13);
            }
            d14 = d15;
            Object[] objectArray14 = new Object[1];
            objectArray14[0] = l10;
            Object[] objectArray15 = new Object[1];
            objectArray15[0] = l18;
            d13 = q6.a(objectArray14).h(objectArray15);
            d12 = Math.max(d14, d13);
            Object[] objectArray16 = new Object[8];
            objectArray16[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1425202703806834796L, (long)l12);
            objectArray16[6] = l15;
            objectArray16[5] = a * 4.0;
            objectArray16[4] = 15;
            objectArray16[3] = d13 + a * 2.0;
            objectArray16[2] = d12 + a * (double)(d12 > d14 ? 2 : 4);
            objectArray16[1] = this.e + this.g * 0.5 - (d13 * 0.5 + a);
            objectArray16[0] = this.d + this.f - d16 - (d12 + a * (double)(d12 > d14 ? 2 : 4)) - a * 6.0;
            qj_.n(objectArray16);
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = l10;
            Object[] objectArray18 = new Object[5];
            objectArray18[4] = l;
            objectArray18[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l12);
            objectArray18[2] = this.e + this.g * 0.5 - d13 * 0.5;
            objectArray18[1] = this.d + this.f - d16 - (d12 + a * (double)(d12 > d14 ? 2 : 4)) * 0.5 - a * 6.0 - d14 / 2.0;
            objectArray18[0] = string2;
            q6.a(objectArray17).j(objectArray18);
            Object[] objectArray19 = new Object[7];
            objectArray19[6] = d13 + a * 2.0;
            objectArray19[5] = d12 + a * (double)(d12 > d14 ? 2 : 4);
            objectArray19[4] = l13;
            objectArray19[3] = this.e + this.g * 0.5 - (d13 * 0.5 + a);
            objectArray19[2] = this.d + this.f - d16 - (d12 + a * (double)(d12 > d14 ? 2 : 4)) - a * 6.0;
            objectArray19[1] = (double)n;
            objectArray19[0] = (double)n10;
            try {
                if (!ip_.f(objectArray19)) break block40;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            wo.j.o = dI.IBeam;
        }
        if (StringDecryptor.a("\u00fd", (Object)this.m, (Object)new Object[0], (long)1539788745260027419L, (long)l12) == false) return;
        if (this.n) return;
        try {
            Object[] objectArray20 = new Object[1];
            objectArray20[0] = l10;
            q62 = q6.a(objectArray20);
            string = "_";
            d11 = this.d + this.f;
            d10 = d12;
            d9 = a;
            d = d12 == d14 ? 0 : (d12 > d14 ? 1 : -1);
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray21 = new Object[1];
        objectArray21[0] = l10;
        Object[] objectArray22 = new Object[2];
        objectArray22[1] = "_";
        objectArray22[0] = l11;
        Object[] objectArray23 = new Object[5];
        objectArray23[4] = l;
        objectArray23[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l12);
        objectArray23[2] = this.e + this.g * 0.5 - d13 * 0.5;
        objectArray23[1] = d11 - (d10 + d9 * (double)(d > 0 ? 2 : 4)) * 0.5 - a * 6.0 - q6.a(objectArray21).f(objectArray22) / 2.0;
        objectArray23[0] = string;
        q62.j(objectArray23);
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
        block13: {
            long l;
            int n;
            int n10;
            int n11;
            block11: {
                block14: {
                    block12: {
                        long l10 = (Long)objectArray[0];
                        n11 = (Integer)objectArray[1];
                        n10 = (Integer)objectArray[2];
                        n = (Integer)objectArray[3];
                        l = l10 ^ 0L;
                        CallSite callSite = StringDecryptor.a("r", (long)-2565086930743571466L, (long)l10);
                        if (StringDecryptor.a("r", (Object)new Object[0], (long)-2347130808110318901L, (long)l10) == df_.Bind) {
                            return false;
                        }
                        bl = this.n;
                        if (callSite == null) break block13;
                        try {
                            if (!bl) break block11;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (n11 != 256) break block12;
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = -1;
                        objectArray2[0] = true;
                        this.m.i.b(objectArray2);
                        break block14;
                    }
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = n11;
                    objectArray3[0] = true;
                    this.m.i.b(objectArray3);
                }
                this.n = false;
                ti_.a = false;
                return true;
            }
            Object[] objectArray4 = new Object[4];
            objectArray4[3] = n;
            objectArray4[2] = n10;
            objectArray4[1] = n11;
            objectArray4[0] = l;
            bl = super.d(objectArray4);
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

