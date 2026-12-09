/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.addon.AddonModule;
import dev.boze.api.utility.input.Bind;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dI;
import dev.boze.client.df_;
import dev.boze.client.hS;
import dev.boze.client.hU;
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
public class hY
extends hU
implements MinecraftAccess {
    private final AddonModule m;
    private boolean n = false;

    public hY(AddonModule addonModule, hS hS2, double d, double d9, double d10, double d11) {
        super(addonModule.getBindOption(), hS2, d, d9, d10, d11);
        this.m = addonModule;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        Object v10 = null;
        double d;
        String string;
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        long l16;
        long l17;
        float f;
        int n;
        int n10;
        GuiGraphicsExtractor guiGraphicsExtractor;
        long l18;
        block28: {
            l18 = (Long)objectArray[0];
            guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
            n10 = (Integer)objectArray[2];
            n = (Integer)objectArray[3];
            f = ((Float)objectArray[4]).floatValue();
            long l19 = l18;
            l17 = l19 ^ 0x78A65755D918L;
            l16 = l19 ^ 0x4B6BAD004A51L;
            l15 = l19 ^ 0x673732B58DD8L;
            l14 = l19 ^ 0x7AA03220802L;
            l13 = l19 ^ 0x2E058EC17720L;
            l12 = l19 ^ 0x6BF0D72E5C25L;
            l11 = l19 ^ 0x28D5457A569FL;
            l10 = l19 ^ 0x67DB84E8A30EL;
            l = l19 ^ 0L;
            CallSite callSite = StringDecryptor.a("r", (long)1645763996055601478L, (long)l18);
            if (StringDecryptor.a("r", (Object)new Object[0], (long)1575492768409104507L, (long)l18) != df_.Bind) {
                try {
                    if (StringDecryptor.a("r", (Object)new Object[0], (long)1575492768409104507L, (long)l18) != df_.Icons) break block28;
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
        objectArray2[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l18);
        this.g = hY.a(objectArray2);
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = Float.valueOf(f);
        objectArray3[3] = n;
        objectArray3[2] = n10;
        objectArray3[1] = guiGraphicsExtractor;
        objectArray3[0] = l;
        super.a(objectArray3);
        this.j = StringDecryptor.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)l18);
        Object[] objectArray4 = new Object[6];
        objectArray4[5] = this.j;
        objectArray4[4] = this.g;
        objectArray4[3] = this.f;
        objectArray4[2] = this.e;
        objectArray4[1] = l14;
        objectArray4[0] = this.d;
        qj_.g(objectArray4);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l11;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l11;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l17;
        Object[] objectArray8 = new Object[5];
        objectArray8[4] = l10;
        objectArray8[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l18);
        objectArray8[2] = this.e + this.g / 2.0 - q6.a(objectArray6).h(objectArray7) / 2.0;
        objectArray8[1] = this.d + 6.0 * a;
        objectArray8[0] = this.b;
        q6.a(objectArray5).j(objectArray8);
        double d9 = 0.0;
        if (this.n) {
            string = "...";
        } else if (this.m.getBind().getBind() == -1) {
            string = " ";
        } else if (this.m.getBind().isButton()) {
            v10 = tj_.b(new Object[]{this.m.getBind().getBind()});
        } else {
            Object[] objectArray9 = new Object[2];
            objectArray9[1] = this.m.getBind().getBind();
            objectArray9[0] = l16;
            v10 = string = tj_.a(objectArray9);
        }
        if (this.m.getBind().getBind() == -1) {
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l11;
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l17;
            d = q6.a(objectArray10).h(objectArray11) - a * 2.0;
        } else {
            Object[] objectArray12 = new Object[1];
            objectArray12[0] = l11;
            Object[] objectArray13 = new Object[2];
            objectArray13[1] = string;
            objectArray13[0] = l13;
            d = q6.a(objectArray12).f(objectArray13);
        }
        double d10 = d;
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l11;
        Object[] objectArray15 = new Object[1];
        objectArray15[0] = l17;
        double d11 = q6.a(objectArray14).h(objectArray15);
        double d12 = Math.max(d10, d11);
        Object[] objectArray16 = new Object[8];
        objectArray16[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1425202703806834796L, (long)l18);
        objectArray16[6] = l15;
        objectArray16[5] = a * 4.0;
        objectArray16[4] = 15;
        objectArray16[3] = d11 + a * 2.0;
        objectArray16[2] = d12 + a * (double)(d12 > d10 ? 2 : 4);
        objectArray16[1] = this.e + this.g * 0.5 - (d11 * 0.5 + a);
        objectArray16[0] = this.d + this.f - d9 - (d12 + a * (double)(d12 > d10 ? 2 : 4)) - a * 6.0;
        qj_.n(objectArray16);
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l11;
        Object[] objectArray18 = new Object[5];
        objectArray18[4] = l10;
        objectArray18[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l18);
        objectArray18[2] = this.e + this.g * 0.5 - d11 * 0.5;
        objectArray18[1] = this.d + this.f - d9 - (d12 + a * (double)(d12 > d10 ? 2 : 4)) * 0.5 - a * 6.0 - d10 / 2.0;
        objectArray18[0] = string;
        q6.a(objectArray17).j(objectArray18);
        Object[] objectArray19 = new Object[7];
        objectArray19[6] = d11 + a * 2.0;
        objectArray19[5] = d12 + a * (double)(d12 > d10 ? 2 : 4);
        objectArray19[4] = l12;
        objectArray19[3] = this.e + this.g * 0.5 - (d11 * 0.5 + a);
        objectArray19[2] = this.d + this.f - d9 - (d12 + a * (double)(d12 > d10 ? 2 : 4)) - a * 6.0;
        objectArray19[1] = (double)n;
        objectArray19[0] = (double)n10;
        if (!hY.f(objectArray19)) return;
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
        long l;
        int n;
        int n10;
        int n11;
        block18: {
            block21: {
                block19: {
                    block20: {
                        block17: {
                            long l10 = (Long)objectArray[0];
                            n11 = (Integer)objectArray[1];
                            n10 = (Integer)objectArray[2];
                            n = (Integer)objectArray[3];
                            l = l10 ^ 0L;
                            CallSite callSite = StringDecryptor.a("r", (long)-2565086930743571466L, (long)l10);
                            try {
                                if (StringDecryptor.a("r", (Object)new Object[0], (long)-2347130808110318901L, (long)l10) == df_.Bind) break block17;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (StringDecryptor.a("r", (Object)new Object[0], (long)-2347130808110318901L, (long)l10) != df_.Icons) break block20;
                        }
                        return false;
                    }
                    try {
                        if (!this.n) break block18;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (n11 != 256) break block19;
                    this.m.setBind(new Bind(false, -1));
                    break block21;
                }
                this.m.setBind(new Bind(false, n11));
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
        return super.d(objectArray2);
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

