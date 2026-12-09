/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dv_;
import dev.boze.client.h7;
import dev.boze.client.h9;
import dev.boze.client.hS;
import dev.boze.client.q6;
import dev.boze.client.qc_;
import dev.boze.client.qj_;
import dev.boze.client.rY;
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
public class iu_
extends h9
implements MinecraftAccess {
    public final rY m;
    private static final Map p = new HashMap(13);

    public iu_(rY rY2, hS hS2, double d, double d9, double d10, double d11) {
        super(rY2, hS2, d, d9, d10, d11);
        this.m = rY2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        block36: {
            long l;
            long l10;
            long l11;
            long l12;
            long l13;
            long l14;
            long l15;
            long l16;
            block40: {
                double d;
                double d9;
                String string;
                wo wo2;
                block43: {
                    block39: {
                        block42: {
                            block38: {
                                rY rY2;
                                block41: {
                                    iu_ iu_2;
                                    long l17;
                                    block37: {
                                        l16 = (Long)objectArray[0];
                                        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                                        int n = (Integer)objectArray[2];
                                        int n10 = (Integer)objectArray[3];
                                        float f = ((Float)objectArray[4]).floatValue();
                                        long l18 = l16;
                                        l15 = l18 ^ 0x78A65755D918L;
                                        l14 = l18 ^ 0x162A829FA522L;
                                        long l19 = l18 ^ 0x6BF0D72E5C25L;
                                        l13 = l18 ^ 0x7AA03220802L;
                                        l12 = l18 ^ 0x65940391D5FFL;
                                        long l20 = l18 ^ 0x392460875469L;
                                        l11 = l18 ^ 0x28D5457A569FL;
                                        l10 = l18 ^ 0x67DB84E8A30EL;
                                        l17 = l18 ^ 0x6DC29C46465CL;
                                        l = l18 ^ 0xFAE3E5EFDD0L;
                                        CallSite callSite = StringDecryptor.a("r", (long)1645763996055601478L, (long)l16);
                                        try {
                                            Object[] objectArray2 = new Object[1];
                                            objectArray2[0] = l20;
                                            if (!this.m.d(objectArray2)) break block36;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        Object[] objectArray3 = new Object[1];
                                        objectArray3[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l16);
                                        this.g = iu_.a(objectArray3);
                                        Object[] objectArray4 = new Object[7];
                                        objectArray4[6] = this.g;
                                        objectArray4[5] = this.f;
                                        objectArray4[4] = l19;
                                        objectArray4[3] = this.e;
                                        objectArray4[2] = this.d;
                                        objectArray4[1] = (double)n10;
                                        objectArray4[0] = (double)n;
                                        boolean bl = iu_.f(objectArray4);
                                        if (bl) break block37;
                                        this.k.a(new Object[0]);
                                        break block40;
                                    }
                                    if (StringDecryptor.a("r", (Object)new Object[0], (long)1588376646226380554L, (long)l16) == false) break block41;
                                    try {
                                        iu_2 = this;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    Object[] objectArray5 = new Object[2];
                                    objectArray5[1] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1588376646226380554L, (long)l16) * 1000.0;
                                    objectArray5[0] = l17;
                                    if (!iu_2.k.a(objectArray5)) break block40;
                                }
                                try {
                                    wo2 = wo.j;
                                    rY2 = ((h7)this.c).w;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (rY2 != this.m) break block38;
                                string = "Go back to all settings";
                                break block42;
                            }
                            string = this.i.b;
                        }
                        try {
                            d9 = this.d - (double)StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)l16) * a;
                            if (this.i.g != null) break block39;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        d = a * 3.0;
                        break block43;
                    }
                    d = a * 3.0 * 2.0;
                }
                Object[] objectArray6 = new Object[3];
                objectArray6[2] = this.d + this.f + (double)StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)l16) * a;
                objectArray6[1] = d9 - d;
                objectArray6[0] = string;
                wo2.g(objectArray6);
                this.i.c = true;
            }
            this.j = StringDecryptor.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)l16);
            Object[] objectArray7 = new Object[6];
            objectArray7[5] = this.j;
            objectArray7[4] = this.g;
            objectArray7[3] = this.f;
            objectArray7[2] = this.e;
            objectArray7[1] = l13;
            objectArray7[0] = this.d;
            qj_.g(objectArray7);
            if (((h7)this.c).w == this.m) {
                Object[] objectArray8 = new Object[1];
                objectArray8[0] = l11;
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = l11;
                Object[] objectArray10 = new Object[1];
                objectArray10[0] = l15;
                Object[] objectArray11 = new Object[5];
                objectArray11[4] = l10;
                objectArray11[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l16);
                objectArray11[2] = this.e + this.g / 2.0 - q6.a(objectArray9).h(objectArray10) / 2.0;
                objectArray11[1] = this.d + 6.0 * a;
                objectArray11[0] = "Back";
                q6.a(objectArray8).j(objectArray11);
                Object[] objectArray12 = new Object[1];
                objectArray12[0] = l;
                Object[] objectArray13 = new Object[1];
                objectArray13[0] = l14;
                Object[] objectArray14 = new Object[4];
                objectArray14[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l16);
                objectArray14[2] = l12;
                objectArray14[1] = this.e + this.g * 0.5 - qc_.a(objectArray13) * 0.5;
                objectArray14[0] = this.d + this.f - a * 6.0 - dv_.EXPAND_LESS.a(objectArray12);
                dv_.EXPAND_LESS.a(objectArray14);
                return;
            }
            Object[] objectArray15 = new Object[1];
            objectArray15[0] = l11;
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l11;
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = l15;
            Object[] objectArray18 = new Object[5];
            objectArray18[4] = l10;
            objectArray18[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l16);
            objectArray18[2] = this.e + this.g / 2.0 - q6.a(objectArray16).h(objectArray17) / 2.0;
            objectArray18[1] = this.d + 6.0 * a;
            objectArray18[0] = this.b;
            q6.a(objectArray15).j(objectArray18);
            Object[] objectArray19 = new Object[1];
            objectArray19[0] = l;
            Object[] objectArray20 = new Object[1];
            objectArray20[0] = l14;
            Object[] objectArray21 = new Object[4];
            objectArray21[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l16);
            objectArray21[2] = l12;
            objectArray21[1] = this.e + this.g * 0.5 - qc_.a(objectArray20) * 0.5;
            objectArray21[0] = this.d + this.f - a * 6.0 - dv_.VIEW_LIST.a(objectArray19);
            dv_.VIEW_LIST.a(objectArray21);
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

